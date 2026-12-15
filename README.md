# Choccy

A Windows application and Old 3DS companion project for displaying or running games from a physical original Nintendo 3DS.

> **Status:** The current build is a compatibility baseline that packages the upstream Chokistream receiver and ChirunoMod companion files. The two-mode interface described below is the planned architecture; PC-side rendering is not implemented yet.

## Two rendering modes

Choccy is planned around two clearly separated modes:

### 1. 3DS-side rendering

The physical Old 3DS runs the game and captures its actual screens. ChirunoMod sends the captured frames over the network, and the Windows receiver displays them.

- Preserves the real console's game execution and graphics.
- Requires a stable local network.
- Current baseline: ChirunoMod + Chokistream.
- The current build supports this mode only.

### 2. PC-side rendering

The physical 3DS supplies game resources to a compatible emulator running on the PC. The emulator executes and renders the game on the PC.

The most directly relevant documented project is Azahar's Artic Base integration. Artic Base is not a screen-mirroring protocol: it forwards filesystem/resource requests from a compatible emulator to the console. This means the PC is running the game, while the console serves requested data. It requires a compatible emulator, a suitable console-side component, and a stable connection. The upstream project warns that loading can be slower than using a local game dump.

- Potentially allows the PC to handle emulation and graphics rendering.
- Does not reproduce the exact live screen output of the physical 3DS.
- May have slower loading and compatibility limitations.
- Must remain optional and separate from 3DS-side rendering.

## Interface plan

The Windows app should eventually present two top-level tabs:

- **3DS-side rendering**
- **PC-side rendering**

Each tab should have its own connection status, settings, help text, and diagnostics. Selecting one mode must not silently change the other mode's configuration.

The PC-side tab should only be enabled when a compatible emulator and Artic-compatible console service are detected/configured. Choccy should use documented upstream integration points rather than copying emulator code or claiming to be an emulator itself.

## What gets built today

The current GitHub Actions build produces:

- A Windows receiver bundle based on upstream Chokistream, packaged with a private Java runtime.
- A 3DS companion bundle containing upstream ChirunoMod CIA files.

The current Windows bundle is not yet a custom two-tab application. The planned interface and PC-side mode require additional implementation.

## Install and run the current baseline

1. Open this repository's Actions tab and open the latest successful build.
2. Download and extract the Windows and 3DS client artifacts.
3. On the 3DS, use FBI to install ChirunoMod.cia and ChLoad.cia.
4. Install ChLoad_HIMEM.cia only when using games that require Old 3DS extended-memory mode.
5. Run the Windows receiver and follow its connection instructions.

Use a private local network. Ideally, connect the PC to the router by Ethernet and the 3DS over 2.4 GHz Wi-Fi. Keep both on the same LAN. Do not attempt to bypass network restrictions on managed or public networks.

## Performance principles

- Keep Old 3DS work as low as the selected protocol permits.
- Measure packet arrival, complete-frame timing, decode time, display timing, and latency separately.
- Use bounded buffering and prefer the newest complete frame for live mirroring.
- Do not describe interpolated frames as newly captured frames.
- Do not claim performance gains until tested on the same console, game, and network.

## Upstream projects and attribution

- PC receiver: https://github.com/Eiim/Chokistream
- Old 3DS screen streaming: https://github.com/ChainSwordCS/ChirunoMod
- PC-side emulation and Artic integration: https://github.com/azahar-emu/azahar and https://github.com/azahar-emu/ArticBaseServer

Choccy is an integration project, not the original author of these components. Preserve upstream names, credits, notices, and license terms. See THIRD_PARTY_NOTICES.md.

## Important limitations

CI packaging does not prove live streaming, game compatibility, or a particular FPS/latency. Artic Base's resource-forwarding mode is not screen mirroring and requires separate real-device compatibility testing.
