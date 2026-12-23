/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer;

import java.util.Collection;
import net.badlion.a.C02535_XS;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05651_nX;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.mods.render.C06720_bs;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.inventory.Container;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.ResourceLocation;

public abstract class InventoryEffectRenderer
extends GuiContainer {
    private boolean hasActivePotionEffects;

    public InventoryEffectRenderer(Container container) {
        super(container);
    }

    @Override
    public void initGui() {
        super.initGui();
        this.updateActivePotionEffects();
    }

    protected void updateActivePotionEffects() {
        if (!this.mc.thePlayer.getActivePotionEffects().isEmpty()) {
            this.guiLeft = Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getCenteredPotionInventory().isFalse() && Wrapper.getInstance().getActiveModProfile().getPotionStatus().bfj() ? 160 + (this.width - this.xSize - 200) / 2 : (this.width - this.xSize) / 2;
            this.hasActivePotionEffects = true;
        } else {
            this.guiLeft = (this.width - this.xSize) / 2;
            this.hasActivePotionEffects = false;
        }
    }

    @Override
    public void drawScreen(int n, int n2, float f2) {
        if (C05125_db.getInstance().fI().p(C05651_nX.class) && C04617_asx.isOnSkyblock()) {
            return;
        }
        super.drawScreen(n, n2, f2);
        if (this.hasActivePotionEffects && Wrapper.getInstance().getActiveModProfile().getPotionStatus().bfj()) {
            this.drawActivePotionEffects();
        }
    }

    private void drawActivePotionEffects() {
        int n = this.guiLeft - 124;
        int n2 = this.guiTop;
        int n3 = 166;
        Collection<PotionEffect> collection = this.mc.thePlayer.getActivePotionEffects();
        if (!collection.isEmpty()) {
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.disableLighting();
            int n4 = 33;
            if (collection.size() > 5) {
                n4 = 132 / (collection.size() - 1);
            }
            for (PotionEffect potionEffect : this.mc.thePlayer.getActivePotionEffects()) {
                Object object;
                Potion potion = Potion.potionTypes[potionEffect.getPotionID()];
                C05125_db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().ark();
                this.mc.getTextureManager().bindTexture(inventoryBackground);
                this.drawTexturedModalRect(n, n2, 0, 166, 140, 32);
                if (potion.hasStatusIcon()) {
                    int n5 = potion.getStatusIconIndex();
                    GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
                    this.drawTexturedModalRect(n + 6, n2 + 7, 0 + n5 % 8 * 18, 198 + n5 / 8 * 18, 18, 18);
                } else if ((potion == Potion.heal || potion == Potion.harm || potion == Potion.saturation && potion.getName().contains(".")) && (object = C06720_bs.ccs.get(potion.getName().split("\\.")[1])) != null) {
                    this.mc.getTextureManager().bindTexture((ResourceLocation)object.getResourceLocation());
                    boolean bl = potion == Potion.saturation;
                    GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
                    C05265_gI.b((float)(n + (bl ? 3 : 2)), (float)(n2 + (bl ? 3 : 2)), 0.0f, 0.0f, bl ? 23.0f : 27.0f, bl ? 23.0f : 27.0f);
                }
                object = I18n.format(potion.getName(), new Object[0]);
                if (potionEffect.getAmplifier() == 1) {
                    object = (String)object + " " + I18n.format("enchantment.level.2", new Object[0]);
                } else if (potionEffect.getAmplifier() == 2) {
                    object = (String)object + " " + I18n.format("enchantment.level.3", new Object[0]);
                } else if (potionEffect.getAmplifier() == 3) {
                    object = (String)object + " " + I18n.format("enchantment.level.4", new Object[0]);
                } else if (potionEffect.getAmplifier() > 3) {
                    object = (String)object + " " + C02535_XS.dZ(potionEffect.getAmplifier() + 1);
                }
                this.fontRendererObj.drawStringWithShadow((String)object, n + 10 + 18, n2 + 6, 0xFFFFFF);
                String string = C02535_XS.t(Potion.getDurationString(potionEffect), potionEffect.getDuration());
                this.fontRendererObj.drawStringWithShadow(string, n + 10 + 18, n2 + 6 + 10, 0x7F7F7F);
                n2 += n4;
            }
        }
    }
}

