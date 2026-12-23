/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 *  org.joml.Vector3f
 *  org.joml.Vector4f
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.List;
import net.badlion.a.BetterFramesConfig;
import net.badlion.a.C01936_MC;
import net.badlion.a.C01981_Mv;
import net.badlion.a.C01986_N;
import net.badlion.a.C02092_P;
import net.badlion.a.C02357_U;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02516_X;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C03255_aKw;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C03379_aNN;
import net.badlion.a.C03381_aNP;
import net.badlion.a.C05125_db;
import net.badlion.a.EntityVisibilityHooks;
import net.badlion.a.ModelBatchRenderer;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C07003_bj;
import net.badlion.clientcommon.util.Pair;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.ModelHumanoidHead;
import net.minecraft.client.model.ModelPlayer;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelSkeletonHead;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.client.renderer.entity.RenderZombie;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.client.renderer.entity.layers.LayerBipedArmor;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.monster.EntityGiantZombie;
import net.minecraft.entity.monster.EntityGuardian;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.monster.EntitySnowman;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EnumPlayerModelParts;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.opengl.GL11;

public class C01827_K {
    public static boolean dr = true;
    public static boolean ds = false;
    public static boolean dt = false;
    private static final Vector3f du = new Vector3f();
    private static final Matrix4f dv = new Matrix4f();

    public static boolean w(Entity entity) {
        if (entity instanceof EntityPlayer) {
            List<C02804_aCV> list;
            C02807_aCY c02807_aCY = C05125_db.getInstance().eY();
            List<C02804_aCV> list2 = list = entity.equals(Minecraft.getMinecraft().thePlayer) ? C05125_db.getInstance().eY().bse() : C05125_db.getInstance().eY().H(entity.getUniqueID());
            if (list != null) {
                for (C02804_aCV c02804_aCV : list) {
                    C03379_aNN c03379_aNN = c02807_aCY.a(c02804_aCV.brL());
                    if (c03379_aNN == null) continue;
                    if (c03379_aNN.bHR() || c03379_aNN.bHS()) {
                        return false;
                    }
                    C03381_aNP c03381_aNP = c03379_aNN.bHB();
                    if (c03381_aNP == null || !c03381_aNP.bHZ()) continue;
                    return false;
                }
            }
        }
        return !(entity instanceof EntityLivingBase) || !EntityVisibilityHooks.shouldRecolorEntity((EntityLivingBase)entity);
    }

    public static C01936_MC a(ModelBase modelBase, Class<?> clazz, C02367_UJ c02367_UJ, String string) {
        return C01827_K.a(modelBase, clazz, c02367_UJ, string, null, false, 0.0f, null);
    }

    public static C01936_MC a(ModelBase modelBase, Class<?> clazz, C02367_UJ c02367_UJ, String string, Vector4f vector4f, boolean bl, float f2, C01981_Mv c01981_Mv) {
        C01936_MC c01936_MC;
        boolean bl2 = false;
        C01936_MC c01936_MC2 = c01936_MC = c02367_UJ != null ? c02367_UJ.XK() : null;
        if (c01936_MC != null && c01936_MC.getTexture() == string) {
            bl2 = true;
        }
        if (!bl2 && !ModelBatchRenderer.Ok().b(clazz, string)) {
            List<Object> list;
            Object object;
            int n = -1;
            List<ModelRenderer> list2 = modelBase.boxList;
            for (int i = 0; i < list2.size(); ++i) {
                object = list2.get(i);
                list = ((ModelRenderer)object).cubeList;
                if (list.isEmpty()) continue;
                n = list.get((int)0).boxID;
                break;
            }
            if (n == -1) {
                ByteBuffer byteBuffer = ModelBatchRenderer.Oi();
                object = modelBase.boxList.iterator();
                while (object.hasNext()) {
                    list = (ModelRenderer)object.next();
                    for (ModelBox object2 : ((ModelRenderer)((Object)list)).cubeList) {
                        byteBuffer.clear();
                        object2.draw(byteBuffer, 0.0625f);
                        object2.boxID = ModelBatchRenderer.Ok().a(byteBuffer, clazz, string);
                    }
                }
                if (clazz == EntityPlayer.class) {
                    object = ModelBatchRenderer.Ok().c(clazz, string);
                    if (c02367_UJ instanceof C02374_UQ && object != null) {
                        list = new ArrayList<Integer>();
                        ModelPlayer modelPlayer = (ModelPlayer)modelBase;
                        ArrayList<ModelBox> arrayList = new ArrayList<ModelBox>();
                        arrayList.addAll(modelPlayer.bipedHeadwear.cubeList);
                        arrayList.addAll(modelPlayer.bipedLeftLegwear.cubeList);
                        arrayList.addAll(modelPlayer.bipedRightLegwear.cubeList);
                        arrayList.addAll(modelPlayer.bipedLeftArmwear.cubeList);
                        arrayList.addAll(modelPlayer.bipedRightArmwear.cubeList);
                        arrayList.addAll(modelPlayer.bipedBodyWear.cubeList);
                        for (ModelBox n2 : arrayList) {
                            list.add(n2.boxID);
                        }
                        Object object2 = new int[list.size()];
                        int n2 = 0;
                        for (Integer n3 : list) {
                            object2[n2] = n3;
                            ++n2;
                        }
                        ((ModelBatchRenderer.N02818_b)object).f((int[])object2);
                        ((ModelBatchRenderer.N02818_b)object).bQ(modelPlayer.bipedLeftArm.cubeList.get((int)0).boxID - 1);
                        ((ModelBatchRenderer.N02818_b)object).b(Pair.of(modelPlayer.bipedHead.cubeList.get((int)0).boxID, modelPlayer.bipedHeadwear.cubeList.get((int)0).boxID));
                    }
                }
                if (clazz == LayerBipedArmor.class && (object = ModelBatchRenderer.Ok().c(clazz, string)) != null) {
                    ((ModelBatchRenderer.N02818_b)object).bR(((ModelBiped)modelBase).bipedHead.cubeList.get((int)0).boxID);
                }
            } else {
                ModelBatchRenderer.Ok().a(clazz, n, string);
            }
        }
        return ModelBatchRenderer.Ok().a(clazz, c02367_UJ, string, vector4f, bl, f2, c01981_Mv);
    }

    public static boolean a(EntityLivingBase entityLivingBase, RendererLivingEntity<EntityLivingBase> rendererLivingEntity, String string, double d2, double d3, double d4, float f2, boolean bl) {
        int n;
        C01936_MC c01936_MC;
        boolean bl2;
        Object object;
        Object object2;
        float f3 = C05125_db.minecraft.US().akf();
        int n2 = entityLivingBase.getBrightnessForRender(f3);
        if (entityLivingBase.isBurning()) {
            n2 = 0xF000F0;
        }
        int n3 = n2 % 65536;
        int n4 = n2 / 65536;
        C06920_aF.cGe.x = n3;
        C06920_aF.cGe.y = n4;
        OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, n3, n4);
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        RenderManager renderManager = Minecraft.getMinecraft().getRenderManager();
        double d5 = renderManager.renderPosX;
        double d6 = renderManager.renderPosY;
        double d7 = renderManager.renderPosZ;
        boolean bl3 = false;
        if (entityLivingBase.ticksExisted == 0) {
            bl3 = true;
        } else {
            C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
            if (c02374_UQ.YW() && (c02374_UQ == entityLivingBase.getBadlionEntity() || entityLivingBase.isInvisible())) {
                bl3 = true;
            } else if (entityLivingBase instanceof EntityCreeper) {
                object2 = (EntityCreeper)entityLivingBase;
                if (((EntityCreeper)object2).getPowered() || ((EntityCreeper)object2).getCreeperFlashIntensity(f3) > 0.0f) {
                    bl3 = true;
                }
            } else if (entityLivingBase instanceof EntityDragon || entityLivingBase instanceof EntitySlime || entityLivingBase instanceof EntityGiantZombie || entityLivingBase instanceof EntitySnowman) {
                bl3 = true;
            } else if (entityLivingBase instanceof EntityPlayer) {
                object2 = (EntityPlayer)entityLivingBase;
                if (((EntityPlayer)object2).isUser() && renderManager.livingPlayer != object2) {
                    bl3 = true;
                } else {
                    object = C05125_db.getInstance().fa().G(entityLivingBase.getUniqueID());
                    bl2 = C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getShowHighDefSkins().booleanValue();
                    if (object != null && bl2 || ((EntityPlayer)object2).controller.cB()) {
                        bl3 = true;
                    }
                }
            } else if (entityLivingBase instanceof EntityZombie) {
                object2 = (EntityZombie)entityLivingBase;
                if (((EntityZombie)object2).isVillager()) {
                    bl3 = true;
                } else if (entityLivingBase.getClass() == EntityZombie.class) {
                    object = (RenderZombie)renderManager.getEntityRenderObject((Entity)object2);
                    ((RenderZombie)object).func_82427_a((EntityZombie)object2);
                }
            } else if (entityLivingBase instanceof EntityGuardian) {
                bl3 = true;
            } else if (entityLivingBase instanceof EntityLiving && ((EntityLiving)(object2 = (EntityLiving)entityLivingBase)).getLeashedToEntity() != null) {
                bl3 = true;
            }
        }
        object2 = rendererLivingEntity.getMainModel();
        if (!((ModelBase)object2).boxList.isEmpty() && ((ModelBase)object2).boxList.get((int)0).cubeList.isEmpty()) {
            bl3 = true;
        }
        if (bl3) {
            C01986_N.dD = true;
            int n5 = C06920_aF.cFX.cBt;
            bl2 = renderManager.doRenderEntity(entityLivingBase, d2 - d5, d3 - d6, d4 - d7, f2, f3, bl);
            int n6 = C06920_aF.cFX.cBt - n5;
            if (n6 != 0) {
                throw C01827_K.a("Rendering normally 0", n6, entityLivingBase, string, null);
            }
            C01986_N.dD = false;
            return bl2;
        }
        object = entityLivingBase.getClass();
        String string2 = string;
        if (entityLivingBase instanceof EntityPlayer) {
            object = EntityPlayer.class;
            String string3 = string2 = ((ModelPlayer)object2).smallArms ? "slim" : "default";
        }
        if ((c01936_MC = C01827_K.a((ModelBase)object2, object, entityLivingBase.getBadlionEntity(), string2)).OG() && !entityLivingBase.isInvisible()) {
            c01936_MC.invalidate();
        }
        if (entityLivingBase instanceof EntityPlayer) {
            c01936_MC.dc(string);
        }
        boolean bl4 = false;
        if (c01936_MC.Ox()) {
            float f4 = f3;
            f3 = 1.0f;
            ModelBatchRenderer.Ok().q(-d2 + d5 + entityLivingBase.posX, -d3 + d6 + entityLivingBase.posY, -d4 + d7 + entityLivingBase.posZ);
            C06920_aF.cFS = true;
            GlStateManager.pushMatrix();
            C06920_aF.glPushMatrix(false);
            C06920_aF.getMatrix(5888).identity();
            List<Pair<Vector3f, Vector3f>> list = C01827_K.b((ModelBase)object2);
            n = C06920_aF.cFX.cBt;
            renderManager.doRenderEntity(entityLivingBase, d2 - d5, d3 - d6, d4 - d7, f2, f3, bl);
            int n7 = C06920_aF.cFX.cBt - n;
            if (n7 != 0) {
                throw C01827_K.a("Capturing transforms", n7, entityLivingBase, string, c01936_MC);
            }
            C01827_K.a(list, (ModelBase)object2);
            GlStateManager.popMatrix();
            C06920_aF.glPopMatrix(false);
            C06920_aF.cFS = false;
            f3 = f4;
            bl4 = true;
        }
        ModelBatchRenderer.Ok().Oh().OY();
        if (!c01936_MC.OC()) {
            C01986_N.dD = true;
            int n8 = C06920_aF.cFX.cBt;
            boolean bl5 = renderManager.doRenderEntity(entityLivingBase, d2 - d5, d3 - d6, d4 - d7, f2, f3, bl);
            n = C06920_aF.cFX.cBt - n8;
            if (n != 0) {
                throw C01827_K.a("Rendering normally 1", n, entityLivingBase, string, c01936_MC);
            }
            C01986_N.dD = false;
            return bl5;
        }
        if (bl4) {
            dr = false;
        }
        ds = true;
        int n9 = C06920_aF.cFX.cBt;
        C01827_K.a(entityLivingBase, d2 - d5, d3 - d6, d4 - d7, f2, f3, rendererLivingEntity, c01936_MC, bl);
        int n10 = C06920_aF.cFX.cBt - n9;
        if (n10 != 0) {
            throw C01827_K.a("Rendering essentials", n10, entityLivingBase, string, c01936_MC);
        }
        dr = true;
        ds = false;
        return true;
    }

    public static RuntimeException a(String string, int n, Entity entity, String string2, C01936_MC c01936_MC) {
        return C01827_K.a(string, n, entity, string2, c01936_MC, null);
    }

    public static RuntimeException a(String string, int n, Entity entity, String string2, C01936_MC c01936_MC, Throwable throwable) {
        String string3 = Minecraft.getMinecraft().getNetHandler().getNetworkManager().getRemoteAddress().toString();
        C03255_aKw c03255_aKw = Wrapper.getInstance().getActiveModProfile().getHypixelDetector();
        C03255_aKw.N04287_b n04287_b = c03255_aKw.bEc();
        C05125_db.jZ = string + (n > 0 ? " overflowed " + n : " underflowed " + n) + " entity type: " + entity.getClass().getName() + " texturelocation: " + string2 + " renderinstance: " + c01936_MC + " server: " + string3 + " hypixel location: " + n04287_b;
        if (throwable != null) {
            C05125_db.jZ = throwable.getMessage();
            return new RuntimeException(throwable);
        }
        return new RuntimeException(C05125_db.jZ);
    }

    public static List<Pair<Vector3f, Vector3f>> b(ModelBase modelBase) {
        ArrayList<Pair<Vector3f, Vector3f>> arrayList = new ArrayList<Pair<Vector3f, Vector3f>>();
        for (ModelRenderer modelRenderer : modelBase.boxList) {
            arrayList.add(Pair.of(new Vector3f(modelRenderer.rotationPointX, modelRenderer.rotationPointY, modelRenderer.rotationPointZ), new Vector3f(modelRenderer.rotateAngleX, modelRenderer.rotateAngleY, modelRenderer.rotateAngleZ)));
        }
        return arrayList;
    }

    public static void a(List<Pair<Vector3f, Vector3f>> list, ModelBase modelBase) {
        for (int i = 0; i < modelBase.boxList.size(); ++i) {
            ModelRenderer modelRenderer = modelBase.boxList.get(i);
            Pair<Vector3f, Vector3f> pair = list.get(i);
            Vector3f vector3f = pair.getA();
            Vector3f vector3f2 = pair.getB();
            modelRenderer.rotationPointX = vector3f.x;
            modelRenderer.rotationPointY = vector3f.y;
            modelRenderer.rotationPointZ = vector3f.z;
            modelRenderer.rotateAngleX = vector3f2.x;
            modelRenderer.rotateAngleY = vector3f2.y;
            modelRenderer.rotateAngleZ = vector3f2.z;
        }
    }

    public static <T extends EntityLivingBase> void a(T t, double d2, double d3, double d4, float f2, float f3, RendererLivingEntity<T> rendererLivingEntity, C01936_MC c01936_MC, boolean bl) {
        RenderManager renderManager = Minecraft.getMinecraft().getRenderManager();
        boolean bl2 = renderManager.renderOutlines;
        rendererLivingEntity.setRenderOutlines(bl2);
        rendererLivingEntity.doRender(t, d2, d3, d4, f2, f3);
        if (!bl2) {
            boolean bl3;
            if (t instanceof EntityArmorStand) {
                if (C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getHideArmorStands().isTrue()) {
                    return;
                }
                if (!c01936_MC.OP()) {
                    return;
                }
                if (t.isInvisible()) {
                    bl3 = false;
                    for (ItemStack itemStack : t.getInventory()) {
                        if (itemStack == null) continue;
                        bl3 = true;
                        break;
                    }
                    if (!bl3) {
                        return;
                    }
                }
            }
            if (c01936_MC != null) {
                Object object;
                C01936_MC[] c01936_MCArray;
                Object object2;
                C02516_X.cY().a(t, d2, d3, d4, f3, rendererLivingEntity);
                if (renderManager.debugBoundingBox && !t.isInvisible() && !bl) {
                    C02092_P.cV().b(t, d2, d3, d4, f2, f3);
                }
                if (t != Minecraft.getMinecraft().thePlayer && !dt) {
                    bl3 = false;
                    List<LayerRenderer<T>> list = rendererLivingEntity.getLayerRenderers();
                    int n = rendererLivingEntity instanceof RenderPlayer ? -1 : 0;
                    int n2 = list.size() + n;
                    for (int i = 0; i < n2; ++i) {
                        if (!C02357_U.a((LayerRenderer)list.get(i), t)) continue;
                        bl3 = true;
                        break;
                    }
                    if (!bl3) {
                        C02357_U.a(t, c01936_MC);
                        ModelBatchRenderer.Ok().Oh().OZ();
                        return;
                    }
                }
                if (t instanceof EntityPlayer && ((EntityPlayer)t).isSpectator()) {
                    ModelBatchRenderer.Ok().Oh().OZ();
                    return;
                }
                float f4 = t.prevLimbSwingAmount + (t.limbSwingAmount - t.prevLimbSwingAmount) * f3;
                float f5 = t.limbSwing - t.limbSwingAmount * (1.0f - f3);
                float f6 = C02524_XH.y(f3, t.prevRenderYawOffset, t.renderYawOffset);
                float f7 = C02524_XH.y(f3, t.prevRotationYawHead, t.rotationYawHead);
                float f8 = f7 - f6;
                float f9 = t.prevRotationPitch + (t.rotationPitch - t.prevRotationPitch) * f3;
                float f10 = (float)t.ticksExisted + f3;
                ModelBase modelBase = rendererLivingEntity.getMainModel();
                modelBase.swingProgress = t.getSwingProgress(f3);
                modelBase.isRiding = t.isRiding();
                modelBase.isChild = t.isChild();
                modelBase.setRotationAngles(f5, f4, f10, f8, f9, 0.0625f, t);
                Matrix4f matrix4f = dv.identity();
                if (!c01936_MC.OK()) {
                    String string = Minecraft.getMinecraft().getNetHandler().getNetworkManager().getRemoteAddress().toString();
                    C03255_aKw c03255_aKw = Wrapper.getInstance().getActiveModProfile().getHypixelDetector();
                    C03255_aKw.N04287_b n04287_b = c03255_aKw.bEc();
                    throw new RuntimeException("Layer matrix not available " + c01936_MC + " server: " + string + " hypixel location " + n04287_b);
                }
                c01936_MC.b(f3, matrix4f);
                Vector3f vector3f = null;
                if (t instanceof EntityPlayer && t == Minecraft.getMinecraft().thePlayer) {
                    object2 = ((ModelPlayer)modelBase).bipedHead;
                    c01936_MCArray = new Matrix4f((Matrix4fc)matrix4f);
                    if (t.isChild()) {
                        c01936_MCArray.scale(0.75f);
                        c01936_MCArray.translate(0.0f, 1.0f, 0.0f);
                    } else if (t.isSneaking()) {
                        c01936_MCArray.translate(0.0f, 0.2f, 0.0f);
                    }
                    c01936_MCArray.translate(object2.offsetX, object2.offsetY, object2.offsetZ);
                    object = c01936_MC.Oz().axj;
                    float f11 = 0.0625f;
                    if (object2.rotateAngleX == 0.0f && object2.rotateAngleY == 0.0f && object2.rotateAngleZ == 0.0f) {
                        if (object2.rotationPointX == 0.0f && object2.rotationPointY == 0.0f && object2.rotationPointZ == 0.0f) {
                            vector3f = du.zero();
                            C07003_bj.a((Matrix4f)c01936_MCArray, vector3f);
                            c01936_MC.a((int)((Integer)((Pair)object).getA()), vector3f);
                            c01936_MC.a((int)((Integer)((Pair)object).getB()), vector3f);
                        } else {
                            c01936_MCArray.translate(object2.rotationPointX * f11, object2.rotationPointY * f11, object2.rotationPointZ * f11);
                            vector3f = du.zero();
                            C07003_bj.a((Matrix4f)c01936_MCArray, vector3f);
                            c01936_MC.a((int)((Integer)((Pair)object).getA()), vector3f);
                            c01936_MC.a((int)((Integer)((Pair)object).getB()), vector3f);
                        }
                    } else {
                        c01936_MCArray.translate(object2.rotationPointX * f11, object2.rotationPointY * f11, object2.rotationPointZ * f11);
                        if (object2.rotateAngleZ != 0.0f) {
                            c01936_MCArray.rotate((float)Math.toRadians(object2.rotateAngleZ * 57.295776f), 0.0f, 0.0f, 1.0f);
                        }
                        if (object2.rotateAngleY != 0.0f) {
                            c01936_MCArray.rotate((float)Math.toRadians(object2.rotateAngleY * 57.295776f), 0.0f, 1.0f, 0.0f);
                        }
                        if (object2.rotateAngleX != 0.0f) {
                            c01936_MCArray.rotate((float)Math.toRadians(object2.rotateAngleX * 57.295776f), 1.0f, 0.0f, 0.0f);
                        }
                        vector3f = du.zero();
                        C07003_bj.a((Matrix4f)c01936_MCArray, vector3f);
                        c01936_MC.a((int)((Integer)((Pair)object).getA()), vector3f);
                        c01936_MC.a((int)((Integer)((Pair)object).getB()), vector3f);
                    }
                }
                object2 = C06920_aF.getMatrix(5888);
                object2.mul((Matrix4fc)matrix4f, matrix4f);
                C06920_aF.glPushMatrix();
                C06920_aF.cFX.bzz().bBz().set((Matrix4fc)matrix4f);
                C06920_aF.cFX.bzx();
                GL11.glLoadMatrix((FloatBuffer)C06920_aF.cFX.bzy());
                rendererLivingEntity.renderLayers(t, f5, f4, f3, f10, f8, f9, 0.0625f);
                C06920_aF.glPopMatrix();
                ModelBatchRenderer.Ok().Oh().OZ();
                if (vector3f != null) {
                    c01936_MCArray = c01936_MC.OA();
                    if (c01936_MCArray != null && (object = c01936_MC.OA()[C01981_Mv.HEAD.ordinal()]) != null && ((C01936_MC)object).OC()) {
                        int n = ((C01936_MC)object).Oz().Om();
                        ((C01936_MC)object).a(n, vector3f);
                    }
                    if ((object = c01936_MC.OF()) != null && ((C01936_MC)object).OC()) {
                        ModelBatchRenderer.N02818_b n02818_b = ((C01936_MC)object).Oz();
                        int n = n02818_b.On();
                        for (int i = 0; i < n; ++i) {
                            ((C01936_MC)object).a(i, vector3f);
                        }
                    }
                }
            }
        }
    }

    public static C01936_MC b(ModelRenderer modelRenderer) {
        C01936_MC c01936_MC;
        if (modelRenderer.baseModel.boxList.get(0) != modelRenderer) {
            return null;
        }
        Class clazz = ModelHumanoidHead.class;
        if (modelRenderer.textureHeight == 32.0f) {
            clazz = ModelSkeletonHead.class;
        }
        String string = ModelBatchRenderer.awT;
        boolean bl = false;
        if (string.startsWith("skins") || string.equals("textures/entity/steve.png") || string.equals("textures/entity/alex.png")) {
            string = "playerSkulls";
            bl = true;
        }
        if (!ModelBatchRenderer.Ok().b(clazz, string)) {
            int n = modelRenderer.cubeList.get((int)0).boxID;
            if (n == -1) {
                ByteBuffer byteBuffer = ModelBatchRenderer.Oi();
                for (ModelRenderer modelRenderer2 : modelRenderer.baseModel.boxList) {
                    for (ModelBox modelBox : modelRenderer2.cubeList) {
                        byteBuffer.clear();
                        modelBox.draw(byteBuffer, 0.0625f);
                        modelBox.boxID = ModelBatchRenderer.Ok().a(byteBuffer, clazz, string);
                    }
                }
            } else {
                ModelBatchRenderer.Ok().a(clazz, n, string);
            }
        }
        if ((c01936_MC = ModelBatchRenderer.Ok().a(clazz, null, string, null, false, 0.0f, null)) != null && bl) {
            c01936_MC.dd(ModelBatchRenderer.awT);
        }
        return c01936_MC;
    }

    public static void a(AbstractClientPlayer abstractClientPlayer, float f2, RenderPlayer renderPlayer) {
        ResourceLocation resourceLocation;
        if (abstractClientPlayer.hasPlayerInfo() && !abstractClientPlayer.isInvisible() && abstractClientPlayer.isWearing(EnumPlayerModelParts.CAPE) && (resourceLocation = abstractClientPlayer.getLocationCape()) != null) {
            GlStateManager.pushMatrix();
            GlStateManager.translate(0.0f, 0.0f, 0.125f);
            double d2 = abstractClientPlayer.prevChasingPosX + (abstractClientPlayer.chasingPosX - abstractClientPlayer.prevChasingPosX) * (double)f2 - (abstractClientPlayer.prevPosX + (abstractClientPlayer.posX - abstractClientPlayer.prevPosX) * (double)f2);
            double d3 = abstractClientPlayer.prevChasingPosY + (abstractClientPlayer.chasingPosY - abstractClientPlayer.prevChasingPosY) * (double)f2 - (abstractClientPlayer.prevPosY + (abstractClientPlayer.posY - abstractClientPlayer.prevPosY) * (double)f2);
            double d4 = abstractClientPlayer.prevChasingPosZ + (abstractClientPlayer.chasingPosZ - abstractClientPlayer.prevChasingPosZ) * (double)f2 - (abstractClientPlayer.prevPosZ + (abstractClientPlayer.posZ - abstractClientPlayer.prevPosZ) * (double)f2);
            float f3 = abstractClientPlayer.prevRenderYawOffset + (abstractClientPlayer.renderYawOffset - abstractClientPlayer.prevRenderYawOffset) * f2;
            double d5 = C02524_XH.sin(f3 * (float)Math.PI / 180.0f);
            double d6 = -C02524_XH.cos(f3 * (float)Math.PI / 180.0f);
            float f4 = (float)d3 * 10.0f;
            f4 = C02524_XH.v(f4, -6.0f, 32.0f);
            float f5 = (float)(d2 * d5 + d4 * d6) * 100.0f;
            float f6 = (float)(d2 * d6 - d4 * d5) * 100.0f;
            if (f5 < 0.0f) {
                f5 = 0.0f;
            }
            if (f5 > 165.0f) {
                f5 = 165.0f;
            }
            if (f4 < -5.0f) {
                f4 = -5.0f;
            }
            float f7 = abstractClientPlayer.prevCameraYaw + (abstractClientPlayer.cameraYaw - abstractClientPlayer.prevCameraYaw) * f2;
            f4 = (float)((double)f4 + C02524_XH.sin((abstractClientPlayer.prevDistanceWalkedModified + (abstractClientPlayer.distanceWalkedModified - abstractClientPlayer.prevDistanceWalkedModified) * f2) * 6.0f) * 32.0 * (double)f7);
            if (abstractClientPlayer.isSneaking()) {
                f4 += 25.0f;
                GlStateManager.translate(0.0f, 0.142f, -0.0178f);
            }
            GlStateManager.rotate(6.0f + f5 / 2.0f + f4, 1.0f, 0.0f, 0.0f);
            GlStateManager.rotate(f6 / 2.0f, 0.0f, 0.0f, 1.0f);
            GlStateManager.rotate(-f6 / 2.0f, 0.0f, 1.0f, 0.0f);
            GlStateManager.rotate(180.0f, 0.0f, 1.0f, 0.0f);
            C01936_MC c01936_MC = ModelBatchRenderer.Ok().Oh().Ph();
            c01936_MC.db(resourceLocation.getResourcePath());
            renderPlayer.getMainModel().renderCape(0.0625f);
            GlStateManager.popMatrix();
        }
    }

    public static boolean e(AbstractClientPlayer abstractClientPlayer) {
        String string;
        ResourceLocation resourceLocation = abstractClientPlayer.getLocationCape();
        String string2 = string = resourceLocation != null ? resourceLocation.getResourcePath() : null;
        if (string == null || string.startsWith("capeof")) {
            return false;
        }
        BetterFramesConfig betterFramesConfig = C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
        if (!betterFramesConfig.getShowCloaks().getValue().booleanValue()) {
            return true;
        }
        List<C02804_aCV> list = abstractClientPlayer.getUniqueID().equals(C05125_db.minecraft.UQ().WM()) ? C05125_db.getInstance().eY().bse() : C05125_db.getInstance().eY().H(abstractClientPlayer.getUniqueID());
        if (list == null) {
            return true;
        }
        for (int i = 0; i < list.size(); ++i) {
            C02804_aCV c02804_aCV = list.get(i);
            if (c02804_aCV.brw() != C03374_aNI.CAPE || c02804_aCV.brv() <= 1) continue;
            return false;
        }
        return true;
    }
}

