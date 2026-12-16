# Orbit

A control panel for OpenWrt / ImmortalWrt routers that run OpenClash. It adds a clean web page
(English and Arabic, light and dark themes, phone friendly) without changing the firmware image.
Everything lives in the writable overlay and can be removed again.

Built and tested on a Mercury KM08-708H (MT7621) with ImmortalWrt 24.10 and OpenClash.
Other routers may need small changes, for example the WiFi interface names.

## What it does
- Switch VPN servers with a progress screen, test latency, add servers from `vless://` links or subscriptions
- Automatic server switch when the active one stops working
- Devices: rename, speed limit, monthly data limit, fixed IP, block, per-device VPN on/off
- Data history per connection, live activity and history per device
- Schedules for WiFi, device blocking, VPN restarts and reboots
- WiFi settings, guest WiFi, QR codes, port forwarding, LED control, backup and restore
- Speed test with a live gauge, themes, updates from this repository

## Install
Run on the router (SSH):

    wget -qO- https://raw.githubusercontent.com/unlimitedera/Orbit/main/install.sh | sh

Then open `http://<router address>/kt/` and choose a panel password. Set a root password for the router too.

## Update
In the panel: System, Updates, Check now, Install update. The previous version is kept for a one-tap roll back.
No account or token is needed. The router reads this public repository.

## Remove
Copy `uninstall.sh` to the router and run it with `sh`.

## Licence
Copyright (c) 2026 Omar Gabr (UnlimitedEra). All rights reserved. The code is public so you can read it and
update installed copies. You may install and run unmodified copies on routers you own or administer.
Any other use needs written permission. See `LICENSE`.

## Releasing (maintainer)
Bump `VERSION`, add a section on top of `CHANGELOG.md`, commit and push to `main`.
