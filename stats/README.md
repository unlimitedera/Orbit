# Orbit usage counter

A tiny Cloudflare Worker that counts Orbit installs and versions. It stores one row per install (random ID, Orbit version, firmware version, router model, first and last seen) and nothing else. It does not read or store IP addresses.

## Set it up (free plan is enough)

1. Install Node.js, then in this folder run `npx wrangler login`.
2. Create the database: `npx wrangler d1 create orbit-stats`. Copy the `database_id` it prints into `wrangler.toml`.
3. Create the table: `npx wrangler d1 execute orbit-stats --remote --file=schema.sql`.
4. Choose a private key for the stats page: `npx wrangler secret put STATS_KEY`.
5. Deploy: `npx wrangler deploy`. It prints an address like `https://orbit-stats.YOURNAME.workers.dev`.
6. Put `https://orbit-stats.YOURNAME.workers.dev/ping` in the file `www/kt/stats.url` of the Orbit repo and release an Orbit update. Until that file has an address, Orbit sends nothing.

## Read the numbers

Open `https://orbit-stats.YOURNAME.workers.dev/stats?key=YOUR_KEY` in a browser. It shows active installs (7 and 30 days), all time, versions, firmware, router models and new installs per day. Add `&format=json` for raw data.

## Notes

- Active means the install checked in during that period. Each install checks in once a day.
- A person who turns statistics off is removed from the database.
- Only the address you put in `stats.url` is used, and only if it starts with `https://`.
- Test it locally with `node --experimental-sqlite test.mjs`.
