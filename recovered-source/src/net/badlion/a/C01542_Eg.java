/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import net.badlion.a.C01541_Ef;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02027_No;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07049_cx;

class C01542_Eg
implements C07049_cx<String> {
    final /* synthetic */ C01541_Ef adw;

    C01542_Eg(C01541_Ef c01541_Ef) {
        this.adw = c01541_Ef;
    }

    public void av(String string) {
        if (C01541_Ef.a(this.adw).isHidden()) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("type", "escape_menu_blc");
            C05125_db.getInstance().fn().a(C02027_No.CLIENT_GLOBAL_SEARCH_OPENED, jsonObject);
        }
        C01541_Ef.a(this.adw).bj(false);
        C01541_Ef.a(this.adw).AY();
        C01541_Ef.b(this.adw).Eg().setPlaceholder(C01883_LC.b("Start typing to search...", new Object[0]));
        C01541_Ef.b(this.adw).K(1.0f);
        C01541_Ef.b(this.adw).AY();
        this.adw.Bl();
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

