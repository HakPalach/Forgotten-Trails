package com.hakpalach.forgottentrails;

import com.hakpalach.forgottentrails.registry.ModItems;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(ForgottenTrails.MOD_ID)
public class ForgottenTrails {
    public static final String MOD_ID = "forgotten_trails";

    public ForgottenTrails() {
        ModItems.ITEMS.register(FMLJavaModLoadingContext.get().getModEventBus());
    }
}
