# Changelog

All notable changes to Better Pets are documented here.
The format follows [Keep a Changelog](https://keepachangelog.com/en/1.1.0/).
Better Pets is versioned semantically (`MAJOR.MINOR.PATCH`).
It runs on Minecraft 26.4, 26.3, 26.2 and 26.1 (Fabric + Forge + NeoForge, Java 25) and requires
[Mycel](https://github.com/MyCelium-GG/MyCel-Lib) (`my.celium.org`).

## [1.7.5] - 2026-12-18

### Changed
- NeoForge and Forge: also for Minecraft 26.4.1.
- Requires Mycel 1.9.2 or newer.

### Fixed
- Forge 26.4: no more crash at startup on Forge 26.4-67.0.6 and newer, which includes Forge for 26.4.1 (Forge removed the call the mod used to add its settings screen).

## [1.7.4] - 2026-12-17

### Changed
- Fabric: also for Minecraft 26.4.1 (the 26.4 jar runs on it unchanged).
- Requires Mycel 1.9.1 or newer.

## [1.7.3] - 2026-12-16

### Fixed
- Pet book: the hat icon no longer covers the "Take off" button when a pet wears a scarf and a hat (or when "Take off" is long in your language). The scarf swatch gets narrower next to a hat, and both move left of the button.

### Changed
- Requires Mycel 1.9.0 or newer (settings button in Mod Menu on Fabric).

## [1.7.2] - 2026-12-11

### Added
- Forge support on Minecraft 26.4.

### Changed
- Requires Mycel 1.8.2 or newer.

## [1.7.1] - 2026-12-09

### Added
- NeoForge support on Minecraft 26.4.

### Changed
- Requires Mycel 1.8.1 or newer.

## [1.7.0] - 2026-12-08

### Added
- Minecraft 26.4 support on Fabric. Forge and NeoForge follow as soon as they support 26.4.

### Changed
- Requires Mycel 1.8.0 or newer.

## [1.6.0] - 2026-11-25

The Christmas update.

### Added
- Pet Santa Hat: craft it from 2 red and 3 white wool, then right-click your own dog, cat or parrot with it. The hat turns and tilts with the head, stays on a parrot riding your shoulder, and drops when the pet dies. Take it off in the pet book.
- Talking parrots: a tamed parrot near someone who chats may say the end of it back a moment later, in a speech bubble above its head, and now and then brings up a line it heard while you are around. Everyone sees the bubble, even players without the mod. Settings `parrotTalk` and `parrotTalkChance` (percent, default 30).
- Setting `santaHats` to turn the hats off.

### Changed
- The pet book's Scarf row is now "Wears": it shows the scarf and the hat, and Take off gives both back.

## [1.5.0] - 2026-11-19

### Added
- In 11 languages: English, German, Spanish, French, Dutch, Brazilian Portuguese, Russian, Polish, Italian, Japanese and Simplified Chinese. Messages from the server reach each player in their own game language.

### Changed
- Needs Mycel 1.7.0.

## [1.4.0] - 2026-11-14

The pet book.

### Added
- The pet menu is now a pet book: every pet has its own page with its name, the pet itself, hearts, what it is doing, where it is, its scarf and the food you carry, and the first page lists all your pets. Turn pages with the arrows, the arrow keys or the mouse wheel.
- Five covers: Winter (snow on top, icicles, holly and snow falling behind the book, on by default from 15 November to 15 January), Midnight, Forest, Leather and Classic. Every player picks their own.
- A settings page inside the book (the gear tab on top): pick your cover, and operators can change every Better Pets setting there with a click.
- `/betterpets`: every setting with clickable values, `menu` to open the pet book, `settings` to open it on the settings page, and `set`, `reset` and `reload` for operators.

### Changed
- Calmer chat messages: confirmations are plain text, no more green; only the red tag is coloured.

### Fixed
- Installed without Mycel, the game still starts: Better Pets stays off and tells joining players that Mycel is missing, with a download link. The Pet Scarf recipes only load with Mycel, so worlds still open.

## [1.3.0] - 2026-11-10

The winter update.

### Added
- Pet Scarf: craft it from 3 wool and a string, dye it any colour, then right-click your own dog or cat to put it on. It sits around the neck with an end hanging down, and moves with the pet. Take it off from the pet menu; it drops if the pet dies.
- Dogs sleep on your bed: when you go to bed, your dogs come and lie down on the end of it, the rest on the floor next to it. Dogs you told to sit stay where they are.
- Snowy coats: dogs and cats out in falling snow slowly turn white, shake it off with a puff of snow when they get under a roof, and wash it off in water.
- Settings: `scarves`, `sleepOnBed`, `snowyCoats` (all on).

### Changed
- New pet menu, built from scratch as a winter night landscape: northern lights, a full moon, snowy hills and pine woods, a cabin with lit windows, a Christmas tree and falling snow. Your pets are tabs under a string of lights, the pet stands in the snow, and its hearts, whereabouts, scarf and food sit on a panel beside it. Click the name to rename it; scroll or use the arrow keys to switch pets.
- The pet in the menu only watches your cursor while it is near the pet, so it no longer swings around while you use the buttons.
- Better Pets is now needed on the client too (the Pet Scarf is a new item). Install it on the server and on every client.

## [1.2.2] - 2026-11-04

### Changed
- Built for Mycel 1.6.1: chat messages get the new MyCelium look, and Mycel can share anonymous stats if you agree. What is sent: https://wiki.mycelium-gg.org/privacy#mycel-stats
- The "Found" line above the hotbar has no check mark anymore.
- `/pets` matches the new look: a header with your pet count, one row per pet, and plain underlined Menu, Find, Call and Name buttons instead of `[menu][find]...`.
- Death alerts say what happened ("Rex was slain by Zombie") instead of hiding it in a hover, and use no skull symbol.

### Added
- Anonymous stats (how many pets, which species, which features get used) so we know what to improve. They follow your answer on Mycel's stats screen and the `shareStats` setting on servers; nothing else is asked. What is sent: https://wiki.mycelium-gg.org/privacy#better-pets-stats

## [1.2.1] - 2026-11-02

### Changed
- Settings screen: on/off settings now show their real state when it opens (fixed in Mycel).
- Built against the newest Fabric API, Forge and NeoForge, including the first stable NeoForge for 26.3.

## [1.2.0] - 2026-10-31

### Added

- Pet menu: shift-right-click your pet, or `/pets menu [pet]`, or `[menu]` in
  `/pets`. A custom screen with all your pets, a live view of the selected one,
  rename box, health bar, stats (horse speed and jump too) and click-to-feed
  with the food you carry, plus sit/stand, gear, find, call, give and forget.
- Without the mod on the client, the same menu opens as a chest screen, so
  vanilla clients keep working.
- Config: `petMenu`.
- `/pets` commands accept a pet's UUID.

### Changed

- Sneak-right-clicking your own horse, llama, camel or nautilus opens the pet
  menu instead of its inventory; the menu's Gear button opens the inventory.
  Turn this off with `petMenu`.

## [1.1.0] - 2026-10-28

### Added

- Minecraft 26.2 and 26.1 (26.1, 26.1.1, 26.1.2) support. Each release now
  has jars for 26.3, 26.2 and 26.1 on Fabric, Forge and NeoForge; pick the
  ones named for your Minecraft.

### Changed

- Requires Mycel 1.5.1 (for the same Minecraft version).

## [1.0.4] - 2026-10-26

### Changed

- Requires Mycel 1.4.1.

### Fixed

- NeoForge no longer stops at a warning screen during start-up because of
  this mod's icon setting.

## [1.0.3] - 2026-10-25

### Changed

- Requires Mycel 1.4.0. Operators now get one chat line per session when a
  MyCelium mod has an update, and `/mycel mods` marks it.

### Fixed

- A pet list that could not be read was overwritten on the next save. It is
  now kept as `betterpets.json.broken` in the world's `data` folder.
- Saving failed on file systems without atomic moves (some network drives).

## [1.0.2] - 2026-10-23

### Changed

- Requires Mycel 1.3.1. Messages use Mycel's shared message kit: they start
  with a bold `Pets ›` tag like every MyCelium mod, and every color comes from
  the MyCelium wiki (no more orange brand or legacy colors).

## [1.0.1] - 2026-10-19

### Changed

- Updated Mycel lib to 1.3.0: Mycel's chat messages now use the MyCelium wiki's
  red style.
- Checks for new versions through the MyCelium wiki (one log line when an
  update is out; turn off with `enableUpdateChecker` in `config/mycel.json`).

## [1.0.0] - 2026-10-18

### Added

- Initial release.
- `/pets`: every pet you own (wolves, cats, parrots, horses, llamas,
  camels, nautiluses, modded tamables) with health, sitting/lead state,
  distance and direction, and clickable find/call/name buttons. Pets in
  unloaded chunks keep their last known position.
- `/pets find`: the pet glows and an action-bar arrow with distance and
  height points to it.
- `/pets name` supports colored names: `&` codes, hex and MiniMessage
  tags (gradients, rainbow).
- `/pets call` (with cooldown), `/pets name` (no name tag needed),
  `/pets give` (to another player), `/pets forget`.
- Owners cannot hurt their own pets unless sneaking.
- A lead held by the pet's owner no longer snaps; the pet is pulled along.
- Death alert with clickable coordinates; dead pets stay listed until
  forgotten.
- Pet list saved per world (`<world>/data/betterpets.json`).
- Config (`config/betterpets.json`): `enabled`, `protectFromOwner`,
  `strongLeads`, `deathAlerts`, `allowCall`, `callCooldownSeconds`,
  `allowRename`, `allowGive`, `findSeconds`. Reload live with
  `/mycel reload betterpets`; config screen available from the mod list on
  Forge and NeoForge.
- Server side only: works with vanilla clients. Built on Mycel 1.2.1
  (`com.github.MyCelium-GG:MyCel-Lib:1.2.1` via JitPack).
