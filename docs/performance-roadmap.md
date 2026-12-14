# Performance roadmap

## Design rule

Move work to the PC whenever the protocol permits it. The Old 3DS should do only the work required to capture and send frames. The PC should own window composition, display scaling, buffering, statistics, and any future post-processing.

## Milestone 1 — known-good compatibility baseline

- Use ChirunoMod / HzMod for Old 3DS capture.
- Use Chokistream as the compatible Windows receiver.
- Package the receiver as a Windows app-image with its Java runtime.
- Package the Old 3DS CIA files together with clear installation notes.

This milestone prioritizes a working, reproducible starting point over an untested custom protocol implementation.

## Milestone 2 — measure before optimizing

Collect real-device measurements for incoming frame rate, display frame rate, end-to-end latency, dropped or late frames, PC CPU use, and game slowdown on the Old 3DS. Test top-only, bottom-only, and both-screen modes. Test normal games separately from extended-memory games.

## Milestone 3 — PC-side receiver improvements

Only after baseline measurements:
- Profile network receive and image decode separately.
- Avoid redundant image copies.
- Decode off the UI thread.
- Use a bounded latest-frame queue so stale frames are discarded rather than building latency.
- Use GPU scaling/composition where it is actually faster.
- Keep rendering synchronized to the PC display without forcing the 3DS to wait.

## What cannot be optimized away

The PC cannot increase the Old 3DS radio's physical transmit capacity, nor can it reconstruct detail that was never captured or transmitted. Frame interpolation may make playback look smoother but must be labelled as generated frames, not capture FPS.

## Acceptance criteria

Do not claim an improvement until the same console, game, network, and stream settings have been measured before and after. Report both latency and FPS; a higher display refresh rate alone is not proof of a better stream.
