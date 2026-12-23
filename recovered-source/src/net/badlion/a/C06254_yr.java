/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.common.base.Function;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01324_Aa;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01634_GS;
import net.badlion.a.C01871_Kr;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05269_gM;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05794_qH;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06310_zu;

public class C06254_yr
extends C05794_qH {
    private final Map<String, Function<String, C06310_zu<?>>> Bj = new HashMap();

    public C06254_yr(C06223_yM c06223_yM) {
        this(c06223_yM, null);
    }

    public C06254_yr(C06223_yM c06223_yM, JsonObject jsonObject) {
        super(false);
        this.pA();
        this.b(c06223_yM);
        if (jsonObject == null) {
            jsonObject = C05125_db.getInstance().fv().bpT();
        }
        String string = jsonObject.has("link") ? jsonObject.get("link").getAsString() : "https://www.badlion.net/forum/category/2";
        C01325_Ab c01325_Ab = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("patchnotes-popup-container")).d(new C06310_zu[]{((C01324_Aa)new C01324_Aa().bT("patchnotes-popup-container-header")).BU(), ((C01325_Ab)new C01325_Ab().bT("patchnotes-popup-container-content")).l(this.e(jsonObject)), ((C01325_Ab)new C01325_Ab().bT("patchnotes-popup-container-footer")).d(new C06310_zu[]{((C01312_AO)new C01312_AO(C01883_LC.b("View More", new Object[0])).bT("patchnotes-popup-container-footer-button")).f(() -> C05125_db.minecraft.dI(string))})});
        C01325_Ab c01325_Ab2 = (C01325_Ab)((C01325_Ab)new C01325_Ab().y(c01325_Ab)).a(new C01871_Kr(true, 1.0f), new C01871_Kr(false, 1.0f));
        this.p(c01325_Ab2);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
        C05125_db.getInstance().fu().D(jsonObject.get("name").getAsString());
    }

    private List<C06310_zu<?>> e(JsonObject jsonObject) {
        String string;
        ArrayList arrayList = new ArrayList();
        C01328_Ae c01328_Ae = new C01328_Ae(C05272_gP.uQ);
        if (jsonObject.has("banner")) {
            string = jsonObject.get("banner").getAsString();
            c01328_Ae = new C01328_Ae("patchnotes-popup-banner").d(void_ -> {
                try {
                    C05125_db.jl.d("patchnotes-popup-banner", string, true);
                }
                catch (Exception exception) {
                    // empty catch block
                }
            });
        }
        arrayList.add((C06310_zu<?>)((C05269_gM)((C01328_Ae)c01328_Ae.bx(true)).a(C01328_Ae.N02077_a.VERTICAL)).p(1020.0f, 224.0f));
        if (jsonObject.has("text")) {
            string = jsonObject.get("text").getAsJsonArray();
            Iterator iterator = string.iterator();
            while (iterator.hasNext()) {
                JsonElement jsonElement = (JsonElement)iterator.next();
                String string2 = jsonElement.getAsString();
                boolean bl = false;
                for (Map.Entry<String, Function<String, C06310_zu<?>>> entry : this.Bj.entrySet()) {
                    if (!string2.startsWith(entry.getKey())) continue;
                    string2 = string2.replace(entry.getKey(), "");
                    arrayList.add((C06310_zu<?>)entry.getValue().apply((Object)string2));
                    bl = true;
                    break;
                }
                if (bl) continue;
                arrayList.add((C06310_zu<?>)new C01331_Ah(string2).bT("patch-notes-menu-line"));
            }
        }
        return arrayList;
    }

    private void pA() {
        this.Bj.put("[h1]", string -> (C01331_Ah)new C01331_Ah((String)string).bT("patch-notes-menu-h1"));
        this.Bj.put("[h2]", string -> (C01331_Ah)new C01331_Ah((String)string).bT("patch-notes-menu-h2"));
        this.Bj.put("[h3]", string -> (C01331_Ah)new C01331_Ah((String)string).bT("patch-notes-menu-h3"));
        this.Bj.put("[h4]", string -> (C01331_Ah)new C01331_Ah((String)string).bT("patch-notes-menu-h4"));
        this.Bj.put("[h5]", string -> (C01331_Ah)new C01331_Ah((String)string).bT("patch-notes-menu-h5"));
        this.Bj.put("[h6]", string -> (C01331_Ah)new C01331_Ah((String)string).bT("patch-notes-menu-h6"));
        this.Bj.put("[ul]", C01634_GS::new);
        this.Bj.put("[i]", string -> (C01331_Ah)new C01331_Ah("\u00a7o" + string).bT("patch-notes-menu-i"));
        this.Bj.put("[b]", string -> (C01331_Ah)new C01331_Ah("\u00a7l" + string).bT("patch-notes-menu-b"));
        this.Bj.put("[u]", string -> (C01331_Ah)new C01331_Ah("\u00a7n" + string).bT("patch-notes-menu-u"));
    }
}

