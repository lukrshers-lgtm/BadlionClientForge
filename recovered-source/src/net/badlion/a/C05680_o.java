/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonPrimitive
 *  org.joml.Matrix4f
 *  org.joml.Vector4f
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import com.google.common.collect.Maps;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.badlion.a.BetterFramesConfig;
import net.badlion.a.C02474_WK;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C03563_aQm;
import net.badlion.a.C04009_ahY;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04408_ap;
import net.badlion.a.C05125_db;
import net.badlion.a.C05151_eA;
import net.badlion.a.C05152_eB;
import net.badlion.a.C05186_ej;
import net.badlion.a.C05188_el;
import net.badlion.a.C05189_em;
import net.badlion.a.C05193_eq;
import net.badlion.a.C05199_ew;
import net.badlion.a.C05200_ex;
import net.badlion.a.C05201_ey;
import net.badlion.a.C05202_ez;
import net.badlion.a.C05209_fF;
import net.badlion.a.C05733_p;
import net.badlion.a.C05839_r;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.emotes.emotes.Emote;
import net.badlion.clientcommon.type.cosmetics.response.C06875_g;
import net.badlion.clientcommon.util.C06920_aF;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EnumPlayerModelParts;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemSkull;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public class C05680_o {
    public static final FloatBuffer cg = BufferUtils.createFloatBuffer((int)16);
    private static final Map<String, C02474_WK> ch = Maps.newHashMap();
    private static final ResourceLocation ci = new ResourceLocation("textures/misc/enchanted_item_glint.png");
    private static final ResourceLocation cj = new ResourceLocation("blc/textures/enchanted_item_glint_colored.png");
    public static final float[] ck = new float[16];
    public static EntityLivingBase cl = null;
    public C05188_el cm;
    public C05199_ew cn;
    public Emote co;
    public int cp;
    public List<Runnable> cq = new ArrayList<Runnable>();
    public C05200_ex cr;
    public boolean cs = false;
    private final Minecraft mc;
    private double ct;
    private double cu;
    private double cv;
    private int counter = 0;
    private boolean cw;
    private boolean cx = false;
    private long cy = -1L;
    private long cz = -1L;
    private final Vector4f cA = new Vector4f();
    private final Matrix4f cB = new Matrix4f();
    private final C05839_r cC;
    private final C05733_p cD;
    public ItemStack cE = null;
    public float cF = 0.0f;
    public boolean cG = true;
    private float cH;
    private float cI;
    private float cJ;

    public C05680_o(C05188_el c05188_el, C05200_ex c05200_ex) {
        this.cm = c05188_el;
        this.cr = new C05200_ex();
        this.cr.a(c05200_ex);
        this.mc = Minecraft.getMinecraft();
        this.cC = new C05839_r(this);
        this.cD = new C05733_p(this);
    }

    public Vector4f a(EntityLivingBase entityLivingBase, C05152_eB c05152_eB, float f2, float f3, float f4, float f5) {
        float f6 = (float)Math.PI;
        this.cA.set(f2, f3, f4, 1.0f);
        c05152_eB.pM.transform(this.cA);
        this.cB.identity();
        this.cB.rotateY((180.0f - entityLivingBase.renderYawOffset + 180.0f) / 180.0f * (float)Math.PI);
        this.cB.transform(this.cA);
        this.cA.mul(this.cr.scale);
        float f7 = (float)(entityLivingBase.lastTickPosX + (entityLivingBase.posX - entityLivingBase.lastTickPosX) * (double)f5);
        float f8 = (float)(entityLivingBase.lastTickPosY + (entityLivingBase.posY - entityLivingBase.lastTickPosY) * (double)f5);
        float f9 = (float)(entityLivingBase.lastTickPosZ + (entityLivingBase.posZ - entityLivingBase.lastTickPosZ) * (double)f5);
        this.cA.x += f7;
        this.cA.y += f8;
        this.cA.z += f9;
        return this.cA;
    }

    public boolean a(AbstractClientPlayer abstractClientPlayer, RenderPlayer renderPlayer, double d2, double d3, double d4, float f2, boolean bl) {
        if (abstractClientPlayer.equals(cl)) {
            return false;
        }
        if (C05125_db.getInstance().fC().ayw() && abstractClientPlayer instanceof C04009_ahY) {
            return true;
        }
        if (!C05125_db.getInstance().getWrapper().getActiveModProfile().getEmoteSettings().isEnabled()) {
            return false;
        }
        if (this.cB()) {
            Object object;
            Wrapper.getInstance().getActiveModProfile().passEvent(new C05209_fF(abstractClientPlayer.getBadlionEntity(), d2, d3, d4));
            C05193_eq c05193_eq = this.cr.meshes.get("body");
            if (c05193_eq != null) {
                object = abstractClientPlayer.getLocationSkin();
                C05193_eq c05193_eq2 = this.cr.meshes.get("headwear");
                C05193_eq c05193_eq3 = this.cr.meshes.get("bodywear");
                C05193_eq c05193_eq4 = this.cr.meshes.get("left_armwear");
                C05193_eq c05193_eq5 = this.cr.meshes.get("left_legwear");
                C05193_eq c05193_eq6 = this.cr.meshes.get("right_armwear");
                C05193_eq c05193_eq7 = this.cr.meshes.get("right_legwear");
                if (c05193_eq.texture == null || !((ResourceLocation)object).getResourceDomain().equals(c05193_eq.texture.aiu()) || !((ResourceLocation)object).getResourcePath().equals(c05193_eq.texture.ait())) {
                    c05193_eq2.texture = c05193_eq.texture = C05125_db.jd.dY(((ResourceLocation)object).toString());
                    c05193_eq3.texture = c05193_eq.texture;
                    c05193_eq4.texture = c05193_eq.texture;
                    c05193_eq5.texture = c05193_eq.texture;
                    c05193_eq6.texture = c05193_eq.texture;
                    c05193_eq7.texture = c05193_eq.texture;
                }
                c05193_eq2.visible = abstractClientPlayer.isWearing(EnumPlayerModelParts.HAT);
                c05193_eq3.visible = abstractClientPlayer.isWearing(EnumPlayerModelParts.JACKET);
                c05193_eq4.visible = abstractClientPlayer.isWearing(EnumPlayerModelParts.LEFT_SLEEVE);
                c05193_eq5.visible = abstractClientPlayer.isWearing(EnumPlayerModelParts.LEFT_PANTS_LEG);
                c05193_eq6.visible = abstractClientPlayer.isWearing(EnumPlayerModelParts.RIGHT_SLEEVE);
                c05193_eq7.visible = abstractClientPlayer.isWearing(EnumPlayerModelParts.RIGHT_PANTS_LEG);
                if (!abstractClientPlayer.isInvisible()) {
                    c05193_eq7.alpha = 1.0f;
                    c05193_eq6.alpha = 1.0f;
                    c05193_eq5.alpha = 1.0f;
                    c05193_eq4.alpha = 1.0f;
                    c05193_eq3.alpha = 1.0f;
                    c05193_eq2.alpha = 1.0f;
                    c05193_eq.alpha = 1.0f;
                    c05193_eq.visible = true;
                } else if (!abstractClientPlayer.isInvisibleToPlayer(Minecraft.getMinecraft().thePlayer)) {
                    c05193_eq7.alpha = 0.15f;
                    c05193_eq6.alpha = 0.15f;
                    c05193_eq5.alpha = 0.15f;
                    c05193_eq4.alpha = 0.15f;
                    c05193_eq3.alpha = 0.15f;
                    c05193_eq2.alpha = 0.15f;
                    c05193_eq.alpha = 0.15f;
                    c05193_eq.visible = true;
                } else {
                    c05193_eq7.visible = false;
                    c05193_eq6.visible = false;
                    c05193_eq5.visible = false;
                    c05193_eq4.visible = false;
                    c05193_eq3.visible = false;
                    c05193_eq2.visible = false;
                    c05193_eq.visible = false;
                }
                if (!this.cw && !abstractClientPlayer.getSkinType().equals("default")) {
                    this.cm = C05125_db.getInstance().fk().oQ;
                    this.cr.a(C05125_db.getInstance().fk().oS);
                    if (this.co != null) {
                        this.co.startAnimation(this.cC);
                    }
                    this.cw = true;
                }
            }
            object = this.cm.oY.qb.get("Armature");
            this.a(abstractClientPlayer, renderPlayer, (C05151_eA)object, d2, d3, d4, f2);
            if (bl) {
                renderPlayer.renderName(abstractClientPlayer, d2, d3, d4);
            }
            if (!Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getHideNameTagsInEmotes().getValue().booleanValue()) {
                C04408_ap.d(abstractClientPlayer, f2);
            }
        }
        return this.cB();
    }

    public void a(AbstractClientPlayer abstractClientPlayer, RenderPlayer renderPlayer, C05151_eA c05151_eA, double d2, double d3, double d4, float f2) {
        if (this.cm != null && this.cm.oZ.size() > 0) {
            float f3 = abstractClientPlayer.prevRenderYawOffset + (abstractClientPlayer.renderYawOffset - abstractClientPlayer.prevRenderYawOffset) * f2;
            float f4 = this.cr.scale;
            C06920_aF.glPushMatrix();
            C06920_aF.glTranslated(d2, d3, d4);
            C06920_aF.glScalef(f4, f4, f4);
            C06920_aF.glRotatef(180.0f - (f3 - 180.0f), 0.0f, 1.0f, 0.0f);
            if (C04083_ait.s(abstractClientPlayer.getBadlionEntity())) {
                float f5 = C04083_ait.t(abstractClientPlayer.getBadlionEntity());
                C06920_aF.glScalef(f5, f5, f5);
            }
            this.a(renderPlayer, abstractClientPlayer, c05151_eA, f3, f2);
            if (this.co != null && !Minecraft.getMinecraft().isGamePaused()) {
                int n = (int)this.cn.u(0.0f);
                this.co.progressAnimation(this.cC, c05151_eA, n, f2);
            }
            C06920_aF.glPopMatrix();
        }
    }

    private void a(RenderPlayer renderPlayer, AbstractClientPlayer abstractClientPlayer, C05151_eA c05151_eA, float f2, float f3) {
        Object object;
        C05125_db.iW.adU();
        C05125_db.iW.aea();
        C05125_db.iW.aW(770, 771);
        for (C05151_eA object2 : this.cm.oY.qb.values()) {
            if (!object2.enabled) continue;
            for (C05152_eB c05152_eB : object2.pG) {
                c05152_eB.reset();
            }
            object = object2.pF.get(this.cr.head);
            if (object != null) {
                float f4 = abstractClientPlayer.prevRotationYawHead + (abstractClientPlayer.rotationYawHead - abstractClientPlayer.prevRotationYawHead) * f3;
                float f5 = abstractClientPlayer.prevRotationPitch + (abstractClientPlayer.rotationPitch - abstractClientPlayer.prevRotationPitch) * f3;
                f4 = (f2 - f4) / 180.0f * (float)Math.PI;
                ((C05152_eB)object).pA = f5 = f5 / 180.0f * (float)Math.PI;
                ((C05152_eB)object).pB = f4;
            }
            if (this.cn != null) {
                this.cn.a(object2, f3);
            }
            for (C05152_eB c05152_eB : object2.pG) {
                object2.pH[c05152_eB.index] = c05152_eB.kh();
            }
        }
        for (C05189_em c05189_em : this.cm.oZ) {
            if (!c05189_em.pc.enabled || (object = this.cr.meshes.get(c05189_em.name)) != null && !((C05193_eq)object).visible) continue;
            c05189_em.jX();
        }
        GL11.glEnable((int)32826);
        this.e(abstractClientPlayer, f3);
        GL11.glDisable((int)32826);
        if (!C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getHideHeldItemsInEmotes().booleanValue()) {
            this.a((EntityLivingBase)abstractClientPlayer, c05151_eA);
        }
        this.a((EntityLivingBase)abstractClientPlayer, c05151_eA.pF.get(this.cr.head));
        C05125_db.iW.aeb();
        C05125_db.iW.adT();
        C04408_ap.renderCosmetic(renderPlayer, abstractClientPlayer, 0.0f, 0.0f, f3, 0.0f, 0.0f, 0.0f, 0.0625f, this.cD);
    }

    private void e(EntityLivingBase entityLivingBase, float f2) {
        C05193_eq c05193_eq = this.cr.meshes.get("armor_helmet");
        C05193_eq c05193_eq2 = this.cr.meshes.get("armor_chest");
        C05193_eq c05193_eq3 = this.cr.meshes.get("armor_leggings");
        C05193_eq c05193_eq4 = this.cr.meshes.get("armor_feet");
        if (c05193_eq != null) {
            this.a(c05193_eq, entityLivingBase, 4);
        }
        if (c05193_eq2 != null) {
            this.a(c05193_eq2, entityLivingBase, 3);
        }
        if (c05193_eq3 != null) {
            this.a(c05193_eq3, entityLivingBase, 2);
        }
        if (c05193_eq4 != null) {
            this.a(c05193_eq4, entityLivingBase, 1);
        }
        for (C05189_em c05189_em : this.cm.oZ) {
            if (!c05189_em.pc.enabled) continue;
            c05189_em.a(this.cr.meshes.get(c05189_em.name));
        }
        for (C05189_em c05189_em : this.cm.oZ) {
            if (!c05189_em.name.startsWith("armor_")) continue;
            ItemStack itemStack = null;
            switch (c05189_em.name) {
                case "armor_helmet": {
                    itemStack = entityLivingBase.getEquipmentInSlot(4);
                    break;
                }
                case "armor_chest": {
                    itemStack = entityLivingBase.getEquipmentInSlot(3);
                    break;
                }
                case "armor_leggings": {
                    itemStack = entityLivingBase.getEquipmentInSlot(2);
                    break;
                }
                case "armor_feet": {
                    itemStack = entityLivingBase.getEquipmentInSlot(1);
                }
            }
            if (itemStack == null || !(itemStack.getItem() instanceof ItemArmor) || !itemStack.isItemEnchanted()) continue;
            this.a(c05189_em, (float)entityLivingBase.ticksExisted + f2);
        }
    }

    private void a(C05189_em c05189_em, float f2) {
        C05193_eq c05193_eq = new C05193_eq();
        float f3 = f2 - this.cJ;
        float f4 = 0.05f;
        this.cH += f4 * f3 / 5.0f;
        this.cI += f4 * f3;
        if (this.cH > 5.0f) {
            this.cH = 0.0f;
        }
        if (this.cI > 5.0f) {
            this.cI = 0.0f;
        }
        this.cJ = f2;
        c05193_eq.pq = true;
        c05193_eq.texture = new C03563_aQm(cj);
        c05193_eq.cH = this.cH;
        c05193_eq.cI = this.cI;
        GlStateManager.depthFunc(514);
        GlStateManager.depthMask(false);
        C05125_db.iW.adX();
        GlStateManager.enableBlend();
        GlStateManager.blendFunc(768, 769);
        c05189_em.a(c05193_eq);
        GlStateManager.blendFunc(1, 0);
        GlStateManager.disableBlend();
        C05125_db.iW.adW();
        GlStateManager.depthMask(true);
        GlStateManager.depthFunc(515);
    }

    private void a(C05193_eq c05193_eq, EntityLivingBase entityLivingBase, int n) {
        ItemStack itemStack;
        boolean bl = Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getHideArmorInEmotes().getValue();
        ItemStack itemStack2 = itemStack = bl ? null : entityLivingBase.getEquipmentInSlot(n);
        if (itemStack != null && itemStack.getItem() instanceof ItemArmor) {
            ItemArmor itemArmor = (ItemArmor)itemStack.getItem();
            c05193_eq.visible = true;
            c05193_eq.texture = this.b(itemArmor, this.t(n));
            c05193_eq.po = this.c(itemArmor, this.t(n));
            c05193_eq.color = itemArmor.getColor(itemStack);
        } else {
            c05193_eq.visible = false;
            c05193_eq.color = -1;
        }
    }

    private boolean t(int n) {
        return n == 2;
    }

    private C02474_WK b(ItemArmor itemArmor, boolean bl) {
        String string = String.format(Locale.ROOT, "textures/models/armor/%s_layer_%d.png", itemArmor.getArmorMaterial().getName(), bl ? 2 : 1);
        C02474_WK c02474_WK = ch.get(string);
        if (c02474_WK == null) {
            c02474_WK = C05125_db.jd.dY(string);
            ch.put(string, c02474_WK);
        }
        return c02474_WK;
    }

    private C02474_WK c(ItemArmor itemArmor, boolean bl) {
        if (!itemArmor.getArmorMaterial().getName().equals("leather")) {
            return null;
        }
        String string = String.format(Locale.ROOT, "textures/models/armor/leather_layer_%d_overlay.png", bl ? 2 : 1);
        C02474_WK c02474_WK = ch.get(string);
        if (c02474_WK == null) {
            c02474_WK = C05125_db.jd.dY(string);
            ch.put(string, c02474_WK);
        }
        return c02474_WK;
    }

    private void a(EntityLivingBase entityLivingBase, C05152_eB c05152_eB) {
        Item item;
        ItemStack itemStack = entityLivingBase.getEquipmentInSlot(4);
        if (!(itemStack == null || c05152_eB == null || (item = itemStack.getItem()) instanceof ItemArmor && ((ItemArmor)item).armorType == 4)) {
            GlStateManager.pushMatrix();
            this.a(c05152_eB);
            GlStateManager.translate(0.0f, 0.25f, 0.0f);
            if (!(item instanceof ItemSkull)) {
                GlStateManager.rotate(180.0f, 0.0f, 1.0f, 0.0f);
            } else {
                GlStateManager.translate(0.0f, 0.05f, 0.0f);
            }
            GlStateManager.scale(0.625f, 0.625f, 0.625f);
            this.mc.getItemRenderer().renderItem(entityLivingBase, itemStack, ItemCameraTransforms.TransformType.HEAD);
            GlStateManager.popMatrix();
        }
    }

    private void a(EntityLivingBase entityLivingBase, C05151_eA c05151_eA) {
        block5: {
            ItemStack itemStack;
            float f2;
            block4: {
                if (!this.cr.renderHeldItems || C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getHideHeldItemsInEmotes().getValue().booleanValue()) {
                    return;
                }
                f2 = this.cr.scaleItems;
                itemStack = entityLivingBase.getHeldItem();
                if (this.cE == null) break block4;
                if (!(this.cF > 0.0f)) break block5;
                Collection<C05201_ey> collection = this.cG ? this.cr.rightHands.values() : this.cr.leftHands.values();
                for (C05201_ey c05201_ey : collection) {
                    this.a(entityLivingBase, this.cE, c05151_eA, c05201_ey, c05201_ey.pz, f2 * this.cF, this.cG);
                }
                break block5;
            }
            if (itemStack != null && this.cr.rightHands != null) {
                for (C05201_ey c05201_ey : this.cr.rightHands.values()) {
                    this.a(entityLivingBase, itemStack, c05151_eA, c05201_ey, c05201_ey.pz, f2, true);
                }
            }
        }
    }

    private void a(EntityLivingBase entityLivingBase, ItemStack itemStack, C05151_eA c05151_eA, C05201_ey c05201_ey, String string, float f2, boolean bl) {
        Item item = itemStack.getItem();
        C05152_eB c05152_eB = c05151_eA.pF.get(string);
        if (c05152_eB != null) {
            GlStateManager.pushMatrix();
            this.a(c05152_eB);
            if (!bl) {
                GlStateManager.translate(0.0625f * (2.0f - 3.0f * (1.0f - this.cF)), -0.125f, 0.1875f);
                GlStateManager.rotate(90.0f, 0.0f, 0.0f, 1.0f);
                GlStateManager.rotate(-45.0f, 0.0f, 1.0f, 0.0f);
            } else {
                GlStateManager.translate(0.0f, -0.0625f, 0.0625f);
            }
            GlStateManager.scale(f2 * c05201_ey.dK, f2 * c05201_ey.dL, f2 * c05201_ey.dM);
            if (item instanceof ItemBlock && Block.getBlockFromItem(item).getRenderType() == 2) {
                GlStateManager.translate(0.0f, 0.1875f, -0.3125f);
                GlStateManager.rotate(20.0f, 1.0f, 0.0f, 0.0f);
                GlStateManager.rotate(45.0f, 0.0f, 1.0f, 0.0f);
                GlStateManager.scale(-0.375f, -0.375f, 0.375f);
            }
            this.mc.getItemRenderer().renderItem(entityLivingBase, itemStack, ItemCameraTransforms.TransformType.THIRD_PERSON);
            GlStateManager.popMatrix();
        }
    }

    public void d(EntityLivingBase entityLivingBase) {
        for (Runnable runnable : this.cq) {
            runnable.run();
        }
        this.cq.clear();
        if (this.cn != null && this.counter <= 0) {
            this.cn.update();
            double d2 = entityLivingBase.posX - this.ct;
            double d3 = entityLivingBase.posY - this.cu;
            double d4 = entityLivingBase.posZ - this.cv;
            boolean bl = d2 * d2 + d3 * d3 + d4 * d4 > 0.0025000000000000005;
            boolean bl2 = entityLivingBase.isSwingInProgress && entityLivingBase.swingProgress == 0.0f && !entityLivingBase.isPlayerSleeping();
            boolean bl3 = entityLivingBase.isSneaking() || bl2;
            boolean bl4 = entityLivingBase.equals(this.mc.thePlayer);
            long l = System.currentTimeMillis();
            if (bl) {
                if (!(bl3 |= !this.cn.supportsRunning) && !bl4 && C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getSeeOthersRunningEmotes().isFalse()) {
                    this.cx = true;
                }
            } else if (!bl3 && this.cx) {
                if (this.cy == -1L) {
                    this.cy = l;
                } else if (this.cy + 1000L < l) {
                    this.cx = false;
                    this.cy = -1L;
                }
            }
            if (bl4) {
                if (this.cz + 5000L <= l) {
                    C05186_ej.jU().execute(() -> C05186_ej.a(this.cp, false, 2));
                    this.cz = l;
                }
            } else if (this.cz + 11000L < System.currentTimeMillis()) {
                this.v(0);
            }
            if (this.cn != null && this.cn.isFinished() || bl4 && bl3) {
                this.cC.cL = entityLivingBase;
                if (bl3) {
                    this.v(0);
                } else {
                    this.cA();
                }
            }
        }
        if (this.counter >= 0) {
            if (this.cs && this.cn == null && this.counter == 0) {
                this.cs = false;
                C05125_db.minecraft.getGameSettings().dv(0);
                C05125_db.minecraft.Vl();
            }
            --this.counter;
        }
        this.ct = entityLivingBase.posX;
        this.cu = entityLivingBase.posY;
        this.cv = entityLivingBase.posZ;
    }

    public void a(C05152_eB c05152_eB) {
        Matrix4f matrix4f = c05152_eB.pM;
        cg.clear();
        cg.put(matrix4f.get(ck));
        cg.flip();
        GL11.glMultMatrix((FloatBuffer)cg);
    }

    public void cA() {
        this.v(5);
    }

    public void v(int n) {
        if (this.co != null) {
            this.co.stopAnimation(this.cC);
            EntityPlayerSP entityPlayerSP = Minecraft.getMinecraft().thePlayer;
            if (entityPlayerSP != null && entityPlayerSP.controller.equals(this)) {
                Object object;
                int n2 = this.cp;
                if (C05125_db.getInstance().fC().isRecording()) {
                    object = new JsonObject();
                    object.add("keepAlive", (JsonElement)new JsonPrimitive((Number)1));
                    C05125_db.getInstance().fC().ayl().a(new C06875_g(entityPlayerSP.getUniqueID(), C03374_aNI.EMOTE, n2).r((JsonObject)object));
                }
                C05186_ej.jU().execute(() -> C05186_ej.a(n2, false, 1));
                object = this.co.nextId;
                if (object != null) {
                    Emote emote = C05125_db.getInstance().fk().ad((String)object);
                    this.a(entityPlayerSP, emote, null);
                    this.counter = 0;
                    this.cx = false;
                    this.cy = -1L;
                    this.cz = -1L;
                    return;
                }
            }
        }
        this.co = null;
        this.cp = -1;
        this.cn = null;
        this.counter = n;
        this.cx = false;
        this.cy = -1L;
        this.cz = -1L;
    }

    public void a(EntityLivingBase entityLivingBase, Emote emote, Float f2) {
        if (!C05125_db.getInstance().getWrapper().getActiveModProfile().getEmoteSettings().isEnabled()) {
            return;
        }
        if (emote == null) {
            return;
        }
        C05202_ez c05202_ez = this.cm.oY.qa.get(emote.getActionName());
        if (c05202_ez == null) {
            return;
        }
        C05199_ew c05199_ew = new C05199_ew(c05202_ez);
        c05199_ew.px = emote.getRepetitions();
        if (f2 != null) {
            c05199_ew.pt = f2.floatValue();
        }
        BetterFramesConfig betterFramesConfig = C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
        if (entityLivingBase.equals(this.mc.thePlayer)) {
            if (betterFramesConfig.getAllowRunningInEmotes().isTrue()) {
                c05199_ew.supportsRunning = true;
            }
        } else {
            c05199_ew.supportsRunning = emote.supportsRunning;
        }
        if (c05199_ew.px > 1) {
            c05199_ew.pw = true;
        }
        if (!this.cB()) {
            this.counter = 5;
        }
        this.cC.cL = entityLivingBase;
        if (this.co != null) {
            this.co.stopAnimation(this.cC);
        }
        this.cn = c05199_ew;
        this.co = emote;
        this.cp = C05125_db.getInstance().fk().ac(this.co.getId());
        this.co.startAnimation(this.cC);
        this.cz = System.currentTimeMillis();
        BetterFramesConfig.N06438_d n06438_d = betterFramesConfig.getEmotePerspective();
        if (C05125_db.getInstance().getActiveModProfile().getAFKDetector().bck()) {
            n06438_d = BetterFramesConfig.N06438_d.THIRD_PERSON;
        }
        if (entityLivingBase == this.mc.thePlayer && C05125_db.minecraft.getGameSettings().ahg() != n06438_d.getIndex()) {
            C05125_db.minecraft.getGameSettings().dv(n06438_d.getIndex());
            C05125_db.minecraft.Vl();
            this.cs = true;
        }
    }

    public boolean cB() {
        return this.cn != null && this.counter <= 0 && !this.cx;
    }

    public void cC() {
        this.cz = System.currentTimeMillis();
    }
}

