/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity.layers;

import net.badlion.a.C01615_G;
import net.badlion.a.C05125_db;
import net.badlion.a.EntityVisibilityHooks;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.mods.render.C06804_f;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

public abstract class LayerArmorBase<T extends ModelBase>
implements LayerRenderer<EntityLivingBase> {
    protected static final ResourceLocation ENCHANTED_ITEM_GLINT_RES = new ResourceLocation("textures/misc/enchanted_item_glint.png");
    protected T modelLeggings;
    protected T modelArmor;
    private final RendererLivingEntity<?> renderer;
    private float alpha = 1.0f;
    private float colorR = 1.0f;
    private float colorG = 1.0f;
    private float colorB = 1.0f;
    private boolean skipRenderGlint;
    private static final ResourceLocation[] ARMOR_TEXTURES = new ResourceLocation[20];

    public LayerArmorBase(RendererLivingEntity<?> rendererLivingEntity) {
        this.renderer = rendererLivingEntity;
        this.initArmor();
    }

    @Override
    public void doRenderLayer(EntityLivingBase entityLivingBase, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        this.renderLayer(entityLivingBase, f2, f3, f4, f5, f6, f7, f8, 4);
        this.renderLayer(entityLivingBase, f2, f3, f4, f5, f6, f7, f8, 3);
        this.renderLayer(entityLivingBase, f2, f3, f4, f5, f6, f7, f8, 2);
        this.renderLayer(entityLivingBase, f2, f3, f4, f5, f6, f7, f8, 1);
    }

    @Override
    public boolean shouldCombineTextures() {
        return C01615_G.hasLegacyDamageAnimation();
    }

    private void renderLayer(EntityLivingBase entityLivingBase, float f2, float f3, float f4, float f5, float f6, float f7, float f8, int n) {
        ItemStack itemStack = this.getCurrentArmor(entityLivingBase, n);
        if (itemStack != null && itemStack.getItem() instanceof ItemArmor) {
            C06804_f c06804_f;
            ItemArmor itemArmor = (ItemArmor)itemStack.getItem();
            T t = this.getArmorModel(n);
            ((ModelBase)t).setModelAttributes(this.renderer.getMainModel());
            ((ModelBase)t).setLivingAnimations(entityLivingBase, f2, f3, f4);
            this.setModelPartVisible(t, n);
            boolean bl = this.isSlotForLeggings(n);
            this.renderer.bindTexture(this.getArmorResource(itemArmor, bl));
            switch (itemArmor.getArmorMaterial()) {
                case LEATHER: {
                    int n2 = itemArmor.getColor(itemStack);
                    float f9 = (float)(n2 >> 16 & 0xFF) / 255.0f;
                    float f10 = (float)(n2 >> 8 & 0xFF) / 255.0f;
                    float f11 = (float)(n2 & 0xFF) / 255.0f;
                    GlStateManager.color(this.colorR * f9, this.colorG * f10, this.colorB * f11, this.alpha);
                    ((ModelBase)t).render(entityLivingBase, f2, f3, f5, f6, f7, f8);
                    this.renderer.bindTexture(this.getArmorResource(itemArmor, bl, "overlay"));
                }
                case CHAIN: 
                case IRON: 
                case GOLD: 
                case DIAMOND: {
                    GlStateManager.color(this.colorR, this.colorG, this.colorB, this.alpha);
                    ((ModelBase)t).render(entityLivingBase, f2, f3, f5, f6, f7, f8);
                }
            }
            if (!(this.skipRenderGlint || !itemStack.isItemEnchanted() || Wrapper.getInstance().getActiveModProfile().getEnchantGlint().isDisableAllGlints() || (c06804_f = C05125_db.getInstance().getWrapper().getActiveModProfile().getAnimations()).isEnabled() && !c06804_f.bcJ().isFalse() && entityLivingBase.hurtTime > 0)) {
                this.renderGlint(entityLivingBase, t, f2, f3, f4, f5, f6, f7, f8, itemStack);
            }
        }
    }

    public ItemStack getCurrentArmor(EntityLivingBase entityLivingBase, int n) {
        return entityLivingBase.getCurrentArmor(n - 1);
    }

    public T getArmorModel(int n) {
        return this.isSlotForLeggings(n) ? this.modelLeggings : this.modelArmor;
    }

    private boolean isSlotForLeggings(int n) {
        return n == 2;
    }

    private void renderGlint(EntityLivingBase entityLivingBase, T t, float f2, float f3, float f4, float f5, float f6, float f7, float f8, ItemStack itemStack) {
        float f9 = (float)entityLivingBase.ticksExisted + f4;
        this.renderer.bindTexture(ENCHANTED_ITEM_GLINT_RES);
        GlStateManager.enableBlend();
        GlStateManager.depthFunc(514);
        GlStateManager.depthMask(false);
        float f10 = 0.5f;
        GlStateManager.color(f10, f10, f10, 1.0f);
        for (int i = 0; i < 2; ++i) {
            GlStateManager.disableLighting();
            GlStateManager.blendFunc(768, 1);
            EntityVisibilityHooks.setGlintColor(itemStack);
            GlStateManager.matrixMode(5890);
            GlStateManager.loadIdentity();
            float f11 = 0.33333334f;
            GlStateManager.scale(f11, f11, f11);
            GlStateManager.rotate(30.0f - (float)i * 60.0f, 0.0f, 0.0f, 1.0f);
            GlStateManager.translate(0.0f, f9 * (0.001f + (float)i * 0.003f) * 20.0f, 0.0f);
            GlStateManager.matrixMode(5888);
            ((ModelBase)t).render(entityLivingBase, f2, f3, f5, f6, f7, f8);
        }
        GlStateManager.matrixMode(5890);
        GlStateManager.loadIdentity();
        GlStateManager.matrixMode(5888);
        GlStateManager.enableLighting();
        GlStateManager.depthMask(true);
        GlStateManager.depthFunc(515);
        GlStateManager.disableBlend();
    }

    private ResourceLocation getArmorResource(ItemArmor itemArmor, boolean bl) {
        return this.getArmorResource(itemArmor, bl, null);
    }

    private ResourceLocation getArmorResource(ItemArmor itemArmor, boolean bl, String string) {
        ResourceLocation resourceLocation;
        ItemArmor.ArmorMaterial armorMaterial = itemArmor.getArmorMaterial();
        int n = 4 * armorMaterial.ordinal();
        if (bl) {
            n += 2;
        }
        if (string != null) {
            ++n;
        }
        if ((resourceLocation = ARMOR_TEXTURES[n]) == null) {
            String string2 = "textures/models/armor/" + armorMaterial.getName() + "_layer_" + (bl ? 2 : 1) + (string == null ? "" : "_" + string) + ".png";
            resourceLocation = LayerArmorBase.ARMOR_TEXTURES[n] = new ResourceLocation(string2);
        }
        return resourceLocation;
    }

    protected abstract void initArmor();

    protected abstract void setModelPartVisible(T var1, int var2);

    public ResourceLocation getArmorResource(Entity entity, ItemStack itemStack, int n, String string) {
        return this.getArmorResource((ItemArmor)itemStack.getItem(), this.isSlotForLeggings(n), string);
    }
}

