# Jukebox Looping (UNOFFICIAL)

Unofficial NeoForge port of Jukebox Looping by Pneumono_, under MIT. Original: https://modrinth.com/mod/jukebox_looping/version/NWpQhsvb . Exact matched original source: https://github.com/PneumonoIsNotAvailable/JukeboxLooping/tree/bce2ff4a7a9341601dff23d4e1dba74e25fc0d66 . Not an upstream release. Full license and attribution bundled.

A normal jukebox repeats its own disc at the end of the native song. If a block entity sits directly below (such as a hopper or barrel), the jukebox stops normally by default to keep common redstone and hopper setups working. Eject the disc normally to stop playback. No new sounds, other textures, libraries, or custom packets.

Optional datapack block tags: jukebox_looping:block_loop opts blocks out; jukebox_looping:force_loop overrides the default and wins if both apply. Force-looping above a hopper may prevent normal disc extraction, so use it only where intended.

Alpha: Minecraft 1.21.1 only, NeoForge 21.1.268, Java 21. Checked the entire native Disc 11 timer, actual comparators and hopper extraction, native client level events, ordinary ejection and saved/reopened world in a private integrated client. Optional tag precedence used the loaded private datapacks and an explicitly advanced normal song timer. No audible output, dedicated server, multiplayer or other-mod interoperability claims. Back up important worlds before trying an alpha.

## AI assistance

AI tools assisted with the compatibility port and release documentation.
