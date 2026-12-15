package com.slayking.statue;

import com.slayking.statue.block.ModBlocks;
import com.slayking.statue.item.ModCreativeTabs;
import com.slayking.statue.item.ModItems;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(SlayKingMod.MOD_ID)
public class SlayKingMod {
    public static final String MOD_ID = "slaykingstatue";

    public SlayKingMod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModBlocks.register(modEventBus);
        ModItems.register(modEventBus);
        ModCreativeTabs.register(modEventBus);
    }
}
