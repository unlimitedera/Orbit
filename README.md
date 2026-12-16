# Orbit

Control panel for an OpenWrt router running OpenClash. Private project.

Copyright (c) 2026 Omar Gabr (UnlimitedEra). All rights reserved. See LICENSE.

## Layout
- `www/kt/` the web page (served at `/kt/` and at `orbit.home`)
- `www/cgi-bin/kt` the Lua API, also run by cron each minute (`kt tick`)
- `etc/init.d/kt` re-applies blocks and limits at boot
- `VERSION`, `CHANGELOG.md` read by the in-panel updater
- `deploy.sh` first install from a PC, `uninstall.sh` removes everything

## Release
Bump `VERSION`, add a `CHANGELOG.md` section on top, commit, push to `main`.
Routers with a read-only token see the update in System, Updates.
