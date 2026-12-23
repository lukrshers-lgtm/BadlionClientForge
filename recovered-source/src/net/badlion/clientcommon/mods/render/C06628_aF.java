/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C02107_PO;
import net.badlion.a.C02395_Ul;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.render.C06624_aB;

class C06628_aF
implements C02395_Ul {
    final /* synthetic */ C06624_aB cbz;

    C06628_aF(C06624_aB c06624_aB) {
        this.cbz = c06624_aB;
    }

    @Override
    public void onResize(C02107_PO c02107_PO, int n, int n2) {
        C05125_db.minecraft.k((C02508_Ws)null);
        this.cbz.bet();
    }
}

