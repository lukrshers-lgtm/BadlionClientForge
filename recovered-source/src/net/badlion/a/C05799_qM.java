/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.badlion.a.C01299_AB;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01341_Ar;
import net.badlion.a.C01347_Ax;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02027_No;
import net.badlion.a.C05125_db;
import net.badlion.a.C05794_qH;
import net.badlion.a.C05800_qN;
import net.badlion.a.C05801_qO;
import net.badlion.a.C05802_qP;
import net.badlion.a.C05803_qQ;
import net.badlion.a.C05804_qR;
import net.badlion.a.C06310_zu;

public class C05799_qM
extends C05794_qH {
    public static boolean LF = false;
    private static final Set<N07182_a> LG = EnumSet.allOf(N07182_a.class);
    private final Set<N07182_a> LH = EnumSet.noneOf(N07182_a.class);
    private final C01347_Ax<?> LI;

    public C05799_qM() {
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        c06310_zuArray[0] = ((C01325_Ab)new C01325_Ab().bT("product-popup-header")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("We want to hear from you!", new Object[0])).bT("product-popup-header-text"), new C01299_AB("product").f(new C05800_qN(this))});
        c06310_zuArray[1] = ((C01325_Ab)new C01325_Ab().bT("product-popup-content")).l(this.getContent());
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        this.LI = (C01347_Ax)new C01347_Ax("product-submit", C01883_LC.b("Submit", new Object[0])).f(new C05801_qO(this));
        c06310_zuArray2[0] = this.LI;
        c06310_zuArray2[1] = new C01312_AO("product-skip", C01883_LC.b("Skip", new Object[0])).f(new C05802_qP(this));
        c06310_zuArray[2] = ((C01325_Ab)new C01325_Ab().bT("product-popup-footer")).d(c06310_zuArray2);
        Object t = ((C01325_Ab)new C01325_Ab().bT("product-popup-main")).d(c06310_zuArray);
        this.LI.Ce().e(new C05803_qQ(this));
        this.ar(false);
        this.p((C06310_zu<?>)t);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    private List<C06310_zu<?>> getContent() {
        ArrayList arrayList = new ArrayList();
        arrayList.add((C06310_zu<?>)new C01331_Ah(C01883_LC.b("What was your main reason to download Badlion Client?", new Object[0])).bT("product-popup-content-text"));
        ArrayList<N07182_a> arrayList2 = new ArrayList<N07182_a>(LG);
        Collections.shuffle(arrayList2);
        for (N07182_a n07182_a : arrayList2) {
            arrayList.add((C06310_zu<?>)((C01325_Ab)new C01325_Ab().bT("product-popup-content-entry")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b(n07182_a.getMessage(), new Object[0])).bT("product-popup-content-entry-text"), new C01341_Ar(new C05804_qR(this, n07182_a), false).bT("product-popup-content-entry-checkbox")}));
        }
        return arrayList;
    }

    private void as(boolean bl) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("mc_version", C05125_db.minecraft.getVersionName());
        for (N07182_a n07182_a : N07182_a.values()) {
            jsonObject.addProperty(n07182_a.name().toLowerCase(Locale.ROOT), Boolean.valueOf(bl && this.LH.contains((Object)n07182_a)));
        }
        C05125_db.getInstance().fn().a(C02027_No.CLIENT_FIRST_TIME_POPUP, jsonObject);
    }

    static /* synthetic */ void a(C05799_qM c05799_qM, boolean bl) {
        c05799_qM.as(bl);
    }

    static /* synthetic */ Set a(C05799_qM c05799_qM) {
        return c05799_qM.LH;
    }

    static /* synthetic */ C01347_Ax b(C05799_qM c05799_qM) {
        return c05799_qM.LI;
    }

    public static enum N07182_a {
        FPS_IMPROVEMENTS(C01883_LC.cW("FPS Improvements")),
        GENERAL_MODS(C01883_LC.cW("General Mods")),
        SKYBLOCK_MODS(C01883_LC.cW("Skyblock Mods")),
        PVP(C01883_LC.cW("PvP")),
        ALL_IN_ONE(C01883_LC.cW("All In One Client"));

        private final String message;

        private N07182_a(String string2) {
            this.message = string2;
        }

        public String getMessage() {
            return C01883_LC.translate(this.message, new Object[0]);
        }
    }
}

