package com.example.timecontrol;

import net.fabricmc.api.ModInitializer;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class TimeControl implements ModInitializer {
    public static final String MOD_ID = "timecontrol";

    public static Item TIME_CORE;

    @Override
    public void onInitialize() {
        TIME_CORE = Registry.register(
            Registries.ITEM,
            Identifier.of(MOD_ID, "time_core"),
            new Item(new Item.Settings().maxCount(1))
        );
    }
}
