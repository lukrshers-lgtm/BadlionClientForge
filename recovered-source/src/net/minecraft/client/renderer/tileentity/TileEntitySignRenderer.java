/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.minecraft.client.renderer.tileentity;

import java.util.List;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C07004_bk;
import net.badlion.clientcommon.util.C07056_h;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiUtilRenderComponents;
import net.minecraft.client.gui.inventory.GuiEditSign;
import net.minecraft.client.model.ModelSign;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.init.Blocks;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class TileEntitySignRenderer
extends TileEntitySpecialRenderer<TileEntitySign> {
    private static final ResourceLocation SIGN_TEXTURE = new ResourceLocation("textures/entity/sign.png");
    private final ModelSign model = new ModelSign();

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void renderTileEntityAt(TileEntitySign tileEntitySign, double d2, double d3, double d4, float f2, int n) {
        Block block = tileEntitySign.getBlockType();
        C06920_aF.glPushMatrix();
        C06920_aF.identity(false);
        float f3 = 0.6666667f;
        if (block == Blocks.standing_sign) {
            C06920_aF.glTranslatef((float)d2 + 0.5f, (float)d3 + 0.75f * f3, (float)d4 + 0.5f);
            float f4 = (float)(tileEntitySign.getBlockMetadata() * 360) / 16.0f;
            C06920_aF.glRotatef(-f4, 0.0f, 1.0f, 0.0f);
            this.model.signStick.showModel = true;
        } else {
            int n2 = tileEntitySign.getBlockMetadata();
            float f5 = 0.0f;
            if (n2 == 2) {
                f5 = 180.0f;
            }
            if (n2 == 4) {
                f5 = 90.0f;
            }
            if (n2 == 5) {
                f5 = -90.0f;
            }
            C06920_aF.glTranslatef((float)d2 + 0.5f, (float)d3 + 0.75f * f3, (float)d4 + 0.5f);
            C06920_aF.glRotatef(-f5, 0.0f, 1.0f, 0.0f);
            C06920_aF.glTranslatef(0.0f, -0.3125f, -0.4375f);
            this.model.signStick.showModel = false;
        }
        if (n >= 0) {
            this.bindTexture(DESTROY_STAGES[n]);
            GlStateManager.matrixMode(5890);
            GlStateManager.pushMatrix();
            GlStateManager.scale(4.0f, 2.0f, 1.0f);
            GlStateManager.translate(0.0625f, 0.0625f, 0.0625f);
            GlStateManager.matrixMode(5888);
        } else {
            this.bindTexture(SIGN_TEXTURE);
        }
        GlStateManager.enableRescaleNormal();
        GlStateManager.pushMatrix();
        GlStateManager.scale(f3, -f3, -f3);
        this.model.renderSign();
        GlStateManager.popMatrix();
        TileEntitySign tileEntitySign2 = null;
        if (Minecraft.getMinecraft().currentScreen != null && Minecraft.getMinecraft().currentScreen instanceof GuiEditSign) {
            GuiEditSign guiEditSign = (GuiEditSign)Minecraft.getMinecraft().currentScreen;
            tileEntitySign2 = guiEditSign.tileSign;
        }
        if (this.isSignWritten(tileEntitySign) || tileEntitySign.lineBeingEdited != -1) {
            boolean bl = C07056_h.cCy;
            C07056_h.cCy = C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().hasSignOptimizations();
            try {
                FontRenderer fontRenderer = this.getFontRenderer();
                float f6 = 0.015625f * f3;
                C06920_aF.glTranslatef(0.0f, 0.5f * f3, 0.07f * f3);
                C06920_aF.glScalef(f6, -f6, f6);
                GL11.glNormal3f((float)0.0f, (float)0.0f, (float)(-1.0f * f6));
                GlStateManager.depthMask(false);
                GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
                int n3 = 0;
                if (n < 0) {
                    for (int i = 0; i < tileEntitySign.signText.length; ++i) {
                        String string;
                        if (tileEntitySign.signText[i] == null) continue;
                        IChatComponent iChatComponent = tileEntitySign.signText[i];
                        boolean bl2 = iChatComponent.getUnformattedText().isEmpty();
                        List<IChatComponent> list = GuiUtilRenderComponents.splitText(iChatComponent, 90, fontRenderer, false, true);
                        String string2 = string = list != null && list.size() > 0 ? list.get(0).getFormattedText() : "";
                        if (i == tileEntitySign.lineBeingEdited) {
                            string = "> " + string + " <";
                            fontRenderer.drawString(string, -fontRenderer.getStringWidth(string) / 2, i * 10 - tileEntitySign.signText.length * 5, n3);
                            continue;
                        }
                        if (bl2) continue;
                        if (tileEntitySign.equals(tileEntitySign2) || !C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().hasSignOptimizations()) {
                            fontRenderer.drawString(string, -fontRenderer.getStringWidth(string) / 2, i * 10 - tileEntitySign.signText.length * 5, n3);
                            continue;
                        }
                        C05125_db.jn.a(C07004_bk.N08588_b.SIGN, tileEntitySign.renderIdList.get(i), string, -fontRenderer.getStringWidth(string) / 2, i * 10 - tileEntitySign.signText.length * 5, n3, false);
                    }
                }
            }
            finally {
                C07056_h.cCy = bl;
            }
        }
        GlStateManager.depthMask(true);
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        C06920_aF.glPopMatrix();
        if (n >= 0) {
            GlStateManager.matrixMode(5890);
            GlStateManager.popMatrix();
            GlStateManager.matrixMode(5888);
        }
    }

    public boolean isSignWritten(TileEntitySign tileEntitySign) {
        for (int i = 0; i < tileEntitySign.signText.length; ++i) {
            if (tileEntitySign.signText[i] == null || tileEntitySign.signText[i].getUnformattedText().isEmpty()) continue;
            return true;
        }
        return false;
    }
}

