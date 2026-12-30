# Changelog

## [1.2.0]

### Added
- Backported some more 26.4 features:
  - Ice Crystals on Packed Ice now chime occasionally.
  - Parrots now imitate nearby Frostbites.
  - Strays now spawn in Frozen Oceans, Frozen Rivers, Frozen Peaks, Jagged Peaks, and Snowy Slopes.
- Frosted Glass, Frosted Glass Panes, and Ice Caves are now in more common tags.

### Changed
- Brittle Ice no longer cracks under Strays or under players who can't build in spawn protection.
- Zombies, Husks, and Drowned wearing leather armor no longer convert in Powder Snow.
- Frostbites now have their own throwing sound and only throw Ice Balls within 16 blocks.
- Ice Caves no longer generate the regular gravel, diorite, and andesite patches on top of their own.
- Ice Cave ores now switch to their deepslate variants below Y=4.
- Sulfur Cubes now accept Snow Bricks, Calcite Pillars, Polished Calcite, and Polished Calcite Bricks.
- Lily Pads can now be placed on Brittle Ice (26.1+).
- Updated the Frostbite texture, Icicle map color, and ambient Ice sound category.

### Fixed
- Water not freezing into Brittle Ice next to Blue Ice on NeoForge.
- Crash when an Ice Ball is thrown on Fabric 1.21.1.
- Freezing from Ice Balls sometimes never ending.
- Mushrooms generating where they shouldn't.
- Ice Balls being thrown slower on 26.1 and above.

## [1.1.0]

### Added
- Frosted Glass and Frosted Glass Panes, obtained when glass freezes during a snowy night.
  - Frost can also be applied to Glass via Splash Potions of Freezing, or removed via Splash Potions of Burning.
  - Frosted Glass can be made persistent by mining it with Silk Touch.
- Icicles can now be eaten.
- Igloos now generate with Snow Bricks.

### Changed
- Adjusted Ice Ball damage to match 26.4-snapshot-8.
- Snow affected by gravity no longer drops Snow Layers when it lands on an invalid block.
- Undead mobs are no longer affected by Freezing.
- Freezing particles have been adjusted to match 26.4-snapshot-8.
- Asphodel API is no longer bundled.
- Disabled Ice Cube rename by default.

### Fixed
- Added new music disc to creative inventory.

## [1.0.9]

### Added
- Backported 26.4 feature - being on fire now counters the freezing effect similar to wearing leather armor.
- Backported 26.4 feature - Flurry music disc, found in Igloo chests.

### Fixed
- Burning heart effect now works correctly.
- Crash with Windswpet.
- Incorrect data generation output.
- Loot table modifications now work on NeoForge.

## [1.0.8]

### Changed
- Added JiJ'd Asphodel API dependency, cleaning up code significantly.

### Fixed
- Incorrect blockstates for Calcite blocks.

## [1.0.7]

### Added
- Updated Russian translation (thanks @stilsypups-ops!)

## [1.0.6]

### Fixed
- Broken item models for Icicles and Ice Crystals.
- Crash with certain mod blocks with layers.

## [1.0.5]

### Added
- Calcite Brick block set from 26.4-snapshot-7.

### Fixed
- Removed stonecutter recipes for snow bricks.

## [1.0.4]

### Added
- Snow now obeys gravity, configurable.
- Russian translation, thanks @stilsypups-ops!

## [1.0.3]

### Changed
- Moved backported features into their own config section.

### Fixed
- Snow brick item models on 1.21.1

## [1.0.2]

### Added
- Fire now applies a special heart type.
- Item Descriptions support.
- Tag translations for backported tags.
- Backported content from 26.4-snapshot-5 and 26.4-snapshot-6.
    - Ice Bricks and Chiseled Ice blocks.
    - Snow Bricks.
    - "What Goes Around Comes Around" advancement.
    - Ice now occasionally makes ambient sound when surrounded by Ice, with air above and water below.
    - Ice Caves can now contain Strongholds and Ruined Portals.
- Support for NeoForge 26.3.

### Changed
- Frostbites follow the same underground spawning rules as Strays.
- Renamed the `spawns_strays_without_powder_snow` biome tag to `spawns_cold_variants_underground`.
- Ice Crevasses generate more often.
- Icicle and Ice Crystal moved next to Brittle Ice in the creative inventory.

### Fixed
- Burning potion recipes now work on 1.21.1-26.2.
- On 26.3 and above, potion recipes are now data generated.
- Minimum Fabric Loader version is now set correctly.
- On 26.3, projectiles shot by mobs can break Icicles again (unless `mob_griefing` is off).
- The bottom face of floor Icicles was rotated 180 degrees.
- Mushrooms now spread onto any block that can support them in the dark, matching 26.4.


## [1.0.1]

Initial release.