<div align="center">

<img src="docs/img/logo.svg" alt="Orbit logo" width="112">

# Orbit

**A control panel for your OpenWrt router. Made for the phone in your hand.**

Switch VPN servers, see who is online, block ads, set rules for the kids, and check your real speed.
Everything lives next to the firmware, so nothing gets flashed and you can remove it in one command.

[Why Orbit](#why-orbit) · [What you get](#what-you-get) · [On a computer](#on-a-computer) · [Install](#install) · [Android app](#android-app) · [Remote access](#remote-access) · [Speed test](#speed-test)<br>
[Security](#security) · [Parental controls](#parental-controls) · [Themes](#arabic-themes-and-accents) · [Router password](#set-a-router-password) · [Usage statistics](#usage-statistics) · [Help](#help) · [Updates and releases](#update-licence-and-releases) · [العربية](#العربية)

<img src="docs/img/hero_desktop.png" alt="Orbit in a desktop browser and on a phone" width="100%">

</div>

---

## Why Orbit

The stock router page was built for a desktop in 2012. Orbit is built for the phone you already have open.

- **Two languages.** English and Arabic, with a real right-to-left layout.
- **Light and dark.** Big touch targets. No sideways scrolling.
- **No firmware changes.** It installs into the writable part of the router and removes cleanly.
- **Free and private.** No account and no cloud. Your browsing, device names and settings stay on your router. [What Orbit asks the internet for](#usage-statistics) is listed below.

Built and tested on a Mercury KM08-708H (MT7621) running ImmortalWrt 24.10 and 25.12 with OpenClash.
Other OpenWrt routers should work. WiFi names and LED settings may need small changes.

## What you get

Orbit is free to use. Areas marked **Pro** need a license key.

| Area | What you get |
|---|---|
| **Home** | Time, date and weather, connection status, live speed and one-tap server switch. The cards below are yours to arrange: hold one to move it, drag its corner to make it bigger. |
| **VPN card** | Which server you are on, how long it has been connected, which devices use it, speed and exit IP. |
| **Host a VPN (Pro)** | Let people you trust use your home internet from anywhere with OpenVPN. Each person gets a file, a username and password, and optional MFA codes. See who is connected and how much they use. Needs a public address from your provider. |
| **Outages** | Shows if the internet is up and when it last dropped. **Pro** keeps the full log with the cause of each outage and totals for the day, week and month. Restarts you planned do not count. |
| **WiFi channel check** | See the networks around you on a live chart. **Pro** tells you which channel is calmer and moves your WiFi in one tap. |
| **New devices (Pro)** | Hold every new device until you allow it. Off by default. |
| **Devices** | Every device by name, with its own speed limit, data limit, fixed IP, block switch and VPN switch. iPhones and Androids both get proper names. Offline devices stay listed below the connected ones, and you can remove the ones you no longer want. Tap **Usage history** on a device to see its data per day for 30 days, 90 days or a year, its busiest hours, and its most used sites. |
| **Data (Pro)** | Usage per day, per device and per connection. Billing cycles and a projection for the month. Tap a day to see its devices, busiest time, blocked ads and most used websites. |
| **Filters (Pro)** | Ad blocking with 340,000+ domains (AdGuard and HaGeZi Pro lists) and a blocked-ads counter. A switch for each device. Works with the VPN on or off. |
| **Parental controls (Pro)** | Per device or per group of devices (for example "Kids' devices"): block adult sites, block categories (social, video, games, gambling, dating, AI), block your own sites, pick days and hours, set a daily time limit. |
| **Speed test** | Test from the router itself, so you see what your line really delivers, even when you are away from home. It shows the delay, then your download and upload live, and keeps your last result. |
| **Remote access (Pro)** | Open the panel from anywhere through your own private ZeroTier network. |
| **Weekly summary (Pro)** | Every Monday a notification opens a clean report of the week: total data, change from the week before, each day, busiest day and hour, who used the most, ads blocked, new devices. In the Android app the tap opens the report directly. |
| **Notifications** | New device joined. A device used up its data or passed its daily amount. A child used up the daily internet time. Guest WiFi turned off. Alerts on your phone through the Android app, plus optional push messages. |
| **Self check** | One card shows if the panel, background job, ad blocking, parental filter, VPN, internet, memory, storage and backups are healthy, with a plain hint when something is wrong. |
| **Backup and restore** | The router saves a small backup every week and keeps the last 4. A backup (about 30 KB) of your device names, rules, schedules, limits, notes and usage history. It never contains your panel password, login sessions or the router's private keys. A restore shows what is inside first, and usage history is merged, so newer days are never lost. A separate full backup adds router settings, WiFi and VPN servers. |
| **Router tools** | WiFi with a smart mode (one name for both bands, installed from Orbit) and a choice of security type, guest WiFi, QR codes, an optional Orbit look for the router's own page, a kill switch that pauses the internet if the VPN stops, an exposed ports check, port forwarding, DMZ (all on one [Security page](#security)), OpenClash core safety with automatic go-back, schedules, LEDs, a choice of DNS, a scheduled reboot, and one password for Orbit and the router if you want it. |

<br>

<div align="center">
<img src="docs/img/devices.png" width="230" alt="Devices">&nbsp;&nbsp;
<img src="docs/img/data.png" width="230" alt="Data usage">&nbsp;&nbsp;
<img src="docs/img/filters.png" width="230" alt="Ad blocking">
</div>

<div align="center">
<img src="docs/img/day.png" width="230" alt="Tap a day in Data to see what happened that day">&nbsp;&nbsp;
<img src="docs/img/speed.png" width="230" alt="Speed test through the router's VPN">&nbsp;&nbsp;
<img src="docs/img/weather.png" width="230" alt="Weather for the next hours and days">
</div>

<div align="center">
<img src="docs/img/outages.png" width="230" alt="Internet outages, their cause and length">&nbsp;&nbsp;
<img src="docs/img/channel.png" width="230" alt="WiFi channel check">
</div>

<div align="center">
<img src="docs/img/device_history.png" width="440" alt="Usage history of one device, in English and Arabic">&nbsp;&nbsp;
<img src="docs/img/backup_restore.png" width="440" alt="Restore shows what is inside a backup before anything changes">
</div>

<div align="center">
<img src="docs/img/weekly_report.png" width="440" alt="The weekly summary report, in English and Arabic">&nbsp;&nbsp;
<img src="docs/img/self_check_groups.png" width="440" alt="Self check and device groups">
</div>

---

## On a computer

The same panel works in any browser. On a wide screen the menu sits on the left and the cards use the extra space.
Open `http://orbit.home` (it goes straight to the dashboard) or `http://192.168.2.1/orbit/` on a computer connected to the router. Orbit also appears in the router page under Services, Orbit.

<table>
<tr><td width="50%"><a href="docs/img/desk_devices.png"><img src="docs/img/desk_devices.png" alt="Devices"></a></td><td width="50%"><a href="docs/img/desk_data.png"><img src="docs/img/desk_data.png" alt="Data usage"></a></td></tr>
<tr><td width="50%"><a href="docs/img/desk_filters.png"><img src="docs/img/desk_filters.png" alt="Ad blocking"></a></td><td width="50%"><a href="docs/img/desk_rules.png"><img src="docs/img/desk_rules.png" alt="Parental controls"></a></td></tr>
<tr><td width="50%"><a href="docs/img/desk_speed.png"><img src="docs/img/desk_speed.png" alt="Speed test"></a></td><td width="50%"><a href="docs/img/desk_outages.png"><img src="docs/img/desk_outages.png" alt="Internet outages"></a></td></tr>
<tr><td colspan="2"><a href="docs/img/desk_day.png"><img src="docs/img/desk_day.png" alt="Day details in Data"></a></td></tr>
<tr><td width="50%"><a href="docs/img/desk_security.png"><img src="docs/img/desk_security.png" alt="Security"></a></td><td width="50%"><a href="docs/img/desk_system.png"><img src="docs/img/desk_system.png" alt="The System menu"></a></td></tr>
<tr><td colspan="2"><a href="docs/img/desk_channel.png"><img src="docs/img/desk_channel.png" alt="WiFi channel check"></a></td></tr>
</table>

<div align="center">
<a href="docs/img/desk_ar_home.png"><img src="docs/img/desk_ar_home.png" width="49%" alt="Arabic, right to left"></a>
<a href="docs/img/desk_light_home.png"><img src="docs/img/desk_light_home.png" width="49%" alt="Light theme"></a>
<br><sub>Arabic with a right-to-left layout, and the light theme. Click any picture to see it full size.</sub>
</div>

---

## Install

Two ways to install and one way to update. Both installs give you the same panel.

### Option 1. From the Android app

You need the app on your phone and the phone on the router's WiFi. No computer, no terminal.

1. Tap [**Download Orbit.apk**](https://github.com/unlimitedera/Orbit/releases/latest/download/Orbit.apk) on your phone and open it. Allow installs from your browser or files app if Android asks.
2. Open **Orbit** and tap **Install Orbit on a router**.
3. Type the router address, usually `192.168.2.1`.
4. Type the router password. Leave it empty if the router has none.
5. Tap **Check router**. If Orbit is not there yet, tap **Install**. You will see each step as it happens.
6. Tap **Open dashboard** and choose a panel password.

Already installed? The same screen shows the version on your router and offers **Update**, **Reinstall** or **Uninstall**.

<div align="center">
<img src="docs/img/app_strip.png" width="720" alt="The Orbit Android app: add your router, find it on the WiFi, and switch between routers">
</div>

The app checks the router first. It must be OpenWrt or ImmortalWrt, have about 3 MB free, and have LuCI. On OpenWrt and ImmortalWrt 24.x and 25.x, the installer adds Lua and the web server only if they are missing, and leaves a router that has them untouched.
Your router password is used for this install only. It is never saved.

### Option 2. One command

Connect to the router with SSH. On Windows, macOS and Linux, open a terminal and run:

```sh
ssh root@192.168.2.1
```

Then paste this and press Enter:

```sh
curl -sL https://raw.githubusercontent.com/unlimitedera/Orbit/main/install.sh | sh
```

Open `http://192.168.2.1/orbit/` in a browser and choose a panel password. Done.

If GitHub is blocked on your network, the installer tries the router's own VPN proxy by itself.

### Update an existing panel

In the panel: **System → Updates and license → Check now → Install update**.
The last version is kept, so you can roll back in one tap. No account or token needed.

### What the installer needs

| What | Needed |
|---|---|
| Router | OpenWrt or ImmortalWrt with LuCI (Lua) |
| Space | About 3 MB free in the overlay |
| Internet | The router must reach GitHub, directly or through its VPN |
| Optional | OpenClash for VPN features. Without it the rest still works. |

### Remove

Copy `uninstall.sh` to the router and run `sh uninstall.sh`. Your firmware goes back to how it was.

---

## Android app

The app opens your panel like any other app. At home it uses your router address. Away from home it uses your ZeroTier address.

- **Finds your router.** Tap **Find my router** and the app looks for Orbit on your WiFi. You can also add the address by hand.
- **Several routers.** Keep home, office and family routers in one app and switch between them. Each keeps its own sign-in.
- **Fingerprint lock.** Optional. Your password always works too.
- **Home screen widget.** Internet, VPN, last router speed test and devices online. **Pro** adds data for today, this week and this month, the top devices, and ads blocked. Resize it and it shows what fits. Android refreshes it about every 15 to 30 minutes, or when you tap refresh.
- **Share your WiFi.** Send the WiFi QR code straight to another app.
- **Install, update or remove Orbit on a router.** The app checks the router first. If Orbit is not there it offers to install it. If it is, it shows the version, tells you when an update is out, and can update, reinstall or remove it.
- **Alerts on your phone.** A notification when a new device joins, a device nears its data limit, or a child's daily internet time runs out. The app checks about every 15 minutes, and Android may delay it when the phone is idle.
- **Back swipe works.** It goes back inside the panel, then leaves the app.
- **Same panel, same login.** Nothing to learn twice.

<div align="center">
<img src="docs/img/widget_en.png" width="720" alt="The home screen widget in three sizes">
</div>


## Remote access

Orbit uses a free private network that you own, through [ZeroTier](https://www.zerotier.com). Nobody else can reach your router. You do not need a static IP or any router settings from your internet provider.

1. Make a free account at [my.zerotier.com](https://my.zerotier.com) and tap **Create Network**. Copy the 16 character Network ID.
2. In Orbit go to **System → Internet and access**. Paste the ID and tap **Connect router**. The first time, the router downloads ZeroTier (about 2 MB).
3. On the ZeroTier website, tick **Auth** next to your router in the Members list.
4. On your phone, install **ZeroTier One**, join the same network and tick **Auth** for the phone.
5. Open the address Orbit shows, like `http://10.x.x.x/orbit/`, or paste it into the Android app.

The ZeroTier app on your phone must be on while you are away.

<div align="center">
<img src="docs/img/remote.png" width="260" alt="Remote access card">
</div>

## Speed test

Orbit can test from three places. Pick one under the dial.

- **This device** measures your phone or computer to the internet. Away from home this shows your phone's connection, not the router's.
- **Router** makes the router download and upload on its own line. Use this when you are away. It skips the VPN and counts anything else using the internet at that moment.
- **Router + VPN** does the same, but through the router's VPN. It shows the speed your VPN really gives, the delay, and the country it leaves from.

<div align="center">
<a href="https://github.com/unlimitedera/Orbit/raw/main/docs/video/orbit-speed-en.mp4"><img src="docs/video/orbit-speed-en.gif" width="300" alt="Video: the Orbit speed test, from the first tap to the result"></a>
<br><sub>Tap the video to open the full quality MP4 (30 seconds, captions only, no sound)</sub>
</div>

<div align="center">
<img src="docs/img/speed_strip.png" width="720" alt="The speed test: ready, download, upload, finished">
</div>

## Security

Open **More**, then **Security**. Everything that decides who can reach your network is on one page.

- **Kill switch.** If the VPN stops, the internet pauses instead of your devices quietly going online without it. Devices you set to skip the VPN are not blocked.
- **Exposed ports.** Lists every port the router has open and which program uses it, marked **Home only**, **All networks** or **Also modem side**. It warns you if the router has no password.
- **Port forwarding.** Open one port to one device, for example a game server or a camera.
- **DMZ.** Send all unsolicited traffic to one device. The page warns you before you turn it on.

<div align="center">
<a href="https://github.com/unlimitedera/Orbit/raw/main/docs/video/orbit-security-en.mp4"><img src="docs/video/orbit-security-en.gif" width="300" alt="Video: the Orbit Security page"></a>
<br><sub>Tap the video to open the full quality MP4 (15 seconds, captions only, no sound)</sub>
</div>

<div align="center">
<img src="docs/img/security_strip.png" width="720" alt="Security: kill switch and exposed ports, port forwarding, DMZ">
</div>

## Parental controls

Open a device and tap **Parental controls**. Everything is per device.

- Block adult sites with one switch.
- Block whole categories, or add your own sites.
- Choose the days and hours, or set a daily time limit.
- Get a notification when the limit is used up.

<div align="center">
<img src="docs/img/parental_strip.png" width="720" alt="Parental controls: category blocking, custom sites, schedule">
</div>

Blocking happens in the router's DNS. If a child turns on Private DNS or a VPN app on their phone, it can slip around. The panel tells you this next to the switch.

## Arabic, themes and accents

<div align="center">
<img src="docs/img/ar_strip.png" width="720" alt="Arabic right-to-left layout and the light theme">
</div>

Pick from 18 themes and 14 accent colours from the palette button at the top. Each theme chooses a matching accent for you. **Orbit** is a space theme built on our logo, with a starfield and glass cards. **Glass Light** and **Glass Dark** are iOS-style frosted glass. Pick a colour to use your own, or tap Auto to go back. Auto follows your phone's light or dark setting. On the light themes the bright accents use a deeper shade so text stays readable.

During Christmas, Ramadan, Eid al-Fitr and Eid al-Adha a seasonal theme switches on by itself, with snow, lanterns, fireworks or sheep ornaments and a festive badge on the logo. Pick any other theme and Orbit keeps it. When the season ends your own theme comes back. You can also switch the effects off.

<div align="center">
<img src="docs/img/orbit_theme.png" width="620" alt="The Orbit space theme in English and Arabic">
</div>

<div align="center">
<img src="docs/img/glass_themes.png" width="620" alt="Glass Light and Glass Dark">
</div>

<div align="center">
<img src="docs/img/themes.png" width="900" alt="Six of the themes: Nord, Forest, Dusk, Sunset, Lavender and Mocha, each with a different accent colour">
</div>

<div align="center">
<img src="docs/img/festive.png" width="720" alt="The seasonal themes: Christmas with snow and ornaments, Ramadan with lanterns and a crescent moon, Eid al-Fitr with bunting and fireworks, Eid al-Adha with crescent and sheep ornaments">
</div>

## Set a router password

A new router has no password, so anyone on your WiFi can open its admin page. Go to **System → Passwords and sign-in** and set one. It protects the router's own page and SSH. To keep a single password, turn on **Use my panel password**: the router then uses your Orbit password and follows it when you change it. Write it down: if you lose it, you have to reset the router.

---

## Usage statistics

Orbit counts how many routers run it and which versions, so the next fixes can go where they matter. It is **on by default** and you can turn it off in **System, Reports and privacy**.

Once a day it sends five things: a random install ID, the Orbit version, the firmware version, the router model and whether Orbit is Free or Pro. It never sends your IP address, WiFi names or passwords, device names, MAC addresses, browsing or any of your settings. The ID is random and is not linked to you. Turning it off also asks the counter to forget your ID.

Orbit also asks the internet for a few things it needs: updates from GitHub, your license if you have Pro (the weekly license check also tells the license server your router's OpenWrt version and model), ad block lists, the weather from MET Norway for the city you choose, and its own lookup service that tells the router its public IP, country and provider. That service sees the address, as any website does, and does not keep it.

## Help

| Problem | Try this |
|---|---|
| `orbit.home` does not open on my phone | Use `http://192.168.2.1/orbit/`. Chrome may add `https://`, and Private DNS can hide local names. |
| Chrome only offers "Create shortcut" | That is expected over plain http. The Android app is the better option. |
| I keep getting signed out | Update to 2.13 or newer. Logins now last 30 days and survive restarts. |
| The app says it can't reach the router | Check that the phone is on the router's WiFi, then tap **Find my router**. Away from home, ZeroTier must be on. |
| Install says "not enough space" | Free up space on the router, or remove packages you do not use. |
| Install says LuCI is missing | Install `luci` on the router first, then try again. |

## Update, licence and releases

- Update from the panel, or run the one command again. Your settings stay.
- **Automatic updates** are on by default and can be turned off in System, Updates and license. Orbit installs a new version at night, only when the router is quiet and has memory to spare, and only after the version has been out for 3 days. Big (major) versions are never installed automatically. If a new version does not pass its checks, the old one is put back and you get a notice.
- **Signed releases.** Every release is signed with a key that only the developer holds, and Orbit installs an update only if the signature matches the key built into it ([`orbit.pub`](orbit.pub)). A copy of the code on GitHub that was not signed by that key is refused. The first install is the one step that cannot be checked this way, so install from this page.

<div align="center">
<img src="docs/img/system_strip.png" width="720" alt="System: the menu, time and date, and scheduled reboot">
</div>

- The panel address is `http://192.168.2.1/orbit/`. Older versions used `/kt/`. That address still works, so existing bookmarks, home screen shortcuts and the app keep working.
- New versions come out at most once a day, so the Releases page stays short and easy to follow.
- The newest version is on the [Releases page](https://github.com/unlimitedera/Orbit/releases), with its notes and the Android app. Older versions are no longer offered.
- Copyright (c) 2026 Omar Gabr (UnlimitedEra). All rights reserved. Orbit is free to use. The Pro features need a license key. The source code is private. You may install and run unmodified copies on routers you own or administer. Any other use needs written permission. See [`LICENSE`](LICENSE).

---

<div dir="rtl" align="right">

<a id="العربية"></a>

# العربية

[ليه Orbit](#ليه-orbit) · [هتاخد إيه](#هتاخد-إيه) · [على الكمبيوتر](#على-الكمبيوتر) · [التثبيت](#التثبيت) · [تطبيق الأندرويد](#تطبيق-الأندرويد) · [الدخول من بعيد](#الدخول-من-بعيد) · [اختبار السرعة](#اختبار-السرعة)<br>
[الأمان](#الأمان) · [الرقابة الأبوية](#الرقابة-الأبوية) · [باسورد الراوتر](#باسورد-الراوتر) · [إحصائيات الاستخدام](#إحصائيات-الاستخدام) · [مساعدة](#مساعدة) · [الترخيص](#الترخيص) · [English](#orbit)

**لوحة تحكم لراوتر OpenWrt اسمها Orbit، متصممة للموبايل اللي في إيدك.**

بدّل سيرفرات الـ VPN، شوف مين متصل، اقفل الإعلانات، حط قواعد للأولاد، وقيس سرعة النت الحقيقية.
كل ده بيتركّب جنب الفيرموير، يعني مفيش فلاش، وتقدر تشيله بأمر واحد.

## ليه Orbit

صفحة الراوتر الأصلية معمولة لكمبيوتر من سنة 2012. Orbit معمول للموبايل اللي فاتحه دلوقتي.

- **لغتين.** عربي وإنجليزي، والعربي بتصميم من اليمين للشمال بجد.
- **فاتح وغامق.** أزرار كبيرة، ومفيش سكرول جانبي.
- **من غير ما نلمس الفيرموير.** بيتركّب في الجزء القابل للكتابة وبيتشال نضيف.
- **ببلاش وخصوصي.** من غير حساب ولا كلاود. تصفحك وأسماء أجهزتك وإعداداتك بتفضل على الراوتر. و[الحاجات اللي بيطلبها Orbit من الإنترنت](#إحصائيات-الاستخدام) مكتوبة تحت.

اتعمل واتجرب على راوتر Mercury KM08-708H بنظام ImmortalWrt 24.10 و25.12 مع OpenClash.
الراوترات التانية اللي بتشغل OpenWrt المفروض تشتغل. ممكن تحتاج تعديلات صغيرة في أسماء الواي فاي والـ LED.

## هتاخد إيه

استخدام Orbit مجاني. الأقسام اللي جنبها **Pro** محتاجة مفتاح ترخيص.

| القسم | هتاخد إيه |
|---|---|
| **الرئيسية** | الوقت والتاريخ والطقس، وحالة الاتصال، والسرعة اللحظية، وتبديل السيرفر بلمسة واحدة. والكروت اللي تحت رتّبها زي ما تحب: دوس مطوّل على الكارت وحرّكه، أو اسحب ركنه تكبّره. |
| **كارت الـ VPN** | السيرفر اللي انت عليه، ومتصل من امتى، وأنهي أجهزة بتستخدمه، والسرعة وعنوان الخروج. |
| **استضافة VPN (Pro)** | خلي ناس بتثق فيهم يستخدموا نت البيت من أي مكان بـ OpenVPN. لكل شخص ملف واسم مستخدم وباسورد وأكواد MFA لو حابب. وشوف مين متصل وبيستهلك قد إيه. محتاج عنوان عام من شركة النت. |
| **الانقطاعات** | بيوريك الإنترنت شغال ولا لأ وآخر مرة فصل. ونسخة **Pro** بتحتفظ بالسجل كله مع سبب كل انقطاع وإجمالي اليوم والأسبوع والشهر. إعادة التشغيل اللي انت مخططها مش بتتحسب. |
| **فحص قنوات الواي فاي** | شوف الشبكات اللي حواليك على رسم متحرك. ونسخة **Pro** بتقولك أنهي قناة أهدى وبتنقل الواي فاي بلمسة. |
| **الأجهزة الجديدة (Pro)** | أي جهاز جديد يستنى لحد ما تسمحله. مقفولة تلقائيًا. |
| **الأجهزة** | كل جهاز باسمه، وليه حد سرعة وحد بيانات وIP ثابت وزرار حظر وزرار VPN. الآيفون والأندرويد بياخدوا أسماء صح. الأجهزة غير المتصلة بتفضل ظاهرة تحت المتصلة، وتقدر تشيل اللي مش عايزه. وعلى أي جهاز اضغط **سجل الاستهلاك** تشوف بياناته في اليوم لمدة 30 يوم أو 90 يوم أو سنة، وأكتر ساعاته ازدحامًا، وأكتر المواقع اللي استخدمها. |
| **البيانات (Pro)** | الاستهلاك في اليوم وللجهاز وللاتصال. دورات الفواتير وتوقع الشهر. اضغط على أي يوم تشوف أجهزته ووقت الذروة والإعلانات المحظورة وأكتر المواقع استخدامًا. |
| **الفلاتر (Pro)** | حظر إعلانات لأكتر من 340 ألف دومين (قوائم AdGuard وHaGeZi Pro) وعداد للإعلانات المحظورة. زرار لكل جهاز، وبيشتغل والـ VPN شغال أو واقف. |
| **الرقابة الأبوية (Pro)** | لكل جهاز: حظر المواقع الإباحية، حظر فئات (سوشيال، فيديو، ألعاب، قمار، تعارف، ذكاء اصطناعي)، حظر مواقعك انت، تحديد الأيام والساعات، وحد يومي للوقت. |
| **اختبار السرعة** | بيقيس من الراوتر نفسه، فتشوف اللي خطك بيدّيه فعلًا، حتى وانت بعيد عن البيت. وكمان من الراوتر عن طريق الـ VPN، فتشوف السرعة الحقيقية اللي الـ VPN بيدّيها. بيوريك زمن الاستجابة وبعدين التحميل والرفع لحظة بلحظة، وبيحتفظ بآخر نتيجة. |
| **الدخول من بعيد (Pro)** | افتح اللوحة من أي مكان عن طريق شبكة ZeroTier الخاصة بيك. |
| **ملخص الأسبوع (Pro)** | كل اتنين بيجيلك إشعار يفتح تقرير نضيف عن الأسبوع: إجمالي البيانات والفرق عن الأسبوع اللي قبله وكل يوم وأكتر يوم وساعة ومين استهلك أكتر والإعلانات المحظورة والأجهزة الجديدة. وفي تطبيق الأندرويد اللمسة بتفتح التقرير على طول. |
| **الفحص الذاتي** | كارت واحد بيوريك لو اللوحة والمهمة الخلفية وحظر الإعلانات والفلتر العائلي والـ VPN والإنترنت والذاكرة والتخزين والنسخ الاحتياطية سليمة، مع تلميح بسيط لو في حاجة غلط. |
| **الإشعارات** | جهاز جديد دخل الشبكة. جهاز خلّص بياناته أو عدّى كميته اليومية. طفل خلّص وقت الإنترنت اليومي. واي فاي الضيوف اتقفل. وتنبيهات على موبايلك من تطبيق الأندرويد، وإشعارات اختيارية تانية. |
| **النسخ الاحتياطي** | الراوتر بيحفظ نسخة صغيرة كل أسبوع وبيحتفظ بآخر 4. والنسخة (حوالي 30 كيلوبايت) فيها أسماء الأجهزة والقواعد والمواعيد والحدود والملاحظات وسجل الاستهلاك. مفيهاش باسورد اللوحة ولا جلسات الدخول ولا مفاتيح الراوتر الخاصة. والاستعادة بتعرضلك اللي جوا الملف الأول، وسجل الاستهلاك بيتدمج فمفيش أيام جديدة بتضيع. ونسخة كاملة منفصلة بتضيف إعدادات الراوتر والواي فاي وسيرفرات الـ VPN. |
| **أدوات الراوتر** | واي فاي بوضع ذكي (اسم واحد للنطاقين، وبيتثبت من Orbit) واختيار نوع الحماية، وواي فاي الضيوف، وQR، وقاطع إنترنت لو الـ VPN وقع، وفحص المنافذ المفتوحة، وفتح بورتات، وDMZ (كله في صفحة [الأمان](#الأمان))، جداول، LED، واختيار الـ DNS، وإعادة تشغيل مجدولة، وباسورد واحد لـ Orbit وللراوتر لو حابب. |


<div align="center">
<img src="docs/img/device_history.png" width="440" alt="سجل استهلاك جهاز واحد بالإنجليزي والعربي">&nbsp;&nbsp;
<img src="docs/img/backup_restore.png" width="440" alt="الاستعادة بتعرض اللي جوا النسخة قبل أي تغيير">
</div>

<div align="center">
<img src="docs/img/weekly_report.png" width="440" alt="تقرير ملخص الأسبوع بالإنجليزي والعربي">&nbsp;&nbsp;
<img src="docs/img/self_check_groups.png" width="440" alt="الفحص الذاتي ومجموعات الأجهزة">
</div>

---

## على الكمبيوتر

نفس اللوحة بتشتغل في أي متصفح. على الشاشة العريضة القايمة بتبقى على الشمال والكروت بتاخد المساحة الزيادة.
افتح <span dir="ltr">`http://192.168.2.1/orbit/`</span> أو <span dir="ltr">`http://orbit.home`</span> (بيفتح الداشبورد على طول) على كمبيوتر متوصل بالراوتر. وبيظهر كمان في صفحة الراوتر تحت Services ثم Orbit.

<table>
<tr><td width="50%"><a href="docs/img/desk_devices.png"><img src="docs/img/desk_devices.png" alt="Devices"></a></td><td width="50%"><a href="docs/img/desk_data.png"><img src="docs/img/desk_data.png" alt="Data usage"></a></td></tr>
<tr><td width="50%"><a href="docs/img/desk_filters.png"><img src="docs/img/desk_filters.png" alt="Ad blocking"></a></td><td width="50%"><a href="docs/img/desk_rules.png"><img src="docs/img/desk_rules.png" alt="Parental controls"></a></td></tr>
<tr><td width="50%"><a href="docs/img/desk_speed.png"><img src="docs/img/desk_speed.png" alt="Speed test"></a></td><td width="50%"><a href="docs/img/desk_outages.png"><img src="docs/img/desk_outages.png" alt="Internet outages"></a></td></tr>
<tr><td colspan="2"><a href="docs/img/desk_day.png"><img src="docs/img/desk_day.png" alt="Day details in Data"></a></td></tr>
</table>

<div align="center">
<a href="docs/img/desk_ar_home.png"><img src="docs/img/desk_ar_home.png" width="49%" alt="عربي من اليمين للشمال"></a>
<a href="docs/img/desk_light_home.png"><img src="docs/img/desk_light_home.png" width="49%" alt="الثيم الفاتح"></a>
<br><sub>العربي بتصميم من اليمين للشمال، والثيم الفاتح. اضغط على أي صورة عشان تشوفها بالحجم الكامل.</sub>

فيه 18 ثيم و14 لون مميز تختار منهم من زرار الألوان اللي فوق. كل ثيم بيختارلك لون مناسب لوحده. وثيم **Orbit** ثيم فضاء مبني على لوجو Orbit، فيه نجوم وكروت زجاجية. و**Glass Light** و**Glass Dark** ثيمات زجاج مصنفر بستايل iOS. اختار لون لو عايز لونك، أو دوس تلقائي ترجع. الثيم التلقائي بيمشي على وضع موبايلك فاتح أو داكن.

وقت الكريسماس ورمضان وعيد الفطر وعيد الأضحى بيشتغل ثيم موسمي لوحده، بتلج أو فوانيس أو ألعاب نارية أو زينة خرفان وشارة مميزة على اللوجو. لو اخترت ثيم تاني بيفضل زي ما اخترته، ولما الموسم يخلص ثيمك بيرجع. وتقدر تقفل المؤثرات. وفي الثيمات الفاتحة الألوان الفاتحة بتتغير لدرجة أغمق عشان الكلام يفضل مقروء.

<div align="center">
<img src="docs/img/orbit_theme.png" width="620" alt="ثيم Orbit الفضائي بالإنجليزي والعربي">
</div>

<div align="center">
<img src="docs/img/glass_themes.png" width="620" alt="ثيما Glass Light وGlass Dark">
</div>

<div align="center">
<img src="docs/img/themes.png" width="900" alt="ست ثيمات: Nord وForest وDusk وSunset وLavender وMocha، كل واحد بلون مميز مختلف">
</div>

<div align="center">
<img src="docs/img/festive.png" width="720" alt="الثيمات الموسمية: كريسماس بتلج وزينة، ورمضان بفوانيس وهلال، وعيد الفطر بزينة وألعاب نارية، وعيد الأضحى بزينة هلال وخرفان">
</div>
</div>

---

## التثبيت

فيه طريقتين للتثبيت وطريقة للتحديث. الطريقتين بيدّوك نفس اللوحة.

### الطريقة 1. من تطبيق الأندرويد

محتاج التطبيق على موبايلك، والموبايل يكون على واي فاي الراوتر. من غير كمبيوتر ومن غير تيرمنال.

1. [**نزّل Orbit.apk**](https://github.com/unlimitedera/Orbit/releases/latest/download/Orbit.apk) على موبايلك وافتحه. اسمح بالتثبيت من المتصفح أو من الملفات لو أندرويد سألك.
2. افتح **Orbit** واضغط **ثبّت Orbit على راوتر**.
3. اكتب عنوان الراوتر، غالبًا `192.168.2.1`.
4. اكتب باسورد الراوتر. سيبه فاضي لو الراوتر ملوش باسورد.
5. اضغط **افحص الراوتر**. لو Orbit مش موجود لسه، اضغط **تثبيت**. هتشوف كل خطوة وهي بتحصل.
6. اضغط **فتح اللوحة** واختار باسورد للوحة.

مثبّت قبل كده؟ نفس الشاشة بتعرض النسخة اللي على راوترك وبتقدّمك **تحديث** أو **إعادة تثبيت** أو **إزالة**.

<div align="center">
<img src="docs/img/app_strip_ar.png" width="720" alt="تطبيق Orbit للأندرويد: ضيف الراوتر، دوّر عليه، وبدّل بين الراوترات">
</div>


التطبيق بيفحص الراوتر الأول. لازم يكون OpenWrt أو ImmortalWrt، وفيه حوالي 3 ميجا فاضيين، ومعاه LuCI. على نسخ 24 و25، المثبّت بيضيف Lua وسيرفر الويب بس لو ناقصين، والراوتر اللي عنده كل حاجة مبيتلمسش.
باسورد الراوتر بيتستخدم للتثبيت ده بس. ومش بيتحفظ.

### الطريقة 2. أمر واحد

اتصل بالراوتر بـ SSH. على ويندوز وماك ولينكس، افتح تيرمنال واكتب:

<div dir="ltr" align="left">

```sh
ssh root@192.168.2.1
```

</div>

بعدين الصق الأمر ده واضغط Enter:

<div dir="ltr" align="left">

```sh
curl -sL https://raw.githubusercontent.com/unlimitedera/Orbit/main/install.sh | sh
```

</div>

افتح <span dir="ltr">`http://192.168.2.1/orbit/`</span> في المتصفح واختار باسورد للوحة. خلصت.

لو GitHub محجوب على شبكتك، المثبّت بيجرب بروكسي الـ VPN بتاع الراوتر لوحده.

### تحديث لوحة متثبتة

من اللوحة: **النظام ← التحديثات والترخيص ← افحص دلوقتي ← ثبّت التحديث**.
النسخة القديمة بتفضل محفوظة، فتقدر ترجع ليها بلمسة. مش محتاج حساب ولا توكن.

### المثبّت محتاج إيه

| الحاجة | المطلوب |
|---|---|
| الراوتر | راوتر شغال بنظام OpenWrt أو ImmortalWrt مع LuCI (Lua) |
| المساحة | حوالي 3 ميجا فاضيين |
| الإنترنت | الراوتر لازم يوصل لـ GitHub، على طول أو من خلال الـ VPN |
| اختياري | إضافة OpenClash لمميزات الـ VPN. من غيره باقي اللوحة بتشتغل. |

### الإزالة

انسخ `uninstall.sh` للراوتر وشغّله بـ `sh uninstall.sh`. الفيرموير بيرجع زي ما كان.

---

## تطبيق الأندرويد

التطبيق بيفتح اللوحة زي أي تطبيق. في البيت بيستخدم عنوان الراوتر. وانت بعيد بيستخدم عنوان ZeroTier.

- **بيلاقي الراوتر لوحده.** اضغط **دوّر على الراوتر** والتطبيق هيدوّر على Orbit على الواي فاي. وتقدر تكتب العنوان بإيدك.
- **أكتر من راوتر.** خلي راوتر البيت والشغل والأهل في تطبيق واحد وبدّل بينهم. كل واحد بيحتفظ بدخوله.
- **قفل بالبصمة.** اختياري، والباسورد بيشتغل دايمًا.
- **ويدجت للشاشة الرئيسية.** الإنترنت والـ VPN وآخر اختبار سرعة من الراوتر والأجهزة المتصلة. ونسخة **Pro** بتضيف استهلاك اليوم والأسبوع والشهر وأكتر الأجهزة والإعلانات المحظورة. غيّر حجمه وهو بيعرض اللي يكفي. أندرويد بيحدّثه كل 15 لـ 30 دقيقة تقريبًا، أو لما تدوس تحديث.
- **شارك الواي فاي.** ابعت كود الـ QR لأي تطبيق تاني على طول.
- **تثبيت أو تحديث أو إزالة Orbit على راوتر.** التطبيق بيفحص الراوتر الأول. لو Orbit مش موجود بيعرض تثبيته. ولو موجود بيعرض نسخته وبيقولك لو فيه تحديث، وتقدر تحدّثه أو تعيد تثبيته أو تشيله.
- **تنبيهات على موبايلك.** إشعار لما جهاز جديد يدخل، أو جهاز يقرّب من حد البيانات، أو طفل يخلّص وقت الإنترنت اليومي. التطبيق بيفحص كل 15 دقيقة تقريبًا، وأندرويد ممكن يأخّره لما الموبايل يكون ساكن.
- **سحب الرجوع شغال.** بيرجع جوه اللوحة وبعدين بيخرج من التطبيق.
- **نفس اللوحة ونفس الدخول.** مفيش حاجة تتعلمها مرتين.

<div align="center">
<img src="docs/img/widget_ar.png" width="720" alt="ويدجت الشاشة الرئيسية بتلات أحجام">
</div>

## الدخول من بعيد

بيستخدم Orbit شبكة خاصة ببلاش وانت اللي مالكها، عن طريق [ZeroTier](https://www.zerotier.com). محدش تاني يقدر يوصل للراوتر. مش محتاج IP ثابت ولا أي إعدادات من شركة النت.

1. اعمل حساب ببلاش على [my.zerotier.com](https://my.zerotier.com) واضغط **Create Network**. انسخ الـ Network ID (16 حرف).
2. في Orbit روح **النظام ← الإنترنت والوصول**. الصق الـ ID واضغط **Connect router**. أول مرة الراوتر بينزّل ZeroTier (حوالي 2 ميجا).
3. في موقع ZeroTier علّم على **Auth** جنب الراوتر في قايمة الأعضاء.
4. على موبايلك نزّل **ZeroTier One** وانضم لنفس الشبكة وعلّم **Auth** للموبايل.
5. افتح العنوان اللي Orbit بيعرضه، زي <span dir="ltr">`http://10.x.x.x/orbit/`</span>، أو الصقه في تطبيق الأندرويد.

تطبيق ZeroTier لازم يكون شغال على موبايلك وانت بعيد.

## اختبار السرعة

بيقيس Orbit من ثلاث أماكن. اختار واحد تحت العدّاد.

- **الجهاز ده** بيقيس موبايلك أو كمبيوترك للإنترنت. وانت بعيد بيظهر اتصال موبايلك، مش الراوتر.
- **الراوتر** بيخلي الراوتر نفسه ينزّل ويرفع على خطه. استخدمه وانت بعيد. بيتخطى الـ VPN وبيحسب أي حاجة تانية بتستخدم النت في اللحظة دي.
- **الراوتر + VPN** نفس اللي فوق بس من خلال الـ VPN بتاع الراوتر. بيوريك السرعة اللي الـ VPN بيدّيها فعلًا، وزمن الاستجابة، والدولة اللي بيخرج منها.

<div align="center">
<a href="https://github.com/unlimitedera/Orbit/raw/main/docs/video/orbit-speed-ar.mp4"><img src="docs/video/orbit-speed-ar.gif" width="300" alt="فيديو: اختبار السرعة في Orbit من أول لمسة لحد النتيجة"></a>
<br><sub>اضغط على الفيديو لفتح نسخة MP4 بجودة كاملة (30 ثانية، بالعناوين فقط وبدون صوت)</sub>
</div>

<div align="center">
<img src="docs/img/speed_strip.png" width="720" alt="اختبار السرعة: جاهز، تحميل، رفع، النتيجة">
</div>

## الأمان

افتح **المزيد** وبعدين **الأمان**. كل اللي بيحدد مين يقدر يوصل لشبكتك في صفحة واحدة.

- **قاطع الإنترنت.** لو الـ VPN وقف، الإنترنت بيقف بدل ما أجهزتك تدخل النت من غيره من غير ما تحس. الأجهزة اللي ضابطها تتخطى الـ VPN مش بتتقطع.
- **المنافذ المفتوحة.** بتعرض كل منفذ مفتوح في الراوتر والبرنامج اللي بيستخدمه، ومكتوب جنبه **للبيت بس** أو **كل الشبكات** أو **كمان ناحية المودم**. وبتنبهك لو الراوتر من غير باسورد.
- **فتح بورتات.** افتح بورت واحد لجهاز واحد، مثلًا لسيرفر لعبة أو كاميرا.
- **DMZ.** بيوجّه كل الترافيك الغريب لجهاز واحد. الصفحة بتحذرك قبل ما تشغّله.

<div align="center">
<a href="https://github.com/unlimitedera/Orbit/raw/main/docs/video/orbit-security-ar.mp4"><img src="docs/video/orbit-security-ar.gif" width="300" alt="فيديو: صفحة الأمان في Orbit"></a>
<br><sub>اضغط على الفيديو لفتح نسخة MP4 بجودة كاملة (15 ثانية، بالعناوين فقط وبدون صوت)</sub>
</div>

<div align="center">
<img src="docs/img/security_strip.png" width="720" alt="الأمان: قاطع الإنترنت والمنافذ المفتوحة، فتح بورتات، DMZ">
</div>

## الرقابة الأبوية

افتح جهاز واضغط **الرقابة الأبوية**. كل حاجة لكل جهاز لوحده.

- احظر المواقع الإباحية بزرار واحد.
- احظر فئات كاملة، أو ضيف مواقعك انت.
- اختار الأيام والساعات، أو حط حد يومي للوقت.
- هيجيلك إشعار لما الوقت يخلص.

الحظر بيحصل في DNS الراوتر. لو الطفل شغّل Private DNS أو تطبيق VPN على موبايله ممكن يلف حواليه. اللوحة بتقولك ده جنب الزرار.

## باسورد الراوتر

الراوتر الجديد ملوش باسورد، يعني أي حد على الواي فاي يقدر يفتح صفحة الإدارة بتاعته. روح **النظام ← الباسوردات وتسجيل الدخول** واعمل واحد. بيحمي صفحة الراوتر نفسها وSSH. ولو عايز باسورد واحد بس، شغّل **استخدم باسورد اللوحة**: الراوتر هيستخدم باسورد Orbit ويتغيّر معاه. اكتبه في مكان آمن، لأنك لو ضيعته هتضطر تعمل ريسيت للراوتر.

## إحصائيات الاستخدام

Orbit بيعدّ كام راوتر شغّال عليه Orbit وأنهي نسخ، عشان الإصلاحات الجاية تروح للمكان المهم. هو **شغّال تلقائياً** وتقدر توقّفه من **النظام، التقارير والخصوصية**.

مرة في اليوم بيبعت خمس حاجات بس: ID عشوائي للتثبيت، ونسخة Orbit، ونسخة النظام، وموديل الراوتر، وهل Orbit مجاني ولا Pro. مش بيبعت أبداً عنوان الـIP، ولا أسماء أو باسوردات الواي فاي، ولا أسماء الأجهزة، ولا عناوين MAC، ولا التصفح، ولا أي إعدادات. الـID عشوائي ومش مربوط بيك. لما توقّفه Orbit بيطلب من العدّاد إنه ينساه.

وكمان بيطلب Orbit من الإنترنت حاجات محتاجها: التحديثات من GitHub، والترخيص لو عندك Pro (فحص الترخيص الأسبوعي بيبلّغ سيرفر الترخيص كمان بنسخة النظام وموديل الراوتر)، وقوائم حظر الإعلانات، والطقس من MET Norway للمدينة اللي تختارها، وخدمة خاصة بـ Orbit بتقول للراوتر عنوانه العام والدولة وشركة الإنترنت. الخدمة دي بتشوف العنوان زي أي موقع، ومش بتحتفظ بيه.

## مساعدة

| المشكلة | جرّب ده |
|---|---|
| العنوان `orbit.home` مش بيفتح على موبايلي | استخدم <span dir="ltr">`http://192.168.2.1/orbit/`</span>. كروم ممكن يضيف `https://`، وPrivate DNS ممكن يخفي الأسماء المحلية. |
| كروم بيعرض "Create shortcut" بس | ده طبيعي على http العادي. تطبيق الأندرويد أحسن. |
| بتطلع من الحساب كل شوية | حدّث لنسخة 2.13 أو أحدث. الدخول بقى بيفضل 30 يوم وبيعدّي إعادة التشغيل. |
| التطبيق بيقول مش قادر يوصل للراوتر | اتأكد إن الموبايل على واي فاي الراوتر واضغط **دوّر على الراوتر**. ولو بعيد عن البيت لازم ZeroTier يكون شغال. |
| التثبيت بيقول "مفيش مساحة كفاية" | فضّي مساحة على الراوتر، أو شيل حزم مش بتستخدمها. |
| التثبيت بيقول LuCI ناقص | ثبّت `luci` على الراوتر الأول وجرب تاني. |

## الترخيص

تحديث Orbit التلقائي شغّال تلقائياً وتقدر توقّفه من النظام، التحديثات والترخيص. Orbit بيسطّب النسخة الجديدة بالليل، لما الراوتر يكون هادي وفيه ذاكرة فاضية، وبعد ما النسخة تعدّي 3 أيام من نزولها. التحديثات الكبيرة مش بتتسطّب تلقائياً. ولو النسخة الجديدة ما عدّتش فحصها، بيرجع القديمة وبيجيلك إشعار.

كل إصدار موقّع بمفتاح المطوّر بس هو اللي معاه، وOrbit مش بيسطّب تحديث إلا لو التوقيع مطابق للمفتاح اللي جواه ([`orbit.pub`](orbit.pub)). أي نسخة من الكود على GitHub مش موقّعة بالمفتاح ده بتترفض. أول تثبيت هو الخطوة الوحيدة اللي ما تتفحصش بالطريقة دي، فثبّت من الصفحة دي.

عنوان اللوحة بقى `http://192.168.2.1/orbit/`. النسخ القديمة كانت بتستخدم `/kt/`. العنوان القديم لسه شغال، فالروابط المحفوظة واختصارات الشاشة الرئيسية والتطبيق بيكملوا شغل عادي.

النسخة الأحدث موجودة في [صفحة الإصدارات](https://github.com/unlimitedera/Orbit/releases) مع ملاحظاتها وتطبيق الأندرويد. النسخ القديمة مبقتش متاحة.

حقوق النشر (c) 2026 Omar Gabr (UnlimitedEra). جميع الحقوق محفوظة. Orbit مجاني للاستخدام. مميزات Pro محتاجة مفتاح ترخيص. الكود المصدري خاص. مسموح تثبّت وتشغّل نسخ غير معدّلة على راوترات بتملكها أو بتديرها. أي استخدام تاني محتاج إذن مكتوب. شوف [`LICENSE`](LICENSE).

</div>
