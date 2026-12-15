package com.slayking.statue.item;

import com.slayking.statue.SlayKingMod;
import com.slayking.statue.block.ModBlocks;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, SlayKingMod.MOD_ID);

    public static final RegistryObject<Item> SLAY_KING_STATUE = ITEMS.register("slay_king_statue",
            () -> new SlayKingStatueItem(ModBlocks.SLAY_KING_STATUE.get(),
                    new Item.Properties().stacksTo(16).rarity(Rarity.EPIC)));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
