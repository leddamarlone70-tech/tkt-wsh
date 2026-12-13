package com.hudcolor.mixin;

import com.hudcolor.ShieldRecolor;
import net.minecraft.client.renderer.texture.SpriteContents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Chaque texture chargee dans un atlas passe par SpriteContents.
 * On repere la texture du bouclier sans banniere et on la recolorie avant son envoi au GPU.
 * Cette mixin est dans une config OPTIONNELLE (hudcolor.shield.mixins.json).
 */
@Mixin(SpriteContents.class)
public abstract class SpriteContentsMixin {

    @Inject(method = "<init>", at = @At("TAIL"), require = 0)
    private void hudcolor$shield(CallbackInfo ci) {
        ShieldRecolor.apply(this);
    }
}
