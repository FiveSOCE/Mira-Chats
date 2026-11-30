# MiraChats

MiraChats enhances normal player chat with native item hover previews, clickable read-only inventory and Enderchest snapshots, player mentions, optional local/global channels, and faction prefixes while preserving the existing chat formatter.

## Downloads and compatibility

| Server target | Java | Final JAR name | Download |
| --- | --- | --- | --- |
| **Paper 1.18.2** | 17 | `MiraChats_1.18.2.jar` | [Download 1.18.2 JAR](https://github.com/FiveSOCE/Mira-Chats/releases/download/dev-1.18.2/MiraChats_1.18.2.jar) |
| **Paper 1.21.11–26.3** | Java 21 baseline; Paper 26.3 requires Java 25 | `MiraChats_1.21.11-26.3.jar` | [Modern releases (26.3 CI pending)](https://github.com/FiveSOCE/Mira-Chats/releases) |

**Release status:** The Paper 1.18.2 JAR is directly linked above. The 26.3 modern JAR is pending CI validation and release publication; the modern row links to releases rather than a potentially missing asset. Compiled compatibility does not guarantee in-game testing. Paper 1.19–1.21.10 is not verified.

[Legacy source](https://github.com/FiveSOCE/Mira-Chats/tree/compat/1.18.2) · [Modern source](https://github.com/FiveSOCE/Mira-Chats) · [All releases](https://github.com/FiveSOCE/Mira-Chats/releases)

## Dependencies and installation

**Version compatibility:** Paper **1.18.2** uses Java **17** and the legacy release. The modern line targets **Paper 1.21.11–26.3** with Java 21 as its baseline; the actual modern server may require Java 25. Use only a verified build for your server.

**Safe upgrade:** Never install both builds simultaneously. Back up plugin data before replacing the JAR.

- **Required:** Paper matching the chosen release and the correct Java runtime. The plugin descriptor does not declare a hard dependency on another plugin.
- **Optional integrations:** EssentialsX, EssentialsXChat, LuckPerms, Vault, PlaceholderAPI, MiraTags, MiraCore and MiraFactions. These are declared as soft dependencies.
- **Chat formatting:** EssentialsXChat can remain responsible for the standard chat format; MiraChats adds rich components and optional faction prefixes without replacing the standard prefix/name format.

## Permissions

| Permission | Default | Purpose |
| --- | --- | --- |
| `mirachats.item` | Everyone | Share the held item with `[item]` and native hover information. |
| `mirachats.inventory` | Everyone | Link read-only inventory snapshots using `[inv]`. |
| `mirachats.enderchest` | Everyone | Link read-only Enderchest snapshots using `[enderchest]`. |
| `mirachats.mentions` | Everyone | Use clickable online-player mentions. |
| `mirachats.channel` | Everyone | Use `/mchannel`. |
| `mirachats.admin` | OP | Access diagnostics via `/mirachats`. |
| `mirachats.*` | OP | Grant all MiraChats permissions. |

## Rich chat features

MiraChats keeps EssentialsXChat in charge of the normal chat format and enriches only special message fragments.

### `[item]`

Links the item in the player's main hand.

- Visible as `[Item Name]`
- Native Minecraft item hover
- Includes lore, enchantments and item metadata
- Not clickable

### `[inv]`

Creates a read-only snapshot of the sender's inventory.

Visible as:

`<Player Display Name>'s [Inventory]`

Clicking the link opens the snapshot. The snapshot cannot be edited and expires automatically.

### `[enderchest]`

Creates a read-only snapshot of the sender's ender chest.

Visible as:

`<Player Display Name>'s [Enderchest]`

Clicking the link opens the snapshot. The snapshot cannot be edited and expires automatically.

### Player mentions

Mention an online player with:

`@Username`

The mention can be clicked to prefill:

`/msg Username `

### Chat channels

Players with `mirachats.channel` can use:

- `/mchannel auto` - let EssentialsXChat choose the normal chat scope
- `/mchannel global` - send to all online players
- `/mchannel local` - restrict recipients to the configured local radius

Default local radius: `100` blocks.

## Faction chat prefix

When MiraFactions v0.2.23+ is installed, MiraChats prepends the sender's faction before the normal EssentialsXChat/LuckPerms format.

Examples:

- Member: `<Faction> [Prefix] Username [Suffix]: hello world`
- CoLeader: `*<Faction> [Prefix] Username [Suffix]: hello world`
- Leader: `**<Faction> [Prefix] Username [Suffix]: hello world`
- Factionless: existing chat format remains unchanged.

The faction prefix is controlled by the `factions` section in `config.yml`.

## Diagnostics

Operators can run:

`/mirachats`

On a server using EssentialsXChat it should report:

`Chat bridge: EssentialsXChat`

Set `debug: true` in `plugins/MiraChats/config.yml` for rich-chat logging.

## Commands

| Command | Purpose |
| --- | --- |
| `/mirachats` | Plugin diagnostics and internal snapshot viewer. |
| `/mchannel auto` | Use the normal chat scope. |
| `/mchannel global` | Send to all online players. |
| `/mchannel local` | Chat within the configured local radius. |
| `/mch <auto\|global\|local>` | Alias for `/mchannel`. |
