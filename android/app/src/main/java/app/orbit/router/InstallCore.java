// Orbit Android app. Copyright (c) 2026 Omar Gabr (UnlimitedEra). All rights reserved.
package app.orbit.router;

import com.jcraft.jsch.ChannelExec;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.JSchException;
import com.jcraft.jsch.Session;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Properties;

// Installs the Orbit panel on an OpenWrt router over SSH. Pure Java so it can be tested on a PC.
public class InstallCore {
    public static final String INSTALLER = "https://raw.githubusercontent.com/unlimitedera/Orbit/main/install.sh";

    // Returns "ok:<version>" or "err:<code>". Codes: connect, auth, notowrt, space, nolua, nocurl, failed.
    public static String run(String ip, String password, InstallLog log) {
        Session s = null;
        try {
            log.line("Connecting to " + ip + " ...");
            JSch j = new JSch();
            s = j.getSession("root", ip, 22);
            s.setPassword(password == null ? "" : password);
            Properties p = new Properties();
            p.put("StrictHostKeyChecking", "no");
            p.put("PreferredAuthentications", "password,keyboard-interactive,none");
            s.setConfig(p);
            try {
                s.connect(10000);
            } catch (JSchException e) {
                String m = String.valueOf(e.getMessage());
                if (m.toLowerCase().contains("auth")) return "err:auth";
                log.line(m);
                return "err:connect";
            }
            log.line("Connected.");

            String r = exec(s, "if [ -f /etc/openwrt_release ]; then . /etc/openwrt_release; echo \"OWRT:$DISTRIB_DESCRIPTION\"; else echo NOTOWRT; fi", null, 15);
            if (!r.contains("OWRT:")) return "err:notowrt";
            log.line(r.substring(r.indexOf("OWRT:") + 5).split("\n")[0].trim());

            String kb = exec(s, "df -k /overlay 2>/dev/null | tail -1 | awk '{print $4}'", null, 15).trim();
            long free = 0;
            try { free = Long.parseLong(kb); } catch (Exception e) { free = 0; }
            if (free > 0) log.line("Free space: " + (free / 1024) + " MB");
            if (free > 0 && free < 3000) return "err:space";

            String lua = exec(s, "lua -e 'require \"luci.jsonc\"; require \"nixio\"' >/dev/null 2>&1 && echo LUAOK || echo LUAMISS", null, 15);
            if (!lua.contains("LUAOK")) return "err:nolua";

            String curl = exec(s, "command -v curl >/dev/null 2>&1 && echo CURL || echo NOCURL", null, 15);
            if (!curl.contains("CURL") || curl.contains("NOCURL")) {
                log.line("Installing curl ...");
                exec(s, "opkg update 2>&1; opkg install curl ca-bundle 2>&1", log, 180);
                curl = exec(s, "command -v curl >/dev/null 2>&1 && echo CURL || echo NOCURL", null, 15);
                if (curl.contains("NOCURL")) return "err:nocurl";
            }

            log.line("Installing Orbit ...");
            String cmd = "mkdir -p /www/cgi-bin /www/kt /etc/kt; "
                    + "curl -sL -m 30 -o /tmp/orbit_install.sh " + INSTALLER + " || curl -sL -m 60 -x http://127.0.0.1:7890 -o /tmp/orbit_install.sh " + INSTALLER + "; "
                    + "if [ -s /tmp/orbit_install.sh ]; then sh /tmp/orbit_install.sh 2>&1; else echo 'Could not download the installer'; false; fi; "
                    + "rc=$?; rm -f /tmp/orbit_install.sh; exit $rc";
            String out = exec(s, cmd, log, 240);
            String ver = exec(s, "cat /www/kt/VERSION 2>/dev/null", null, 15).trim();
            if (!ver.matches("\\d+\\.\\d+\\.\\d+")) {
                log.line(out.length() > 0 ? "The installer did not finish." : "No output from the installer.");
                return "err:failed";
            }
            String web = exec(s, "curl -s -m 5 http://127.0.0.1/kt/VERSION 2>/dev/null", null, 15).trim();
            if (!web.equals(ver)) log.line("Installed, but the router web server did not answer yet.");
            return "ok:" + ver;
        } catch (Exception e) {
            log.line(String.valueOf(e.getMessage()));
            return "err:failed";
        } finally {
            if (s != null) s.disconnect();
        }
    }

    // Runs a command, streams each output line to log (when given) and returns all of the output.
    static String exec(Session s, String cmd, InstallLog log, int timeoutSec) throws Exception {
        ChannelExec c = (ChannelExec) s.openChannel("exec");
        c.setCommand(cmd);
        InputStream in = c.getInputStream();
        InputStream err = c.getExtInputStream();
        c.connect(10000);
        StringBuilder all = new StringBuilder();
        BufferedReader r = new BufferedReader(new InputStreamReader(in));
        long end = System.currentTimeMillis() + timeoutSec * 1000L;
        byte[] drop = new byte[1024];
        String line;
        while (true) {
            while (in.available() > 0 || r.ready()) {
                line = r.readLine();
                if (line == null) break;
                all.append(line).append('\n');
                if (log != null && !line.trim().isEmpty()) log.line(line);
            }
            while (err.available() > 0) err.read(drop, 0, drop.length);
            if (c.isClosed()) break;
            if (System.currentTimeMillis() > end) { c.disconnect(); throw new Exception("Timed out"); }
            Thread.sleep(80);
        }
        while ((line = r.readLine()) != null) {
            all.append(line).append('\n');
            if (log != null && !line.trim().isEmpty()) log.line(line);
        }
        c.disconnect();
        return all.toString();
    }
}
