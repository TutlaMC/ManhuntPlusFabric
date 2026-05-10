package net.tutla.manhuntPlus.commandsystem.command.manhunt;

import net.tutla.manhuntPlus.commandsystem.CommandContext;
import net.tutla.manhuntPlus.commandsystem.CommandSection;
import net.tutla.manhuntPlus.commandsystem.TutlaCommand;
import net.tutla.manhuntPlus.manhunt.Manhunt;
import net.tutla.manhuntPlus.util.ServerUtil;

public class CommandManhuntPrepare extends TutlaCommand {
    public CommandManhuntPrepare(){
        super("prepare", "/manhunt prepare", "Start when speedrunner hits a hunter", CommandSection.SETUP, null);
    }

    @Override
    public boolean run(CommandContext ctx){
        Manhunt.setWaitingForStart(true);
        ServerUtil.broadcastMessage("Manhunt will now start when speedrunner hits a hunter!");
        return true;
    }
}
