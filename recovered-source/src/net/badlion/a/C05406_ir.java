/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.common.base.Function;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01324_Aa;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01426_CW;
import net.badlion.a.C01427_CX;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05363_iA;
import net.badlion.a.C05364_iB;
import net.badlion.a.C05365_iC;
import net.badlion.a.C05366_iD;
import net.badlion.a.C05407_is;
import net.badlion.a.C05408_it;
import net.badlion.a.C05409_iu;
import net.badlion.a.C05410_iv;
import net.badlion.a.C05411_iw;
import net.badlion.a.C05412_ix;
import net.badlion.a.C05413_iy;
import net.badlion.a.C05414_iz;
import net.badlion.a.C05794_qH;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C05406_ir
extends C05794_qH {
    private final Map<String, Function<String, C06310_zu<?>>> Bj = new HashMap();

    public C05406_ir() {
        this.pA();
        JsonObject jsonObject = C05125_db.getInstance().fv().bpT();
        String string = jsonObject.has("title") ? jsonObject.get("title").getAsString() : C01883_LC.b("Badlion Client Patch Notes", new Object[0]);
        String string2 = jsonObject.get("name").getAsString();
        String string3 = jsonObject.has("link") ? jsonObject.get("link").getAsString() : "https://www.badlion.net/forum/category/2";
        C06310_zu[] c06310_zuArray = new C06310_zu[4];
        c06310_zuArray[0] = new C01324_Aa().bT("patch-notes-menu-header-container");
        c06310_zuArray[1] = new C01426_CW(3.0f).bT("patch-notes-menu-badlion-divider");
        C06309_zt c06309_zt = (C06309_zt)((C06309_zt)new C06309_zt().bT("patch-notes-menu-main-container")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("patch-notes-menu-title-container")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("patch-notes-menu-title-left-container")).d(new C06310_zu[]{new C01331_Ah(string).bT("patch-notes-menu-title-text")}), ((C06309_zt)new C06309_zt().bT("patch-notes-menu-title-right-container")).d(new C06310_zu[]{new C01331_Ah(string2).bT("patch-notes-menu-title-date"), ((C01300_AC)((C01300_AC)new C01300_AC(C05272_gP.vs).bT("patch-notes-menu-title-link-icon")).f(new C05407_is(this, string3))).d(new C06310_zu[]{new C01730_II(C01883_LC.b("View on forum", new Object[0]), new String[0]).a(C01731_IJ.N02504_a.LEFT)})})}), new C01427_CX().bT("patch-notes-menu-title-divider")});
        c06310_zuArray[2] = c06309_zt;
        c06310_zuArray[3] = ((C01325_Ab)new C01325_Ab().bT("patch-notes-menu-footer-container")).d(new C06310_zu[]{((C01312_AO)new C01312_AO(C01883_LC.b("Full Patch Notes", new Object[0])).bT("patch-notes-menu-footer-button")).f(new C05411_iw(this, string3))});
        C01325_Ab c01325_Ab = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("patch-notes-menu-container")).d(c06310_zuArray);
        JsonArray jsonArray = jsonObject.get("text").getAsJsonArray();
        for (JsonElement jsonElement : jsonArray) {
            String string4 = jsonElement.getAsString();
            boolean bl = false;
            for (Map.Entry<String, Function<String, C06310_zu<?>>> entry : this.Bj.entrySet()) {
                if (!string4.startsWith(entry.getKey())) continue;
                string4 = string4.replace(entry.getKey(), "");
                c06309_zt.y((C06310_zu)entry.getValue().apply((Object)string4));
                bl = true;
                break;
            }
            if (bl) continue;
            c06309_zt.y((C06310_zu<?>)new C01331_Ah(string4).bT("patch-notes-menu-line"));
        }
        this.p(c01325_Ab);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    private void pA() {
        this.Bj.put("[h1]", new C05412_ix(this));
        this.Bj.put("[h2]", new C05413_iy(this));
        this.Bj.put("[h3]", new C05414_iz(this));
        this.Bj.put("[h4]", new C05363_iA(this));
        this.Bj.put("[h5]", new C05364_iB(this));
        this.Bj.put("[h6]", new C05365_iC(this));
        this.Bj.put("[ul]", new C05366_iD(this));
        this.Bj.put("[i]", new C05408_it(this));
        this.Bj.put("[b]", new C05409_iu(this));
        this.Bj.put("[u]", new C05410_iv(this));
    }
}

