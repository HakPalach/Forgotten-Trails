package com.hakpalach.forgottentrails.registry;

import com.hakpalach.forgottentrails.ForgottenTrails;
import com.hakpalach.forgottentrails.item.WayfinderItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, ForgottenTrails.MOD_ID);

    public static final RegistryObject<Item> WAYFINDER =
            ITEMS.register("wayfinder", () -> new WayfinderItem(new Item.Properties().stacksTo(1).durability(48)));

    private ModItems() {}
}
