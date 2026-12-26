package com.cappleapple.animatedinventory.validation.mixin;

import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.world.item.CreativeModeTab;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(CreativeModeInventoryScreen.class)
public interface CreativeTabAccess {
    @Invoker("selectTab") void validation$selectTab(CreativeModeTab tab);
}
