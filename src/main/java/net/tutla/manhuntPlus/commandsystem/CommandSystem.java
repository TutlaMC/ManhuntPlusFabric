package net.tutla.manhuntPlus.commandsystem;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.server.level.ServerPlayer;
import net.tutla.manhuntPlus.commandsystem.command.*;
import net.tutla.manhuntPlus.commandsystem.command.manhunt.CommandManhuntHelp;
import net.tutla.manhuntPlus.lootpool.LootPoolManager;
import net.tutla.manhuntPlus.manhunt.ManhuntContext;
import net.tutla.manhuntPlus.twist.TwistAction;
import net.tutla.manhuntPlus.twist.TwistRegister;
import net.tutla.manhuntPlus.twist.TwistTrigger;
import net.tutla.manhuntPlus.ManhuntPlus;
import net.tutla.manhuntPlus.util.ServerUtil;

import java.util.*;

public class CommandSystem {
    private final CommandManhunt manhuntCommand = new CommandManhunt();
    private final CommandTwist twistCommand = new CommandTwist();
    private final CommandLootPool lootpoolCommand = new CommandLootPool();
    private final List<TutlaCommand> commands = List.of(
            new CompassCommand(),
            manhuntCommand,
            twistCommand,
            new SurroundCommand(),
            lootpoolCommand
    );

    public void initialise() {
        List<TutlaCommand> toPut = new ArrayList<>(manhuntCommand.getSubcommands());
        toPut.addAll(twistCommand.getSubcommands());
        toPut.addAll(lootpoolCommand.getSubcommands());
        toPut.addAll(commands);
        CommandManhuntHelp.generateHelpString(toPut);

        CommandRegistrationCallback.EVENT.register(this::registerCommands);
    }

    private void registerCommands(CommandDispatcher<CommandSourceStack> dispatcher,
                                  net.minecraft.commands.CommandBuildContext ctx,
                                  Commands.CommandSelection env) {
        for (TutlaCommand command : commands) {
            dispatcher.register(
                    Commands.literal(command.name())
                            .then(
                                    Commands.argument("args", StringArgumentType.greedyString())
                                            .suggests((context, builder) -> {
                                                ServerPlayer player = context.getSource().getPlayer();
                                                if (player == null) return builder.buildFuture();

                                                String[] args = getArgs(context.getArgument("args", String.class));
                                                CommandContext cmdCtx = new CommandContext(player, command.name(), command.name(), args);
                                                List<String> suggestions = tabComplete(cmdCtx);
                                                suggestions.forEach(builder::suggest);
                                                return builder.buildFuture();
                                            })
                                            .executes(context -> {
                                                ServerPlayer player = context.getSource().getPlayer();
                                                if (player == null) return 0;
                                                String[] args = getArgs(context.getArgument("args", String.class));
                                                CommandContext cmdCtx = new CommandContext(player, command.name(), command.name(), args);
                                                execute(cmdCtx);
                                                return 1;
                                            })
                            )
                            .executes(context -> {
                                // no args
                                ServerPlayer player = context.getSource().getPlayer();
                                if (player == null) return 0;
                                CommandContext cmdCtx = new CommandContext(player, command.name(), command.name(), new String[]{});
                                execute(cmdCtx);
                                return 1;
                            })
            );
        }
    }

    private String[] getArgs(String raw) {
        if (raw == null || raw.isBlank()) return new String[]{};
        return raw.split(" ");
    }

    public boolean execute(CommandContext cmdParams) {
        for (TutlaCommand command : commands) {
            if (cmdParams.cmd.equalsIgnoreCase(command.name())) {
                if (!command.run(cmdParams)) {
                    command.help(cmdParams.player);
                }
            }
        }
        return false;
    }

    public List<String> tabComplete(CommandContext ctx) {
        if (ctx.args.length > 0) {
            for (TutlaCommand command : commands) {
                if (command.name().equalsIgnoreCase(ctx.cmd)) {
                    int cidx = 0;
                    CommandTabAutoComplete complete = getAutoComplete(command.autocomplete, ctx, cidx);
                    if (complete != null) {
                        return generateAutoComplete(complete, ctx.args[ctx.args.length - 1]);
                    }
                    return Collections.emptyList();
                }
            }
        }
        return Collections.emptyList();
    }

    public CommandTabAutoComplete getAutoComplete(CommandTabAutoComplete complete, CommandContext ctx, int cidx) {
        if (cidx == ctx.args.length - 1) return complete;

        if (complete.childAutoCompletes != null) {
            for (CommandTabAutoComplete child : complete.childAutoCompletes) {
                if (child == null) continue;
                if (child.name == null || child.name.equalsIgnoreCase(ctx.args[cidx])) {
                    return getAutoComplete(child, ctx, cidx + 1);
                }
            }
        }

        if (complete.value != null && !complete.value.equals("<values>")) {
            return getAutoComplete(complete, ctx, cidx + 1);
        }

        return null;
    }

    public List<String> generateAutoComplete(CommandTabAutoComplete autocomplete, String arg) {
        if (autocomplete.value == null || autocomplete.value.isBlank()) return Collections.emptyList();

        switch (autocomplete.value) {
            case "<values>" -> {
                return autocomplete.values.stream()
                        .filter(s -> s.startsWith(arg.toLowerCase()))
                        .toList();
            }
            case "<enum>" -> {
                return Arrays.stream(autocomplete.enum_.getEnumConstants())
                        .map(Enum::name)
                        .filter(name -> name.toLowerCase().startsWith(arg.toLowerCase()))
                        .toList();
            }
            case "<player>" -> {
                return ServerUtil.getOnlinePlayers().stream()
                        .map((p)->{return p.getName().toString();})
                        .filter(name -> name.toLowerCase().startsWith(arg.toLowerCase()))
                        .toList();
            }
            case "<speedrunner>" -> {
                return ManhuntContext.getSpeedrunners().stream()
                        .map(ServerUtil::getPlayer)
                        .filter(Objects::nonNull)
                        .map((p)->{return p.getName().toString();})
                        .filter(name -> name.toLowerCase().startsWith(arg.toLowerCase()))
                        .toList();
            }
            case "<hunter>" -> {
                return ManhuntContext.getHunters().stream()
                        .map(ServerUtil::getPlayer)
                        .filter(Objects::nonNull)
                        .map((p)->{return p.getName().toString();})
                        .filter(name -> name.toLowerCase().startsWith(arg.toLowerCase()))
                        .toList();
            }
            case "<playingspeedrunner>" -> {
                return ManhuntContext.getPlayingSpeedrunners().stream()
                        .map(ServerUtil::getPlayer)
                        .filter(Objects::nonNull)
                        .map((p)->{return p.getName().toString();})
                        .filter(name -> name.toLowerCase().startsWith(arg.toLowerCase()))
                        .toList();
            }
            case "<twist>" -> {
                return TwistRegister.searchTwists(arg);
            }
            case "<twistaction>" -> {
                return Arrays.stream(TwistAction.values())
                        .map(TwistAction::name)
                        .filter(name -> name.toLowerCase().startsWith(arg.toLowerCase()))
                        .toList();
            }
            case "<twisttrigger>" -> {
                return Arrays.stream(TwistTrigger.values())
                        .map(TwistTrigger::name)
                        .filter(name -> name.toLowerCase().startsWith(arg.toLowerCase()))
                        .toList();
            }
            case "<lootpool>" -> {
                return LootPoolManager.getAllNames().stream()
                        .filter(name -> name.toLowerCase().startsWith(arg.toLowerCase()))
                        .toList();
            }
            case "<tier>" -> {
                return LootPoolManager.getUninitialisedLootPool()
                        .getAllTierNames().stream()
                        .filter(name -> name.toLowerCase().startsWith(arg.toLowerCase()))
                        .toList();
            }
            default -> {return Collections.emptyList();}
        }
    }
}
