#!/bin/sh
# Removes the KT layer completely. Run on the router.
/etc/init.d/kt disable 2>/dev/null
sed -i "/www\/cgi-bin\/kt tick/d" /etc/crontabs/root 2>/dev/null
wifi up 2>/dev/null; /etc/init.d/led restart 2>/dev/null
nft delete table inet kt 2>/dev/null
tc qdisc del dev br-lan root 2>/dev/null; tc qdisc del dev br-lan ingress 2>/dev/null; tc qdisc del dev ifb0 root 2>/dev/null
[ -f /etc/kt/orig_custom_rules.list ] && cp /etc/kt/orig_custom_rules.list /etc/openclash/custom/openclash_custom_rules.list
for cfg in wireless network dhcp firewall; do
  for sec in $(uci -q show $cfg | grep -oE "^$cfg\.kt_[A-Za-z0-9_]+=" | tr -d '=' ); do uci -q delete $sec; done
  uci commit $cfg
done
[ -f /etc/kt/orig_index.html ] && cp /etc/kt/orig_index.html /www/index.html
rm -f /tmp/kt_* /tmp/kt.nft
rm -rf /www/kt /www/cgi-bin/kt /etc/init.d/kt /etc/kt
echo "KT layer removed. (OpenClash bypass rules were restored; restart OpenClash to apply.)"
