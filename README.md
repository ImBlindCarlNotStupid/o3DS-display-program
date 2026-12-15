# Choccy

A Windows application and Old 3DS companion project for displaying or running games from a physical original Nintendo 3DS.

## Two rendering modes

### 1. 3DS-side rendering
The physical Old 3DS runs the game and captures its actual screens. ChirunoMod sends the captured frames over the network, and the bundled Chokistream receiver displays them. In Choccy, open **3DS-side rendering** and choose **Launch Chokistream receiver**.

### 2. PC-side rendering
The Windows PC runs Azahar and renders the game. The physical 3DS supplies requested game resources through Artic Base. This is **not screen mirroring**.

In Choccy, open **PC-side rendering**, select your Azahar executable, start Artic Base Server on the 3DS, select the game to broadcast, enter the address shown on the console, and launch Azahar. In Azahar, use **File → Connect to Artic Base** and enter the same address. Choccy does not automate the protocol handshake; Azahar owns that integration.

Artic Base Server is a Luma3DS 3GX plugin/application. Upstream currently documents Luma3DS v13.1.1 or newer as a requirement. Read the upstream instructions and back up the game's save before first use. Artic's upstream documentation warns that loading may be 2–5 times slower than local game data and that a stable connection is required. Repeatedly requested resources benefit from its in-memory cache.

## Performance approach

- Keep the Old 3DS work and protocol unchanged; the console has limited CPU and memory resources.
- Use a stable private LAN you control. Ethernet for the PC and 2.4 GHz Wi-Fi for the 3DS on the same LAN is a sensible starting point.
- Do not add a second proxy/cache, compression layer, or protocol rewrite in front of Artic. These can add latency, memory pressure, or compatibility problems.
- Start with Azahar's normal defaults, then tune graphics for the PC separately. Higher render resolution affects PC rendering load, not the amount of game data the console must serve.
- No performance improvement is claimed until tested with the same console, title, and network.

## Build status

The Windows build now packages a small Choccy desktop shell with two tabs. The 3DS-side tab launches the bundled Chokistream receiver. The PC-side tab selects an installed Azahar executable and launches it, while guiding the user to Azahar's built-in **Connect to Artic Base** command. It does not embed or modify Azahar or Artic Base Server.

## Build and downloads

**Latest successful build (run #8):** [Download the `choccy-builds` ZIP](https://github.com/ImBlindCarlNotStupid/o3DS-display-program/actions/runs/49613830473/artifacts/16914717923). You can also [open the build page](https://github.com/ImBlindCarlNotStupid/o3DS-display-program/actions/runs/49613830473) to see its logs and artifacts, or [browse all builds](https://github.com/ImBlindCarlNotStupid/o3DS-display-program/actions/workflows/build.yml).

The artifact contains:
- `Choccy-Windows.zip` — Choccy shell, private Java runtime, and Chokistream JAR.
- `Choccy-3DS-Client.zip` — upstream ChirunoMod companion files.

GitHub Actions artifacts expire after a limited retention period; use the latest successful run from the workflow page if this link has expired.

## Upstream projects and attribution

- PC receiver: https://github.com/Eiim/Chokistream
- Old 3DS screen streaming: https://github.com/ChainSwordCS/ChirunoMod
- Emulator: https://github.com/azahar-emu/azahar
- Artic Base Server: https://github.com/azahar-emu/ArticBaseServer

Choccy is an integration project, not the original author of these components. Preserve upstream names, credits, notices, and license terms. See `THIRD_PARTY_NOTICES.md`.

## Network and legal notes

Use a private local network you control; do not attempt to bypass restrictions on managed or public networks. Use your own legally obtained game content and follow the upstream projects' terms. Do not distribute copyrighted game data, console keys, or system files.
