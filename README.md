# Lost Ages Professions

Minecraft ModJam 2026 — **Echoes of the Past**  
Minecraft 26.1+ · NeoForge

Lost Ages Professions is a small, stable foundation for an ancient-survival profession mod. Players rediscover lost paths of knowledge through ruins, relics, old skills, and profession progression. The initial mod version is `0.1.0`.

## Professions

`NONE`, `SURVIVOR`, `HUNTER`, `BLACKSMITH`, `HEALER`, `ENGINEER`, `SCOUT`, and `GUARDIAN` are available from the first build. Every profession has a translated name and description, while invalid saved or command values safely fall back to `NONE`.

## Progression

Players begin at level 1 with no XP or perk points. XP required for each level is `xpPerLevelBase × current level` (100 by default). Leveling grants one perk point, up to the configurable maximum level of 30.

## Commands

- `/lap get`
- `/lap get <player>`
- `/lap set <player> <profession>`
- `/lap addxp <player> <amount>`
- `/lap reset <player>`

The first command is available to the player for their own data. Player-targeting and modifying commands require permission level 2. `addxp` also follows the `enableDebugCommands` common-config setting.

## Initial items

- Ancient Profession Tablet — right-click to display profession data.
- Lost Relic Fragment — future crafting material.
- Ancient Coin — future trading collectible.
- Weathered Scroll — future lore/unlock item.

They are available in the **Lost Ages Professions** creative tab. The item models intentionally reuse vanilla visuals as temporary placeholders; replace them with authored PNG textures under `assets/lostagesprofessions/textures/item/` in the next art pass.

## Testing

1. Use Java 25.
2. Run `gradlew.bat runClient` on Windows (or `./gradlew runClient` on Unix).
3. Create a world, obtain the tablet from the mod creative tab, and right-click it.
4. Use `/lap get`, then as an operator test `/lap set @s hunter` and `/lap addxp @s 100`.

## Next steps

- Add a profession selection GUI and visual perk tree.
- Implement profession perks and progression sources.
- Add ruins, relic interactions, and loot.
- Add optional integrations only through safe loaded-mod checks.

This project is deliberately scoped for the ModJam 2026: a clean, expandable, thematic core rather than a large unfinished system.
