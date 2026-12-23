/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04114_ajX;
import net.badlion.a.C04418_apJ;
import net.badlion.a.C04569_asB;
import net.badlion.a.C05125_db;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C04420_apL
extends C04418_apJ {
    public C04420_apL() {
        super("SkyblockRiftTimeTextBar", C04114_ajX.TEXT);
    }

    @Override
    public MutableBoolean aVh() {
        return C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().enableRiftTimerText;
    }

    @Override
    protected String aHJ() {
        return C04569_asB.an((long)this.aVf() * 1000L);
    }

    @Override
    protected C02489_WZ g(C04083_ait c04083_ait) {
        return C05125_db.getInstance().getActiveModProfile().getSkyblockAddons().riftTimerTextColor;
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Rift Timer Tex", new Object[0]);
    }
}

