package net.tutla.manhuntPlus.commandsystem.command.manhunt;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.network.chat.MutableComponent;
import net.tutla.manhuntPlus.commandsystem.CommandContext;
import net.tutla.manhuntPlus.commandsystem.CommandSection;
import net.tutla.manhuntPlus.commandsystem.TutlaCommand;
import net.tutla.manhuntPlus.util.TextUtil;

import java.util.List;

public class CommandManhuntHelp extends TutlaCommand {
    public static Component helpString;

    public CommandManhuntHelp() {
        super("help", "/manhunt help", "Show the help menu", CommandSection.NONE, null);
    }

    @Override
    public boolean run(CommandContext ctx) {
        ctx.player.sendSystemMessage(helpString);
        return true;
    }

    public static void generateHelpString(List<TutlaCommand> commands) {
        MutableComponent body = Component.empty();

        for (CommandSection section : CommandSection.values()) {
            if (section == CommandSection.NONE) continue;

            List<TutlaCommand> sectionCmds = commands.stream()
                    .filter(cmd -> cmd.getSection() == section)
                    .filter(cmd -> cmd.getHelpString() != null && cmd.getDescription() != null)
                    .toList();

            if (sectionCmds.isEmpty()) continue;

            body.append(TextUtil.parse("\n<yellow><bold>── " + section.name().charAt(0) + section.name().substring(1).toLowerCase() + " ──</bold></yellow>\n"));

            for (TutlaCommand cmd : sectionCmds) {
                body.append(generateHelpStringForCommand(cmd));
            }
        }

        MutableComponent header = Component.empty()
                .append(TextUtil.parse(
                        "<gold><bold>🧭 Manhunt+</bold></gold>\n" +
                                "<gray>A powerful manhunt plugin with compass tracking, twists & full hunt control.</gray>"
                ));

        MutableComponent footer = Component.empty()
                .append(TextUtil.parse("""

<yellow><bold>── Links ──</bold></yellow>
<click:open_url:'https://modrinth.com/plugin/manhunt+'><aqua><bold>📦 Modrinth</bold></aqua></click> <gray>|</gray> \
<click:open_url:'https://discord.tutla.net'><aqua><bold>💬 Discord</bold></aqua></click> <gray>|</gray> \
<click:open_url:'https://github.com/TutlaMC/manhunt-plus'><aqua><bold>⭐ GitHub</bold></aqua></click> <gray>|</gray> \
<click:open_url:'https://wiki.tutla.net/manhunt+'><aqua><bold>🌐 Wiki</bold></aqua></click> <gray>|</gray> \
<click:open_url:'https://donatr.ee/tutlamc'><aqua><bold>💙 Donate</bold></aqua></click>
"""));

        helpString = header.append(body).append(footer);
    }

    private static Component generateHelpStringForCommand(TutlaCommand cmd) {
        MutableComponent helpText = Component.empty()
                .append(TextUtil.parse(cmd.getHelpString()))
                .withStyle(style -> style
                        .withColor(ChatFormatting.GREEN)
                        .withClickEvent(new ClickEvent.SuggestCommand(cmd.getHelpString()))
                        .withHoverEvent(new HoverEvent.ShowText(TextUtil.parse(cmd.getDescription())))
                );

        return Component.empty()
                .append(helpText)
                .append(TextUtil.parse(" <gray>– </gray>"))
                .append(TextUtil.parse(cmd.getDescription()))
                .append(Component.literal("\n"));
    }
}
