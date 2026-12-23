/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Locale;
import net.badlion.a.C01760_Im;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C05692_oL;
import net.badlion.a.C06272_zI;
import net.badlion.clientcommon.util.C07049_cx;

class C05693_oM
implements C07049_cx<String> {
    final /* synthetic */ C05692_oL Jq;

    C05693_oM(C05692_oL c05692_oL) {
        this.Jq = c05692_oL;
    }

    public void av(String string) {
        if (string.isEmpty()) {
            for (C01760_Im c01760_Im : C05692_oL.a(this.Jq)) {
                C06272_zI c06272_zI = c01760_Im.BC();
                if (c06272_zI == null) continue;
                c01760_Im.bU("skyblock-pages-inventory-item-active");
            }
            return;
        }
        String string2 = string.toLowerCase(Locale.ROOT);
        for (C01760_Im c01760_Im : C05692_oL.a(this.Jq)) {
            C06272_zI c06272_zI = c01760_Im.BC();
            if (c06272_zI == null) continue;
            C02444_Vh c02444_Vh = c06272_zI.BB();
            if (c02444_Vh.getDisplayName().toLowerCase(Locale.ROOT).contains(string2)) {
                c01760_Im.bT("skyblock-pages-inventory-item-active");
                continue;
            }
            if (!c01760_Im.getClasses().contains("skyblock-pages-inventory-item-active")) continue;
            c01760_Im.bU("skyblock-pages-inventory-item-active");
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

