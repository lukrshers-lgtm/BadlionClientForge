/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.StringUtils
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collections;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02464_WA;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C03847_aeV;
import net.badlion.a.C05125_db;
import org.apache.commons.lang3.StringUtils;

public class C03848_aeW
extends C03847_aeV {
    @Override
    public String get() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<String>();
        arrayList.add(C02489_WZ.getTextWithoutFormattingCodes(c02374_UQ.Zb().ajp()));
        C02464_WA c02464_WA = c02374_UQ.Zd();
        if (c02464_WA == null) {
            return null;
        }
        for (C02374_UQ c02374_UQ2 : C05125_db.minecraft.kA().anh()) {
            if (c02374_UQ2.lb() || c02374_UQ2.Zd() == null || !c02374_UQ2.Zd().a(c02464_WA)) continue;
            arrayList.add(C02489_WZ.getTextWithoutFormattingCodes(c02374_UQ2.Zb().ajp()));
        }
        Collections.sort(arrayList);
        return StringUtils.join(arrayList, (String)",");
    }
}

