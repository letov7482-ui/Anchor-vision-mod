# Anchor Vision Mod

A lightweight Fabric mod for Minecraft 1.21.4 that displays combat vision zones during active combat.

## Features

- **Combat Detection**: Automatically activates when in combat (after hitting or being hit by a mob/player)
- **Red Circle**: Shows a 5-block radius around the nearest respawn anchor with message "Anchor here can kill or pop the totem"
- **Yellow Circle**: Shows a 5-block radius around the player indicating "Dangerous damage" zone
- **Combat Duration**: Vision lasts 20 seconds after last combat action
- **Toggle with F8**: Press F8 to enable/disable the mod
- **Configuration Screen**: Press C to open configuration (while F8 enabled)
- **Configurable Radii**: Customize red and yellow circle radii (default: 5 blocks each)
- **Lightweight**: Minimal performance impact using efficient rendering

## Author

**shizik-zalith**

## Version

1.0 for Minecraft 1.21.4

## Installation

1. Download the latest mod JAR from releases
2. Install [Fabric Loader](https://fabricmc.net/) for Minecraft 1.21.4
3. Install [Fabric API](https://www.curseforge.com/minecraft/mods/fabric-api) mod
4. Place the mod JAR in your `.minecraft/mods` folder
5. Launch Minecraft with the Fabric profile

## Usage

### In-Game Controls

- **F8**: Toggle Anchor Vision on/off
- **C**: Open configuration screen (requires mod enabled)

### Configuration

Edit `config/anchorvision.json` or use the in-game config screen:

```json
{
  "redRadius": 5,
  "yellowRadius": 5,
  "toggleKey": 66
}
```

**Configuration Options:**
- `redRadius`: Radius of the respawn anchor detection circle (1-20 blocks)
- `yellowRadius`: Radius of the danger zone around player (1-20 blocks)
- `toggleKey`: Keybind for toggle (GLFW key code, default 66 = F8)

## How It Works

1. When you engage in combat (hit or are hit), the mod activates
2. It scans for the nearest respawn anchor within 32 blocks
3. Renders a RED circle (5 block radius) around the anchor
4. Renders a YELLOW circle (5 block radius) around your position
5. Vision automatically deactivates 20 seconds after last combat action
6. Areas outside both circles are not highlighted

## Technical Details

- **Dependencies**: Fabric API, Minecraft 1.21.4
- **Language**: Java 21
- **Build System**: Gradle with fabric-loom
- **License**: MIT

## Building from Source

```bash
./gradlew build
```

The compiled JAR will be in `build/libs/`

## Testing

1. Launch Minecraft with the mod installed
2. Create or join a world
3. Press F8 to toggle the mod (default enabled)
4. Engage in combat with a mob or player
5. Look for red and yellow circles
6. Press C to open configuration and adjust radii
7. Combat vision disappears 20 seconds after last action

## Known Limitations

- Only the nearest respawn anchor is detected
- Vision only activates during active combat
- Circles are 2D markers (not full 3D spheres)
- Requires Fabric API

## Support

For issues, suggestions, or contributions, visit the [GitHub repository](https://github.com/letov7482-ui/Anchor-vision-mod).
