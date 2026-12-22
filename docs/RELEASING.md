# Releasing Orbit (maintainers)

Every release is signed. The private key is a file on the maintainer's computer and is never uploaded. The public key is [`orbit.pub`](../orbit.pub) and is also built into the router script (`UP.PUB` in `www/cgi-bin/kt`). The two must match.

## Publish a version

1. Bump `VERSION` and `PANEL_VER`, add the `CHANGELOG.md` entry, commit and push.
2. `python release.py publish X.Y.Z` makes the GitHub release, attaches `Orbit-X.Y.Z.tar.gz` and `Orbit-X.Y.Z.tar.gz.sig`, then publishes a signed `channel.json` (one file: a JSON line followed by its signature).
3. By default routers wait 3 days before installing automatically. For an urgent fix: `python release.py publish X.Y.Z --soak 0`.

## Stop automatic updates for everyone

`python release.py pause` publishes a signed channel with `pause: true`. Routers see it at their next check and install nothing. `python release.py resume` lifts it. The channel has a counter that only goes up, so an old copy cannot undo a pause.

## Sign an older release

`python release.py sign X.Y.Z` builds, signs and attaches the archive for a release that was made before signing existed.

## Keep the key safe

Back up the key file to somewhere offline. If it is lost, routers cannot verify a new key. If it leaks, publish a new version that carries a new public key, signed with the old one, and tell users.
