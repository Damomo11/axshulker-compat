package com.momo.stackbridge.mixin;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

import net.fabricmc.loader.api.FabricLoader;

public final class StackBridgeMixinPlugin implements IMixinConfigPlugin {
    @Override
    public void onLoad(String mixinPackage) {
    }

    @Override
    public String getRefMapperConfig() {
        return null;
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        return true;
    }

    @Override
    public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {
    }

    @Override
    public List<String> getMixins() {
        FabricLoader loader = FabricLoader.getInstance();
        String version = loader.getModContainer("minecraft").orElseThrow()
            .getMetadata().getVersion().getFriendlyString();
        String prefix = version.equals("1.21.11") ? "legacy." : "";
        List<String> mixins = new ArrayList<>();
        if (loader.isModLoaded("itemscroller")) {
            mixins.add(prefix + "itemscroller.InventoryUtilsMixin");
        }
        if (loader.isModLoaded("inventoryprofilesnext") || loader.isModLoaded("ipn")) {
            mixins.add(prefix + "ipn.ItemTypeMixin");
        }
        if (loader.isModLoaded("tweakeroo")) {
            mixins.add(prefix + "tweakeroo.InventoryUtilsMixin");
        }
        return mixins;
    }

    @Override
    public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
    }

    @Override
    public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
    }
}
