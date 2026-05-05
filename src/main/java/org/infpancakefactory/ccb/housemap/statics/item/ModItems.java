package org.infpancakefactory.ccb.housemap.statics.item;

import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import net.minecraft.world.item.consume_effects.ConsumeEffect;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.infpancakefactory.ccb.housemap.Instance;
import org.infpancakefactory.ccb.housemap.dyn.item.HouseMapItem;
import org.infpancakefactory.ccb.housemap.statics.block.ModBlocks;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Instance.MOD_INSTANCE.MOD_ID);
    public static final DeferredItem<Item> HOUSE_MAP_ITEM = ITEMS.registerItem(
            "house_map",
            HouseMapItem::new,
            r -> r
                    .durability(1145)
                    .stacksTo(1)
                    .useCooldown(1)
                    .enchantable(1)
                    .rarity(Rarity.EPIC)
                    .fireResistant()
                    .repairable(Items.GOLD_BLOCK)
    );
    public static final DeferredItem<BlockItem> HOUSE_MAP_DATA_GETTER_ITEM = ITEMS.registerSimpleBlockItem(
            "house_map_data_getter",
            ModBlocks.HOUSE_MAP_DATA_GETTER_BLOCK,
            props -> props
                    .stacksTo(91)
                    .useCooldown(16)
                    .food(
                            new FoodProperties(20,40, true),
                            Consumable.builder()
                                    .consumeSeconds(16)
                                    .animation(ItemUseAnimation.BOW)
                                    .sound(Holder.direct(SoundEvents.PANDA_EAT))
                                    .onConsume(new ApplyStatusEffectsConsumeEffect(
                                            new MobEffectInstance(MobEffects.GLOWING, 16, 0)
                                    ))
                                    .build()
                    )
    );

}
