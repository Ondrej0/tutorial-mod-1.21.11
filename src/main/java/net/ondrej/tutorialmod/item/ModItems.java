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

public class ModItems {

    // Create via Settings so we can set the registry key before constructing the Item
    public static final Item PINK_GARNET = registerItem("pink_garnet", new Item.Settings());
    public static final Item MAGIC_GARNET = registerItem("magic_garnet", new Item.Settings());

    private static Item registerItem(String name, Item.Settings settings) {
        Identifier id = Identifier.of(TutorialMod.MOD_ID, name);
        RegistryKey<Item> key = RegistryKey.of(RegistryKeys.ITEM, id);

        // IMPORTANT (1.21.2+): key must be set on settings before creating the Item
        Item item = new Item(settings.registryKey(key));

        // Register using the key
        return Registry.register(Registries.ITEM, key, item);
    }

    public static void registerModItems() {
        TutorialMod.LOGGER.info("Registering Mod Items for " + TutorialMod.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
            entries.add(PINK_GARNET);
            entries.add(MAGIC_GARNET);
        });
    }
}
