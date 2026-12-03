# ValkyriaChats

ValkyriaChats enhances normal player chat with native item hover previews, clickable read-only inventory and Enderchest snapshots, player mentions, optional local/global channels, and faction prefixes while preserving the existing chat formatter.

## Downloads and compatibility

| Server target | Java | Final JAR name | Download |
| --- | --- | --- | --- |
| **Paper 1.18.2** | 17 | `MiraChats_1.18.2.jar` | [Download 1.18.2 JAR](https://github.com/FiveSOCE/Valkyria-Chats/releases/download/dev-1.18.2/MiraChats_1.18.2.jar) |
| **Paper 1.21.11–26.3** | Java 21 baseline; Paper 26.3 requires Java 25 | `ValkyriaChats_1.21.11-26.3.jar` | [Download modern JAR](https://github.com/FiveSOCE/Valkyria-Chats/releases/download/valkyria-modern-1.21.11-26.3/ValkyriaChats_1.21.11-26.3.jar) |

**Build status:** The modern Valkyria JAR has passed the Paper 1.21.11 and 26.3 API compilation checks and has been published. The release asset has been verified via GitHub. In-game runtime testing remains outstanding. Paper 1.19–1.21.10 is not verified.

[Legacy source](https://github.com/FiveSOCE/Valkyria-Chats/tree/compat/1.18.2) · [Modern source](https://github.com/FiveSOCE/Valkyria-Chats) · [All releases](https://github.com/FiveSOCE/Valkyria-Chats/releases)

## Dependencies and installation

**Version compatibility:** Paper **1.18.2** uses Java **17** and the legacy release. The modern line targets **Paper 1.21.11–26.3** with Java 21 as its baseline; the actual modern server may require Java 25. Use only a verified build for your server.

**Safe upgrade:** Never install both builds simultaneously. Back up plugin data before replacing the JAR.

- **Required:** Paper matching the chosen release and the correct Java runtime. The plugin descriptor does not declare a hard dependency on another plugin.
- **Optional integrations:** EssentialsX, EssentialsXChat, LuckPerms, Vault, PlaceholderAPI, ValkyriaTags, ValkyriaCore and ValkyriaFactions. These are declared as soft dependencies.
- **Chat formatting:** EssentialsXChat can remain responsible for the standard chat format; ValkyriaChats adds rich components and optional faction prefixes without replacing the standard prefix/name format.

## Permissions

| Permission | Default | Purpose |
| --- | --- | --- |
| `valkyriachats.item` | Everyone | Share the held item with `[item]` and native hover information. |
| `valkyriachats.inventory` | Everyone | Link read-only inventory snapshots using `[inv]`. |
| `valkyriachats.enderchest` | Everyone | Link read-only Enderchest snapshots using `[enderchest]`. |
| `valkyriachats.mentions` | Everyone | Use clickable online-player mentions. |
| `valkyriachats.channel` | Everyone | Use `/mchannel`. |
| `valkyriachats.admin` | OP | Access diagnostics via `/valkyriachats`. |
| `valkyriachats.*` | OP | Grant all ValkyriaChats permissions. |

## Rich chat features

ValkyriaChats keeps EssentialsXChat in charge of the normal chat format and enriches only special message fragments.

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

Players with `valkyriachats.channel` can use:

- `/mchannel auto` - let EssentialsXChat choose the normal chat scope
- `/mchannel global` - send to all online players
- `/mchannel local` - restrict recipients to the configured local radius

Default local radius: `100` blocks.

## Faction chat prefix

When ValkyriaFactions v0.2.23+ is installed, ValkyriaChats prepends the sender's faction before the normal EssentialsXChat/LuckPerms format.

Examples:

- Member: `<Faction> [Prefix] Username [Suffix]: hello world`
- CoLeader: `*<Faction> [Prefix] Username [Suffix]: hello world`
- Leader: `**<Faction> [Prefix] Username [Suffix]: hello world`
- Factionless: existing chat format remains unchanged.

The faction prefix is controlled by the `factions` section in `config.yml`.

## Diagnostics

Operators can run:

`/valkyriachats`

On a server using EssentialsXChat it should report:

`Chat bridge: EssentialsXChat`

Set `debug: true` in `plugins/ValkyriaChats/config.yml` for rich-chat logging.

## Commands

| Command | Purpose |
| --- | --- |
| `/valkyriachats` | Plugin diagnostics and internal snapshot viewer. |
| `/mchannel auto` | Use the normal chat scope. |
| `/mchannel global` | Send to all online players. |
| `/mchannel local` | Chat within the configured local radius. |
| `/mch <auto\|global\|local>` | Alias for `/mchannel`. |
