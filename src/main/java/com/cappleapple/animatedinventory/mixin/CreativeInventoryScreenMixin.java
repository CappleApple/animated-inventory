package com.cappleapple.animatedinventory.mixin;

import com.cappleapple.animatedinventory.client.ClientRuntime;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(CreativeModeInventoryScreen.class)
abstract class CreativeInventoryScreenMixin {
    // Creative handles its own clicks. Only the Survival Inventory tab wraps real player slots.
    @WrapMethod(method = "slotClicked")
    private void animatedinventory$playerClick(Slot slot, int index, int button, ContainerInput type, Operation<Void> original) {
        boolean playerSlot = slot instanceof CreativeSlotAccess && slot.container instanceof Inventory;
        var runtime = ClientRuntime.INSTANCE;
        if (playerSlot) runtime.beforeInteraction((CreativeModeInventoryScreen)(Object)this, slot, type);
        original.call(slot, index, button, type);
        if (playerSlot) runtime.afterInteraction();
    }
}
