package net.joshcardboardbox.tutorialmod.item;

import com.google.common.collect.Maps;
import net.joshcardboardbox.tutorialmod.TutorialMod;
import net.joshcardboardbox.tutorialmod.tags.ModTags;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;

import java.util.Map;

public class ModArmorMaterials {
    public static final ResourceKey<? extends Registry<EquipmentAsset>> ROOT_ID = ResourceKey.createRegistryKey(Identifier.withDefaultNamespace("equipment_asset"));

    public static final ResourceKey<EquipmentAsset> AZURITE_KEY = ResourceKey.create(ROOT_ID, Identifier.fromNamespaceAndPath(TutorialMod.MOD_ID, "azurite"));

    public static final ArmorMaterial AZURITE = new ArmorMaterial(1200, makeDefense(7, 10, 14, 7, 11), 15, SoundEvents.ARMOR_EQUIP_DIAMOND, 10f, 0.1f, ModTags.Items.AZURITE_REPAIRABLE, AZURITE_KEY);


    /** Helper Function */
    private static Map<ArmorType, Integer> makeDefense(int boots, int legs, int chest, int helm, int body) {
        return Maps.newEnumMap(
                Map.of(ArmorType.BOOTS, boots, ArmorType.LEGGINGS, legs, ArmorType.CHESTPLATE, chest, ArmorType.HELMET, helm, ArmorType.BODY, body)
        );
    }


}
