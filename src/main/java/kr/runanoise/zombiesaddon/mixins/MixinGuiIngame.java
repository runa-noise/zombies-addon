package kr.runanoise.zombiesaddon.mixins;

import kr.runanoise.zombiesaddon.modules.BetterZombiesLeft;
import kr.runanoise.zombiesaddon.modules.LastWeapons;
import net.minecraft.client.gui.GuiIngame;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumChatFormatting;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GuiIngame.class)
public abstract class MixinGuiIngame {

    @Inject(method = "renderHotbarItem", at = @At("HEAD"), cancellable = true)
    private void cancelHotbarRendering(int index, int xPos, int yPos, float partialTicks, EntityPlayer player, CallbackInfo ci) {
        if (!LastWeapons.INSTANCE.isWork()) return;
        ci.cancel();
    }

    @ModifyVariable(method = "renderScoreboard", at = @At(value = "STORE", ordinal = 0), ordinal = 0)
    private String modifyWidthString(String value) {
        int index = value.lastIndexOf(": " + EnumChatFormatting.RED);
        if (index < 0) return value;

        return BetterZombiesLeft.INSTANCE.modifyFormattedName(value.substring(0, index)) + value.substring(index);
    }

    @ModifyVariable(method = "renderScoreboard", at = @At(value = "STORE", ordinal = 1), ordinal = 0)
    private String modifyRenderString(String value) {
        return BetterZombiesLeft.INSTANCE.modifyFormattedName(value);
    }
}