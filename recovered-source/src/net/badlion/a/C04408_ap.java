/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C01936_MC;
import net.badlion.a.C02491_Wb;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C02862_aDa;
import net.badlion.a.C02897_aEI;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C03477_aPF;
import net.badlion.a.C03509_aPl;
import net.badlion.a.C05125_db;
import net.badlion.a.C05680_o;
import net.badlion.a.ModelBatchRenderer;
import net.badlion.clientcommon.util.C06920_aF;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.model.ModelPlayer;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EnumPlayerModelParts;
import net.minecraft.util.ResourceLocation;

public class C04408_ap {
    @C02746_aBQ
    public static void initCapes(ModelPlayer modelPlayer) {
        C03477_aPF c03477_aPF = new C03477_aPF(modelPlayer);
        C02807_aCY c02807_aCY = C05125_db.getInstance().eY();
        c02807_aCY.bst().a(c03477_aPF);
        c02807_aCY.bsu().b(c03477_aPF);
        c02807_aCY.bsA().c(c03477_aPF);
    }

    @C02746_aBQ
    public static void renderCosmetic(RenderPlayer renderPlayer, AbstractClientPlayer abstractClientPlayer, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        C04408_ap.renderCosmetic(renderPlayer, abstractClientPlayer, f2, f3, f4, f5, f6, f7, f8, new C03477_aPF(renderPlayer.getMainModel()));
    }

    @C02746_aBQ
    public static void renderCosmetic(RenderPlayer renderPlayer, AbstractClientPlayer abstractClientPlayer, float f2, float f3, float f4, float f5, float f6, float f7, float f8, C02491_Wb c02491_Wb) {
        Object object;
        List<C02804_aCV> list;
        boolean bl;
        boolean bl2 = bl = abstractClientPlayer.hasPlayerInfo() && !abstractClientPlayer.isInvisible() && abstractClientPlayer.isWearing(EnumPlayerModelParts.CAPE) && abstractClientPlayer.getLocationCape() != null;
        if (abstractClientPlayer.isInvisible()) {
            return;
        }
        if (abstractClientPlayer.controller.cB() && C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getHideCosmeticsInEmotes().isTrue()) {
            return;
        }
        boolean bl3 = false;
        List<C02804_aCV> list2 = list = abstractClientPlayer.equals(Minecraft.getMinecraft().thePlayer) ? C05125_db.getInstance().eY().bse() : C05125_db.getInstance().eY().H(abstractClientPlayer.getUniqueID());
        if (list != null && !list.isEmpty()) {
            object = C04408_ap.a(abstractClientPlayer, bl);
            C04408_ap.a((C02862_aDa)object, abstractClientPlayer, f4);
            ((C02862_aDa)object).a(c02491_Wb, abstractClientPlayer.prevPosX, abstractClientPlayer.prevPosY, abstractClientPlayer.prevPosZ, f4);
            bl3 = C05125_db.getInstance().eY().a(list, (C02862_aDa)object, c02491_Wb);
        }
        if (!bl3 && bl) {
            object = null;
            if (ModelBatchRenderer.Ok().Og()) {
                object = ModelBatchRenderer.Ok().Oh().Ph();
            }
            if (object == null || !((C01936_MC)object).OC() || ((C01936_MC)object).OL() == -1) {
                ResourceLocation resourceLocation = abstractClientPlayer.getLocationCape();
                ((C03509_aPl)C05125_db.minecraft.UN()).bJn().bindTexture(resourceLocation);
                C02862_aDa c02862_aDa = C04408_ap.a(abstractClientPlayer, bl);
                C04408_ap.a(c02862_aDa, abstractClientPlayer, f4);
                C05125_db.getInstance().eY().bst().a(c02862_aDa, c02491_Wb, null);
            }
        }
    }

    public static C02862_aDa a(AbstractClientPlayer abstractClientPlayer, boolean bl) {
        C02862_aDa c02862_aDa = abstractClientPlayer.cosmeticRenderData;
        if (c02862_aDa == null) {
            abstractClientPlayer.cosmeticRenderData = c02862_aDa = new C02862_aDa(abstractClientPlayer.getBadlionEntity());
        }
        ResourceLocation resourceLocation = abstractClientPlayer.getLocationSkin();
        boolean bl2 = abstractClientPlayer.isSneaking();
        boolean bl3 = abstractClientPlayer.getCurrentArmor(0) != null;
        boolean bl4 = abstractClientPlayer.getCurrentArmor(1) != null;
        boolean bl5 = abstractClientPlayer.getCurrentArmor(2) != null;
        boolean bl6 = abstractClientPlayer.getCurrentArmor(3) != null;
        boolean bl7 = abstractClientPlayer.getSkinType().equals("slim");
        boolean bl8 = abstractClientPlayer.controller.cB() && !abstractClientPlayer.equals(C05680_o.cl);
        c02862_aDa.a(resourceLocation.getResourcePath(), bl2, bl3, bl4, bl5, bl6, bl7, bl, false, bl8);
        return c02862_aDa.g(abstractClientPlayer.posX, abstractClientPlayer.posY, abstractClientPlayer.posZ, abstractClientPlayer.prevPosX, abstractClientPlayer.prevPosY, abstractClientPlayer.prevPosZ);
    }

    public static void a(C02862_aDa c02862_aDa, AbstractClientPlayer abstractClientPlayer, float f2) {
        if (c02862_aDa.hQ(abstractClientPlayer.ticksExisted)) {
            return;
        }
        double d2 = abstractClientPlayer.prevChasingPosX + (abstractClientPlayer.chasingPosX - abstractClientPlayer.prevChasingPosX) * (double)f2 - (abstractClientPlayer.prevPosX + (abstractClientPlayer.posX - abstractClientPlayer.prevPosX) * (double)f2);
        double d3 = abstractClientPlayer.prevChasingPosY + (abstractClientPlayer.chasingPosY - abstractClientPlayer.prevChasingPosY) * (double)f2 - (abstractClientPlayer.prevPosY + (abstractClientPlayer.posY - abstractClientPlayer.prevPosY) * (double)f2);
        double d4 = abstractClientPlayer.prevChasingPosZ + (abstractClientPlayer.chasingPosZ - abstractClientPlayer.prevChasingPosZ) * (double)f2 - (abstractClientPlayer.prevPosZ + (abstractClientPlayer.posZ - abstractClientPlayer.prevPosZ) * (double)f2);
        float f3 = abstractClientPlayer.prevRenderYawOffset + (abstractClientPlayer.renderYawOffset - abstractClientPlayer.prevRenderYawOffset) * f2;
        float f4 = abstractClientPlayer.prevCameraYaw + (abstractClientPlayer.cameraYaw - abstractClientPlayer.prevCameraYaw) * f2;
        double d5 = abstractClientPlayer.prevDistanceWalkedModified + (abstractClientPlayer.distanceWalkedModified - abstractClientPlayer.prevDistanceWalkedModified) * f2;
        float f5 = abstractClientPlayer.prevRotationYawHead + (abstractClientPlayer.rotationYawHead - abstractClientPlayer.prevRotationYawHead) * f2;
        float f6 = abstractClientPlayer.prevRotationPitch + (abstractClientPlayer.rotationPitch - abstractClientPlayer.prevRotationPitch) * f2;
        c02862_aDa.a(d2, d3, d4, f3, f4, d5, abstractClientPlayer.motionX, abstractClientPlayer.motionY, abstractClientPlayer.motionZ, abstractClientPlayer.prevRenderYawOffset, abstractClientPlayer.renderYawOffset, f5, f6);
    }

    public static void b(EntityPlayer entityPlayer, float f2) {
        if (entityPlayer.isDead) {
            return;
        }
        if (C02897_aEI.a(entityPlayer.getUniqueID(), false, true) == 0) {
            return;
        }
        if (!C05125_db.getInstance().eY().t(entityPlayer.getBadlionEntity())) {
            return;
        }
        if (entityPlayer == Minecraft.getMinecraft().thePlayer && C05125_db.minecraft.getGameSettings().ahg() == 0) {
            return;
        }
        C04408_ap.c(entityPlayer, f2);
    }

    public static void c(EntityPlayer entityPlayer, float f2) {
        List<C02804_aCV> list = entityPlayer.equals(Minecraft.getMinecraft().thePlayer) ? C05125_db.getInstance().eY().bse() : C05125_db.getInstance().eY().H(entityPlayer.getUniqueID());
        Entity entity = Minecraft.getMinecraft().getRenderManager().livingPlayer;
        if (entity == null) {
            if (Minecraft.getMinecraft().thePlayer == null) {
                return;
            }
            entity = Minecraft.getMinecraft().thePlayer;
        }
        if (entityPlayer.getDistanceSqToEntity(entity) > 4096.0) {
            return;
        }
        if (C02897_aEI.u(entityPlayer.getBadlionEntity())) {
            return;
        }
        if (list != null && !list.isEmpty()) {
            C02804_aCV c02804_aCV = null;
            boolean bl = C05125_db.getInstance().eY().a(C03374_aNI.INSIDER_NAMETAG_ICON, entityPlayer.getUniqueID());
            for (C02804_aCV c02804_aCV2 : list) {
                if (c02804_aCV2.Tx()) continue;
                switch (c02804_aCV2.brw()) {
                    case INSIDER_NAMETAG_ICON: {
                        c02804_aCV = c02804_aCV2;
                        break;
                    }
                    case BLC_NAMETAG_ICON: {
                        if (c02804_aCV != null) break;
                        c02804_aCV = c02804_aCV2;
                        break;
                    }
                    case SUPPORTER_PASS_ICON: {
                        if (bl || !C05125_db.getInstance().eY().Q(c02804_aCV2)) break;
                        int n = entityPlayer.getBrightnessForRender(1.0f);
                        if (entityPlayer.isBurning()) {
                            n = 0xF000F0;
                        }
                        C05125_db.getInstance().eY().bsK().a(entityPlayer.getBadlionEntity(), f2, c02804_aCV2, n);
                    }
                }
            }
            if (c02804_aCV != null) {
                if (bl && c02804_aCV.brw() == C03374_aNI.INSIDER_NAMETAG_ICON) {
                    c02804_aCV = C02807_aCY.csE;
                }
                if (!C05125_db.kG.a(null)) {
                    if (C05125_db.getInstance().eY().Q(c02804_aCV)) {
                        int n = entityPlayer.getBrightnessForRender(1.0f);
                        if (entityPlayer.isBurning()) {
                            n = 0xF000F0;
                        }
                        C05125_db.getInstance().eY().bsK().a(entityPlayer.getBadlionEntity(), f2, c02804_aCV, n);
                    }
                    C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                }
            }
        }
    }

    public static void d(EntityPlayer entityPlayer, float f2) {
        List<C02804_aCV> list = entityPlayer.equals(Minecraft.getMinecraft().thePlayer) ? C05125_db.getInstance().eY().bse() : C05125_db.getInstance().eY().H(entityPlayer.getUniqueID());
        Entity entity = Minecraft.getMinecraft().getRenderManager().livingPlayer;
        if (entity == null) {
            if (Minecraft.getMinecraft().thePlayer == null) {
                return;
            }
            entity = Minecraft.getMinecraft().thePlayer;
        }
        if (entityPlayer.isInvisible() || entityPlayer.getDistanceSqToEntity(entity) > 4096.0) {
            return;
        }
        if (list != null && !list.isEmpty()) {
            for (C02804_aCV c02804_aCV : list) {
                if (c02804_aCV.Tx() || c02804_aCV.brw() != C03374_aNI.INSIDER_NAMETAG_MESSAGE) continue;
                C05125_db.getInstance().eY().bsJ().a(entityPlayer.getBadlionEntity(), f2, c02804_aCV, C06920_aF.cGe.y << 16 | C06920_aF.cGe.x);
                break;
            }
        }
    }
}

