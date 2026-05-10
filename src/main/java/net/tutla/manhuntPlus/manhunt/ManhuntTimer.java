package net.tutla.manhuntPlus.manhunt;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.MinecraftServer;
import net.tutla.manhuntPlus.ManhuntPlus;
import net.tutla.manhuntPlus.util.ServerUtil;
import net.tutla.manhuntPlus.util.TextUtil;

public class ManhuntTimer {
    private static int timer = 0;
    private static boolean running = false;
    private static int tickAccumulator = 0;
    public static int countdownLimitMinutes = 0;

    public static void register() {
        ServerTickEvents.END_SERVER_TICK.register(ManhuntTimer::onTick);
    }

    private static void onTick(MinecraftServer server) {
        if (!running) return;

        tickAccumulator++;
        if (tickAccumulator < 20) return; // only run once per second
        tickAccumulator = 0;

        timer++;

        int broadcastEvery = ManhuntPlus.config.getInt("broadcast-time-every", 60);
        boolean broadcastTime = ManhuntPlus.config.getBoolean("broadcast-time", true);

        if (broadcastTime && timer % broadcastEvery == 0) {
            server.getPlayerList().broadcastSystemMessage(
                    TextUtil.parse("<yellow>Manhunt Timer: " + (timer / 60) + " minute(s)"),
                    false
            );
        }

        if (countdownLimitMinutes > 0 && timer >= countdownLimitMinutes * 60) {
            server.getPlayerList().broadcastSystemMessage(
                    TextUtil.parse("<red>Time's up! Speedrunners failed to win in " + countdownLimitMinutes + " minutes."),
                    false
            );
            stopTimer();
        }
    }

    public static void startTimer() {
        if (running) return;
        timer = 0;
        tickAccumulator = 0;
        running = true;
    }

    public static void stopTimer() {
        if (!running) return;
        running = false;
        ServerUtil.server.getPlayerList().broadcastSystemMessage(
                TextUtil.parse("<red>Manhunt stopped at " + (timer / 60) + " minute(s)."),
                false
        );
    }

    public static boolean isRunning() { return running; }
    public static int getTimer() { return timer; }
    public static int getCountdownLimitMinutes() { return countdownLimitMinutes; }
    public static void setCountdownLimitMinutes(int mins) { countdownLimitMinutes = mins; }
}