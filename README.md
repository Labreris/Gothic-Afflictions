# Gothic Afflictions

A NeoForge 1.21.1 mod adding gothic architecture, supernatural creatures, mystical equipment, ancient forests and atmospheric world generation. Requires [TerraBlender](https://modrinth.com/mod/terrablender).

## Development

Needs JDK 21 (Gradle downloads it through the toolchain resolver if missing).

| Task | What it does | Game directory |
| --- | --- | --- |
| `gradlew runClient` | Development client with Jade, JEI and Sodium | `run/` |
| `gradlew runServer` | Dedicated server, no GUI | `run/server/` |
| `gradlew runGameTestServer` | Runs the mod's game tests and exits | `run/server/` |
| `gradlew runData` | Regenerates `src/generated/client` and `src/generated/server` | `run/data/` |

After a Gradle sync, IntelliJ IDEA lists the same runs under the **Gothic Afflictions** folder of the run configuration menu.

Options in `gradle.properties`:

- `mod_log_level`: console and `latest.log` level for every run (`debug.log` always records DEBUG).
- `mod_registry_logging`: logs every registry event.
- `dev_sodium`: installs Sodium into the development client.

Generated resources in `src/generated` are committed: run `gradlew runData` after changing a data provider and commit the result.

## Configuration

- `config/gothicafflictions-common.toml`: logging. `verboseCategories` mirrors the debug output of chosen log categories (`worldgen`, `event`, `all`, ...) to the console without changing the game's log level.
- `<world>/serverconfig/gothicafflictions-server.toml`: gameplay balance per world (hammer radius, silver bonus damage and rebuke chance, ritual dagger wither). Put a copy in `defaultconfigs/` to apply it to new worlds.

Both files can also be edited in game from **Mods > Gothic Afflictions > Config**.

## Logging

Code logs through `ModLogger` categories, for example `ModLogger.WORLDGEN.debug("Placed {} at {}", feature, position)`. Each category writes to the Log4j logger `gothicafflictions.<category>`. Besides the usual levels it offers `warnOnce` for problems that would otherwise repeat every tick, supplier overloads for expensive messages, and `time(label)` for measuring a block of work.
