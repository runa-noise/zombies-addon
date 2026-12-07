package kr.runanoise.zombiesaddon.mixins;

import kr.runanoise.zombiesaddon.modules.PlayerVisibility;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.client.renderer.entity.layers.LayerHeldItem;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Mixin(RendererLivingEntity.class)
public class MixinRendererLivingEntity {
    @Shadow
    protected List<LayerRenderer<EntityLivingBase>> layerRenderers;

    @Inject(method = "canRenderName(Lnet/minecraft/entity/EntityLivingBase;)Z", at = @At("HEAD"), cancellable = true)
    private void skipOrRenderNameTag(EntityLivingBase entity, CallbackInfoReturnable<Boolean> cir) {
        int pass = PlayerVisibility.INSTANCE.getPass();

        if (pass == 1 || pass == 3) cir.setReturnValue(false);
        else if (pass == 2) {
            GlStateManager.depthFunc(GL11.GL_LEQUAL);
            GlStateManager.blendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);
            GlStateManager.disableBlend();
        }
    }

    @Inject(method = "doRender(Lnet/minecraft/entity/EntityLivingBase;DDDFF)V", at = @At("HEAD"))
    private void applySemiPv(EntityLivingBase entity, double x, double y, double z, float entityYaw, float partialTicks, CallbackInfo ci) {
        if (entity instanceof EntityPlayer) PlayerVisibility.INSTANCE.applySemiPv((EntityPlayer) entity);
    }

    @Inject(method = "doRender(Lnet/minecraft/entity/EntityLivingBase;DDDFF)V", at = @At("RETURN"))
    private void restoreSemiPv(EntityLivingBase entity, double x, double y, double z, float entityYaw, float partialTicks, CallbackInfo ci) {
        if (entity instanceof EntityPlayer) PlayerVisibility.INSTANCE.restoreSemiPv();
    }

    @Inject(method = "renderModel", at = @At("HEAD"))
    private void hideModelInItemPass(EntityLivingBase entitylivingbaseIn, float p_77036_2_, float p_77036_3_, float p_77036_4_, float p_77036_5_, float p_77036_6_, float scaleFactor, CallbackInfo ci) {
        if (PlayerVisibility.INSTANCE.getPass() == 3) {
            GlStateManager.colorMask(false, false, false, false);
            GlStateManager.depthMask(false);
        }
    }

    @Inject(method = "renderModel", at = @At("RETURN"))
    private void restoreAfterHiddenModel(EntityLivingBase entitylivingbaseIn, float p_77036_2_, float p_77036_3_, float p_77036_4_, float p_77036_5_, float p_77036_6_, float scaleFactor, CallbackInfo ci) {
        if (PlayerVisibility.INSTANCE.getPass() == 3) {
            GlStateManager.colorMask(true, true, true, true);
            GlStateManager.depthMask(true);
        }
    }

    @Inject(method = "renderLayers", at = @At("HEAD"), cancellable = true)
    private void itemLayerOnly(EntityLivingBase entitylivingbaseIn, float p_177093_2_, float p_177093_3_, float partialTicks, float p_177093_5_, float p_177093_6_, float p_177093_7_, float p_177093_8_, CallbackInfo ci) {
        if (PlayerVisibility.INSTANCE.getPass() != 3) return;
        for (LayerRenderer<EntityLivingBase> layer : this.layerRenderers)
            if (layer instanceof LayerHeldItem)
                layer.doRenderLayer(entitylivingbaseIn, p_177093_2_, p_177093_3_, partialTicks, p_177093_5_, p_177093_6_, p_177093_7_, p_177093_8_);
        ci.cancel();
    }
}