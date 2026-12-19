package com.momo.stackbridge.mixin.tweakeroo;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import net.minecraft.world.item.ItemStack;

import com.momo.stackbridge.identity.StackNormalizer;

@Mixin(targets = "fi.dy.masa.tweakeroo.util.InventoryUtils", remap = false)
public abstract class InventoryUtilsMixin {
    @WrapOperation(
        method = {
            "preRestockHand",
            "findSlotWithItem"
        },
        at = @At(
            value = "INVOKE",
            target = "Lfi/dy/masa/malilib/util/InventoryUtils;areStacksEqualIgnoreDurability(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemStack;)Z",
            remap = false
        ),
        remap = false,
        require = 0
    )
    private static boolean stackidentitybridge$compareRestockStacks(ItemStack stack, ItemStack reference, Operation<Boolean> original) {
        if (original.call(stack, reference)) {
            return true;
        }
        if (stack == null || reference == null || stack.isEmpty() || reference.isEmpty()) {
            return false;
        }
        if (!StackNormalizer.isShulkerBox(stack) && !StackNormalizer.isShulkerBox(reference)) {
            return false;
        }
        return StackNormalizer.sameIdentity(stack, reference);
    }
}
