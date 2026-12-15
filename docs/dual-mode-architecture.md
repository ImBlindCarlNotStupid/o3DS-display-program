# Choccy dual-mode architecture

## Goal

Provide two independent top-level modes in the Windows application:

1. **3DS-side rendering** — show the real console's captured screen using ChirunoMod and a compatible receiver.
2. **PC-side rendering** — run a compatible 3DS emulator on Windows while the physical console serves game resources through a documented protocol such as Artic Base.

These are different operating modes, not two transports for the same video frames.

## Mode A: 3DS-side rendering

Current baseline:

`Old 3DS → ChirunoMod → LAN/Wi-Fi → Chokistream receiver → Windows display`

Responsibilities:
- 3DS: capture and transmit screen frames.
- Windows: receive packets, assemble/decode frames, display and measure.
- Diagnostics: packet inter-arrival time, complete-frame interval, decode duration, display interval, dropped frames, and end-to-end latency where measurable.

The existing receiver remains the compatibility baseline. Do not rewrite its protocol until packet and frame timing have been measured.

## Mode B: PC-side rendering

Proposed Artic-style flow:

`Physical 3DS (Artic-compatible service) ⇄ LAN ⇄ compatible emulator on Windows → Windows display`

The console supplies requested game resources; the emulator executes the game and renders graphics on the PC. It does not stream the console's framebuffer.

Integration requirements:
- Verify the exact supported Old 3DS firmware/Luma and Artic component requirements from upstream documentation.
- Verify current Windows emulator support for Artic Base before selecting a version.
- Launch or detect the emulator as a separately licensed upstream dependency; do not bundle copyrighted game data, console keys, or system files.
- Make the user provide their own legally obtained game content where applicable.
- Show explicit connection state and explain that loading may be slower and a stable LAN connection is required.
- Keep Artic/emulator failure isolated from the existing mirror mode.

## UI structure

Top-level tabs:
- **3DS-side rendering**
- **PC-side rendering**

Each tab owns its own settings and connection lifecycle. Switching tabs must not start a second session automatically or overwrite the other mode's settings.

## Delivery phases

1. Keep the current ChirunoMod/Chokistream baseline working.
2. Create a real Choccy Windows shell with the two tabs; do not label a mockup as a working mode.
3. Add diagnostics to 3DS-side rendering and measure the user's bursty frame arrivals.
4. Prototype PC-side rendering against documented upstream Artic/Azahar compatibility.
5. Test game compatibility, connection recovery, loading behavior, and controller/input behavior on a private LAN.
6. Only then decide whether to embed, launch, or integrate the emulator UI.

## Non-goals

- Do not claim PC-side mode mirrors the physical screen.
- Do not claim a higher FPS merely because the PC renders at a higher refresh rate.
- Do not modify or redistribute upstream projects without preserving their licenses and notices.
- Do not bypass restrictions on managed/public networks.
