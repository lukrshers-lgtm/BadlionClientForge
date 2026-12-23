/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import java.util.Map;
import net.badlion.a.C03119_aIS;
import net.badlion.a.C04267_amR;
import net.badlion.a.C05125_db;
import net.badlion.a.C05692_oL;
import net.badlion.a.C05696_oP;
import net.badlion.clientcommon.util.C07049_cx;

class C05695_oO
implements C07049_cx<Map<C04267_amR, C03119_aIS.N04122_t>> {
    final /* synthetic */ C05692_oL Jq;

    C05695_oO(C05692_oL c05692_oL) {
        this.Jq = c05692_oL;
    }

    public void g(Map<C04267_amR, C03119_aIS.N04122_t> map) {
        List list = C05692_oL.a(this.Jq, map, C04267_amR.ENDERCHEST);
        List list2 = C05692_oL.a(this.Jq, map, C04267_amR.BACKPACK);
        List list3 = C05692_oL.a(this.Jq, map);
        C05125_db.jp.b(new C05696_oP(this, list, list2, list3), 0L);
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.g((Map)object);
    }
}

