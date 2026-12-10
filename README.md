# Random Foresight

> 本仓库是 Random Foresight 的新官方源码仓库；旧仓库（ModinMobileSTS/SlaytheAmethystPlayerModCatalogue）已停止更新。

随机数局外预测与涅奥祝福的预测重选。

A Slay the Spire mod that **previews the random outcomes you can still act on** — and lets you take back a Neow blessing and pick again. Every prediction runs on copies of the game's RNG and relic pools, so no real random number is ever consumed.

## What it predicts

Only random results that still give you a choice. Anything that is shown to you the moment it happens, or that you cannot influence or know beforehand, is deliberately not predicted.

| Where | What you see |
| --- | --- |
| Neow | Hover an option to see the actual cards (whole group), potion details, relic details and the curse cost. |
| Neow (undo) | A `[Change Blessing]` line lets you roll the choice back and pick again. The restore point is kept in this mod's own config, so it still works after save-and-reload. |
| Transform | The real transform result replaces the vanilla shuffling card on the confirm screen; multi-card transforms show the result next to the hovered card. |
| Relics | Whetstone / War Paint (which two cards get upgraded), Pandora's Box (the cards replacing your starter Strikes/Defends), Calling Bell (the three relics), Cauldron (the five potions), Orrery (four card reward groups), Tiny House (the upgraded card and the potion). |
| Campfire | Hover Dig to see the relic you would dig up; with Dream Catcher, hover Rest to see the three offered cards. |
| Events | Shining Light, The Joust, Scrap Ooze, Dead Adventurer, Cursed Tome, Face Trader, Woman in Blue, Addict, Masked Bandits (only the guaranteed relic: Red Mask, or Circlet if owned), Big Fish, Mind Bloom, Mysterious Sphere, The Library, Sensory Stone, We Meet Again, The Mausoleum, Bonfire, Designer, Knowing Skull. |

How it works: every prediction runs on **copies** of the game's RNG objects (and copies of the relic pools), so no real random number is ever consumed. Card-pool helpers that would touch the RNG are called with the fields temporarily swapped to copies and restored immediately afterwards. Nothing is written to your save file.

## Settings

Open the mod badge in the main menu:

- **Image size** — 100% = vanilla card size, adjustable 50%–150% (default 75%).
- **Neow always offers 4 options** — off by default; takes effect immediately.
- **Neow option preview** — on by default; turning it off only hides the preview, the undo/re-pick still works.
- **Below covers above** / **Right covers left** — card stacking direction when previews overlap (both on by default).
- **Vanilla keyword tips** — off hides the vanilla card keyword tooltips (Block, Vulnerable …).
- **Reset to default**

## Download

- **Steam Workshop（推荐，自动更新）**：<https://steamcommunity.com/sharedfiles/filedetails/?id=3853314714>
- **GitHub Releases**：下载 `RandomForesight-1.1.1.jar` —— <https://github.com/ldx36/randomforesight/releases>

## Install

Manual install (if not using the Workshop):

1. Install **ModTheSpire**, **BaseMod** (and **StSLib** if you use it for other mods).
2. Drop `RandomForesight.jar` into `SlayTheSpire/mods/`.
3. Launch the game through ModTheSpire and make sure the mod is checked.

## Repository layout
src/randomforesight/          Java 8 sources (42 files)
resources/ModTheSpire.json    mod manifest that ends up in the jar root
libs/                         put desktop-1.0.jar / ModTheSpire.jar / BaseMod.jar here (not committed)
.github/workflows/build.yml   CI: builds the jar, attaches it to releases
build.gradle                  plain Gradle (Java 8) build

## Build from source

Requires a JDK 8. The mod compiles against the game jar plus ModTheSpire and BaseMod (BaseMod is the only mod dependency); none of those jars are redistributed here — drop them into `libs/` (see [`libs/README.md`](libs/README.md)), then:
gradle build        # build/libs/RandomForesight-1.1.1.jar
gradle dist         # also copy build/libs/RandomForesight.jar

No Gradle wrapper is committed, so use a local Gradle 7+ (`gradle wrapper` will generate one if you prefer). The produced jar is a plain JAR whose root contains `ModTheSpire.json`:
{
  "modid": "RandomForesight",
  "name": "随机数局外预测与涅奥祝福的预测重选",
  "version": "1.1.1",
  "author_list": ["九梦"],
  "description": "...",
  "dependencies": ["basemod"]
}

`-g` debug info is mandatory: ModTheSpire reads patch parameter names from the LocalVariableTable, so never strip debug symbols.

## Notes

- Previews are drawn on top of every screen, but they never block input.
- The mod fails soft: if a prediction cannot be computed, nothing is shown and the game behaves exactly as vanilla.

## License

MIT — see [LICENSE](LICENSE).