package mors.bcf.mixin;

import net.fabricmc.loader.api.FabricLoader;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

import java.util.List;
import java.util.Set;

public class BCPMixinConfigPlugin implements IMixinConfigPlugin {
    @Override
    public void onLoad(final String mixinPackage) {

    }

    @Override
    public String getRefMapperConfig() {
        return null;
    }

    @Override
    public boolean shouldApplyMixin(final String targetClassName, final String mixinClassName) {
        if(mixinClassName.contains("mors.bcf.mixin.hardcorerevival"))
            return FabricLoader.getInstance().isModLoaded("hardcorerevival");

        if(mixinClassName.contains("mors.bcf.mixin.spell_engine"))
            return FabricLoader.getInstance().isModLoaded("spell_engine");

        if(mixinClassName.contains("mors.bcf.mixin.spiceoffabric"))
            return FabricLoader.getInstance().isModLoaded("spiceoffabric");

        if(mixinClassName.contains("mors.bcf.mixin.action_hunger"))
            return FabricLoader.getInstance().isModLoaded("action_hunger");

        return true;
    }

    @Override
    public void acceptTargets(final Set<String> myTargets, final Set<String> otherTargets) {

    }

    @Override
    public List<String> getMixins() {
        return null;
    }

    @Override
    public void preApply(final String targetClassName, final ClassNode targetClass, final String mixinClassName, final IMixinInfo mixinInfo) {

    }

    @Override
    public void postApply(final String targetClassName, final ClassNode targetClass, final String mixinClassName, final IMixinInfo mixinInfo) {

    }
}
