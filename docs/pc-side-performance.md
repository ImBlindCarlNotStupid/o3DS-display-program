# PC-side performance and compatibility notes

## What limits the stream

Artic Base is demand-driven: Azahar asks the 3DS for filesystem resources, and the console responds. This differs from a continuous video stream. The key constraints are request latency, console-side resource access/decryption, network stability, and the emulator's own rendering workload.

The upstream server already includes an in-memory cache for resources requested again. Its README warns that initial loading can be roughly 2–5 times slower than using local game data and that a constant, stable connection is required.

## Safe Choccy integration choices

1. **Do not proxy or rewrite Artic traffic.** A second network hop, compression pass, or speculative prefetcher could increase latency and memory pressure on the Old 3DS or break protocol assumptions.
2. **Keep the emulator on the PC.** The PC should do the emulation and graphics rendering; the Old 3DS should only serve requested resources and optional controller data.
3. **Use the upstream Artic cache.** Choccy does not create a persistent copy or a second cache. Artic's project explicitly does not intend to persistently dump/cache game or system data.
4. **Avoid forcing graphics settings.** Resolution, shaders, and filtering affect PC-side rendering cost, not console read throughput. Leave Azahar defaults initially; adjust graphics only if the PC struggles to render smoothly.
5. **Prefer a stable private LAN.** Wired PC Ethernet and the 3DS on the same 2.4 GHz Wi-Fi LAN are a reasonable baseline. Avoid guest Wi-Fi/client isolation. Do not bypass managed-network restrictions.
6. **Keep sessions independent.** Artic/Azahar failures must not affect the existing ChirunoMod/Chokistream path.

## Measurements needed before deeper optimization

For each title and network, record:
- time from initiating a connection to Artic handshake completion;
- first-load time and repeated-load time for the same scene;
- stalls/timeouts and reconnect behavior;
- PC CPU/GPU utilization and emulator frame pacing;
- whether the console remains responsive and the game behaves correctly.

Do not infer that a high emulator FPS means the resource connection is fast. Measure loading and rendering separately.

## Compatibility

- Artic Base Server is a Luma3DS 3GX plugin/application; upstream documents Luma3DS v13.1.1 or newer.
- Use a compatible Azahar build with its built-in **File → Connect to Artic Base** command.
- Back up the game's save before first use; the upstream project cautions that the feature may have bugs.
- Test one title at a time. Do not assume every Old 3DS title, plugin combination, or firmware setup behaves identically.

## Upstream references

- https://github.com/azahar-emu/ArticBaseServer
- https://github.com/azahar-emu/azahar
