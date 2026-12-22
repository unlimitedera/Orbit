// Orbit usage counter. Runs on Cloudflare Workers with a D1 database.
// It stores one row per install: a random ID, the Orbit version, the firmware version, the router model, and two dates.
// It never reads or stores IP addresses, and it has no other data about anyone.
const OK = (b, t = "application/json") => new Response(b, { headers: { "content-type": t, "cache-control": "no-store" } });
const SEMVER = /^\d{1,3}\.\d{1,3}\.\d{1,3}$/;
const FW = /^[\w.\- ]{0,20}$/;
const MODEL = /^[\w.,\-]{0,40}$/;
const ID = /^[0-9a-f]{32}$/;
const esc = s => String(s).replace(/[&<>"]/g, c => ({ "&": "&amp;", "<": "&lt;", ">": "&gt;", '"': "&quot;" }[c]));

export default {
  async fetch(req, env) {
    const url = new URL(req.url);
    if (req.method === "POST" && url.pathname === "/ping") {
      let b;
      try { b = await req.json(); } catch { return new Response("bad", { status: 400 }); }
      if (!b || typeof b.id !== "string" || !ID.test(b.id)) return new Response("bad", { status: 400 });
      if (b.optout === true) {
        await env.DB.prepare("DELETE FROM installs WHERE id = ?").bind(b.id).run();
        return new Response(null, { status: 204 });
      }
      if (typeof b.v !== "string" || !SEMVER.test(b.v) || typeof b.fw !== "string" || !FW.test(b.fw) || typeof b.model !== "string" || !MODEL.test(b.model))
        return new Response("bad", { status: 400 });
      const now = Math.floor(Date.now() / 1000);
      await env.DB.prepare(
        "INSERT INTO installs (id, v, fw, model, first_seen, last_seen) VALUES (?1, ?2, ?3, ?4, ?5, ?5) " +
        "ON CONFLICT(id) DO UPDATE SET v = ?2, fw = ?3, model = ?4, last_seen = ?5"
      ).bind(b.id, b.v, b.fw, b.model, now).run();
      return new Response(null, { status: 204 });
    }
    if (req.method === "GET" && url.pathname === "/stats") {
      const auth = req.headers.get("authorization") || "";
      const key = url.searchParams.get("key") || auth.replace(/^Bearer\s+/i, "");
      if (!env.STATS_KEY || key !== env.STATS_KEY) return new Response("no", { status: 401 });
      const now = Math.floor(Date.now() / 1000), d7 = now - 7 * 86400, d30 = now - 30 * 86400;
      const one = async (sql, ...a) => (await env.DB.prepare(sql).bind(...a).first()) || {};
      const all = async (sql, ...a) => (await env.DB.prepare(sql).bind(...a).all()).results || [];
      const total = (await one("SELECT COUNT(*) n FROM installs")).n || 0;
      const a7 = (await one("SELECT COUNT(*) n FROM installs WHERE last_seen >= ?", d7)).n || 0;
      const a30 = (await one("SELECT COUNT(*) n FROM installs WHERE last_seen >= ?", d30)).n || 0;
      const byV = await all("SELECT v k, COUNT(*) n FROM installs WHERE last_seen >= ? GROUP BY v ORDER BY n DESC, v DESC", d30);
      const byFw = await all("SELECT fw k, COUNT(*) n FROM installs WHERE last_seen >= ? GROUP BY fw ORDER BY n DESC", d30);
      const byM = await all("SELECT model k, COUNT(*) n FROM installs WHERE last_seen >= ? GROUP BY model ORDER BY n DESC", d30);
      const newPerDay = await all("SELECT date(first_seen, 'unixepoch') k, COUNT(*) n FROM installs WHERE first_seen >= ? GROUP BY k ORDER BY k DESC", d30);
      const data = { total, active7: a7, active30: a30, versions: byV, firmware: byFw, models: byM, newPerDay };
      if (url.searchParams.get("format") === "json") return OK(JSON.stringify(data));
      const tbl = (t, rows) => `<h2>${esc(t)}</h2><table>${rows.map(r => `<tr><td>${esc(r.k || "unknown")}</td><td>${r.n}</td></tr>`).join("") || "<tr><td>none yet</td></tr>"}</table>`;
      return OK(`<!doctype html><meta charset=utf-8><meta name=viewport content="width=device-width,initial-scale=1"><title>Orbit users</title>
<style>body{font:15px system-ui;background:#0a0d26;color:#f2f3ff;max-width:640px;margin:30px auto;padding:0 16px}h1{font-size:26px}h2{font-size:13px;text-transform:uppercase;letter-spacing:.07em;color:#8c94c8;margin:24px 0 6px}
table{width:100%;border-collapse:collapse;background:rgba(255,255,255,.05);border-radius:14px;overflow:hidden}td{padding:9px 14px;border-top:1px solid rgba(255,255,255,.08)}td:last-child{text-align:right;font-variant-numeric:tabular-nums}
.big{display:flex;gap:12px}.big div{flex:1;background:rgba(143,160,255,.14);border-radius:16px;padding:14px}.big b{display:block;font-size:30px}</style>
<h1>Orbit users</h1><div class=big><div><b>${a7}</b>active, 7 days</div><div><b>${a30}</b>active, 30 days</div><div><b>${total}</b>all time</div></div>
${tbl("Versions (active, 30 days)", byV)}${tbl("Firmware (active, 30 days)", byFw)}${tbl("Router models (active, 30 days)", byM)}${tbl("New installs per day", newPerDay)}`, "text/html; charset=utf-8");
    }
    return new Response("Orbit", { status: 404 });
  },
};
