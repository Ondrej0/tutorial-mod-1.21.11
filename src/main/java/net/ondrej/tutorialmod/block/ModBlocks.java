package net.ondrej.tutorialmod.block;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import net.ondrej.tutorialmod.TutorialMod;

import java.util.function.Function;

public class ModBlocks {

    public static final Block MAGIC_GARNET_BLOCK = register(
            "magic_garnet_block",
            Block::new,
            AbstractBlock.Settings
                    .copy(Blocks.DIAMOND_BLOCK)   // ← copies hardness, resistance, tool, etc.
                    .sounds(BlockSoundGroup.METAL), // ← diamond block sounds
            true
    );

    private static Block register(
            String name,
            Function<AbstractBlock.Settings, Block> blockFactory,
            AbstractBlock.Settings settings,
            boolean shouldRegisterItem
    ) {
        // Same ID used for block + its block item
        Identifier id = Identifier.of(TutorialMod.MOD_ID, name);

        // Block registry key
        RegistryKey<Block> blockKey = RegistryKey.of(RegistryKeys.BLOCK, id);

        // 1.21.2+: use Blocks.register so the RegistryKey gets written into settings
        Block block = Blocks.register(blockKey, blockFactory, settings);

        if (shouldRegisterItem) {
            // Item registry key (same namespace/path, different registry)
            RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, id);

            // 1.21.2+: for block items, call useBlockPrefixedTranslationKey
            // (Fabric notes this affects name/model/loot key behavior)
            Items.register(
                    itemKey,
                    s -> new BlockItem(block, s.useBlockPrefixedTranslationKey()),
                    new Item.Settings()
            );
        }

        return block;
    }

    public static void initialize(){
        TutorialMod.LOGGER.info("Registering Mod Blocks for " + TutorialMod.MOD_ID);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(entries -> {
            entries.add(MAGIC_GARNET_BLOCK);
        });


    }
}
