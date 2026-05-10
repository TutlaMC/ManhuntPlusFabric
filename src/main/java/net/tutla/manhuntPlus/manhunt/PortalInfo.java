package net.tutla.manhuntPlus.manhunt;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;

public class PortalInfo {
    public TrackingPos netherToOverworldPortal;
    public TrackingPos overworldToNetherPortal;
    public TrackingPos overworldToEndPortal;
    public TrackingPos endToOverworldPortal;

    public record TrackingPos(ResourceKey<Level> dimension, BlockPos pos) {}
}