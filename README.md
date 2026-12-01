# Hachimi 1.4.5 (Fabric 1.21.1)

Decompiled and deobfuscated Fabric `1.21.1` (`Yarn 1.21.1+build.3`, Java 21) source project for **Hachimi 1.4.5** — compiles 100% from pure Java source (`1,279` files in `src/main/java/`).

> **Note:** This source code was decompiled and deobfuscated, so if anything breaks or you run into any issues, please don't ask or blame me.
>
> **Note:** This client is skidded from multiple different clients 😂😂

## Highlights
- **100% Pure Java Compilation**: Every module, event, manager, mixin, and utility compiles directly from `src/main/java/` with zero precompiled bytecode JARs.
- **Clean Module Naming**: All `237` module classes use clean names without the `Module` suffix (e.g. `AntiPhase.java`, `AutoCrystal.java`, `KillEffects.java`).
- **Full Yarn 1.21.1+build.3 Remapping & Control-Flow Cleanup**: Decrypted constants, folded XOR/arithmetic obfuscation, and structured package hierarchy (`impl/module/`, `impl/event/`, `impl/manager/`, `api/`, `mixin/`, `util/`).

## Build
Requires **JDK 21**:
```bash
./gradlew clean build
```
The compiled mod JAR and sources JAR will be output to:
- `build/libs/Hachimi-1.4.5.jar`
- `build/libs/Hachimi-1.4.5-sources.jar`

## Credits
- **n0regret0** — Repository owner & project direction
- **Gemini (Google AI)** — Codebase cleanup, module renaming, and build verification
