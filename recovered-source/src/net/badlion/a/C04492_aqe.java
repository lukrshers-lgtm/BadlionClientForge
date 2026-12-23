/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01523_EN;
import net.badlion.a.C01643_Gb;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02437_Va;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02507_Wr;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04364_aoI;
import net.badlion.a.C04493_aqf;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C06942_ab;

public class C04492_aqe
extends C06223_yM {
    private static final Pattern bNr = Pattern.compile("^(.{1,30}) (.{1,30})");
    private static final int bNs = 60;
    private final C01523_EN<?> BI;
    private final C06310_zu<?> bNt;
    private final C02507_Wr bNu;
    private final boolean bNv;

    public C04492_aqe(C02507_Wr c02507_Wr, boolean bl) {
        this.bNu = c02507_Wr;
        this.bNv = bl;
        this.bQ("skyblock-ahbz-customsearch");
        C06310_zu[] c06310_zuArray = new C06310_zu[5];
        c06310_zuArray[0] = new C01331_Ah(C01883_LC.b("Enter Query:", new Object[0])).bT("ahbz-customsearch-title");
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        this.BI = (C01523_EN)new C01523_EN(string -> this.aWb(), this::aK).bT("ahbz-customsearch-search-field");
        c06310_zuArray2[0] = this.BI;
        c06310_zuArray2[1] = ((C01300_AC)new C01300_AC("ahbz-customsearch-search", C05272_gP.vr).f(() -> this.aK(this.BI.Eg().DU()))).b(C01328_Ae.N02077_a.BOTH);
        c06310_zuArray[1] = ((C06309_zt)new C06309_zt().bT("ahbz-customsearch-searchbar")).d(c06310_zuArray2);
        this.bNt = new C01325_Ab().bT("ahbz-customsearch-autocompletions");
        c06310_zuArray[2] = this.bNt;
        c06310_zuArray[3] = new C01331_Ah(C01883_LC.b("Past Searches:", new Object[0])).bT("ahbz-customsearch-title");
        c06310_zuArray[4] = ((C01325_Ab)new C01325_Ab().bT("ahbz-customsearch-pastsearches")).l(this.aWa());
        Object t = ((C01325_Ab)new C01325_Ab().bT("ahbz-customsearch")).d(c06310_zuArray);
        this.BI.Eg().bf(60);
        this.BI.Eg().cb(true);
        this.c(new C06310_zu[]{t});
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    @Override
    public void Y(boolean bl) {
        this.aK("");
    }

    private void aK(String string) {
        Iterable<String> iterable;
        C02555_Xm[] c02555_XmArray;
        C04493_aqf.bNw = true;
        if (!(string = string.trim()).isEmpty()) {
            c02555_XmArray = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
            iterable = this.bNv ? c02555_XmArray.pastAhSearches : c02555_XmArray.pastBzSearches;
            iterable.remove(string);
            if (iterable.size() == 5) {
                iterable.removeLast();
            }
            iterable.offerFirst((String)string);
        }
        if (!string.isEmpty() && (iterable = (c02555_XmArray = C05125_db.minecraft.UU().afw()).afC()) != null && !((C02555_Xm)iterable).ajp().contains("Cookie Buff\nNot active")) {
            String string2 = this.bNv ? "/ahsearch " : "/bz ";
            C05125_db.minecraft.UQ().dP(string2 + string);
            return;
        }
        c02555_XmArray = this.bNu.afI();
        int n = 30;
        if (string.length() > n) {
            Matcher matcher = bNr.matcher(string);
            if (matcher.matches()) {
                c02555_XmArray[0] = C06942_ab.mp(matcher.group(1));
                c02555_XmArray[1] = C06942_ab.mp(matcher.group(2));
            } else {
                c02555_XmArray[0] = C06942_ab.mp(string.substring(0, n - 1));
            }
        } else {
            c02555_XmArray[0] = C06942_ab.mp(string);
        }
        this.bNu.a(c02555_XmArray);
        this.bNu.close();
        if (!(C05125_db.minecraft.UQ().Zi() instanceof C02437_Va)) {
            C05125_db.minecraft.UQ().Zp();
        }
    }

    private List<C06310_zu<?>> aWa() {
        ArrayList arrayList = new ArrayList();
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        Deque<String> deque = this.bNv ? c04083_ait.pastAhSearches : c04083_ait.pastBzSearches;
        for (String string : deque) {
            arrayList.add((C06310_zu<?>)new C01312_AO("ahbz-customsearch-pastsearches-button", string).f(() -> this.aK(string)));
        }
        return arrayList;
    }

    private void aWb() {
        if (this.BI == null) {
            return;
        }
        String string = this.BI.Eg().DU();
        for (C06310_zu<?> object : this.bNt.getChildren()) {
            object.rE();
        }
        this.bNt.Bi();
        if (!string.isEmpty()) {
            for (C04364_aoI c04364_aoI : C04083_ait.bhy.m(string, this.bNv)) {
                List<String> list = c04364_aoI.BB().dB(false);
                String string2 = list.size() >= 2 ? list.get(1) : c04364_aoI.getInternalName();
                String string3 = c04364_aoI.ix(string2);
                this.bNt.y((C06310_zu<?>)new C01643_Gb(c04364_aoI.BB(), string3).f(() -> this.aK(C02489_WZ.getTextWithoutFormattingCodes(string3))));
            }
        }
        this.bNt.Bl();
    }
}

