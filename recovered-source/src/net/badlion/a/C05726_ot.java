/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import net.badlion.a.C01428_CY;
import net.badlion.a.C01483_Da;
import net.badlion.a.C03887_afI;
import net.badlion.a.C03890_afL;
import net.badlion.a.C05125_db;
import net.badlion.a.C05724_or;
import net.badlion.a.C05725_os;

class C05726_ot
implements C01428_CY.N02183_a {
    final /* synthetic */ C05725_os HT;

    C05726_ot(C05725_os c05725_os) {
        this.HT = c05725_os;
    }

    @Override
    public boolean onMove(C01483_Da c01483_Da, C01483_Da c01483_Da2, C01428_CY c01428_CY) {
        C03887_afI c03887_afI = C05125_db.getInstance().getActiveModProfile().getQuickPlay();
        ArrayList arrayList = (ArrayList)c03887_afI.axN();
        int n = C05725_os.a(this.HT).c(c01483_Da);
        C05724_or c05724_or = (C05724_or)c01483_Da.BP();
        if (c05724_or.tq() == null) {
            return false;
        }
        int n2 = arrayList.indexOf(c05724_or.tq());
        C03890_afL c03890_afL = (C03890_afL)arrayList.get(n);
        arrayList.set(n, c05724_or.tq());
        arrayList.set(n2, c03890_afL);
        c03887_afI.a(arrayList);
        C05125_db.getInstance().getModProfileManager().aof();
        return true;
    }
}

