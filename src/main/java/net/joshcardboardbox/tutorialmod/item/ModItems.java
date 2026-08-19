package net.joshcardboardbox.tutorialmod.item;

import net.joshcardboardbox.tutorialmod.TutorialMod;
import net.joshcardboardbox.tutorialmod.item.custom.DataTabletItem;
import net.joshcardboardbox.tutorialmod.item.food.ModFoods;
import net.joshcardboardbox.tutorialmod.item.custom.MetalDetectorItem;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.equipment.ArmorType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Consumer;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(TutorialMod.MOD_ID);

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }












    /* CUSTOM ITEMS */
    //simple items
    public static final DeferredItem<Item> AZURITE = ITEMS.registerSimpleItem("azurite");
    public static final DeferredItem<Item> RAW_AZURITE = ITEMS.registerSimpleItem("raw_azurite");

    //foods
    public static final DeferredItem<Item> ONION = ITEMS.registerItem("onion",
            properties -> new Item(properties.food(ModFoods.ONION, ModFoods.ONION_CONSUMABLE))
            {
                @Override
                public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag tooltipFlag) {
                    builder.accept(Component.translatable("tooltip.tutorialmod.onion.tooltip"));
                    super.appendHoverText(itemStack, context, display, builder, tooltipFlag);
                }
            }
    );


    //Azurite Tools
    public static final DeferredItem<Item> AZURITE_PICKAXE = ITEMS.registerItem("azurite_pickaxe", properties -> new Item(properties.pickaxe(ModToolTiers.AZURITE, 3.0F,-2.4F)));
    public static final DeferredItem<Item> AZURITE_AXE = ITEMS.registerItem("azurite_axe", properties -> new AxeItem(ModToolTiers.AZURITE, 5.0F,-2.9F, properties));
    public static final DeferredItem<Item> AZURITE_SHOVEL = ITEMS.registerItem("azurite_shovel", properties -> new ShovelItem(ModToolTiers.AZURITE, 1.5F, -3.0f, properties));
    public static final DeferredItem<Item> AZURITE_SWORD = ITEMS.registerItem("azurite_sword", properties -> new Item(properties.sword(ModToolTiers.AZURITE, 3.0F,-2.4F)));
    public static final DeferredItem<Item> AZURITE_HOE = ITEMS.registerItem("azurite_hoe", properties -> new HoeItem(ModToolTiers.AZURITE, -1.0F,-2.0F, properties));
    public static final DeferredItem<Item> AZURITE_SPEAR = ITEMS.registerItem("azurite_spear", properties -> new Item(properties.spear(ModToolTiers.AZURITE, 0.95F, 0.7f, 0.7f, 3.5f, 13f, 8.5f, 5.1f, 13.37f,4.67f)));

    public static final DeferredItem<Item> AZURITE_HELMET = ITEMS.registerItem("azurite_helmet", properties -> new Item(properties.humanoidArmor(ModArmorMaterials.AZURITE, ArmorType.HELMET)));
    public static final DeferredItem<Item> AZURITE_CHESTPLATE = ITEMS.registerItem("azurite_chestplate", properties -> new Item(properties.humanoidArmor(ModArmorMaterials.AZURITE, ArmorType.CHESTPLATE)));
    public static final DeferredItem<Item> AZURITE_LEGGINGS = ITEMS.registerItem("azurite_leggings", properties -> new Item(properties.humanoidArmor(ModArmorMaterials.AZURITE, ArmorType.LEGGINGS)));
    public static final DeferredItem<Item> AZURITE_BOOTS = ITEMS.registerItem("azurite_boots", properties -> new Item(properties.humanoidArmor(ModArmorMaterials.AZURITE, ArmorType.BOOTS)));
    public static final DeferredItem<Item> AZURITE_HORSE_ARMOR = ITEMS.registerItem("azurite_horse_armor", properties -> new Item(properties.horseArmor(ModArmorMaterials.AZURITE)));;







    //fuels
    public static final DeferredItem<Item> END_FIRE_STARTER = ITEMS.registerItem(
            "end_fire_starter",
            properties -> new Item(properties.stacksTo(32))
    ); //Item::new if no properties

    //note, unfortunately this needs an actual texture, else error w/ data gen
    public static final DeferredItem<Item> TEXTURELESS_SWORD = ITEMS.registerItem(
            "textureless_sword",
            properties -> new Item(properties.axe(ToolMaterial.WOOD, 4.758f, -2.3f)
                    .rarity(Rarity.EPIC))
            {
                @Override
                public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag tooltipFlag) {
                    builder.accept(Component.literal("I'm not translæeting this."));
                    super.appendHoverText(itemStack, context, display, builder, tooltipFlag);
                }
            }
            );


    //complex items
    public static final DeferredItem<Item> METAL_DETECTOR =
            ITEMS.registerItem("metal_detector",
                    properties -> new MetalDetectorItem(properties.durability(64)));
    public static final DeferredItem<Item> DATA_TABLET =
            ITEMS.registerItem("data_tablet",
                    properties -> new DataTabletItem(properties.stacksTo(1)));

    /* END OF CUSTOM ITEMS */
}
