package com.example.examplemod.menu;

import com.example.examplemod.ExampleMod;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;

import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModMenuTypes {

    public static final DeferredRegister<MenuType<?>> MENU_TYPES =
            DeferredRegister.create(
                    Registries.MENU,
                    ExampleMod.MODID
            );

    public static final DeferredHolder<
            MenuType<?>,
            MenuType<AlchemyTableMenu>
            > ALCHEMY_TABLE_MENU =
            MENU_TYPES.register(
                    "alchemy_table",
                    () -> new MenuType<>(
                            AlchemyTableMenu::new,
                            FeatureFlags.DEFAULT_FLAGS
                    )
            );

    private ModMenuTypes() {
    }
}
