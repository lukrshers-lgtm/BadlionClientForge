/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.BetterFramesConfig;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02438_Vb;
import net.badlion.a.C02524_XH;
import net.badlion.a.C05125_db;

public class C01882_LB {
    private int arY = 0;
    private int arZ = -1;
    private long asa = 0L;
    private double asb = 0.0;

    public int getScroll() {
        return this.arY;
    }

    private double Md() {
        long l = System.currentTimeMillis();
        if (l > this.asa) {
            return this.arY;
        }
        double d2 = C02524_XH.sin(1.5707963267948966 * (1.0 - (double)(this.asa - l) / 100.0));
        return this.asb + d2 * ((double)this.arY - this.asb);
    }

    private void Me() {
        this.asb = this.Md();
        this.asa = System.currentTimeMillis() + 100L;
    }

    public int bz(int n) {
        if (n < this.arY) {
            this.Me();
            this.arY = n;
        }
        return this.arY;
    }

    public void bA(int n) {
        if (n == -1 || this.arZ != n) {
            this.arZ = n;
            this.arY = 0;
            this.asa = 0L;
        }
    }

    public void Mf() {
        C02438_Vb c02438_Vb;
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ != null && (c02438_Vb = c02374_UQ.Zi()) != null && C05125_db.minecraft.UT() != null && C05125_db.minecraft.Vp() != 0) {
            this.Me();
            this.arY += -C05125_db.minecraft.Vp() / 120;
            this.arY = Math.max(0, this.arY);
        }
    }

    public <T> List<T> t(List<T> list) {
        BetterFramesConfig betterFramesConfig = C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
        if (betterFramesConfig.getScrollableTooltip().isFalse() || betterFramesConfig.getScrollableTooltipSmooth().isTrue()) {
            return list;
        }
        int n = C05125_db.jK.bz(list.size());
        if (n != -1) {
            list = list.subList(n, Math.min(list.size(), n + (betterFramesConfig.getScrollableSizeLimit().isTrue() ? betterFramesConfig.getScrollableMaxHeight().intValue() : list.size())));
        }
        return list;
    }

    public int bB(int n) {
        BetterFramesConfig betterFramesConfig = C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
        if (betterFramesConfig.getScrollableTooltipSmooth().isFalse()) {
            return 0;
        }
        int n2 = n * 10;
        int n3 = (int)(this.Md() * 10.0);
        int n4 = n2 + 8 - C05125_db.minecraft.UL();
        if (n4 < 0) {
            this.arY = 0;
            return 0;
        }
        this.arY = Math.min(this.arY, n4 / 10 + 1);
        if (n3 > n4) {
            return -n4;
        }
        return -n3;
    }

    public boolean Mg() {
        BetterFramesConfig betterFramesConfig = C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
        if (betterFramesConfig.getScrollableTooltipSmooth().isTrue()) {
            return false;
        }
        return this.getScroll() > 0;
    }
}

