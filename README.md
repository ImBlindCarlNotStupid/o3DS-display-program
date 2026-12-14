# o3DS Display

A Windows display bundle and Old 3DS streaming companion for a modded original Nintendo 3DS.

> **Status:** first build pipeline / compatibility baseline. The Windows executable packages the proven Chokistream receiver with its own Java runtime. It is not yet a newly written decoder, and this repository does not claim higher FPS than the 3DS can transmit. The next optimization stage should be guided by measurements from a real Old 3DS.

## What gets built

GitHub Actions builds two downloadable bundles:

- **Windows client:** o3DS Display.exe, packaged with a private Java runtime so Java does not need to be installed separately.
- **3DS client bundle:** ChirunoMod.cia, ChLoad.cia, and ChLoad_HIMEM.cia.

The 3DS-side files are the upstream ChirunoMod project, built for Old 3DS streaming. They are kept separate from this repository's PC packaging and retain their upstream licensing.

## Why the 3DS download is CIA, not .3ds

A normal homebrew application is usually distributed as .3dsx or installable .cia. ChirunoMod is a system-level streaming component with a HOME Menu loader, so its supported installation is CIA. A .3ds file is a cartridge-image format and is not the right install format for this component.

## Install and run

1. Open this repository's Actions tab and open the latest successful Build release bundles run.
2. Download the o3DS-display-builds artifact and extract it.
3. On the 3DS, use FBI to install ChirunoMod.cia and ChLoad.cia.
4. Install ChLoad_HIMEM.cia as well only if you intend to stream games that use the Old 3DS extended-memory mode.
5. Start the PC app by running o3DS Display.exe.
6. Launch the ChLoad loader on the 3DS and follow the receiver's connection instructions.

Use a private local network. The PC should ideally connect to the router by Ethernet, while the 3DS uses 2.4 GHz Wi-Fi. Keep both on the same LAN and disable guest-network/client isolation for that network.

## Performance strategy

The original 3DS has a limited CPU and Wi-Fi radio. This project therefore avoids asking it to do PC-class work:

- The console-side component performs the capture and the minimum encoding/transfer work required by the supported protocol.
- The PC handles the viewer, scaling, window composition, and display.
- The PC should be wired to the access point so only the 3DS uses Wi-Fi airtime.
- The first milestone uses the established HzMod/ChirunoMod-compatible receiver path. A custom decoder should only replace it after real-hardware tests show a measurable improvement.

A PC can reduce receiver overhead and make the image easier to view, but it cannot recover detail or frames that never arrived over Wi-Fi. Interpolated frames are not new captured frames.

## Build details

- PC receiver source: https://github.com/Eiim/Chokistream
- Old 3DS streaming component: https://github.com/ChainSwordCS/ChirunoMod
- The workflow pins ChirunoMod to the stable v0.2.2 source tag and packages Chokistream from its main branch.
- See THIRD_PARTY_NOTICES.md and docs/performance-roadmap.md.

## Important limitation

No real Old 3DS has been connected to this build in CI. The workflow proves that the PC bundle and 3DS files can be assembled; it does not prove live streaming, game compatibility, or a particular FPS/latency. Those need to be measured on your console and Wi-Fi network.


Builds are published as workflow artifacts from the latest successful GitHub Actions run.
