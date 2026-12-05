# Nuclear Radioman 0.5.0 — extracted reference notes

These notes describe only the supplied APK extraction. They are not a claim that the listed JSON files are the live player save.

## Confirmed `assets/data/settings.json`

- `schema`: 1
- `free_time_real_seconds`: 720.0
- `max_message_characters`: 240
- `archive_limit`: 64
- `comment_limit`: 32
- `locale`: `ko`
- `frequency_mhz`: 91.7
- `calendar_start`: `2076-01-01T00:00:00`

## Confirmed expedition configuration

`assets/data/expedition.json` contains configuration values including destination `euljiro`, travel times, initial expedition stats, action costs, loot amounts, workshop recipes, late penalties, daily wear, exposure interval, guard strength and fatigue threshold.

Some initial values in this configuration are health 100, exposure 0, charges 3, condition 72 and range 1. These are configuration defaults, not verified current player values.

## Confirmed Hoehyeon configuration

`assets/data/hoehyeon.json` contains travel timing, map geometry, supply loot and event-choice configuration for the Hoehyeon market expedition.

## Script metadata

`assets/.godot/global_script_class_cache.cfg` identifies Godot GDScript classes including `RadioAudience`, `BroadcastDesk`, `FieldTrip`, `RadioShift`, `StationData`, `StationSave`, and `RadioStudio`.

The `.gdc` files in this extraction are compiled GDScript bytecode, not plain source. Their presence alone does not reveal the exact save schema or a live save location.
