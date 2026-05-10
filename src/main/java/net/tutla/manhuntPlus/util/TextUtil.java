package net.tutla.manhuntPlus.util;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.*;
import net.minecraft.network.chat.ClickEvent;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


// yes it fully ai generated. im not superman. im not gonna program a whole ass text serializer
public class TextUtil {

    // Matches tags like <red>, </red>, <click:open_url:https://...>, <hover:show_text:Hello>, <color:#ff0000>
    private static final Pattern TAG_PATTERN = Pattern.compile(
            "<(/)?(click|hover|color|insertion|[a-zA-Z_]+)(?::([^>]*))?>",
            Pattern.CASE_INSENSITIVE
    );

    public static Component parse(String input) {
        MutableComponent root = Component.literal("");
        List<Style> styleStack = new ArrayList<>();
        styleStack.add(Style.EMPTY);

        int lastEnd = 0;
        Matcher matcher = TAG_PATTERN.matcher(input);

        while (matcher.find()) {
            String before = input.substring(lastEnd, matcher.start());
            if (!before.isEmpty()) {
                root.append(Component.literal(before).withStyle(currentStyle(styleStack)));
            }

            boolean isClosing = "/".equals(matcher.group(1));
            String tag = matcher.group(2).toLowerCase();
            String args = matcher.group(3); // everything after the first colon

            if (isClosing || tag.equals("reset")) {
                if (tag.equals("reset")) {
                    styleStack.clear();
                    styleStack.add(Style.EMPTY);
                } else if (styleStack.size() > 1) {
                    styleStack.removeLast();
                }
            } else {
                Style newStyle = applyTag(tag, args, currentStyle(styleStack));
                styleStack.add(newStyle);
            }

            lastEnd = matcher.end();
        }

        String remaining = input.substring(lastEnd);
        if (!remaining.isEmpty()) {
            root.append(Component.literal(remaining).withStyle(currentStyle(styleStack)));
        }

        return root;
    }

    private static Style currentStyle(List<Style> stack) {
        return stack.getLast();
    }

    private static Style applyTag(String tag, String args, Style current) {
        return switch (tag) {
            // ── Colors ───────────────────────────────────────────────
            case "black"                  -> current.withColor(ChatFormatting.BLACK);
            case "dark_blue"              -> current.withColor(ChatFormatting.DARK_BLUE);
            case "dark_green"             -> current.withColor(ChatFormatting.DARK_GREEN);
            case "dark_aqua"              -> current.withColor(ChatFormatting.DARK_AQUA);
            case "dark_red"               -> current.withColor(ChatFormatting.DARK_RED);
            case "dark_purple"            -> current.withColor(ChatFormatting.DARK_PURPLE);
            case "gold"                   -> current.withColor(ChatFormatting.GOLD);
            case "gray", "grey"           -> current.withColor(ChatFormatting.GRAY);
            case "dark_gray", "dark_grey" -> current.withColor(ChatFormatting.DARK_GRAY);
            case "blue"                   -> current.withColor(ChatFormatting.BLUE);
            case "green"                  -> current.withColor(ChatFormatting.GREEN);
            case "aqua", "cyan"           -> current.withColor(ChatFormatting.AQUA);
            case "red"                    -> current.withColor(ChatFormatting.RED);
            case "light_purple", "pink"   -> current.withColor(ChatFormatting.LIGHT_PURPLE);
            case "yellow"                 -> current.withColor(ChatFormatting.YELLOW);
            case "white"                  -> current.withColor(ChatFormatting.WHITE);

            // Hex color: <color:#ff00cc>
            case "color" -> {
                if (args != null && args.startsWith("#")) {
                    try {
                        int rgb = Integer.parseInt(args.substring(1), 16);
                        yield current.withColor(TextColor.fromRgb(rgb));
                    } catch (NumberFormatException e) {
                        yield current;
                    }
                }
                yield current;
            }

            // ── Formatting ───────────────────────────────────────────
            case "bold", "b"                        -> current.withBold(true);
            case "italic", "i", "em"               -> current.withItalic(true);
            case "underline", "underlined", "u"    -> current.withUnderlined(true);
            case "strikethrough", "st"             -> current.withStrikethrough(true);
            case "obfuscated", "obfuscate", "magic" -> current.withObfuscated(true);

            // ── Click events: <click:action:value> ───────────────────
            // <click:open_url:https://example.com>
            // <click:run_command:/give @s diamond>
            // <click:suggest_command:/tp >
            // <click:copy_to_clipboard:some text>
            case "click" -> {
                if (args == null) yield current;
                int colonIdx = args.indexOf(':');
                if (colonIdx < 0) yield current;
                String action = args.substring(0, colonIdx).toLowerCase();
                String value  = args.substring(colonIdx + 1);

                // Strip surrounding quotes if present: 'value' or "value"
                if ((value.startsWith("'") && value.endsWith("'")) ||
                        (value.startsWith("\"") && value.endsWith("\""))) {
                    value = value.substring(1, value.length() - 1);
                }

                ClickEvent event = switch (action) {
                    case "open_url"          -> new ClickEvent.OpenUrl(URI.create(value));
                    case "run_command"       -> new ClickEvent.RunCommand(value);
                    case "suggest_command"   -> new ClickEvent.SuggestCommand(value);
                    case "copy_to_clipboard" -> new ClickEvent.CopyToClipboard(value);
                    default -> null;
                };
                yield event != null ? current.withClickEvent(event) : current;
            }

            // ── Hover events: <hover:action:text> ────────────────────
            // <hover:show_text:This is a tooltip>
            case "hover" -> {
                if (args == null) yield current;
                int colonIdx = args.indexOf(':');
                if (colonIdx < 0) yield current;
                String action  = args.substring(0, colonIdx).toLowerCase();
                String value   = args.substring(colonIdx + 1);
                if (action.equals("show_text")) {
                    HoverEvent hoverEvent = new HoverEvent.ShowText(Component.literal(value));
                    yield current.withHoverEvent(hoverEvent);
                }
                yield current;
            }

            // ── Insertion: <insertion:some text> (shift+click to insert) ──
            case "insertion" -> args != null ? current.withInsertion(args) : current;

            // ── Reset ─────────────────────────────────────────────────
            case "reset" -> Style.EMPTY;

            default -> current;
        };
    }
}