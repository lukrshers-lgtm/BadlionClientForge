/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collections;
import java.util.List;
import net.badlion.a.C04267_amR;
import net.badlion.a.C05692_oL;
import net.badlion.a.C05695_oO;

class C05696_oP
implements Runnable {
    final /* synthetic */ List Jr;
    final /* synthetic */ List Js;
    final /* synthetic */ List Jt;
    final /* synthetic */ C05695_oO Ju;

    C05696_oP(C05695_oO c05695_oO, List list, List list2, List list3) {
        this.Ju = c05695_oO;
        this.Jr = list;
        this.Js = list2;
        this.Jt = list3;
    }

    @Override
    public void run() {
        C05692_oL.b(this.Ju.Jq).Bi();
        C05692_oL.c(this.Ju.Jq).clear();
        this.Ju.Jq.j(this.Jr);
        this.Ju.Jq.j(this.Js);
        C05692_oL.d(this.Ju.Jq).l(C05692_oL.a(this.Ju.Jq, C04267_amR.ENDERCHEST, Collections.emptyList()));
        C05692_oL.d(this.Ju.Jq).Bl();
        C05692_oL.e(this.Ju.Jq).l(C05692_oL.a(this.Ju.Jq, C04267_amR.BACKPACK, this.Jt));
        C05692_oL.e(this.Ju.Jq).Bl();
        C05692_oL.b(this.Ju.Jq).l(C05692_oL.c(this.Ju.Jq));
        C05692_oL.b(this.Ju.Jq).Bl();
    }
}

