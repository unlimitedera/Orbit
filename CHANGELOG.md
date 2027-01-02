# Orbit changelog

## Android app 2.31.0
- The redesigned app includes light and dark themes and photos for supported router models.
- News from Orbit can now show messages for your Free or Pro plan.

## 2.50.1
**Pro**
- Nothing to do. Pro features now load straight into memory after the license check, so no unpacked copy of the Pro code is left on the router.

## 2.50.0
**Pro**
- Nothing to do. When your router checks its license, it now also tells the license server its OpenWrt version and model. Support uses this to tell routers apart.

**Usage statistics**
- The daily count now also says whether a router is Free or Pro. It still sends no IP address, names or settings. System, Reports and privacy shows exactly what is sent, and you can turn it off there.

## Android app 2.30.0
- News from Orbit: updates, offers and greetings can now reach your phone, in the app's language and with a picture. The app looks about once an hour, or later if the phone is saving battery.
- Turn it off any time with **News from Orbit** in the app settings. Your router alerts have their own switch.
- Checking for news sends nothing about you, your phone or your router.

## 2.49.0
**Host a VPN (Pro)**
- Let people you trust use your home internet from anywhere with OpenVPN. It is in the VPN tab.
- Each person gets their own file, username and password. Pause or remove one person without affecting the others.
- Optional MFA for each person, with 6-digit codes from any authenticator app. View or reset their QR code and key at any time, or share them as a picture.
- See who is connected, their speed, and how much they used today, this week and this month.
- They use your normal internet line, even while your own devices use your VPN.
- They get internet only, unless you choose home devices they can reach.
- Free DuckDNS names work, so files keep working when your address changes.
- It needs a public address from your internet provider. Behind another router, forward one port to Orbit.

**Home**
- New Year theme with fireworks. It switches on by itself from 31 December to 2 January, and your own theme comes back after the holidays.
- The VPN card switches between your VPN and the hosted one. Make it bigger to see both.
- Hold any card to start customizing. A bar at the bottom lets you finish from anywhere.
- Cards show right away when you come back to Home.

**Android app 2.29.0**
- A Happy New Year greeting, in English or Arabic to match the app.

**Fixes**
- The address and password fields stay inside the card on the app's install screen.
- The address line on Home is aligned correctly in Arabic.

## 2.48.1
- Routers with the OrbitWRT firmware now get Orbit updates, by hand and automatically. If Orbit says it is up to date on an older version, run the install command once.
- The IP info card and the exit IP use Orbit's own lookup service. It keeps nothing. Internet providers show with clearer names.

## 2.48.0
**Home**
- Time, date and weather above your connection status. Tap the weather for the next hours and days, or hide either one.
- Resize cards by dragging a corner, and hold a card to move it. Bigger cards show more.
- New VPN card: the server, time connected, the devices using it, speed and exit IP. It is also at the top of the VPN tab.
- The IP info card shows your own IP right away.

**Internet and WiFi**
- Outages: see if the internet is up and when it last dropped. **Pro** adds the full log with the cause of each outage and totals for the day, week and month.
- WiFi channel check: see the networks around you. **Pro** tells you which channel is calmer and moves your WiFi in one tap.
- Choose your DNS: Cloudflare, Google, Quad9, OpenDNS, AdGuard or your own. Orbit checks that it answers before switching.
- The WiFi QR code has the Orbit logo and covers every network you have.

**Security**
- **Pro:** approve new devices. A new device gets no internet until you allow it. Off by default, in Devices.
- One password for Orbit and the router, if you want it. It follows when you change your Orbit password.
- Sign out every other device.

**System**
- A short menu with a page for each subject, instead of one long list.
- Scheduled reboot. Restarts you plan are listed, but do not count as outages.
- 12-hour or 24-hour time, and more time zones, in Time and date.

**Android app 2.28.1**
- Keep several routers in one app. It can find your router on the WiFi by itself.
- Optional fingerprint lock. Your password still works.
- Home screen widget: internet, VPN, last router speed test and devices online. **Pro** adds data for today, this week and this month, the top devices, and ads blocked. It comes in three sizes.
- Share the WiFi QR code straight to another app.
- The app's own settings moved to More, App and connection.

**Fixes**
- Schedules, data limits and other background checks run every minute again.
- After an update, Pro features are refreshed right away instead of at the next weekly license check.
- Several Arabic texts showed in English or in the wrong order.

## 2.47.0
- Orbit is now the licensed edition. Everything free stays free. The paid features (Pro) work with a license key, and routers that update from an older version need one for them.
- This is the final line of Orbit: older versions can no longer be installed or restored, and the old copy that an update keeps is removed.
- The Orbit look for the router page is on by default, and it stays in place if you remove Orbit.
- The Orbit relay for remote access is gone. ZeroTier remote access stays.
- Health: "Details" now opens the health checks in System.
- License: shows "Lifetime" when the key has no end date, and a date only when it really ends.

## 2.46.5
- Orbit loads faster. Opening a tab or a card on the router needs far less work than before, so tabs open quicker and the router stays less busy.

## 2.46.4
- Fixed Orbit's background job getting stuck when remote access is on. After a restart it could stop running for good, so the health check showed a warning and ad blocking, usage counting and similar jobs stopped updating. It now keeps running.

## 2.46.3
- Switching tabs on a phone is faster. Orbit now loads a few things at a time and stops loading the tab you just left.
- Saving the WiFi QR code in the Android app now really saves it to your Downloads folder and tells you when it is done. Backups save the same way. This needs the new Orbit app (2.26.0).

## 2.46.2
- Fixed the Ports and WiFi card on phones. The port icons now fit inside the card, and each port shows its name and link speed.
- Orbit's once-a-minute background job uses less memory, so free memory dips less while it runs.

## 2.46.1
- Fixed Orbit's background job. Since the setup guide was added it stopped every minute, so ad blocking, the family filter, usage counting and similar jobs could stay off after a restart. They now start on their own.
- The license ID is now tied to the router's real hardware address. Before, it could change on every restart, so a license could stop working after a reboot or reset.
- Firmware upgrades can now keep your settings.

## 2.46.0
- Home: new IP info card (your IP, country flag and ISP, and both addresses when a VPN is on), drag and drop to move cards while customizing, the Ports card now uses the Ports tab sockets and shows link speeds, and the Share WiFi QR opens large with the full details.
- Health only counts what your plan includes, so the free version no longer shows ad blocking as a problem.
- Get Pro now opens the License section, which is the first section in System. System is reordered: license, setup guide, updates, security, backups, remote access, checks, settings, and reboot and reset last.
- Main tabs reordered: Filters now comes right after VPN, and Ports, WiFi and Schedules follow.
- Ad blocking shows "Preparing the lists" while the lists download, and its switch lines up with the title. The first download starts on its own.
- VPN exceptions and the kill switch moved to the VPN tab. There is one kill switch for both VPN engines.
- Setup guide: the usage statistics question is gone (statistics stay off), and the Open Orbit button is full size.
- Resetting the router from Orbit gives the license seat back. The Console marks routers that have not checked in for 10 days.

## 2.45.0
- Home is now a set of cards: data usage (today, week or month), devices online, health, share WiFi with a QR code, ad blocking, ports and WiFi, recent activity and your last speed test. Use Customize to reorder cards or remove the ones you don't want. They fit one column on a phone and more on a bigger screen.
- A gold PRO badge shows next to the Orbit name when Pro is active. The unexplained dot in the top bar is gone.
- Adding a VPN now starts with one menu: link, WireGuard file or OpenVPN file. Each type tells you what you need and where to find it. The same menu is in the setup guide, so you can set up any type there.
- "Turn on VPN" now has an Add VPN button that takes you to the VPN tab.
- Fixed the stretched VPN switch.

## 2.44.0
- OpenVPN is now supported. In the VPN tab, add a .ovpn file from your VPN provider (with your login if it asks for one), then connect or disconnect with one tap. A kill switch can stop the internet if the VPN drops. OpenVPN and the other VPN engine never run together, and connecting one turns the other off.
- Orbit removes anything in a .ovpn file that could run programs on the router, and it asks for a single file with the certificates inside.
- The firmware includes OpenVPN, so nothing is downloaded.

## 2.43.0
- New VPN tab. The VPN engine switch, your servers, the add box and automatic switching moved there. Home keeps one small VPN row. With no VPN profile, the page is short and clear.
- Add a VPN from a link in more formats: VLESS, VMess, Trojan, Shadowsocks, Hysteria2 and TUIC. You can also import a WireGuard file from providers such as Proton VPN or Mullvad. OpenVPN files are not supported yet.
- The IP check works with the VPN off. Home shows your IP, ISP and flag with a label that says whether you are going through the VPN or directly.
- Setup guide: the welcome screen appears at once after you choose a password, taps no longer redraw the screen, and the logo spins only once.
- Setup guide, last screen: save the QR code, copy the password, copy all WiFi details, and a hint to rejoin your WiFi.

## 2.42.0
- Home: the big title now says whether you are online ("Connected" or "No internet"). The VPN is a small chip next to it, and it is hidden if you chose no VPN.
- Setup guide, main router and access point screens use plain words, with examples next to each box. In access point mode you tap your main router's address and the rest fills in.
- Setup guide, WiFi: a generate icon sits next to the show icon, you can choose WPA2 + WPA3 (recommended), WPA3 only or WPA2 only, and Smart WiFi is on by default.
- Setup guide, VPN: choose on or off, paste your VLESS link, or skip and add it later.
- Setup guide, Pro: with an active license it asks which Pro features to turn on.
- The firmware now includes everything Smart WiFi needs, so nothing is downloaded.

## 2.41.0
- New Ports page: see which cable ports and WiFi bands are in use, how fast each one runs, how much each has received and sent, and which devices sit behind it. The totals keep growing after a restart.
- New "Reset to default settings" in System. It asks for your password, can keep your Pro license, and starts the router fresh.
- Guest allowance (Pro): give every new guest device a daily data and time allowance, slow it down at a point you choose, then cut it off. Give a guest more with one tap.
- On a new retail router, opening the router's address now leads to the Orbit setup, and the setup guide opens by itself after you choose your password.
- The router's own login page now uses the Orbit look.

## 2.40.4
- The source files, the router page and the Android app now carry the copyright and licence notice, and the repository has a NOTICE file. Nothing changes in how Orbit works.

## 2.40.3
- The Speed test dial now shows your latency while it measures it. It used to sit at 0.0 ms until the download started. Now it shows a dash for a moment, then counts up to your real latency, and the Latency tile updates as it goes.

## 2.40.2
- Fixes the Speed test dot, which jumped straight back to the logo and turned green the moment the test ended. It now sweeps round the ring, slows down, blends smoothly from purple to green, dives in and lands in the logo.
- The dot in the logo is no longer frozen. It glows and pulses gently, with a soft ripple now and then.
- The big number now fades out before your results appear, so they no longer overlap.

## 2.40.1
- The new Speed test dial now looks like the design we agreed on: a bigger logo, the number well below it, a stronger glow and ripples while the dot shines in the logo, and a green tail as it leaves. The test status ("Testing download") now sits under the dial.

## 2.40.0
- **New Speed test look.** The speed dial is now our logo. The green dot starts in its place in the logo and shines, then shoots out and circles the ring. It goes faster as your speed goes up, one way for download and the other way for upload. When the test ends it sweeps back and lands in the logo, and your results show under it. It works in every theme and in Arabic, and it follows the phone's reduce motion setting.

## 2.39.5
- Fixes the Speed test title, which had been renamed "Usage statistics" by mistake. Usage statistics keeps its own title.

## 2.39.4
- The two glass themes are much lighter on the phone. They look the same, but scrolling no longer makes the screen redraw heavy blur on every card, so pages stay smooth and use less battery. The blur stays on the top bar, bottom bar and pop-up sheets.
- Glass themes follow the phone's "reduce transparency" setting.
- Fixes the Firmware line on the System page, where a long value ran over its label.

## 2.39.3
- Automatic updates: a small fix so an old copy of the update list can never undo a pause.

## 2.39.2
- Fixes the signed update check in 2.39.0 and 2.39.1, which refused every update. If you are on one of those versions, update to this one.

## 2.39.1
- Fixes 2.39.0, which could not start on some routers. If you are on 2.39.0, update to this version.

## 2.39.0
- **Automatic updates, on by default.** Orbit can install new versions by itself, at night, when the router is quiet and has memory to spare. A new version waits 3 days before it installs, big versions are never installed automatically, and if a new version does not pass its checks the old one is put back and you get a notice. Turn it off in System, Update Orbit automatically.
- **Signed releases.** Every release is now signed by the developer, and Orbit refuses any update that is not. This covers automatic updates, the update button and going back to an older version.
- The developer can pause automatic updates for everyone if a bad version slips through.

## 2.38.1
- Usage statistics now have a counter to send to. It is on by default and can be turned off in System, Usage statistics. What is sent is listed in the README.

## 2.38.0
- **New Security page** (More, Security). It holds the kill switch, a new exposed ports check, and port forwarding and DMZ, which moved here from System.
- **Kill switch.** One switch: if the VPN stops, the internet for your devices pauses until the VPN is back, so nothing goes online unprotected. Devices set to skip the VPN are not blocked. The router page and Orbit keep working.
- **Exposed ports.** Shows which doors the router has open, who can use them, and warns when the router has no password or accepts connections from the network before it.
- **OpenClash core safety.** Orbit keeps a copy of the last core that worked and tells you when the core changes, including when OpenClash updates it by itself. If the new core does not start, or the router runs out of memory, Orbit puts the old one back. System has a new card with the core version, size and free memory, and a button to switch between saved cores.

## 2.37.3
- **Remote access after a power cut.** After the router restarted, ZeroTier could show online while Orbit and the router page were blocked from outside. Orbit now checks every minute and fixes the missing rule.
- **Usage statistics.** Once a day Orbit sends a random install ID, the Orbit version, the firmware version and the router model, so the developer can see how many people use Orbit and which versions. It is on by default and can be turned off in System, Usage statistics. Nothing about you or your network is sent. The README lists exactly what is sent. Nothing is sent until a counter address is set.

## 2.37.2
- The Orbit look for the router page is now on by default, for new installs and for updates. If you turn it off in System, it stays off.

## 2.37.1
- The router page menu now has one button per category (Status, System, Services, Network) that opens and closes. It remembers what you left open, and the page you are on opens by itself.
- A button fixed at the bottom of the menu opens the Orbit dashboard in full screen.
- The sign-in pop-up of the router page has the Orbit logo and button.

## 2.37.0
- **Orbit look for the router page.** New switch in System, "Router page look". It gives the router's own web page the dark glass style of Orbit, with a side menu and the Orbit logo, on phones too. Only the looks change. Turn it off, or remove Orbit, and the standard look comes back. Works on both OpenWrt 24 and 25.

## 2.36.8
- Going back to an older Orbit is no longer offered on ImmortalWrt and OpenWrt 25 for versions that do not work there. On those systems the oldest choice is 2.36.4. Other systems keep every version.

## 2.36.7
- **A renamed phone keeps its name.** Phones with a private WiFi address get a new address when the WiFi name or security changes. If the new address sends the same device name as one you renamed, Orbit now copies your name to it and tells you in the device page. It never guesses when two devices share a name, and a name you clear on purpose stays cleared.

## 2.36.6
- **Smart mode.** New first switch on the WiFi page. It uses one WiFi name for both bands, and the router moves each device to the better band. Orbit downloads and installs what it needs. With it on, the page only asks for the name, password and security type.
- **Security type.** Choose WPA2, WPA2 + WPA3, WPA3, WPA + WPA2 or open for each network.
- **Adult site blocking.** The list now shows every device with its own switch. A device you remove from the list no longer keeps the block, and old leftovers are cleaned up.

## 2.36.5
- Instagram and Facebook logins no longer break with the app block list switched on. The sign-in addresses of those apps are never blocked now.

## 2.36.4
- The VPN IP check, list downloads through the VPN and the updater now work with newer OpenClash, which asks for a login even from the router itself.

## 2.36.3
- Ad blocking and the guest network now work on ImmortalWrt and OpenWrt 25.x. These versions show the router address with a suffix, which the ad blocker could not use.

## 2.36.2
- The installer now works on newer OpenWrt and ImmortalWrt (25.x). It checks what the router already has and only installs what is missing, using the right tool for that firmware. A router that has everything is left alone.

## 2.36.1
- Installing ZeroTier from Orbit now also works on routers running ImmortalWrt 25.12 and newer.

## 2.36.0
- **Orbit now shows in the router page.** Open Services, then Orbit, and the dashboard opens inside it, with a button to open it in its own page. It appears by itself within a minute of updating, and Uninstall removes it again.

## 2.35.1
- The extra ad list now also blocks `rubiconproject.com`.

## 2.35.0
- **More ads and trackers are blocked.** Two new switches in Filters, Ad blocking. **Extra trackers and ad servers** (on by default) adds ad networks, analytics and cookie pop-up servers that the big lists miss. **App servers (stronger)** (off by default) also blocks YouTube watch history and Facebook and Instagram servers, which can break those apps, so turn it on only if you want it.
- The lists are two small text files, `extra-ads.txt` and `extra-apps.txt`, so new domains can be added in later updates.

## 2.34.0
- Two new themes, **Glass Light** and **Glass Dark**, in an iOS glass style. Cards, sheets and bars are frosted and see-through, with a bright edge, over soft blue, pink and mint colour. Pick them in System, Appearance. The accent is the familiar iOS blue, and you can change it.

## 2.33.1
- **`http://orbit.home` now opens the dashboard directly.** You no longer need to add `/orbit` to the end. The router's own address (192.168.2.1) still opens the router login page.
- Every address shown in the panel and in the README now uses the new form. The Android app (2.24.1) also rewrites any saved address that still ends in `/kt/` to `/orbit/` as soon as it starts, including the remote (ZeroTier) address.

## 2.33.0
- **You hear about updates sooner.** The router now checks for a new Orbit twice an hour instead of every 6 hours, and adds an "Orbit update available" alert once per version. It shows in the bell and as a phone notification in the Android app. Tapping it opens System.
- **Android app (2.24.0):** it checks for a new app every 15 minutes while it is open, and in the background about once an hour. A notification tells you once per version, and tapping it opens the update prompt.
- **The Android app now uses the current `/orbit/` address.** An older saved `/kt/` address is switched to `/orbit/` automatically the next time the app connects, so the app can no longer show an old saved copy of the panel.

## 2.32.1
- The panel now always shows the newest version. If the Android app or a browser is holding an old copy of the page, the panel notices and loads the new one by itself. The Android app (2.23.0) no longer keeps a saved copy of the panel at all.

## 2.32.0
- New **Orbit** theme, a space look built on our logo. A deep navy sky with slowly twinkling stars, glass cards and an indigo to violet glow. The logo keeps its ring and dot, with a gradient ring and a glowing mint dot. The stars stand still if you turn off Seasonal effects or your phone asks for reduced motion. Pick it in System, Appearance.

## 2.31.3
- The close button on the weekly report is now a clean, centered circle, with no stray ring around it.

## 2.31.2
- The weekly summary card moved from Home to the top of the **Data** tab, where it belongs with the rest of your usage. The bell menu button stays.

## 2.31.1
- The weekly summary is now on the Home screen. A card shows the week's total, the change from the week before and a small chart. Tap it to open the full report. The bell menu also has a **Weekly summary** button.

## 2.31.0
- **Weekly summary.** Every Monday morning you get a notification, and tapping it opens a clean report of the past week: total data, the change from the week before, each day, the busiest day and hour, who used the most, ads blocked and new devices. Earlier weeks stay available. In the Android app the notification opens the report directly (app 2.22.0). You can turn it off in System, or make one now.
- **Self check** in System. One card shows whether the panel, the background job, ad blocking, the parental filter, the VPN, the internet, memory, storage, the clock and your backup are healthy, with a plain hint when something is not.
- **Automatic backups.** The router saves a small Orbit backup every week and keeps the last 4. Restore or download any of them from System.
- **Groups.** Put devices in a group, for example "Kids' devices", and use the group as the target of a schedule, so a bedtime is set once for all of them.
- **Guest WiFi timer.** Turn the guest network off automatically after 1, 2, 4, 8 or 24 hours, with a countdown.
- **Daily usage alert** on every device. You get one notification a day when a device passes the amount you set.

## 2.30.0
- New **Usage history** on every device. Open a device and tap it to see data used per day for 30 days, 90 days or a year, the busiest hours of the day, the busiest day, its share of the whole network, and the sites it used most. Busy hours fill in as the router records them, starting from this update.
- Backups are now small and safe to share. The **Orbit backup** holds your device names, rules, schedules, limits, notes and usage history in about 30 KB. It no longer includes your panel password, login sessions or the router's private SSH keys. Before, the backup was 3.4 MB and held all of those.
- **Restore** now shows what is inside the file before anything changes, and asks which part to restore. Usage history is merged, so restoring an older file never erases newer days. A copy of your current settings is kept first. Files that are damaged or unsafe are refused.
- The **Full router backup** is a separate button. It also saves router settings, WiFi and VPN servers.
- The day charts in Arabic now run in the same direction as their date labels.

## 2.29.1
- The update window now lists the steps (download, check, install) with a tick for each finished one, plus the amount downloaded.
- The window closes and the panel reloads by itself when the update finishes, including when you go back to an older version. Before, it could stay on the screen.

## 2.29.0
- Updating from the panel no longer freezes on slow connections. The update now runs in the background and the panel shows each step with a progress bar. If something goes wrong you get a clear message instead of a spinner that never ends.
- The update download is about 100 times smaller (180 KB instead of 17 MB). It finishes much faster and needs far less router memory. This also makes the first update from an older version faster.
- Opening System no longer waits for GitHub. The check for a new version runs in the background.
- Rolling back to an older version works even when that version is a big download.

## 2.28.0
- Seasonal themes now switch on by themselves the first time you open Orbit during their season. You can pick any other theme at any time and Orbit keeps your choice. When the season ends, your own theme and accent come back. A switch in Appearance turns the automatic switching off.
- New Eid al-Adha theme in emerald and gold, with crescent and sheep ornaments and drifting golden sparkles. The Eid theme is now Eid al-Fitr, shown for the first days of Shawwal. Eid al-Adha shows from Arafat day to the end of Tashreeq.
- Redesigned the festive touches around the Orbit icon: a soft glow, a thin orbit ring with a small body circling it, and a round badge in the corner (snowflake, crescent, sparkle or sheep).

## 2.27.0
- Appearance: each theme now picks a matching accent colour by itself. Choose a colour to use your own, or tap Auto to go back. Changing the theme picks a fresh matching accent.
- New seasonal themes with animation: Christmas (snow, hanging ornaments, string lights), Ramadan (twinkling stars, lanterns, crescent moon) and Eid (fireworks, confetti, bunting, balloons). Each one also decorates the Orbit logo. They appear in Appearance only around the time: Christmas from 15 December to 8 January, Ramadan, and the days of both Eids. A switch turns the effects off, and they stay still if your phone has reduced motion turned on.

## 2.26.0
- Appearance: 8 new themes (Nord, Forest, Dusk, Rose, Mocha, Sunset, Mint, Lavender) and 8 new accent colours (Indigo, Red, Coral, Yellow, Gold, Lime, Mint, Silver). That makes 15 themes and 14 accents. On the light themes the bright accents use a deeper shade so text and buttons stay easy to read.

## 2.25.0
- The panel address is now `http://192.168.2.1/orbit/` (and `http://orbit.home/orbit/`) instead of `/kt/`. The old address keeps working, so bookmarks, home screen shortcuts and the Android app need no changes, and updating from an earlier version moves everything over by itself.
- Backups are named `Orbit-backup-...`, and the guest WiFi, DMZ and port forwarding rules show as Orbit in the router's own firewall list.
- Android app 2.21.0: new setups use the new address and the app still finds routers on the old one.

## 2.24.0
- System, About and updates: new Uninstall option. It asks for the panel password, tells you what will be removed, and puts the router back to how it was. Your router, WiFi and VPN settings are not touched.
- Android app 2.20.0: the router button on the setup screen is now called Install, update or remove Orbit, with a short explanation, and the next screen lists the three things you can do. The tutorial video shows the new Check router step.

## 2.23.0
- Updates: Roll back now shows the earlier versions to choose from, each with a short note about what it changed, instead of only the previous one. Your settings and history stay.

## 2.22.0
- System, Install on your phone: new Download the Android app button. It always gives the newest release of the app. On iPhone there is no app, so the card says the home screen shortcut is the only way.

## 2.21.0
- System: About and Updates are now one section, so the version, the update check and the credits sit together.
- Android app 2.19.0: alerts on your phone. You get a notification when a new device joins your network, a device nears or reaches its data limit, or a child's daily internet time runs out. The app checks about every 15 minutes, and Android may delay it when the phone is idle. Turn it on or off, and send a test alert, in the app's settings or in System. Open the dashboard once while signed in to start.

## 2.20.0
- Speed test: new Router + VPN option. The router runs the test through its own VPN, so you see the speed your VPN really gives, how slow it is to respond, and which country it leaves from. If the VPN is off, it tells you instead of running.

## 2.19.0
- Devices: offline devices now show below the connected ones, with when they were last seen. You can still open them to rename, set a limit or wake them up. Remove a device you no longer want from the list with Remove from list, or clear all offline devices at once. A removed device shows up again if it connects later, and its usage history stays in Data.
- Data: tap any day to open its details. It shows the total, how it compares with the day before and with your average, the busiest time, which devices used it, which connections carried it, how many ads and trackers were blocked and which sites were blocked most, and the websites used most.
- Router speed test: the speedometer now follows the real speed second by second, and lands on the same number as the result when the download finishes. Before, it could stop at 40 while the result said 70.
- Hour by hour traffic and the most blocked sites of each day are recorded from this version on, so older days show those parts empty.

## 2.18.0
- Android app: "Install Orbit on a router" now checks the router first. It shows if Orbit is already there and which version, compares it with the newest one, and offers Install, Update, Reinstall or Uninstall to match. Updating and reinstalling keep your settings. Uninstall asks you to confirm first.
- The remove script now also stops the ad blocking and parental filter services and clears their rules.
- Ad blocking now uses two lists together: the AdGuard DNS filter and HaGeZi Pro. In a test of 131 well-known ad, tracker and phone-maker domains it blocks 129, up from 105.
- Updating the lists shows a real progress bar with the percent, the name of the list and the MB downloaded, instead of "takes about 2 minutes".
- The first time the router sees this version it fetches the new lists by itself. If the router is short on memory it keeps using the AdGuard list only and tells you.

## 2.17.2
- Android app: fixed updating. Tapping Update now opens Android's install screen, and a progress box shows the download and what is happening. If something goes wrong it tells you what.
- Android app: it looks for a new version every time you open it, and shows a red dot on the settings button in the panel when one is ready.
- Android app: if Android needs your OK for installs from Orbit, the app takes you to that setting and carries on when you come back.

## 2.17.0
- New Orbit logo: an open ring with a green dot. It replaces the old icon in the panel, on the home screen, in the browser tab and in the Android app.
- The logo turns like an orbit while the panel loads, in the panel header when you tap it, and in the Android app while it connects.
- Android app: the logo is on the setup, install and can't-reach screens.
- Android app: the back swipe now closes a pop-up first, then goes back one screen at a time, and leaves the app only from the home screen.

## 2.16.0
- Android app: updates itself from GitHub. It checks about twice a day and asks before it updates. There is also a Check for updates button in the app settings and in the panel under System.
- Android app: a settings button in the panel header and an Orbit app card in System open the app settings, so you can change the router addresses without reinstalling.
- Android app: the home screen shortcut popup and install steps no longer show inside the app.

## 2.15.0
- The live download and upload meter now updates every second and keeps the last 2 minutes on the graph, so short bursts like video streaming show up.
- Hardware offload on the router is switched off so the meter counts all traffic. Software offload stays on.

## 2.14.1
- Android app: the Install Orbit on a router screen now starts with 192.168.2.1.

## 2.14.0
- Android app: new Install Orbit on a router screen. Enter the router address and its root password (leave it empty if there is none) and the app installs the dashboard over SSH, showing progress as it goes.
- The installer now checks the router before it installs, and falls back to the router's VPN if GitHub is blocked on its network.

## 2.13.0
- You now stay signed in when you refresh the panel, and across router restarts, for 30 days. A slow or dropped connection no longer signs you out.
- New Router password in System. Set a password for the router's own login page and SSH, and change it later.
- Android app: the back swipe no longer ends on a black screen, and the setup and "can't reach" screens now have a connection check that shows whether your home router is found and whether ZeroTier is connected.

## 2.12.1
- The country flag now shows next to the IP address and country name on the home page, in the server switch progress and in the IP check.

## 2.12.0
- The speed test can now run on the router. Choose Router in the speed test to measure the router's own internet line. Away from home, the old This device mode only shows your phone's connection.

## 2.11.2
- Fixed remote access. Connections arriving through ZeroTier were being cut off by the VPN engine, so the panel would not open away from home. They now skip it.

## 2.11.1
- Fixed the Android app: the setup buttons now work.

## 2.11.0
- New Android app (android/Orbit.apk). It opens the panel at home and away, with setup steps inside the app.
- New Remote access card in System. Open the panel from anywhere through your own free ZeroTier network. Paste your network ID, and the router installs ZeroTier and joins it. Step by step instructions are on the card.

## 2.10.0
- Parental controls per device. Open a device and tap Set up rules.
- Block whole kinds of sites with one tap: social media, messaging, video and streaming, games, gambling, dating and AI chat. Or add any site by name.
- Choose when it applies: always, or only on certain days and hours.
- Set a daily internet time. When the device has used it up, its internet is turned off until midnight. You can reset it for the day.
- You get a notification when a device uses up its daily time.

## 2.9.3
- Top sites, Live and Recent requests now show site names instead of numbers where the router has seen the device look the site up. Old entries turn into names over time as the router learns them.

## 2.9.2
- Fixed adult site blocking. It now uses a list of about 77,000 adult sites kept on the router, so sites like xvideos and OnlyFans are blocked on devices with the switch on. The list updates itself every week.
- New Adult site blocking card in the Filters tab shows how many sites were blocked today, in total, over the last 7 days, and for each device. Site names are not saved.

## 2.9.1
- Devices that do not share their name, such as iPhones with Private Wi-Fi Address, now show as Unnamed device with the end of their address. Open the device and tap rename, and Orbit remembers the name.
- The new device notification says when a device is probably an iPhone or iPad.

## 2.9.0
- Parental control: each device has a switch to block adult websites. It also keeps ad blocking on for that device.
- Notifications: a bell in the header lists new devices that join and usage alerts. Set a usage alert per device, and you are told when a device is close to or over its data limit.
- Optional phone notifications through the free ntfy app.

## 2.8.0
- New DMZ in System. Pick one device and all incoming internet traffic goes to it. The device also gets a fixed address, and Orbit warns you if the router sits behind another router that needs its own DMZ.

## 2.7.1
- Every pop-up now has a close button (a cross) in the corner. Tapping outside it or pressing Esc still closes it too.

## 2.7.0
- Ad blocking now counts what it blocks: today, in total, the last 7 days and the most blocked sites.
- You can turn ad blocking off for a single device. Open the device and use its ad blocking switch.
- Ad blocking runs as its own small service, so updating the list or changing the allow list no longer touches your normal internet lookups.

## 2.6.0
- New ad blocking in the Filters tab (the old Exceptions tab). It uses the AdGuard DNS filter, blocks ads and trackers for every device, and works with the VPN on or off.
- The list updates itself every week, or whenever you tap Update list. You can allow any site you need.
- Turning it on the first time downloads and prepares the list, which takes about 2 minutes.

## 2.5.3
- Install help now includes the optional way to install Orbit as a real app in Chrome, with a button that opens the Chrome settings page and buttons to copy the addresses you need.

## 2.5.2
- The install steps for Android now match what Chrome really shows: Create shortcut, with Open as window on.
- Added the files the one-tap Install button needs. It appears when the panel is opened over https.

## 2.5.1
- On phones, a small card offers to add Orbit to the home screen. If you tap Not now it never shows again. You can always find the steps in System, Install on your phone.

## 2.5.0
- Better home screen install: new app icon files and steps for Android and iPhone in System.
- Help for when orbit.home does not open on a phone, with a copyable link.

## 2.4.0
- New Data tab. It shows how much you used today and on every earlier day, with a chart you can tap and a full list.
- Usage cycles: pick the day your month starts and an optional monthly limit, see how much is left and where you are heading, and start a new cycle yourself at any time. Past cycles stay listed.
- Usage by connection and by device, and a CSV export.
- Daily history is now kept for more than two years of connection data and over a year of per-device data.
- The phone bar now shows Home, Devices, Data and Activity. WiFi moved under More.

## 2.3.0
- Speed test: when a test ends, the dial shows the final download and upload with the date and time, and the numbers count up with a pulse. The last result is also shown when you open the speed test again.

## 2.2.4
- Speed test: the gauge is smoother still, so small changes in speed no longer move the dial.

## 2.2.3
- Updates: the screen no longer shows an old result. It rechecks when the installed version changes or the last check is over an hour old.
- Speed test: the gauge now moves smoothly. Numbers are averaged and the dial scale only grows, so it no longer jumps up and down.

## 2.2.2
- Fixed the one-line installer so it finishes on a fresh router.

## 2.2.1
- Small fix to the install instructions.

## 2.2.0
- The project is now public and updates need no account or token. Open System, Updates, Check now.
- There is a one-line installer for new routers.
- Wake-on-LAN works on routers that use a different home network address.
- The About text now says you may install and use Orbit on your own router.

## 2.1.3
- Speed test: no stray dot on the gauge before the test starts, and the data estimate reads correctly in Arabic.

## 2.1.2
- The About section now shows the installed version.

## 2.1.1
- Small wording fixes in the update screen.

## 2.1.0
- Added a speed test with a live gauge. It tests from the device you are using, so you see what that device really gets.
- Added a Performance card in System. It shows the speed of the internet port and fixes the WiFi region and 2.4 GHz width in one tap.
- Added an About section and a footer with the author's details.
- Added updates from GitHub. The router checks for new versions and installs them when you tap the button. It keeps the old version so you can go back.

## 2.0.0
- New name, Orbit, with a new icon and the address orbit.home.
- A progress screen when the VPN switches server.
- Data history per connection that survives VPN restarts.
- Activity page with live connections and history for each device.
- Easier phone layout with a bottom bar.
