package com.example.timecontrol;

import net.fabricmc.api.ModInitializer;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;

public class TimeControl implements ModInitializer {
    public static final String MOD_ID = "timecontrol";

    public static final Item TIME_CORE = Registry.register(
        Registries.ITEM,
        Identifier.of(MOD_ID, "time_core"),
        new Item(new Item.Settings().registryKey(
            RegistryKey.of(RegistryKeys.ITEM, Identifier.of(MOD_ID, "time_core"))
        ).maxCount(1))
    );

    @Override
    public void onInitialize() {
    }
}
