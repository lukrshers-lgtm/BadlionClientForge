/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02442_Vf;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02745_aBP;
import net.badlion.a.C02932_aEr;
import net.badlion.a.C03701_abi;
import net.badlion.a.C05125_db;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.main.Launch;
import net.badlion.clientcommon.mods.render.C06804_f;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.EnumAction;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

@C02745_aBP
public class C01615_G {
    private static Method dj;
    private static Method dk;
    private static Boolean dl;
    private static Map<String, IBakedModel> dm;

    public static boolean hasLegacyHeartAnimation() {
        C06804_f c06804_f = Wrapper.getInstance().getActiveModProfile().getAnimations();
        return c06804_f.isEnabled() && c06804_f.bcL().isTrue();
    }

    public static boolean hasLegacyBlockAnimation() {
        C06804_f c06804_f = Wrapper.getInstance().getActiveModProfile().getAnimations();
        return c06804_f.isEnabled() && c06804_f.bcH().isTrue();
    }

    public static boolean hasLegacyDamageAnimation() {
        C06804_f c06804_f = Wrapper.getInstance().getActiveModProfile().getAnimations();
        return c06804_f.isEnabled() && c06804_f.bcJ().isTrue();
    }

    public static void renderItemModelForEntity(ItemStack itemStack, EntityLivingBase entityLivingBase, ItemCameraTransforms.TransformType transformType, RenderItem renderItem) {
        if (entityLivingBase instanceof EntityPlayer) {
            C02932_aEr.uuid = entityLivingBase.getUniqueID();
        }
        if (itemStack != null && entityLivingBase != null) {
            IBakedModel iBakedModel = renderItem.getItemModelMesher().getItemModel(itemStack);
            if (entityLivingBase instanceof EntityPlayer) {
                boolean bl;
                int n;
                EntityPlayer entityPlayer = (EntityPlayer)entityLivingBase;
                Item item = itemStack.getItem();
                ModelResourceLocation modelResourceLocation = null;
                String string = null;
                if (item == Items.fishing_rod) {
                    string = entityPlayer.fishEntity == null ? "fishing_rod" : "fishing_rod_cast";
                    modelResourceLocation = new ModelResourceLocation(string, "inventory");
                } else if (item == Items.bow && entityPlayer.isUsingItem()) {
                    n = itemStack.getMaxItemUseDuration() - entityPlayer.getItemInUseCount();
                    if (n >= 18) {
                        string = "bow_pulling_2";
                        modelResourceLocation = new ModelResourceLocation(string, "inventory");
                    } else if (n > 13) {
                        string = "bow_pulling_1";
                        modelResourceLocation = new ModelResourceLocation(string, "inventory");
                    } else if (n >= 0) {
                        string = "bow_pulling_0";
                        modelResourceLocation = new ModelResourceLocation(string, "inventory");
                    }
                }
                if (modelResourceLocation != null) {
                    iBakedModel = renderItem.getItemModelMesher().getModelManager().getModel(modelResourceLocation);
                    renderItem.modelLocation = modelResourceLocation;
                }
                if (string != null && Wrapper.getInstance().getActiveModProfile().getAnimations().isEnabled()) {
                    n = Wrapper.getInstance().getActiveModProfile().getAnimations().bcI().isTrue() ? '\u0001' : '\u0000';
                    bl = Wrapper.getInstance().getActiveModProfile().getAnimations().bcS().isTrue();
                    boolean bl2 = Launch.OPTIFINE_LOADED;
                    String string2 = string;
                    switch (string) {
                        case "fishing_rod": {
                            if (transformType != ItemCameraTransforms.TransformType.FIRST_PERSON) break;
                            string = bl ? (bl2 ? "7_opti_fishing_rod" : "7_fishing_rod") : string;
                            break;
                        }
                        case "fishing_rod_cast": {
                            if (transformType != ItemCameraTransforms.TransformType.FIRST_PERSON) break;
                            string = bl ? (bl2 ? "7_opti_fishing_rod_cast" : "7_fishing_rod_cast") : string;
                            break;
                        }
                        case "bow_pulling_2": {
                            string = n != 0 ? (bl2 ? "7_opti_bow_pulling_2" : "7_bow_pulling_2") : string;
                            break;
                        }
                        case "bow_pulling_1": {
                            string = n != 0 ? (bl2 ? "7_opti_bow_pulling_1" : "7_bow_pulling_1") : string;
                            break;
                        }
                        case "bow_pulling_0": {
                            String string3;
                            if (n != 0) {
                                if (bl2) {
                                    string3 = "7_opti_bow_pulling_0";
                                    break;
                                }
                                string3 = "7_bow_pulling_0";
                                break;
                            }
                            string3 = string = string;
                        }
                    }
                    if (!string.equalsIgnoreCase(string2)) {
                        modelResourceLocation = new ModelResourceLocation(string, "inventory");
                        iBakedModel = renderItem.getItemModelMesher().getModelManager().getModel(modelResourceLocation);
                    }
                }
                n = Wrapper.getInstance().getActiveModProfile().getAnimations().isEnabled() && Wrapper.getInstance().getActiveModProfile().getAnimations().bcH().isTrue() ? 1 : 0;
                boolean bl3 = bl = Wrapper.getInstance().getActiveModProfile().getAnimations().isEnabled() && Wrapper.getInstance().getActiveModProfile().getAnimations().bcM().isTrue();
                if (transformType == ItemCameraTransforms.TransformType.FIRST_PERSON) {
                    if (n != 0 && item != null && itemStack.getItemUseAction() == EnumAction.BLOCK && ((EntityPlayer)entityLivingBase).getItemInUseCount() > 0) {
                        C05125_db.iW.s(0.0f, 0.0f, 0.0035f);
                    }
                    if (item == Items.fishing_rod && Wrapper.getInstance().getActiveModProfile().getAnimations().isEnabled() && Wrapper.getInstance().getActiveModProfile().getAnimations().bcS().isTrue()) {
                        GlStateManager.rotate(180.0f, 0.0f, 1.0f, 0.0f);
                    }
                } else if (transformType == ItemCameraTransforms.TransformType.THIRD_PERSON) {
                    if (n != 0 && item != null && itemStack.getItemUseAction() == EnumAction.BLOCK && ((EntityPlayer)entityLivingBase).getItemInUseCount() > 0) {
                        C05125_db.iW.A(-35.0f, 0.0f, 1.0f, 0.0f);
                        C05125_db.iW.A(-15.0f, 1.0f, 0.0f, 0.0f);
                        C05125_db.iW.A(-60.0f, 0.0f, 0.0f, 1.0f);
                    } else if (bl) {
                        if (item != null && item.isFull3D()) {
                            C05125_db.iW.s(-0.01f, 0.0f, 0.098f);
                            C05125_db.iW.A(-15.0f, 1.0f, 0.0f, 0.0f);
                            C05125_db.iW.A(5.0f, 0.0f, 0.0f, 1.0f);
                        } else {
                            C05125_db.iW.z(0.0, 0.04f, 0.0);
                            C05125_db.iW.A(-14.0f, 1.0f, 0.0f, 0.0f);
                            C05125_db.iW.A(8.0f, 0.0f, 0.0f, 1.0f);
                            C05125_db.iW.A(-14.0f, 0.0f, 1.0f, 0.0f);
                        }
                    }
                }
            }
            renderItem.renderItemModelTransform(itemStack, iBakedModel, transformType);
            renderItem.modelLocation = null;
        }
    }

    public static void resetCustomItems() {
        dl = null;
        dm.clear();
    }

    private static boolean isCustomItems() {
        if (!Launch.OPTIFINE_LOADED) {
            return false;
        }
        if (dl != null) {
            return dl;
        }
        try {
            if (dj == null) {
                Class<?> clazz;
                try {
                    clazz = Class.forName("Config");
                }
                catch (ClassNotFoundException classNotFoundException) {
                    clazz = Class.forName("net.optifine.Config");
                }
                dj = clazz.getDeclaredMethod("isCustomItems", new Class[0]);
            }
            dl = (boolean)((Boolean)dj.invoke(null, new Object[0]));
            return dl;
        }
        catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException reflectiveOperationException) {
            reflectiveOperationException.printStackTrace();
            return false;
        }
    }

    private static IBakedModel getCustomItemModel(ItemStack itemStack, IBakedModel iBakedModel, ModelResourceLocation modelResourceLocation, String string) {
        IBakedModel iBakedModel2 = dm.get(string);
        if (iBakedModel2 != null) {
            return iBakedModel2;
        }
        try {
            Object object;
            if (dk == null) {
                object = Class.forName("net.optifine.CustomItems");
                dk = ((Class)object).getDeclaredMethod("getCustomItemModel", ItemStack.class, IBakedModel.class, ResourceLocation.class, Boolean.TYPE);
            }
            object = (object = (IBakedModel)dk.invoke(null, itemStack, iBakedModel, modelResourceLocation, true)) != null ? object : iBakedModel;
            dm.put(string, (IBakedModel)object);
            return object;
        }
        catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException reflectiveOperationException) {
            reflectiveOperationException.printStackTrace();
            return null;
        }
    }

    public static void doFirstPersonTransformations(ItemStack itemStack, float f2, float f3) {
        boolean bl;
        boolean bl2 = Wrapper.getInstance().getActiveModProfile().getAnimations().isEnabled() && Wrapper.getInstance().getActiveModProfile().getAnimations().bcM().isTrue();
        boolean bl3 = Wrapper.getInstance().getActiveModProfile().getAnimations().isEnabled() && Wrapper.getInstance().getActiveModProfile().getAnimations().bcR().isTrue();
        float f4 = 0.6f;
        if (bl3) {
            f4 = 0.65f;
        }
        if (bl2) {
            C02444_Vh c02444_Vh;
            C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
            if (c02374_UQ != null && !(c02444_Vh = c02374_UQ.YM()).isEmpty()) {
                boolean bl4;
                C02442_Vf c02442_Vf = c02444_Vh.kC();
                boolean bl5 = bl4 = c02442_Vf != null && c02442_Vf.aad();
                if (bl4) {
                    C05125_db.iW.s(0.172f, 0.0f, -0.163f);
                }
            }
            C05125_db.iW.s(-0.0135f, -0.01f, -0.01300003f);
            C05125_db.iW.s(0.561f, -0.5187f, -0.72f);
            C05125_db.iW.A(50.0f, 0.0f, 1.0f, 0.0f);
            C05125_db.iW.s(0.0f, f2 * -f4, 0.0f);
        } else {
            C05125_db.iW.s(0.56f, -0.52f, -0.72f);
            C05125_db.iW.s(0.0f, f2 * -0.6f, 0.0f);
            C05125_db.iW.A(45.0f, 0.0f, 1.0f, 0.0f);
        }
        boolean bl6 = bl = Wrapper.getInstance().getActiveModProfile().getAnimations().isEnabled() && Wrapper.getInstance().getActiveModProfile().getAnimations().bcT().isTrue();
        if (bl) {
            GL11.glEnable((int)32826);
            if (f3 < 0.0f) {
                f3 = 0.0f;
            } else if ((double)f3 > 1.0) {
                f3 = 1.0f;
            }
            float f5 = MathHelper.sin(f3 * f3 * (float)Math.PI);
            float f6 = MathHelper.sin(MathHelper.sqrt_float(f3) * (float)Math.PI);
            GL11.glTranslatef((float)(0.045f * f6), (float)(-0.0042f * f6), (float)(-0.04f * f6));
            GL11.glRotatef((float)(2.71f * f6), (float)1.0f, (float)0.0f, (float)0.0f);
            GL11.glRotatef((float)(-4.28f * f6), (float)0.0f, (float)1.0f, (float)0.0f);
            GL11.glRotatef((float)(-5.71f * f6), (float)0.0f, (float)0.0f, (float)1.0f);
            GL11.glRotatef((float)(-f5 * 20.0f), (float)0.0f, (float)1.0f, (float)0.0f);
            GL11.glRotatef((float)(-f6 * 20.0f), (float)0.0f, (float)0.0f, (float)1.0f);
            GL11.glRotatef((float)(-f6 * 80.0f), (float)1.0f, (float)0.0f, (float)0.0f);
        } else {
            float f7 = MathHelper.sin(f3 * f3 * (float)Math.PI);
            float f8 = MathHelper.sin(MathHelper.sqrt_float(f3) * (float)Math.PI);
            GlStateManager.rotate(f7 * -20.0f, 0.0f, 1.0f, 0.0f);
            GlStateManager.rotate(f8 * -20.0f, 0.0f, 0.0f, 1.0f);
            GlStateManager.rotate(f8 * -80.0f, 1.0f, 0.0f, 0.0f);
        }
        GlStateManager.scale(0.4f, 0.4f, 0.4f);
    }

    public static void doBlockTransformations() {
        boolean bl;
        boolean bl2 = bl = Wrapper.getInstance().getActiveModProfile().getAnimations().isEnabled() && Wrapper.getInstance().getActiveModProfile().getAnimations().bcH().isTrue();
        if (bl) {
            C05125_db.iW.s(-0.45f, 0.35f, -0.03f);
            C05125_db.iW.A(25.0f, 0.0f, 1.0f, 0.0f);
            C05125_db.iW.A(-80.0f, 1.0f, 0.0f, 0.0f);
            C05125_db.iW.A(65.0f, 0.0f, 1.0f, 0.0f);
        } else {
            C05125_db.iW.s(-0.5f, 0.3f, 0.0f);
            C05125_db.iW.A(30.0f, 0.0f, 1.0f, 0.0f);
            C05125_db.iW.A(-80.0f, 1.0f, 0.0f, 0.0f);
            C05125_db.iW.A(60.0f, 0.0f, 1.0f, 0.0f);
        }
    }

    public static void doEatTransformations() {
        boolean bl;
        boolean bl2 = bl = Wrapper.getInstance().getActiveModProfile().getAnimations().isEnabled() && Wrapper.getInstance().getActiveModProfile().getAnimations().bcK().isTrue();
        if (bl) {
            C05125_db.iW.s(0.08f, -0.05f, 0.03f);
        }
    }

    public static boolean doBowTransformation(float f2) {
        if (Wrapper.getInstance().getActiveModProfile().getAnimations().isEnabled() && Wrapper.getInstance().getActiveModProfile().getAnimations().bcI().isTrue()) {
            C05125_db.iW.A(-18.0f, 0.0f, 0.0f, 1.0f);
            C05125_db.iW.A(-12.0f, 0.0f, 1.0f, 0.0f);
            C05125_db.iW.A(-8.0f, 1.0f, 0.0f, 0.0f);
            C05125_db.iW.s(-0.9f, 0.2f, 0.0f);
            float f3 = f2 / 20.0f;
            f3 = (f3 * f3 + f3 * 2.0f) / 3.0f;
            if (f3 > 1.0f) {
                f3 = 1.0f;
            }
            if (f3 > 0.1f) {
                C05125_db.iW.s(0.0f, MathHelper.sin((f2 - 0.1f) * 1.3f) * 0.01f * (f3 - 0.1f), 0.0f);
            }
            C05125_db.iW.s(0.0f, 0.0f, f3 * 0.1f);
            C05125_db.iW.A(-335.0f, 0.0f, 0.0f, 1.0f);
            C05125_db.iW.A(-50.0f, 0.0f, 1.0f, 0.0f);
            C05125_db.iW.s(0.0f, 0.5f, 0.0f);
            float f4 = 1.0f + f3 * 0.2f;
            C05125_db.iW.r(1.0f, 1.0f, f4);
            C05125_db.iW.s(0.0f, -0.5f, 0.0f);
            C05125_db.iW.A(50.0f, 0.0f, 1.0f, 0.0f);
            C05125_db.iW.A(335.0f, 0.0f, 0.0f, 1.0f);
            return true;
        }
        return false;
    }

    public static void doItemSwingTransformations(float f2) {
        boolean bl;
        C03701_abi c03701_abi = C05125_db.getInstance().getActiveModProfile().getItemSize();
        float f3 = c03701_abi.aqu();
        boolean bl2 = bl = Wrapper.getInstance().getActiveModProfile().getAnimations().isEnabled() && Wrapper.getInstance().getActiveModProfile().getAnimations().bcT().isTrue();
        if (bl) {
            float f4 = MathHelper.sin(f2 * (float)Math.PI);
            float f5 = MathHelper.sin(MathHelper.sqrt_float(f2) * (float)Math.PI);
            float f6 = -f5 * 0.4f / 0.8f * f3;
            float f7 = MathHelper.sin(MathHelper.sqrt_float(f2) * (float)Math.PI * 2.0f) * 0.2f / 0.8f * f3;
            float f8 = -f4 * 0.2f / 0.8f * f3;
            GL11.glTranslatef((float)f6, (float)f7, (float)f8);
        } else {
            float f9 = -0.4f * MathHelper.sin(MathHelper.sqrt_float(f2) * (float)Math.PI) * f3;
            float f10 = 0.2f * MathHelper.sin(MathHelper.sqrt_float(f2) * (float)Math.PI * 2.0f) * f3;
            float f11 = -0.2f * MathHelper.sin(f2 * (float)Math.PI) * f3;
            GlStateManager.translate(f9, f10, f11);
        }
    }

    static {
        dm = new HashMap<String, IBakedModel>();
    }
}

