/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02178_Qg;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.MathHelper;

public class C02729_aB
extends GuiButton {
    private final C02178_Qg<?> eT;
    private boolean eP;
    private float eU;

    public C02729_aB(C02178_Qg<?> c02178_Qg, int n, int n2) {
        super(c02178_Qg.getId(), n, n2, c02178_Qg.getWidth(), c02178_Qg.getHeight(), c02178_Qg.getText());
        this.eT = c02178_Qg;
        this.eU = c02178_Qg.TT();
    }

    @Override
    protected void mouseDragged(Minecraft minecraft, int n, int n2) {
        if (this.visible) {
            if (this.eP) {
                this.E(n);
            }
            minecraft.getTextureManager().bindTexture(GuiButton.buttonTextures);
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            this.drawTexturedModalRect(this.xPosition + (int)(this.eU * (float)(this.width - 8)), this.yPosition, 0, 66, 4, 20);
            this.drawTexturedModalRect(this.xPosition + (int)(this.eU * (float)(this.width - 8)) + 4, this.yPosition, 196, 66, 4, 20);
        }
    }

    @Override
    public boolean mousePressed(Minecraft minecraft, int n, int n2) {
        if (super.mousePressed(minecraft, n, n2)) {
            this.E(n);
            this.eP = true;
            return true;
        }
        return false;
    }

    @Override
    public void mouseReleased(int n, int n2) {
        if (this.eP) {
            this.eT.TS();
        }
        this.eP = false;
    }

    @Override
    protected int getHoverState(boolean bl) {
        return 0;
    }

    private void E(int n) {
        float f2 = this.eU;
        this.eU = ((float)((n -= 8) - this.xPosition) + 4.0f) / ((float)this.width - 8.0f);
        this.eU = MathHelper.clamp_float(this.eU, 0.0f, 1.0f);
        if (this.eU != f2) {
            this.eT.bT(this.eU);
            this.eT.TR();
            this.displayString = this.eT.getText();
        }
        this.eU = this.eT.TT();
    }
}

