/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01598_Fj;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C03119_aIS;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07015_bv;

public class C01754_Ig<T extends C01754_Ig<?>>
extends C01598_Fj<T> {
    public C01754_Ig(C03119_aIS.N04125_w n04125_w) {
        this(null, n04125_w);
    }

    public C01754_Ig(C03119_aIS c03119_aIS, C03119_aIS.N04125_w n04125_w) {
        this.aG((float)n04125_w.expPercent);
        if (c03119_aIS == null || !c03119_aIS.missingData.contains("SKILLS")) {
            this.y((C06310_zu<?>)new C01730_II(C01883_LC.b("Progress: {0}", n04125_w.maxed ? C01883_LC.b("Maxed", new Object[0]) : C07015_bv.ax(n04125_w.currentExperience) + " / " + C07015_bv.ax(n04125_w.requiredExperience)) + "\n" + C01883_LC.b("Total XP: {0}", C07015_bv.ax(n04125_w.totalExperience)), "sba-profile-viewer").a(C01731_IJ.N02504_a.UP));
        } else {
            this.y((C06310_zu<?>)new C01730_II((Object)((Object)C02489_WZ.RED) + C01883_LC.b("Missing data.", new Object[0]), "sba-profile-viewer").a(C01731_IJ.N02504_a.UP));
        }
    }

    public C01754_Ig(C03119_aIS.N04117_o n04117_o) {
        boolean bl = n04117_o.totalLevel == 500L;
        long l = n04117_o.totalExperience;
        long l2 = l % 100L;
        float f2 = bl ? 1.0f : (float)l2 / 100.0f;
        this.aG(f2);
        String string = C01883_LC.b("Total Experience: {0}", String.valueOf(n04117_o.totalExperience));
        String string2 = C01883_LC.b("Progress: {0}", bl ? C01883_LC.b("Maxed", new Object[0]) : C07015_bv.ax(l2) + " / 100");
        this.d(new C06310_zu[]{new C01730_II(string + "\n\n" + string2, "sba-profile-viewer").a(C01731_IJ.N02504_a.UP)});
    }

    public C01754_Ig(C03119_aIS.N04103_a n04103_a) {
        this.aG((float)n04103_a.progress);
        this.y((C06310_zu<?>)new C01730_II(C01883_LC.b("Total Kills: {0}", C07015_bv.aJ(n04103_a.totalKills)) + "\n" + C01883_LC.b("Kills until next level: {0}", C07015_bv.aJ(n04103_a.killsToNextLevel)), "sba-profile-viewer").a(C01731_IJ.N02504_a.UP));
    }

    public C01754_Ig(double d2, double d3, double d4, boolean bl) {
        this.aG((float)d2);
        this.d(new C06310_zu[]{new C01730_II(C01883_LC.b("Progress: {0}", bl ? C01883_LC.b("Maxed", new Object[0]) : C07015_bv.ax(d3) + " / " + C07015_bv.ax(d4)), "sba-profile-viewer").a(C01731_IJ.N02504_a.UP)});
    }

    public C01754_Ig(double d2, int n, boolean bl) {
        this.aG((float)d2);
        this.d(new C06310_zu[]{new C01730_II(C01883_LC.b("Level: {0}", bl ? C01883_LC.b("Maxed", new Object[0]) : Integer.valueOf(n)), "sba-profile-viewer").a(C01731_IJ.N02504_a.UP)});
    }
}

