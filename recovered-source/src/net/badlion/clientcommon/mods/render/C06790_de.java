/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import net.badlion.a.C05298_gp;
import net.badlion.clientcommon.mods.render.C06787_db;
import net.badlion.clientcommon.util.C07049_cx;

class C06790_de
implements C07049_cx<String> {
    final /* synthetic */ C06787_db ceP;

    C06790_de(C06787_db c06787_db) {
        this.ceP = c06787_db;
    }

    public void av(String string) {
        C06787_db.a(this.ceP, string);
        C06787_db.a(this.ceP, new C05298_gp(string));
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

