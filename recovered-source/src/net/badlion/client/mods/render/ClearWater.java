/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.client.mods.render;

import net.badlion.a.C02746_aBQ;
import net.badlion.clientcommon.mods.render.C06622_a;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.potion.Potion;

@C02746_aBQ
public class ClearWater
extends C06622_a {
    @Override
    public void setupWaterFog(Object object) {
        Entity entity = (Entity)object;
        double d2 = 1.0;
        if (this.isEnabled()) {
            d2 = this.opacity.doubleValue() / 100.0;
        }
        GlStateManager.setFog(2048);
        if (entity instanceof EntityLivingBase && ((EntityLivingBase)entity).isPotionActive(Potion.waterBreathing)) {
            GlStateManager.setFogDensity((float)((double)0.01f * d2));
        } else {
            GlStateManager.setFogDensity((float)((double)(0.1f - (float)EnchantmentHelper.getRespiration(entity) * 0.03f) * d2));
        }
    }
}

