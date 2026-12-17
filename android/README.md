# Orbit for Android

A small app that opens your Orbit panel like an app, at home and away.

## Install
1. Download `Orbit.apk` from this folder on your phone.
2. Open it and allow installs from your browser or files app when Android asks.
3. Open Orbit. The setup screen has the steps.

## Away from home
Orbit uses your own free ZeroTier network. Nobody else can reach your router.
1. Make a free account at my.zerotier.com and create a network. Copy its 16 character ID.
2. In the Orbit panel go to System, Remote access, paste the ID and tap Connect router.
3. On the ZeroTier website tick Auth for the router. Install the ZeroTier One app on your phone, join the same network, and tick Auth for the phone.
4. Paste the remote address shown in the panel (like http://10.x.x.x/kt/) into the app setup.

The app tries your home address first, then the remote one. The ZeroTier app must be on when you are away.

## Build it yourself
`python build.py --sdk <android sdk> --jdk <jdk 17+> --key <keystore.jks> --out Orbit.apk`
Needs Android build-tools 34.0.0 and platform 34. No Gradle. Keep your keystore safe: updates must be signed with the same key.
