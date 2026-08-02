# OpenSSNGScaffoldAndClutch

A Minecraft client-side module providing advanced ray tracing utilities, player physics prediction, and rotation management for scaffold and clutch mechanics. Built on the Meteor Client framework with custom Mixin hooks and a priority-based rotation conflict resolution system.

## Features

- **Client Ray Tracing (`ClientRayTraceUtil`)** — Custom DDA-based block ray tracer with support for ignoring specific block types (plants, snow, fluids, etc.), container block detection (chests, shulker boxes, ender chests), entity intersection testing with occlusion checking, and eye position tracking.
- **Player Physics Prediction (`FallingPlayer`)** — Simulates player movement ticks including motion, gravity, drag, ground detection, and collision prediction via ray tracing. Useful for predicting fall outcomes and block placement positions.
- **Rotation Management (`RotationUtils`)** — Priority-based rotation system where multiple modules can request rotations simultaneously. Rotations are resolved by priority, and a `RotationAppliedEvent` is fired afterward so modules can safely perform ray traces without conflicts.
- **Mixin Hooks (`MixinMinecraftClient`)** — Hooks into `MinecraftClient.tick()` to update eye positions, apply rotations, and fire rotation events at the correct lifecycle points.

## Installation

This module is designed for the **Meteor Client** (or compatible) Minecraft mod framework.

1. Install [Meteor Client](https://meteorclient.com/) for Minecraft 1.20.x+.
2. Place the compiled module JAR into your Meteor `modules/` directory (or load it via your mod loader).
3. Launch Minecraft with the Meteor Client profile.
4. Enable the module in-game via the Meteor HUD (`Right-click` to open the module list).

## Usage

- **Ray Tracing** — Use `ClientRayTraceUtil.getFacedBlock(yaw, pitch)` to perform a block ray trace from the player's eye position. Use `didHitBlockFace()` to check if the player is looking at a specific block face.
- **Entity Detection** — Use `overBox(yaw, pitch, range, box)` or `didHitEntity()` to check if a ray intersects an entity's bounding box with occlusion support.
- **Player Prediction** — Instantiate a `FallingPlayer` from the current player, call `calculate(ticks)` to simulate movement, and use `findCollision(ticks)` to predict the first block the player would collide with.
- **Rotation Requests** — Modules should use `RotationUtils.setRotation(rotation, priority)` to request a rotation. The system automatically resolves conflicts based on priority and fires `RotationAppliedEvent` when rotations are applied.

## Project Structure

```
src/
├── main/java/dev/southside/
│   ├── utils/
│   │   ├── raytrace/
│   │   │   └── ClientRayTraceUtil.java    # DDA ray tracer for blocks/entities
│   │   ├── player/
│   │   │   └── FallingPlayer.java         # Player physics predictor
│   │   └── rotation/
│   │       └── RotationUtils.java         # Priority-based rotation manager
│   ├── mixin/
│   │   └── MixinMinecraftClient.java      # Tick hooks for rotation & raytrace
│   └── event/
│       └── events/
│           └── RotationAppliedEvent.java  # Fired after rotations are applied
```

## License

This project is open source. See the LICENSE file for details.
