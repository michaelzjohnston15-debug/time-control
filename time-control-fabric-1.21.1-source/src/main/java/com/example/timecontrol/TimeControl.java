package com.example.timecontrol;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class TimeControl implements ModInitializer {
    public static final String MOD_ID = "timecontrol";
    public static final Item TIME_CORE = Registry.register(
        Registries.ITEM,
        Identifier.of(MOD_ID, "time_core"),
        new Item(new FabricItemSettings().maxCount(1))
    );

    @Override
    public void onInitialize() {
        // The Time Core is registered here; its crafting recipe is in data/timecontrol/recipe.
    }
}
