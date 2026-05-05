package org.infpancakefactory.ccb.housemap.entry.neoforge;

import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.core.Holder;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import org.infpancakefactory.ccb.housemap.statics.block.ModBlocks;
import org.infpancakefactory.ccb.housemap.statics.item.ModItems;

import java.util.stream.Stream;

public class NeoForgeModelProvider extends ModelProvider {
    public NeoForgeModelProvider(PackOutput output, String modid) {
        super(output, modid);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        blockModels.createTrivialCube(ModBlocks.HOUSE_MAP_DATA_GETTER_BLOCK.get());
        itemModels.generateFlatItem(ModItems.HOUSE_MAP_DATA_GETTER_ITEM.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.HOUSE_MAP_ITEM.get(), ModelTemplates.FLAT_ITEM);
    }

}
