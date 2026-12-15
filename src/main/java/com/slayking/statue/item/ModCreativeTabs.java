package com.slayking.statue.item;

import com.slayking.statue.SlayKingMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, SlayKingMod.MOD_ID);

    public static final RegistryObject<CreativeModeTab> SLAY_KING_TAB = CREATIVE_MODE_TABS.register("slaykingstatue_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.SLAY_KING_STATUE.get()))
                    .title(Component.translatable("creativetab.slaykingstatue_tab"))
                    .displayItems((parameters, output) -> output.accept(ModItems.SLAY_KING_STATUE.get()))
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
