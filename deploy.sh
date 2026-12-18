#!/bin/sh
# Deploy Orbit from this folder to the router (run in git-bash on the PC).
R=${1:-192.168.2.1}
S="ssh -o BatchMode=yes -o LogLevel=ERROR -o UserKnownHostsFile=/dev/null -o StrictHostKeyChecking=no root@$R"
cd "$(dirname "$0")"
$S 'mkdir -p /www/orbit /etc/kt; [ -e /www/kt ] || ln -s orbit /www/kt'
$S 'cat > /www/cgi-bin/kt && chmod 755 /www/cgi-bin/kt' < www/cgi-bin/kt
$S 'cat > /www/orbit/index.html' < www/kt/index.html
$S 'cat > /www/orbit/VERSION' < VERSION
for f in qr.js icon.svg icon-180.png icon-192.png icon-512.png manifest.json; do $S "cat > /www/orbit/$f" < www/kt/$f; done
$S 'mkdir -p /etc/kt; [ -f /etc/kt/orig_index.html ] || cp /www/index.html /etc/kt/orig_index.html'
$S 'cat > /tmp/ktidx.html' < www/index.html && $S 'cp /tmp/ktidx.html /www/index.html'
$S 'cat > /etc/init.d/kt && chmod 755 /etc/init.d/kt && /etc/init.d/kt enable' < etc/init.d/kt
$S 'grep -q "kt tick" /etc/crontabs/root 2>/dev/null || echo "* * * * * flock -n /tmp/kt.lock /www/cgi-bin/kt tick" >> /etc/crontabs/root; /etc/init.d/cron restart'
echo "Installed. Open http://$R/orbit/"
