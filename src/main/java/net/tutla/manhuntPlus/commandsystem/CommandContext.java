package net.tutla.manhuntPlus.commandsystem;

import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.NotNull;

public class CommandContext {
    public Player player;
    public String cmd;
    public String label;
    public String[] args;
    public CommandContext(Player player, @NotNull String cmd, @NotNull String label, String @NotNull [] args){
        this.player = player;
        this.cmd = cmd;
        this.label = label;
        this.args = args;
    }
}
