package kr.runanoise.zombiesaddon.mixins;

import kr.runanoise.zombiesaddon.config.ZAConfig;
import kr.runanoise.zombiesaddon.modules.PlayerVisibility;
import net.minecraft.client.renderer.entity.layers.LayerHeldItem;
import net.minecraft.entity.EntityLivingBase;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LayerHeldItem.class)
public class MixinLayerHeldItem {
    @Inject(method = "doRenderLayer", at = @At("HEAD"), cancellable = true)
    private void skipInBodyPasses(EntityLivingBase entitylivingbaseIn, float f, float g, float partialTicks, float h, float i, float j, float scale, CallbackInfo ci) {
        PlayerVisibility pv = PlayerVisibility.INSTANCE;
        if (!ZAConfig.INSTANCE.getPv().getFastSemiPv() && (pv.getPass() == 1 || pv.getPass() == 2)) ci.cancel();
    }
}