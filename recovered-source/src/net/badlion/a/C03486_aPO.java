/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02503_Wn;
import net.badlion.a.C02504_Wo;
import net.badlion.a.C02505_Wp;
import net.badlion.a.C03487_aPP;
import net.badlion.a.C03488_aPQ;
import net.minecraft.client.gui.GuiIngame;
import net.minecraft.entity.boss.BossStatus;

public class C03486_aPO
implements C02503_Wn {
    private final GuiIngame cVW;
    private C02504_Wo cVX;
    private C02505_Wp cVY;

    public C03486_aPO(GuiIngame guiIngame) {
        this.cVW = guiIngame;
    }

    @Override
    public C02504_Wo afu() {
        if (this.cVX == null) {
            this.cVX = new C03487_aPP(this.cVW.getChatGUI());
        }
        return this.cVX;
    }

    @Override
    public void k(int n, int n2, int n3, int n4, int n5, int n6) {
        this.cVW.drawTexturedModalRect(n, n2, n3, n4, n5, n6);
    }

    @Override
    public void a(int n, int n2, int n3, int n4, int n5, float f2, float f3, float f4, float f5) {
        throw new UnsupportedOperationException("1.14 method");
    }

    @Override
    public int afv() {
        return this.cVW.remainingHighlightTicks;
    }

    @Override
    public C02505_Wp afw() {
        if (this.cVY == null) {
            this.cVY = new C03488_aPQ(this.cVW.getTabList());
        }
        return this.cVY;
    }

    @Override
    public boolean afx() {
        return BossStatus.bossName != null && BossStatus.statusBarTime > 0;
    }

    public GuiIngame bJv() {
        return this.cVW;
    }
}

