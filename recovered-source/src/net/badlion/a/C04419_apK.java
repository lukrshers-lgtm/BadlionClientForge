/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C02489_WZ;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04114_ajX;
import net.badlion.a.C04418_apJ;
import net.badlion.a.C05125_db;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C04419_apK
extends C04418_apJ {
    public C04419_apK() {
        super("SkyblockRiftTimeBar", C04114_ajX.BAR);
    }

    @Override
    public MutableBoolean aVh() {
        return C05125_db.getInstance().getActiveModProfile().getSkyblockAddons().enableRiftTimerBar;
    }

    @Override
    public C02615_Yt getParentMod() {
        return C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
    }

    @Override
    protected float getValue() {
        int n = this.aVg();
        if (n == 0) {
            return 1.0f;
        }
        int n2 = this.aVf();
        return C02524_XH.v((float)n2 / (float)n, 0.0f, 1.0f);
    }

    @Override
    protected C02489_WZ g(C04083_ait c04083_ait) {
        return C05125_db.getInstance().getActiveModProfile().getSkyblockAddons().riftTimerBarColor;
    }
}

