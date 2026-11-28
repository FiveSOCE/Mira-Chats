# MiraChats

Rich chat enhancements for the Mira ecosystem.

The sections below cover version-specific downloads, dependencies, commands, permissions and plugin features for the Mira server ecosystem.

## Downloads and compatibility

| Server target | Java | Final JAR name | Download |
| --- | --- | --- | --- |
| **Paper 1.18.2** | 17 | `MiraChats_1.18.2.jar` | [Download 1.18.2 JAR](https://github.com/FiveSOCE/Mira-Chats/releases/download/dev-1.18.2/MiraChats_1.18.2.jar) |
| **Paper 1.21.11–26.2** | Java 21 baseline; Paper 26.2 may require Java 25 | Not published | [Check releases](https://github.com/FiveSOCE/Mira-Chats/releases) |

Install only one versioned JAR. A successful compilation is not a guarantee of in-game feature compatibility.

[Legacy source](https://github.com/FiveSOCE/Mira-Chats/tree/compat/1.18.2) · [Modern source](https://github.com/FiveSOCE/Mira-Chats) · [All releases](https://github.com/FiveSOCE/Mira-Chats/releases)

## Download

**Latest compatibility release: v0.3.2**

[**Download MiraChats-0.3.2.jar**](https://github.com/FiveSOCE/Mira-Chats/releases/download/v0.3.2/MiraChats-0.3.2.jar)

[View all releases](https://github.com/FiveSOCE/Mira-Chats/releases)

# Mira-Chats

Rich chat enhancements for the Mira Minecraft plugin ecosystem.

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

## Compatibility

- Paper 1.21.x / Java 21
- EssentialsX / EssentialsXChat
- LuckPerms
- Vault / VaultUnlocked
- PlaceholderAPI
- MiraTags
- MiraCore

## Permissions

- `mirachats.item`
- `mirachats.inventory`
- `mirachats.enderchest`
- `mirachats.mentions`
- `mirachats.channel`
- `mirachats.admin`
- `mirachats.*`

## Diagnostics

Operators can run:

`/mirachats`

On a server using EssentialsXChat it should report:

`Chat bridge: EssentialsXChat`

Set `debug: true` in `plugins/MiraChats/config.yml` for rich-chat logging.

## Dependencies and installation

- **Required:** No mandatory plugin dependencies declared; matching Paper version and Java runtime.
- **Optional integrations:** None declared.
- Back up plugin data, remove old JARs, and restart after installing the appropriate release.

## Commands

| Command | Purpose |
| --- | --- |
| `/mirachats` | MiraChats diagnostics and internal snapshot viewer. |
| `/mchannel` | Select MiraChats chat channel mode. |
