package net.ondrej.tutorialmod.item;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.ondrej.tutorialmod.TutorialMod;

import java.util.function.Function;

public class ModItems {

    // Ingredients
    public static final Item PINK_GARNET =
            registerItem("pink_garnet", settings -> new Item(settings));

    public static final Item MAGIC_GARNET =
            registerItem("magic_garnet", settings -> new Item(settings));

    // Wand (custom class!)
    public static final Item MAGIC_GARNET_WAND =
            registerItem("magic_garnet_wand", LightningWand::new);

    private static Item registerItem(String name, Function<Item.Settings, Item> factory) {
        Identifier id = Identifier.of(TutorialMod.MOD_ID, name);
        RegistryKey<Item> key = RegistryKey.of(RegistryKeys.ITEM, id);

        // IMPORTANT (1.21.2+): the key must be set on settings before constructing the item
        Item.Settings settings = new Item.Settings().registryKey(key);

        Item item = factory.apply(settings);

        return Registry.register(Registries.ITEM, key, item);
    }

    public static void registerModItems() {
        TutorialMod.LOGGER.info("Registering Mod Items for " + TutorialMod.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
            entries.add(PINK_GARNET);
            entries.add(MAGIC_GARNET);
        });

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(entries -> {
            entries.add(MAGIC_GARNET_WAND);
        });
    }
}
