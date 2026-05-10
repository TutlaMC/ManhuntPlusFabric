package net.tutla.manhuntPlus.twist;


import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Block;

public class TwistContext {
    public Twist twist;

    public Player cause;
    public Player target;

    public Block causingBlock;
    public Entity causingEntity;

    private boolean responding;
    public void startResponding(){
        responding = true;
    }
    public boolean isResponding(){
        return responding;
    }
}
