/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C04083_ait;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

public class C03606_aT {
    private static final ResourceLocation fn = new ResourceLocation("skyblockaddons", "blank.png");

    public static void b(IBakedModel iBakedModel, ItemStack itemStack) {
        if (C03606_aT.m(itemStack)) {
            TextureManager textureManager = Minecraft.getMinecraft().getTextureManager();
            GlStateManager.depthMask(false);
            GlStateManager.depthFunc(514);
            GlStateManager.disableLighting();
            GlStateManager.blendFunc(768, 1);
            textureManager.bindTexture(fn);
            GlStateManager.matrixMode(5890);
            GlStateManager.pushMatrix();
            Minecraft.getMinecraft().getRenderItem().renderModel(iBakedModel, 538753601);
            GlStateManager.popMatrix();
            GlStateManager.matrixMode(5888);
            GlStateManager.blendFunc(770, 771);
            GlStateManager.enableLighting();
            GlStateManager.depthFunc(515);
            GlStateManager.depthMask(true);
            textureManager.bindTexture(TextureMap.locationBlocksTexture);
        }
    }

    public static boolean m(ItemStack itemStack) {
        EntityPlayerSP entityPlayerSP = Minecraft.getMinecraft().thePlayer;
        if (entityPlayerSP == null || !ItemStack.areItemStacksEqual(itemStack, entityPlayerSP.getHeldItem())) {
            return false;
        }
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && C04617_asx.isOnSkyblock() && !c04083_ait.turnBowGreenToxicArrowPoison.isFalse() && C04083_ait.bhc.aFX() && itemStack != null && itemStack.getItem() == Items.bow;
    }
}

