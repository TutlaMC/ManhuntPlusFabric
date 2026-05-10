package net.tutla.manhuntPlus.lootpool;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.tutla.manhuntPlus.commandsystem.CommandContext;
import net.tutla.manhuntPlus.commandsystem.CommandSection;
import net.tutla.manhuntPlus.commandsystem.CommandTabAutoComplete;
import net.tutla.manhuntPlus.commandsystem.TutlaCommand;
import net.tutla.manhuntPlus.commandsystem.command.lootpool.LootPoolCommandUtil;
import net.tutla.manhuntPlus.lootpool.LootPool;
import net.tutla.manhuntPlus.lootpool.LootPoolManager;
import net.tutla.manhuntPlus.util.TextUtil;

import java.util.List;
import java.util.Optional;

public class CommandLootPoolPool extends TutlaCommand {
    private static final String usage = "/lootpool pool <add|remove|list> <add:item> <add:number> <add:weight> <remove:index>";

    public CommandLootPoolPool() {
        super("pool", usage, "Add/remove/list items in a lootpool", CommandSection.LOOTPOOL,
                new CommandTabAutoComplete("pool", List.of(
                        new CommandTabAutoComplete("add", List.of(), "<enum>").setValues(
                                BuiltInRegistries.ITEM.keySet().stream()
                                        .map(Identifier::getPath)
                                        .toList()
                        ),
                        new CommandTabAutoComplete("remove", null, ""),
                        new CommandTabAutoComplete("list", null, "")
                ), "<values>")
                        .setValues(List.of("add", "remove", "list"))
        );
    }

    @Override
    public boolean run(CommandContext ctx) {
        if (LootPoolCommandUtil.existsUninitialisedTier(ctx)) return true;
        if (ctx.args.length >= 2) {
            String sub = ctx.args[1].toLowerCase();
            switch (sub) {
                case "add" -> {
                    if (ctx.args.length == 5) {
                        Identifier id = Identifier.fromNamespaceAndPath("minecraft", ctx.args[2]);
                        Optional<Item> itemOpt = BuiltInRegistries.ITEM.getOptional(id);

                        if (itemOpt.isEmpty()) {
                            ctx.player.sendSystemMessage(TextUtil.parse("<red>Invalid item!"));
                            return true;
                        }

                        int stackNumber;
                        int weight;
                        try {
                            stackNumber = Integer.parseInt(ctx.args[3]);
                            weight = Integer.parseInt(ctx.args[4]);
                        } catch (NumberFormatException e) {
                            ctx.player.sendSystemMessage(TextUtil.parse("<red>Invalid Number!"));
                            return true;
                        }

                        if (stackNumber < 1) {
                            ctx.player.sendSystemMessage(TextUtil.parse("<red>Item stack should be more than 0!"));
                            return true;
                        }

                        LootPoolManager.getUninitialisedLootPool()
                                .getUninitialisedTier()
                                .getLootpool()
                                .addLoot(new ItemStack(itemOpt.get(), stackNumber), weight);
                        ctx.player.sendSystemMessage(TextUtil.parse("<green>Added item stack to lootpool!"));
                    } else {
                        ctx.player.sendSystemMessage(TextUtil.parse("<red>Invalid usage, correct: /lootpool pool add <NAME OF ITEM> <HOW MANY YOU WANT> <THE CHANCE OF GETTING IT, BIGGER = HIGHER CHANCE>"));
                    }
                    return true;
                }
                case "remove" -> {
                    if (ctx.args.length == 3) {
                        int index;
                        try {
                            index = Integer.parseInt(ctx.args[2]);
                        } catch (NumberFormatException e) {
                            ctx.player.sendSystemMessage(TextUtil.parse("<red>Invalid Number!"));
                            return true;
                        }
                        List<LootPool.LootEntry> entries = LootPoolManager.getUninitialisedLootPool()
                                .getUninitialisedTier()
                                .getLootpool()
                                .getEntries();
                        if (index > entries.size() - 1 || index < 0) {
                            ctx.player.sendSystemMessage(TextUtil.parse("<red>Invalid index!"));
                            return true;
                        }
                        LootPool.LootEntry removed = entries.remove(index);
                        ctx.player.sendSystemMessage(TextUtil.parse(
                                "<green>Removed: <cyan>" + removed.item.getItem()
                        ));
                    } else {
                        ctx.player.sendSystemMessage(TextUtil.parse("<red>Invalid Usage, correct: /lootpool pool remove <NUMBER OF WHICH ONE YOU WANT TO REMOVE, IF YOU DON'T KNOW DO /lootpool pool list>"));
                    }
                    return true;
                }
                case "list" -> {
                    StringBuilder builder = new StringBuilder();
                    builder.append("<yellow><bold>");
                    builder.append("Lootpool items");
                    builder.append("</reset></yellow>\n");
                    var entries = LootPoolManager
                            .getUninitialisedLootPool()
                            .getUninitialisedTier()
                            .getLootpool()
                            .getEntries();
                    int e = 0;
                    for (LootPool.LootEntry lootEntry : entries) {
                        builder.append(" <gray>[")
                                .append(e)
                                .append("] ")
                                .append(lootEntry.item.getCount())
                                .append("x </gray><cyan>")
                                .append(lootEntry.item.getItem())
                                .append("<reset> Weight: ")
                                .append(lootEntry.weight)
                                .append("\n");
                        e++;
                    }
                    ctx.player.sendSystemMessage(TextUtil.parse(builder.toString()));
                    return true;
                }
            }
        }
        return false;
    }
}