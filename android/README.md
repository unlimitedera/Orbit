# Orbit for Android

A small app that opens your Orbit panel like an app, at home and away.

## Updates
The app checks GitHub about twice a day and asks before it updates. You can also tap Check for updates in the app settings, or in the panel under System. Android asks you to confirm the install. The update must be signed with the same key as the installed app.

## Install
1. [Download Orbit.apk](https://github.com/unlimitedera/Orbit/releases/latest/download/Orbit.apk) on your phone.
2. Open it and allow installs from your browser or files app when Android asks.
3. Open Orbit. The setup screen has the steps.

## Alerts on your phone
The app can notify you when a new device joins your network, a device nears or reaches its data limit, or a child's daily internet time runs out. Open the dashboard once while signed in, and the app starts checking about every 15 minutes in the background. Android decides the exact timing and may delay it when the phone is idle. Turn alerts on or off, and send a test alert, in the app settings or in System. Android 13 and newer asks for permission to show notifications.

## Install, update or remove Orbit on a router
Open the app, tap **Install, update or remove Orbit** on the setup screen, enter the router address and its root password (leave it empty if there is none), and tap **Check router**. The app shows whether Orbit is already there and which version, and compares it with the newest one on GitHub. From there you can install it, update it, reinstall it or remove it. Reinstalling and updating keep your settings. Removing deletes the dashboard and its saved settings. The phone must be on that router's WiFi. The app connects over SSH, checks the router, and runs the Orbit installer. The password is only used for the install and is never saved.

## Away from home
Orbit uses your own free ZeroTier network. Nobody else can reach your router.
1. Make a free account at my.zerotier.com and create a network. Copy its 16 character ID.
2. In the Orbit panel go to System, Remote access, paste the ID and tap Connect router.
3. On the ZeroTier website tick Auth for the router. Install the ZeroTier One app on your phone, join the same network, and tick Auth for the phone.
4. Paste the remote address shown in the panel (like http://10.x.x.x/orbit/) into the app setup.

The app tries your home address first, then the remote one. The ZeroTier app must be on when you are away.

## Build it yourself
`python build.py --sdk <android sdk> --jdk <jdk 17+> --r8 <r8.jar 8.5+> --libs <folder with jsch.jar> --key <keystore.jks> --out Orbit.apk`
Needs Android build-tools 34.0.0, platform 34, JSch (com.github.mwiede:jsch 0.2.20) and R8 8.5 or newer (the d8 in build-tools 34.0.0 crashes on classes with inner classes). No Gradle. Keep your keystore safe: updates must be signed with the same key.
