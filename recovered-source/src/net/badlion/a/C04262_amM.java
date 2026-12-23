/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.math.BigInteger;
import net.badlion.a.C02507_Wr;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04607_asn;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06942_ab;

public class C04262_amM {
    public void bs(int n, int n2) {
        String string = this.fD(true);
        if (string == null) {
            return;
        }
        float f2 = C05125_db.minecraft.UP().cq(string);
        C05125_db.minecraft.UP().c(string, (float)n - f2 / 2.0f, n2, -1, true);
    }

    public void aOu() {
        String string = this.fD(false);
        if (string == null) {
            return;
        }
        C02507_Wr c02507_Wr = C05125_db.minecraft.UT().afR();
        C02555_Xm[] c02555_XmArray = c02507_Wr.afI();
        c02555_XmArray[0] = C06942_ab.mp(string);
        c02507_Wr.a(c02555_XmArray);
    }

    private String fD(boolean bl) {
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        if (c04083_ait.calcInSigns.isFalse() || !C04617_asx.isOnSkyblock() || C05125_db.minecraft.UT() == null) {
            return null;
        }
        C02507_Wr c02507_Wr = C05125_db.minecraft.UT().afR();
        if (c02507_Wr == null) {
            return null;
        }
        C02555_Xm[] c02555_XmArray = c02507_Wr.afI();
        if (c02555_XmArray.length < 2 || !c02555_XmArray[1].ajq().startsWith("^^^^^^^^^^^")) {
            return null;
        }
        String string = c02555_XmArray[0].ajq();
        double d2 = C04607_asn.jX(string);
        if (Double.isNaN(d2) || Double.isInfinite(d2)) {
            return null;
        }
        String string2 = BigInteger.valueOf((long)d2).toString();
        if (string2.length() > 30 || string2.equals(string)) {
            return null;
        }
        if (bl) {
            return string + " = " + string2;
        }
        return string2;
    }
}

