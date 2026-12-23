/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.client.mods.misc;

import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03651_aal;
import net.badlion.a.C05125_db;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.item.ItemStack;

@C02746_aBQ
public class EnchantGlint
extends C03651_aal {
    @Override
    public boolean renderEffect(Object object, Object object2, Object object3) {
        return this.renderEffect((IBakedModel)object, (RenderItem)object2, (ItemStack)object3);
    }

    private boolean renderEffect(IBakedModel iBakedModel, RenderItem renderItem, ItemStack itemStack) {
        if (!this.isEnabled() || this.isDisableAllGlints() || !this.stackHasEnabledCustomSetting(itemStack.getItem())) {
            return false;
        }
        int n = this.getGlintColor(itemStack == null ? null : itemStack.getItem()).brd();
        boolean bl = C05125_db.getInstance().getWrapper().getActiveModProfile().getAnimations().bcX().isTrue() && C05125_db.getInstance().getWrapper().getActiveModProfile().getAnimations().isEnabled();
        C05125_db.iW.dM(false);
        C05125_db.iW.dd(514);
        C05125_db.iW.adX();
        C05125_db.iW.aea();
        C05125_db.iW.aW(768, 1);
        renderItem.textureManager.bindTexture(RenderItem.RES_ITEM_GLINT);
        C05125_db.iW.matrixMode(5890);
        C05125_db.iW.aet();
        C05125_db.iW.r(8.0f, 8.0f, 8.0f);
        long l = bl ? 2000L : 3000L;
        float f2 = (float)(C05125_db.minecraft.Ve() % l) / (float)l / 8.0f;
        C05125_db.iW.s(f2, 0.0f, 0.0f);
        C05125_db.iW.A(bl ? -120.0f : -50.0f, 0.0f, 0.0f, 1.0f);
        renderItem.renderModel(iBakedModel, n);
        C05125_db.iW.aeu();
        C05125_db.iW.aet();
        if (bl) {
            C05125_db.iW.r(4.0f, 4.0f, 4.0f);
            float f3 = (float)(C05125_db.minecraft.Ve() % 4873L) / 4873.0f / 4.0f;
            C05125_db.iW.s(f3, 0.0f, 0.0f);
        } else {
            C05125_db.iW.r(8.0f, 8.0f, 8.0f);
            float f4 = (float)(C05125_db.minecraft.Ve() % 4873L) / 4873.0f / 8.0f;
            C05125_db.iW.s(-f4, 0.0f, 0.0f);
        }
        C05125_db.iW.A(10.0f, 0.0f, 0.0f, 1.0f);
        renderItem.renderModel(iBakedModel, n);
        C05125_db.iW.aeu();
        C05125_db.iW.matrixMode(5888);
        C05125_db.iW.aW(770, 771);
        C05125_db.iW.adW();
        C05125_db.iW.dd(515);
        C05125_db.iW.dM(true);
        renderItem.textureManager.bindTexture(TextureMap.locationBlocksTexture);
        return true;
    }
}

