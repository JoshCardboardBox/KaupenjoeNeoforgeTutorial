package net.joshcardboardbox.tutorialmod.datagen;

import net.joshcardboardbox.tutorialmod.block.ModBlocks;
import net.joshcardboardbox.tutorialmod.item.ModItems;
import net.joshcardboardbox.tutorialmod.tags.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.data.ItemTagsProvider;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends ItemTagsProvider {
    public ModItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, String modId) {
        super(output, lookupProvider, modId);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(ModTags.Items.MAGIC_TRANSFORMABLES)
                .add(Items.IRON_INGOT)
                .add(ModItems.AZURITE.get())
                .add(Items.REDSTONE)
                .add(ModBlocks.MAGIC_SLAB.asItem())
        ;

        tag(ModTags.Items.AZURITE_REPAIRABLE)
                .add(ModItems.AZURITE.get())
        ;

        tag(ItemTags.SWORDS)
                .add(ModItems.AZURITE_SWORD.get());
        tag(ItemTags.AXES)
                .add(ModItems.AZURITE_AXE.get());
        tag(ItemTags.PICKAXES)
                .add(ModItems.AZURITE_PICKAXE.get());
        tag(ItemTags.HOES)
                .add(ModItems.AZURITE_HOE.get());
        tag(ItemTags.SHOVELS)
                .add(ModItems.AZURITE_SHOVEL.get());
        tag(ItemTags.SPEARS)
                .add(ModItems.AZURITE_SPEAR.get());

        tag(ItemTags.HEAD_ARMOR)
                .add(ModItems.AZURITE_HELMET.get());
        tag(ItemTags.CHEST_ARMOR)
                .add(ModItems.AZURITE_CHESTPLATE.get());
        tag(ItemTags.LEG_ARMOR)
                .add(ModItems.AZURITE_LEGGINGS.get());
        tag(ItemTags.FOOT_ARMOR)
                .add(ModItems.AZURITE_BOOTS.get());

    }
}
