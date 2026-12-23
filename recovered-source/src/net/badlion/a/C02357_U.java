/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.BetterFramesConfig;
import net.badlion.a.C01827_K;
import net.badlion.a.C01936_MC;
import net.badlion.a.C01937_MD;
import net.badlion.a.C01981_Mv;
import net.badlion.a.C01986_N;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C03482_aPK;
import net.badlion.a.C03679_abM;
import net.badlion.a.C05125_db;
import net.badlion.a.ModelBatchRenderer;
import net.badlion.clientcommon.util.C06920_aF;
import net.minecraft.block.material.Material;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.layers.LayerArmorBase;
import net.minecraft.client.renderer.entity.layers.LayerArrow;
import net.minecraft.client.renderer.entity.layers.LayerCape;
import net.minecraft.client.renderer.entity.layers.LayerCustomHead;
import net.minecraft.client.renderer.entity.layers.LayerDeadmau5Head;
import net.minecraft.client.renderer.entity.layers.LayerEndermanEyes;
import net.minecraft.client.renderer.entity.layers.LayerHeldBlock;
import net.minecraft.client.renderer.entity.layers.LayerHeldItem;
import net.minecraft.client.renderer.entity.layers.LayerHeldItemWitch;
import net.minecraft.client.renderer.entity.layers.LayerIronGolemFlower;
import net.minecraft.client.renderer.entity.layers.LayerMooshroomMushroom;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.client.renderer.entity.layers.LayerSaddle;
import net.minecraft.client.renderer.entity.layers.LayerSheepWool;
import net.minecraft.client.renderer.entity.layers.LayerSpiderEyes;
import net.minecraft.client.renderer.entity.layers.LayerWolfCollar;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.monster.EntityWitch;
import net.minecraft.entity.passive.EntityMooshroom;
import net.minecraft.entity.passive.EntityPig;
import net.minecraft.entity.passive.EntitySheep;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EnumPlayerModelParts;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;

public class C02357_U {
    public static boolean a(LayerRenderer<?> layerRenderer, Entity entity) {
        Object object;
        if (!(entity instanceof EntityLivingBase)) {
            return true;
        }
        EntityLivingBase entityLivingBase = (EntityLivingBase)entity;
        if (entity instanceof AbstractClientPlayer) {
            object = (AbstractClientPlayer)entity;
            if (layerRenderer instanceof LayerDeadmau5Head) {
                return ((EntityPlayer)object).getName().equals("deadmau5") && ((AbstractClientPlayer)object).hasSkin() && !((Entity)object).isInvisible();
            }
            if (layerRenderer instanceof LayerCape) {
                return ((AbstractClientPlayer)object).hasPlayerInfo() && !entityLivingBase.isInvisible() && ((EntityPlayer)object).isWearing(EnumPlayerModelParts.CAPE);
            }
            if (layerRenderer instanceof C03482_aPK) {
                return C03679_abM.b(((EntityPlayer)object).getBadlionEntity());
            }
        }
        if (layerRenderer instanceof LayerCustomHead) {
            object = entityLivingBase.getCurrentArmor(3);
            return object != null && ((ItemStack)object).getItem() != null;
        }
        if (layerRenderer instanceof LayerHeldItem) {
            return entityLivingBase.getHeldItem() != null;
        }
        if (layerRenderer instanceof LayerArrow) {
            return C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getHideStuckArrows().isFalse() && entityLivingBase.getArrowCountInEntity() > 0;
        }
        if (layerRenderer instanceof LayerArmorBase) {
            object = ModelBatchRenderer.Ok().Oh().Ph();
            C01936_MC[] c01936_MCArray = ((C01936_MC)object).OA();
            for (int i = 0; i < 4; ++i) {
                C01936_MC c01936_MC;
                ItemStack itemStack = entityLivingBase.getCurrentArmor(i);
                if (itemStack == null || !(itemStack.getItem() instanceof ItemArmor) || (c01936_MC = c01936_MCArray[i]) != null && c01936_MC.OX()) continue;
                return true;
            }
            return false;
        }
        if (layerRenderer instanceof LayerEndermanEyes) {
            return false;
        }
        if (layerRenderer instanceof LayerSpiderEyes) {
            return false;
        }
        if (entityLivingBase instanceof EntityEnderman && layerRenderer instanceof LayerHeldBlock) {
            object = ((EntityEnderman)entityLivingBase).getHeldBlockState();
            return object.getBlock().getMaterial() != Material.air;
        }
        if (entityLivingBase instanceof EntityWitch && layerRenderer instanceof LayerHeldItemWitch) {
            return entityLivingBase.getHeldItem() != null;
        }
        if (entityLivingBase instanceof EntityIronGolem && layerRenderer instanceof LayerIronGolemFlower) {
            return ((EntityIronGolem)entityLivingBase).getHoldRoseTick() != 0;
        }
        if (entityLivingBase instanceof EntityMooshroom && layerRenderer instanceof LayerMooshroomMushroom) {
            return !entityLivingBase.isChild() && !entityLivingBase.isInvisible();
        }
        if (entityLivingBase instanceof EntityPig && layerRenderer instanceof LayerSaddle) {
            return ((EntityPig)entityLivingBase).getSaddled();
        }
        if (entityLivingBase instanceof EntitySheep && layerRenderer instanceof LayerSheepWool) {
            return !((EntitySheep)entityLivingBase).getSheared() && !entityLivingBase.isInvisible();
        }
        if (entityLivingBase instanceof EntityWolf && layerRenderer instanceof LayerWolfCollar) {
            return ((EntityWolf)entityLivingBase).isTamed() && !entityLivingBase.isInvisible();
        }
        return true;
    }

    public boolean a(C02374_UQ c02374_UQ) {
        List<C02804_aCV> list = c02374_UQ.WM().equals(C05125_db.minecraft.UQ().WM()) ? C05125_db.getInstance().eY().bse() : C05125_db.getInstance().eY().H(c02374_UQ.WM());
        if (list == null) {
            return false;
        }
        BetterFramesConfig betterFramesConfig = C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
        for (C02804_aCV c02804_aCV : list) {
            if (c02804_aCV.Tx()) continue;
            switch (c02804_aCV.brw()) {
                case CAPE: {
                    if (!betterFramesConfig.getShowCloaks().getValue().booleanValue() || c02804_aCV.brv() <= 1) break;
                    return true;
                }
                case WINGS: {
                    if (!betterFramesConfig.getShowWings().getValue().booleanValue()) break;
                    return true;
                }
                case SHIELD: {
                    if (!betterFramesConfig.getShowShield().getValue().booleanValue()) break;
                    return true;
                }
                case ARM_BAND: {
                    break;
                }
                case BACK: 
                case HAT: 
                case EARS: 
                case NOSE: 
                case MOUTH: 
                case EYES: 
                case NECK: 
                case BANDANA: 
                case TAIL: 
                case MASK: 
                case BELT: {
                    if (!betterFramesConfig.getShowHats().getValue().booleanValue()) break;
                    return true;
                }
                case PET: {
                    if (!betterFramesConfig.getShowPets().getValue().booleanValue()) break;
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean a(LayerRenderer<?> layerRenderer, EntityLivingBase entityLivingBase) {
        if (C06920_aF.cFS) {
            Item item;
            boolean bl;
            if (layerRenderer instanceof LayerArmorBase || layerRenderer instanceof LayerCape) {
                return false;
            }
            ItemStack itemStack = null;
            boolean bl2 = layerRenderer instanceof LayerHeldItem;
            if (bl2) {
                itemStack = entityLivingBase.getHeldItem();
            }
            if (bl = layerRenderer instanceof LayerCustomHead) {
                itemStack = entityLivingBase.getCurrentArmor(3);
            }
            boolean bl3 = true;
            boolean bl4 = false;
            if (itemStack != null && (item = itemStack.getItem()) != null && item == Items.skull) {
                bl3 = false;
                bl4 = true;
            } else if (C01986_N.h(itemStack)) {
                bl3 = false;
            }
            if (!bl3) {
                C01937_MD c01937_MD = ModelBatchRenderer.Ok().Oh();
                if (bl) {
                    c01937_MD.di(true);
                } else {
                    c01937_MD.dh(true);
                }
                if (bl4) {
                    ModelBatchRenderer.Ok().Oh().dj(true);
                }
                return false;
            }
            return true;
        }
        if (C01827_K.ds) {
            Item item;
            boolean bl;
            if (layerRenderer instanceof LayerSpiderEyes || layerRenderer instanceof LayerEndermanEyes) {
                return true;
            }
            ItemStack itemStack = null;
            boolean bl5 = layerRenderer instanceof LayerHeldItem;
            if (bl5) {
                itemStack = entityLivingBase.getHeldItem();
            }
            if (bl = layerRenderer instanceof LayerCustomHead) {
                itemStack = entityLivingBase.getCurrentArmor(3);
            }
            if (C01827_K.dr) {
                Item item2;
                if (layerRenderer instanceof LayerArmorBase) {
                    C01936_MC c01936_MC;
                    ItemStack itemStack2;
                    int n;
                    boolean bl6 = true;
                    C01936_MC c01936_MC2 = ModelBatchRenderer.Ok().Oh().Ph();
                    C01936_MC[] c01936_MCArray = c01936_MC2.OA();
                    for (n = 0; n < 4; ++n) {
                        itemStack2 = entityLivingBase.getCurrentArmor(n);
                        if (itemStack2 == null || !(itemStack2.getItem() instanceof ItemArmor) || (c01936_MC = c01936_MCArray[n]) != null && c01936_MC.OX()) continue;
                        bl6 = false;
                        break;
                    }
                    if (bl6) {
                        for (n = 0; n < 4; ++n) {
                            itemStack2 = entityLivingBase.getCurrentArmor(n);
                            if (itemStack2 == null || !(itemStack2.getItem() instanceof ItemArmor) || (c01936_MC = c01936_MCArray[n]) == null) continue;
                            String string = c01936_MC.getTexture();
                            ModelBatchRenderer.Ok().a(c01936_MC.Oz().Oo(), null, string, null, false, 0.0f, C01981_Mv.values[n]);
                        }
                    }
                    return bl6;
                }
                C01937_MD c01937_MD = ModelBatchRenderer.Ok().Oh();
                if (itemStack != null && (item2 = itemStack.getItem()) != null && item2 == Items.skull) {
                    ModelBatchRenderer.Ok().Oh().dj(true);
                }
                if (bl) {
                    c01937_MD.di(true);
                } else if (bl5) {
                    c01937_MD.dh(true);
                }
                return false;
            }
            if (layerRenderer instanceof LayerArmorBase) {
                C01936_MC c01936_MC = ModelBatchRenderer.Ok().Oh().Ph();
                C01936_MC[] c01936_MCArray = c01936_MC.OA();
                boolean bl7 = true;
                for (int i = 0; i < 4; ++i) {
                    C01936_MC c01936_MC3;
                    ItemStack itemStack3 = entityLivingBase.getCurrentArmor(i);
                    if (itemStack3 == null || !(itemStack3.getItem() instanceof ItemArmor) || (c01936_MC3 = c01936_MCArray[i]) != null && c01936_MC3.OX()) continue;
                    bl7 = false;
                    break;
                }
                return bl7;
            }
            if (itemStack != null && (item = itemStack.getItem()) != null && item == Items.skull) {
                C01937_MD c01937_MD = ModelBatchRenderer.Ok().Oh();
                C01936_MC c01936_MC = c01937_MD.Ph();
                C01936_MC c01936_MC4 = bl5 ? c01936_MC.OE() : c01936_MC.OF();
                return c01936_MC4 != null && c01936_MC4.OC();
            }
            if (C01986_N.h(itemStack)) {
                C01937_MD c01937_MD = ModelBatchRenderer.Ok().Oh();
                if (bl) {
                    c01937_MD.di(true);
                } else {
                    c01937_MD.dh(true);
                }
                return false;
            }
        }
        return false;
    }

    public static void a(EntityLivingBase entityLivingBase, C01936_MC c01936_MC) {
        if (!(entityLivingBase instanceof EntityPlayer) || !((EntityPlayer)entityLivingBase).isSpectator()) {
            C01936_MC[] c01936_MCArray = c01936_MC.OA();
            for (int i = 0; i < 4; ++i) {
                C01936_MC c01936_MC2;
                ItemStack itemStack = entityLivingBase.getCurrentArmor(i);
                if (itemStack == null || !(itemStack.getItem() instanceof ItemArmor) || (c01936_MC2 = c01936_MCArray[i]) == null) continue;
                String string = c01936_MC2.getTexture();
                ModelBatchRenderer.Ok().a(c01936_MC2.Oz().Oo(), null, string, null, false, 0.0f, C01981_Mv.values[i]);
            }
        }
    }

    public static void cW() {
        C01937_MD c01937_MD = ModelBatchRenderer.Ok().Oh();
        if (c01937_MD != null) {
            c01937_MD.di(false);
            c01937_MD.dh(false);
            c01937_MD.dj(false);
        }
    }
}

