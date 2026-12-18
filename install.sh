#!/bin/sh
# Orbit installer. Run on the router (ImmortalWrt or OpenWrt with OpenClash):
#   curl -sL https://raw.githubusercontent.com/unlimitedera/Orbit/main/install.sh | sh
# Copyright (c) 2026 Omar Gabr (UnlimitedEra). All rights reserved. See LICENSE.
set -e
URL="https://codeload.github.com/unlimitedera/Orbit/tar.gz/refs/heads/main"
T=/tmp/orbit_install
rm -rf $T; mkdir -p $T
# needs a Lua web server (uhttpd) and about 2 MB of free space
[ -f /etc/openwrt_release ] || { echo "This is not an OpenWrt router. Nothing installed."; exit 1; }
FREE=$(df -k /overlay 2>/dev/null | tail -1 | awk '{print $4}')
[ -z "$FREE" ] || [ "$FREE" -ge 2000 ] || { echo "Not enough free space on the router. Nothing installed."; exit 1; }
echo "Downloading Orbit..."
if command -v curl >/dev/null 2>&1; then
  curl -sL -m 60 -o $T/o.tgz "$URL"
  # some networks block GitHub: try the router's own VPN proxy when it is running
  tar tzf $T/o.tgz >/dev/null 2>&1 || curl -sL -m 90 -x http://127.0.0.1:7890 -o $T/o.tgz "$URL"
else wget -q -O $T/o.tgz "$URL"; fi
tar tzf $T/o.tgz >/dev/null 2>&1 || { echo "Could not download Orbit. Check the router has internet. Nothing installed."; exit 1; }
tar xzf $T/o.tgz -C $T
D=$(ls -d $T/*/ | head -1)
[ -f "$D/VERSION" ] && [ -f "$D/www/cgi-bin/kt" ] || { echo "Download looks wrong, nothing installed."; exit 1; }
lua -e "assert(loadfile('$D/www/cgi-bin/kt'))" || { echo "Package failed its check, nothing installed."; exit 1; }
mkdir -p /etc/kt
# the panel lives in /www/orbit. An older install in /www/kt moves over and /www/kt becomes a link, so old addresses keep working.
if [ -d /www/kt ] && [ ! -L /www/kt ]; then
  if [ -d /www/orbit ]; then cp -f /www/kt/* /www/orbit/ 2>/dev/null; rm -rf /www/kt; else mv /www/kt /www/orbit; fi
fi
mkdir -p /www/orbit
[ -e /www/kt ] || ln -s orbit /www/kt
[ -f /etc/kt/orig_index.html ] || cp /www/index.html /etc/kt/orig_index.html
cp -f $D/www/kt/* /www/orbit/
cp -f $D/VERSION /www/orbit/VERSION
cp -f $D/www/cgi-bin/kt /www/cgi-bin/kt && chmod 755 /www/cgi-bin/kt
cp -f $D/etc/init.d/kt /etc/init.d/kt && chmod 755 /etc/init.d/kt && /etc/init.d/kt enable
[ -f $D/uninstall.sh ] && cp -f $D/uninstall.sh /etc/kt/uninstall.sh && chmod 755 /etc/kt/uninstall.sh
cp -f $D/www/index.html /www/index.html
grep -q "kt tick" /etc/crontabs/root 2>/dev/null || echo "* * * * * flock -n /tmp/kt.lock /www/cgi-bin/kt tick" >> /etc/crontabs/root
/etc/init.d/cron restart >/dev/null 2>&1 || true
rm -rf $T
echo "Orbit $(cat /www/orbit/VERSION) installed. Open http://$(uci -q get network.lan.ipaddr)/orbit/ and choose a panel password."
