package com.mira.chats.service;

import com.mira.chats.MiraChats;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextReplacementConfig;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.Locale;
import java.util.regex.Pattern;

public final class ItemLinkService {

    private static final String MESSAGE_MARKER = "\u0000MIRACHATS_MESSAGE\u0000";
    private static final LegacyComponentSerializer LEGACY = LegacyComponentSerializer.legacySection();
    private static final PlainTextComponentSerializer PLAIN = PlainTextComponentSerializer.plainText();

    private final MiraChats plugin;

    public ItemLinkService(MiraChats plugin) {
        this.plugin = plugin;
    }

    public boolean containsPlaceholder(Component message) {
        return containsItemPlaceholder(PLAIN.serialize(message));
    }

    public boolean containsPlaceholder(String message) {
        return containsItemPlaceholder(message);
    }

    public boolean containsItemPlaceholder(String message) {
        return containsConfigured(message, "item-link.placeholder", "[item]", "item-link.case-sensitive");
    }

    public boolean containsInventoryPlaceholder(String message) {
        return containsConfigured(message, "inventory-link.placeholder", "[inv]", "inventory-link.case-sensitive");
    }

    public boolean containsEnderChestPlaceholder(String message) {
        return containsConfigured(message, "enderchest-link.placeholder", "[enderchest]", "enderchest-link.case-sensitive");
    }

    public boolean containsMention(String message) {
        if (!plugin.getConfig().getBoolean("mentions.enabled", true)) {
            return false;
        }

        for (Player online : plugin.getServer().getOnlinePlayers()) {
            if (mentionPattern(online.getName()).matcher(message).find()) {
                return true;
            }
        }
        return false;
    }

    public Component renderEssentialsLine(
            String essentialsFormat,
            Player player,
            Component richMessage
    ) {
        String formattedTemplate;

        try {
            formattedTemplate = String.format(
                    essentialsFormat,
                    player.getDisplayName(),
                    MESSAGE_MARKER
            );
        } catch (RuntimeException ex) {
            plugin.getLogger().warning(
                    "Could not parse Essentials chat format; using safe fallback: " + ex.getMessage()
            );
            formattedTemplate = player.getDisplayName() + ": " + MESSAGE_MARKER;
        }

        int markerIndex = formattedTemplate.indexOf(MESSAGE_MARKER);
        if (markerIndex < 0) {
            return LEGACY.deserialize(formattedTemplate)
                    .append(Component.space())
                    .append(richMessage);
        }

        String prefix = formattedTemplate.substring(0, markerIndex);
        String suffix = formattedTemplate.substring(markerIndex + MESSAGE_MARKER.length());

        return LEGACY.deserialize(prefix)
                .append(richMessage)
                .append(LEGACY.deserialize(suffix));
    }

    public Component enrichMessage(
            String message,
            Player sender,
            ItemStack item,
            String inventoryToken,
            String enderChestToken
    ) {
        Component result = LEGACY.deserialize(message);

        if (item != null && containsItemPlaceholder(message)) {
            result = replace(result, placeholderPattern(
                    "item-link.placeholder",
                    "[item]",
                    "item-link.case-sensitive"
            ), createItemLink(item));
        }

        if (inventoryToken != null && containsInventoryPlaceholder(message)) {
            result = replace(result, placeholderPattern(
                    "inventory-link.placeholder",
                    "[inv]",
                    "inventory-link.case-sensitive"
            ), createInventoryLink(sender, inventoryToken));
        }

        if (enderChestToken != null && containsEnderChestPlaceholder(message)) {
            result = replace(result, placeholderPattern(
                    "enderchest-link.placeholder",
                    "[enderchest]",
                    "enderchest-link.case-sensitive"
            ), createEnderChestLink(sender, enderChestToken));
        }

        if (plugin.getConfig().getBoolean("mentions.enabled", true)) {
            result = replaceMentions(result);
        }

        return result;
    }

    public Component replacePlaceholders(Component message, ItemStack item) {
        return replace(message, placeholderPattern(
                "item-link.placeholder",
                "[item]",
                "item-link.case-sensitive"
        ), createItemLink(item));
    }

    private Component replace(Component source, Pattern pattern, Component replacement) {
        return source.replaceText(TextReplacementConfig.builder()
                .match(pattern)
                .replacement(replacement)
                .build());
    }

    private Component replaceMentions(Component source) {
        Component result = source;

        for (Player online : plugin.getServer().getOnlinePlayers()) {
            String name = online.getName();
            Component mention = Component.text("@" + name)
                    .hoverEvent(HoverEvent.showText(Component.text(
                            "Click to message " + name,
                            NamedTextColor.GRAY
                    )))
                    .clickEvent(ClickEvent.suggestCommand("/msg " + name + " "));

            result = replace(result, mentionPattern(name), mention);
        }

        return result;
    }

    private Component createItemLink(ItemStack item) {
        Component itemName = resolveItemName(item);

        return Component.text("[", NamedTextColor.WHITE)
                .append(itemName)
                .append(Component.text("]", NamedTextColor.WHITE))
                .hoverEvent(item.asHoverEvent());
    }

    private Component createInventoryLink(Player sender, String token) {
        return displayName(sender)
                .append(Component.text("'s ", NamedTextColor.WHITE))
                .append(Component.text("[", NamedTextColor.WHITE))
                .append(Component.text("Inventory", NamedTextColor.YELLOW))
                .append(Component.text("]", NamedTextColor.WHITE))
                .hoverEvent(HoverEvent.showText(Component.text(
                        "Click to view inventory snapshot",
                        NamedTextColor.GRAY
                )))
                .clickEvent(ClickEvent.runCommand("/valkyriachats viewinv " + token));
    }

    private Component createEnderChestLink(Player sender, String token) {
        return displayName(sender)
                .append(Component.text("'s ", NamedTextColor.WHITE))
                .append(Component.text("[", NamedTextColor.WHITE))
                .append(Component.text("Enderchest", NamedTextColor.GOLD))
                .append(Component.text("]", NamedTextColor.WHITE))
                .hoverEvent(HoverEvent.showText(Component.text(
                        "Click to view ender chest snapshot",
                        NamedTextColor.GRAY
                )))
                .clickEvent(ClickEvent.runCommand("/valkyriachats viewec " + token));
    }

    private Component displayName(Player player) {
        return LEGACY.deserialize(player.getDisplayName());
    }

    private Component resolveItemName(ItemStack item) {
        ItemMeta meta = item.getItemMeta();
        if (meta != null && meta.hasDisplayName() && meta.displayName() != null) {
            return meta.displayName();
        }

        String readable = item.getType().name()
                .toLowerCase(Locale.ROOT)
                .replace('_', ' ');

        StringBuilder title = new StringBuilder(readable.length());
        boolean upper = true;
        for (char c : readable.toCharArray()) {
            if (upper && Character.isLetter(c)) {
                title.append(Character.toUpperCase(c));
                upper = false;
            } else {
                title.append(c);
            }
            if (c == ' ') {
                upper = true;
            }
        }

        return Component.text(title.toString());
    }

    private Pattern mentionPattern(String name) {
        return Pattern.compile(
                "(?i)(?<![A-Za-z0-9_])@" + Pattern.quote(name) + "(?![A-Za-z0-9_])"
        );
    }

    private Pattern placeholderPattern(String key, String fallback, String caseKey) {
        int flags = plugin.getConfig().getBoolean(caseKey, false) ? 0 : Pattern.CASE_INSENSITIVE;
        return Pattern.compile(Pattern.quote(configured(key, fallback)), flags);
    }

    private boolean containsConfigured(String message, String key, String fallback, String caseKey) {
        String placeholder = configured(key, fallback);
        if (plugin.getConfig().getBoolean(caseKey, false)) {
            return message.contains(placeholder);
        }
        return message.toLowerCase(Locale.ROOT).contains(placeholder.toLowerCase(Locale.ROOT));
    }

    private String configured(String key, String fallback) {
        String value = plugin.getConfig().getString(key, fallback);
        return value == null || value.isBlank() ? fallback : value;
    }
}
