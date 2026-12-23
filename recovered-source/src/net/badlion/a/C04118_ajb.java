/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Locale;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02381_UX;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02454_Vr;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C03584_aRf;
import net.badlion.a.C03586_aRh;
import net.badlion.a.C03587_aRi;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04569_asB;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06942_ab;
import org.jetbrains.annotations.NotNull;

public class C04118_ajb
implements C02454_Vr.N03326_a {
    @Override
    public String getCommandName() {
        return "price";
    }

    @Override
    public int abL() {
        return 0;
    }

    @Override
    public String abM() {
        return "/" + this.getCommandName();
    }

    @Override
    public List<String> abN() {
        return Collections.singletonList("worth");
    }

    @Override
    public void i(String[] stringArray) {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        C02444_Vh c02444_Vh = c02374_UQ.YL();
        if (c02444_Vh.isEmpty()) {
            C02555_Xm c02555_Xm = C06942_ab.a((Object)((Object)C02489_WZ.AQUA) + "[BLC] " + (Object)((Object)C02489_WZ.WHITE) + "You must be holding an item to use this command!", C02489_WZ.WHITE);
            C05125_db.minecraft.UQ().f(c02555_Xm);
            return;
        }
        C03587_aRi c03587_aRi = C04083_ait.bgY.a(c02444_Vh.aaO(), new C03584_aRf().id(true));
        if (c03587_aRi == null) {
            C02555_Xm c02555_Xm = C06942_ab.a((Object)((Object)C02489_WZ.AQUA) + "[BLC] " + (Object)((Object)C02489_WZ.WHITE) + "Failed to calculate item's worth!", C02489_WZ.WHITE);
            C05125_db.minecraft.UQ().f(c02555_Xm);
            return;
        }
        C02555_Xm c02555_Xm = C06942_ab.a((Object)((Object)C02489_WZ.AQUA) + "[BLC] " + (Object)((Object)C02489_WZ.GRAY) + "Price Analysis (Total: $" + (Object)((Object)C02489_WZ.GOLD) + String.format(Locale.ROOT, "%,.0f", c03587_aRi.ceK) + (Object)((Object)C02489_WZ.GRAY) + ")", C02489_WZ.WHITE);
        C05125_db.minecraft.UQ().f(c02555_Xm);
        int n = c02444_Vh.getStackSize();
        if (n > 1) {
            c02555_Xm = C06942_ab.a((Object)((Object)C02489_WZ.AQUA) + "[BLC] " + (Object)((Object)C02489_WZ.GRAY) + "Stack Price (Total: $" + (Object)((Object)C02489_WZ.GOLD) + String.format(Locale.ROOT, "%,.0f", c03587_aRi.ceK * (double)n) + (Object)((Object)C02489_WZ.GRAY) + ")", C02489_WZ.WHITE);
            C05125_db.minecraft.UQ().f(c02555_Xm);
        }
        ArrayList<C03586_aRh> arrayList = new ArrayList<C03586_aRh>(c03587_aRi.cZf.keySet());
        EnumMap<C03586_aRh, Double> enumMap = new EnumMap<C03586_aRh, Double>(C03586_aRh.class);
        for (C03586_aRh c03586_aRh3 : arrayList) {
            double d2 = 0.0;
            for (C03587_aRi.N04641_a n04641_a3 : c03587_aRi.cZf.get((Object)c03586_aRh3)) {
                d2 += n04641_a3.cZi;
            }
            enumMap.put(c03586_aRh3, d2);
        }
        arrayList.sort((c03586_aRh, c03586_aRh2) -> {
            double d2 = (Double)enumMap.get(c03586_aRh);
            double d3 = (Double)enumMap.get(c03586_aRh2);
            return Double.compare(d3, d2);
        });
        for (C03586_aRh c03586_aRh3 : arrayList) {
            c02555_Xm = C06942_ab.a((Object)((Object)C02489_WZ.LIGHT_PURPLE) + C04569_asB.kg(c03586_aRh3.name()) + (Object)((Object)C02489_WZ.GRAY) + ": $" + (Object)((Object)C02489_WZ.GOLD) + String.format(Locale.ROOT, "%,.0f", enumMap.get((Object)c03586_aRh3)), C02489_WZ.WHITE);
            List<C03587_aRi.N04641_a> list = c03587_aRi.cZf.get((Object)c03586_aRh3);
            list.sort((n04641_a, n04641_a2) -> Double.compare(n04641_a2.cZi, n04641_a.cZi));
            StringBuilder stringBuilder = new StringBuilder();
            for (C03587_aRi.N04641_a n04641_a3 : list) {
                if (stringBuilder.length() > 0) {
                    stringBuilder.append("\n");
                }
                stringBuilder.append((Object)C02489_WZ.WHITE);
                stringBuilder.append(C04569_asB.kg(n04641_a3.cZh));
                stringBuilder.append((Object)C02489_WZ.GRAY);
                if (n04641_a3.count != 1) {
                    stringBuilder.append(" x");
                    stringBuilder.append(n04641_a3.count);
                }
                stringBuilder.append(": $");
                stringBuilder.append((Object)C02489_WZ.GOLD);
                stringBuilder.append(String.format(Locale.ROOT, "%,.0f", n04641_a3.cZi));
            }
            c02555_Xm.c(c02555_Xm.ajx().c(C02381_UX.N03248_a.SHOW_TEXT, C06942_ab.mp(stringBuilder.toString())));
            C05125_db.minecraft.UQ().f(c02555_Xm);
        }
    }

    @Override
    @NotNull
    public List<String> j(String[] stringArray) {
        return new ArrayList<String>();
    }

    @Override
    public boolean isEnabled() {
        return C04617_asx.isOnSkyblock();
    }
}

