/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02466_WC;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03686_abT;
import net.badlion.a.C04708_aui;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.util.C07042_cq;
import org.apache.commons.lang3.mutable.MutableInt;

public class C04584_asQ
extends C06681_bF {
    private final transient C04708_aui aUG;
    private final transient MutableInt akX = new MutableInt(-1);

    public C04584_asQ() {
        super("SleepTimer", "", true, new C02618_Yw[0]);
        this.h(new C04991_b(C05521_l.MIDDLE_RIGHT, 0.5208333f, 0.09259259f, 350.0f, 30.0f, 1920, 1080));
        this.aUG = new C04708_aui(this);
    }

    @Override
    public boolean isEnabled() {
        return C05125_db.getInstance().getActiveModProfile().getSurvival().bbN();
    }

    @Override
    public void setEnabled(boolean bl) {
        super.setEnabled(C05125_db.getInstance().getActiveModProfile().getSurvival().bbN());
    }

    @Override
    public boolean isShowInModslist() {
        return false;
    }

    @Override
    public void eF(boolean bl) {
        int n;
        C02599_Yd c02599_Yd;
        this.aDZ();
        this.aUG.c(0.0f, 0.0f, this.ayh(), this.ayg(), this.graphicModeSettings.jg());
        if (bl) {
            this.a(new C07042_cq(this.akX, C01883_LC.b("Sleep In {0} minutes {1} seconds", 1, 23), (C02797_aCO)this.graphicModeSettings.ji()));
            this.aEa();
            return;
        }
        C02466_WC c02466_WC = C05125_db.minecraft.VY();
        if (c02466_WC == null) {
            c02599_Yd = C05125_db.minecraft.kA();
            if (c02599_Yd == null) {
                this.a(new C07042_cq(this.akX, C01883_LC.b("Not in game", new Object[0]), (C02797_aCO)this.graphicModeSettings.ji()));
                this.aEa();
                return;
            }
            n = (int)(C03686_abT.asj() % 24000L);
        } else {
            c02599_Yd = c02466_WC.p(C05125_db.minecraft.UQ().WM());
            if (c02599_Yd == null) {
                this.a(new C07042_cq(this.akX, C01883_LC.b("Not in game", new Object[0]), (C02797_aCO)this.graphicModeSettings.ji()));
                this.aEa();
                return;
            }
            n = (int)(c02599_Yd.and() % 24000L);
        }
        int n2 = this.gN(n);
        if (n2 == -1 || c02599_Yd.cB(1.0f) >= 4.0f) {
            this.a(new C07042_cq(this.akX, C01883_LC.b("Can Sleep.", new Object[0]), (C02797_aCO)this.graphicModeSettings.ji()));
        } else {
            int n3 = n2 / 1200;
            int n4 = n2 % 1200 / 20;
            if (n3 == 0) {
                this.a(new C07042_cq(this.akX, C01883_LC.b("Sleep In {0} seconds", n4), (C02797_aCO)this.graphicModeSettings.ji()));
            } else {
                this.a(new C07042_cq(this.akX, C01883_LC.b("Sleep In {0} minutes {1} seconds", n3, n4), (C02797_aCO)this.graphicModeSettings.ji()));
            }
        }
        this.aEa();
    }

    public int gN(int n) {
        if (n >= 12542 && n <= 23459) {
            return -1;
        }
        if (n < 12542) {
            return 12542 - n;
        }
        return 24000 - n + 12542;
    }
}

