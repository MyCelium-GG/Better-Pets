![Better Pets](docs/img/page/title.png)

<p align="center">
  <a href="https://www.curseforge.com/minecraft/mc-mods/better-pets"><img src="https://img.shields.io/curseforge/dt/1752863?style=flat-square&logo=curseforge&logoColor=white&label=downloads&color=F16436" alt="CurseForge downloads"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/better-pets/files"><img src="https://img.shields.io/badge/Minecraft-26.1%20--%2026.4-62B47A?style=flat-square" alt="Minecraft 26.1 to 26.4"></a>
  <img src="https://img.shields.io/badge/loaders-Fabric%2C%20Forge%2C%20NeoForge-1E88E5?style=flat-square" alt="Fabric, Forge, NeoForge">
  <img src="https://img.shields.io/badge/side-client%20%2B%20server-8E44AD?style=flat-square" alt="Client and server">
  <img src="https://img.shields.io/badge/Java-25-E76F00?style=flat-square&logo=openjdk&logoColor=white" alt="Java 25">
  <a href="https://www.curseforge.com/minecraft/mc-mods/mycel"><img src="https://img.shields.io/badge/requires-Mycel-F16436?style=flat-square&logo=curseforge&logoColor=white" alt="Requires Mycel"></a>
  <a href="https://wiki.mycelium-gg.org/betterpets/"><img src="https://img.shields.io/badge/docs-wiki-0A7BBB?style=flat-square" alt="Docs on the wiki"></a>
  <a href="https://github.com/MyCelium-GG/Better-Pets/blob/main/LICENSE"><img src="https://img.shields.io/github/license/MyCelium-GG/Better-Pets?style=flat-square&color=F2C14E" alt="License"></a>
</p>

<p align="center">
  <a href="https://wiki.mycelium-gg.org/betterpets/"><img src="docs/img/page/b-wiki.png" alt="Wiki" height="45"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/mycel"><img src="docs/img/page/b-mycel.png" alt="Get Mycel" height="45"></a>
</p>

![A dog in a red scarf, a parrot in a Santa hat and a cat in a blue scarf by a campfire in the snow at sunset](docs/img/page/banner.png)

![What it does](docs/img/page/h-what.png)

In vanilla Minecraft you tame a dog, tell it to sit somewhere, and a week later you have no idea where it is. Better Pets fixes that. It remembers every animal you own, shows you where each one is and how it is doing, and helps you get it back.

It works with everything you can tame: dogs, cats, parrots, horses, donkeys, mules, llamas, camels, nautiluses and tamable animals from other mods. There is nothing to set up. Tame an animal and it is on your list. Pets you already had are added the first time you come near them.

![Never lose a pet](docs/img/page/h-find.png)

Type `/pets` to see all your pets with their health, distance and direction. This works from thousands of blocks away too: for a pet in an unloaded area you see where it was last seen, and when.

Then use `/pets find Rex`. Rex glows through walls for 30 seconds, and an arrow above your hotbar points to him and counts down the distance. If he is close enough to be loaded, `/pets call Rex` teleports him right next to you.

![Rex the wolf glows on a snowy hill, and above the hotbar it says Rex, arrow up, 18 m](docs/img/page/find.png)

![The pet book](docs/img/page/h-book.png)

Not a fan of commands? Sneak and right-click your pet to open the pet book. Every pet has its own page with its hearts, what it is doing, where it is and what it wears. Horses also show their speed and jump height.

From the same page you can feed your pet, rename it, tell it to sit, find it, call it, or give it to a friend. The book comes in five covers: Winter, Midnight, Forest, Leather and Classic.

![The pet book open on the page of Rex the wolf](docs/img/page/book.png)

![Safe from accidents](docs/img/page/h-safe.png)

Your own sword swings and arrows no longer hurt your pets. If you really mean it, sneak while you hit.

Leads on your pets don't snap anymore. When a pet falls too far behind, it gets pulled along. And if a pet does die, you get a message with what happened and the exact coordinates, so you can pick up what it dropped.

![Dress them up](docs/img/page/h-hats.png)

Craft a Pet Scarf from 3 wool and a string, dye it in any color and right-click your dog or cat with it. The Pet Santa Hat takes 2 red and 3 white wool and fits dogs, cats and parrots. A dog or cat can wear both at once, and you can take everything off again in the pet book.

![A parrot, a cat and a dog wearing Santa hats](docs/img/page/hats.png)

![More life at home](docs/img/page/h-life.png)

When you go to bed, your dogs come over. The first one lies down on the end of your bed, the others next to it. Dogs you told to sit stay where they are.

Dogs and cats slowly turn white in falling snow and shake it off once they are under a roof. Tamed parrots listen to the chat and repeat bits of it in a speech bubble.

![Commands](docs/img/page/h-commands.png)

- `/pets`: Lists all your pets
- `/pets menu`: Opens the pet book
- `/pets find Rex`: Makes Rex glow and points an arrow at him
- `/pets call Rex`: Teleports Rex to you, if he is in a loaded area
- `/pets name Rex Luna`: Renames Rex without a name tag, colors and gradients included
- `/pets give Rex Steve`: Makes Steve the new owner
- `/pets forget Rex`: Takes a dead pet off the list
- `/betterpets`: Shows the settings. Operators can turn every feature on or off

![How to install](docs/img/page/h-install.png)

Put Better Pets and Mycel, the small library all our mods use, into your mods folder. On Fabric you also need Fabric API. On a server, the server and every player need both mods.

- **Minecraft**: 26.1 to 26.4
- **Loaders**: Fabric, Forge and NeoForge
- **Java**: 25
- **Languages**: English, German, Spanish, French, Dutch, Brazilian Portuguese, Russian, Polish, Italian, Japanese, Simplified Chinese

Every command, setting and a FAQ are on the wiki.

<p align="center">
  <a href="https://wiki.mycelium-gg.org/betterpets/"><img src="docs/img/page/b-wiki.png" alt="Wiki" height="45"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/mycel"><img src="docs/img/page/b-mycel.png" alt="Get Mycel" height="45"></a>
</p>

![Settings](docs/img/page/h-settings.png)

Operators change these in game: click the gear tab on top of the pet book, or use `/betterpets`. They are saved in `config/betterpets.json`.

| Setting | Default | What it does |
| --- | --- | --- |
| `enabled` | `true` | Master switch. Off means no tracking, no protection, and `/pets` only says the mod is off. |
| `petMenu` | `true` | Shift-right-clicking your pet opens the pet book. Turn it off to keep vanilla's behavior, including opening a horse's inventory. |
| `protectFromOwner` | `true` | Owners cannot hurt their own pets, unless they sneak while attacking. |
| `strongLeads` | `true` | A pet on its owner's lead is pulled along instead of the lead snapping. |
| `deathAlerts` | `true` | Tell the owner where a pet died. The pet is marked dead in the list either way. |
| `allowCall` | `true` | Allow `/pets call`. Turn it off on servers where teleporting pets feels like cheating. |
| `callCooldownSeconds` | `30` | Seconds between two calls per player, 0 to 3600. |
| `allowRename` | `true` | Allow `/pets name`. Off means name tags only. |
| `allowGive` | `true` | Allow `/pets give`. |
| `findSeconds` | `30` | How long `/pets find` makes the pet glow and shows the arrow, 5 to 300. |
| `scarves` | `true` | Dogs and cats can wear a Pet Scarf. Off means right-clicking a pet with a scarf does nothing. |
| `sleepOnBed` | `true` | When you go to bed, your dogs lie down on the end of it or next to it. |
| `snowyCoats` | `true` | Dogs and cats out in falling snow turn white and shake it off under a roof. |
| `santaHats` | `true` | Dogs, cats and parrots can wear a Pet Santa Hat. |
| `parrotTalk` | `true` | Tamed parrots repeat bits of chat in a speech bubble. |
| `parrotTalkChance` | `30` | Percent chance that a parrot repeats a chat message right away, 0 to 100. It may still bring it up later. |

![Anonymous stats](docs/img/page/h-stats.png)

Better Pets sends anonymous stats through Mycel: pet counts, species, which features get used, and errors in its own code. It follows Mycel's choice exactly. In your own game a screen asks you once. On servers it is `shareStats` and `shareErrors` in `config/mycel.json`.

![More from MyCelium](docs/img/page/h-more.png)

<p align="center">
  <a href="https://www.curseforge.com/minecraft/mc-mods/essentials-gg"><img src="docs/img/page/b-essentials.png" alt="Essentials GG" height="45"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/auto-block-refiller"><img src="docs/img/page/b-refiller.png" alt="AutoBlockRefiller" height="45"></a>
  <a href="https://www.curseforge.com/minecraft/mc-mods/better-librarians"><img src="docs/img/page/b-librarians.png" alt="Better Librarians" height="45"></a>
</p>
