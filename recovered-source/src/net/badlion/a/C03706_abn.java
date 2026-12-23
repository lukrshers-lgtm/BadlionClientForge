/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import net.badlion.a.C03704_abl;
import net.badlion.a.C03849_aeX;
import net.badlion.a.C05125_db;

class C03706_abn
implements Runnable {
    final /* synthetic */ String aUJ;
    final /* synthetic */ C03704_abl aUI;

    C03706_abn(C03704_abl c03704_abl, String string) {
        this.aUI = c03704_abl;
        this.aUJ = string;
    }

    @Override
    public void run() {
        ArrayList<C03849_aeX> arrayList = C05125_db.getInstance().fd().fK(this.aUJ);
        if (arrayList.size() == 0) {
            return;
        }
        this.aUI.a(arrayList, arrayList.get(0).awB());
    }
}

