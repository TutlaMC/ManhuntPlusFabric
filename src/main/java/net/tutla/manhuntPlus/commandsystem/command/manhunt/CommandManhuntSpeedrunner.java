package net.tutla.manhuntPlus.commandsystem.command.manhunt;

import net.minecraft.world.entity.player.Player;
import net.tutla.manhuntPlus.commandsystem.CommandContext;
import net.tutla.manhuntPlus.commandsystem.CommandSection;
import net.tutla.manhuntPlus.commandsystem.CommandTabAutoComplete;
import net.tutla.manhuntPlus.commandsystem.TutlaCommand;
import net.tutla.manhuntPlus.manhunt.ManhuntContext;
import net.tutla.manhuntPlus.util.ServerUtil;
import net.tutla.manhuntPlus.util.TextUtil;
import net.tutla.manhuntPlus.util.TutlaUtil;

import java.util.List;
public class CommandManhuntSpeedrunner extends TutlaCommand {
    public CommandManhuntSpeedrunner(){
        super("speedrunner", "/manhunt speedrunner add|remove <player>","Add/remove a speedrunner", CommandSection.SETUP,
                new CommandTabAutoComplete("speedrunner", List.of(
                        new CommandTabAutoComplete("add", null, "<player>"),
                        new CommandTabAutoComplete("remove", null, "<speedrunner>")
                ), "<values>")
                        .setValues(List.of("add", "remove"))
        );
    }

    @Override
    public boolean run(CommandContext ctx) {
        if (ctx.args.length == 3){
            if (ctx.args[1].equalsIgnoreCase("add")){
                Player target = ServerUtil.getPlayer(ctx.args[2]);
                if (TutlaUtil.isTargetValid(target)) {
                    if (ManhuntContext.getHunters().contains(target.getUUID())) {
                        ctx.player.sendSystemMessage(TextUtil.parse("§cPlayer is a hunter!"));
                        return true;
                    }
                    if (!ManhuntContext.getSpeedrunners().contains(target.getUUID())){
                        ManhuntContext.addSpeedrunner(target);
                        ServerUtil.broadcastMessage("§a"+target.getName() + " is now a speedrunner!");
                    } else {
                        ctx.player.sendSystemMessage(TextUtil.parse("§cPlayer is already a speedrunner!"));
                    }

                } else {
                    ctx.player.sendSystemMessage(TextUtil.parse("§cPlayer not found or not online."));
                }
                return true;
            } else if (ctx.args[1].equalsIgnoreCase("remove")){
                Player target = ServerUtil.getPlayer(ctx.args[2]);
                if (TutlaUtil.isTargetValid(target)) {
                    if (ManhuntContext.getSpeedrunners().contains(target.getUUID())){
                        ManhuntContext.removeSpeedrunner(target);
                        ServerUtil.broadcastMessage("§a"+target.getName() + " is no longer a speedrunner!");
                    } else {
                        ctx.player.sendSystemMessage(TextUtil.parse("§cPlayer is not a speedrunner!"));
                    }
                } else {
                    ctx.player.sendSystemMessage(TextUtil.parse("§cPlayer not found or not online."));
                }
                return true;
            }
        }

        return false;
    }
}
