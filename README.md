# Crossbow Optimizer for Fabric 1.20.1

This unofficial client backport predicts crossbow loading at full draw in multiplayer using the vanilla 1.20.1 loader. Server corrections remain authoritative. It does not change server tick rate or crossbow charge time.

## Setup

Install Fabric Loader 0.16.14, Fabric API 0.92.2 for 1.20.1 and Java 17. Set enabled=false in config/crossbowoptimizer.properties and restart to disable. Singleplayer is unchanged.

## Differences

Uses vanilla NBT and ammunition handling instead of data components. No WalksyLib menu, slot packet suppression or tracker filtering. Only the loading-end sound is predicted. Matching nearby echoes expire after 750 ms. Server corrections can cause a visible rollback or delayed sound.

## Development

Build with JDK 21 and Gradle 8.14.3 using gradle clean build. Run gradle -b check.gradle clean runClient for the isolated class-loading and sound queue checks. Clean again before packaging. Live server latency, ammunition synchronization and rendering are unverified.

## Credits

[Upstream by Walksy](https://github.com/Walksy/CrossbowOptimizer/tree/1e10b5cc80a3bd675cf6205740fe891e66325504). See LICENSE and NOTICE.
