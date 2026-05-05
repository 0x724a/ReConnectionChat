package org.infpancakefactory.ccb.housemap.statics.block;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.infpancakefactory.ccb.housemap.Instance;
import org.infpancakefactory.ccb.housemap.dyn.block.HouseMapDataGetterBlock;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(
            Instance.MOD_INSTANCE.MOD_ID
    );
    public static final DeferredBlock<Block> HOUSE_MAP_DATA_GETTER_BLOCK = BLOCKS.register (
            "house_map_data_getter",
            registryName -> new HouseMapDataGetterBlock(BlockBehaviour.Properties.of()
                    .setId(ResourceKey.create(Registries.BLOCK, registryName))
                    .destroyTime(2.0f)
                    .explosionResistance(10.0f)
                    .sound(SoundType.GRAVEL)
                    .mapColor(MapColor.GLOW_LICHEN)
                    .explosionResistance(100)
                    .requiresCorrectToolForDrops()
                    .ignitedByLava()
                    .lightLevel(state -> 7)

            ));
}
