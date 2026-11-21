# Magic Knights

An addon for **Iron's Spells 'n Spellbooks** (1.21.1) that adds knightly magic and equipment.

## What's in the mod

### The Pyroknight set

A smithing-table upgrade to Iron's Spells' pyromancer armor. Same defense profile
(3/8/6/3), but higher enchantability (25), toughness (3.0) and real knockback
resistance (0.1) — 

| Piece | Role | Signature bonuses |
|---|---|---|
| Helm | Caster's focus | +100 max mana, +10% mana regen, +5% spell power, +15% fire spell power |
| Cuirass | Bulwark | +2 armor, +4 HP, +10% knockback resistance. Imbuable — bind a spell into the chestplate. |
| Greaves | Skirmisher | +3% move speed, +15% casting movespeed, +10% attack speed |
| Sabatons | Firewalker | +10% fire spell power, +25% fire magic resist, +2 armor toughness |

### Set bonus — Oakskin

Wearing all four pieces applies Iron's Spells' **Oakskin** effect continuously —
extra damage reduction while the set holds. Refreshed every tick and withdrawn the
moment the set breaks, so the bonus can't be toggled by briefly unequipping one piece.

### Individual passives

- **Last Ember** (cuirass): survives one otherwise-fatal hit per minute at a single heart,
  then ignites everything in a 4-block radius for 6 seconds. Independent of the set bonus.

## Crafting

Every piece upgrades from the pyromancer set with the same three ingredients:

```
irons_spellbooks:pyromancer_<piece> + irons_spellbooks:fire_rune + irons_spellbooks:arcane_essence
  → magic_knights:pyroknight_<piece>
```

Two recipes per slot: a **smithing-table** upgrade (the intended path) and a **shapeless
crafting** variant for players who never touch a smithing table.

## Requirements

- Minecraft 1.21.1
- NeoForge 21.1.265
- Iron's Spells 'n Spellbooks 1.21.1-3.16.3

## Building

```
./gradlew build
```

To regenerate the recipe JSON:

```
./gradlew runData
```

## Mapping names

By default, the MDK is configured to use the official mapping names from Mojang for methods
and fields in the Minecraft codebase. These names are covered by a specific license. All
modders should be aware of this license. For the latest license text, refer to the mapping
file itself or the reference copy here:
https://github.com/NeoForged/NeoForm/blob/main/Mojang.md

## Community

- NeoForge documentation: https://docs.neoforged.net/
- NeoForge Discord: https://discord.neoforged.net/