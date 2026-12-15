package com.slayking.statue.block;

import com.slayking.statue.SlayKingMod;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, SlayKingMod.MOD_ID);

    public static final RegistryObject<Block> SLAY_KING_STATUE = BLOCKS.register("slay_king_statue",
            () -> new SlayKingStatueBlock(BlockBehaviour.Properties.of()
                    .strength(2.5F, 6.0F)
                    .sound(SoundType.STONE)
                    .noOcclusion()
                    .lightLevel(state -> 4)));

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
