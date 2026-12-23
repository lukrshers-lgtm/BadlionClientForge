/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01322_AY;
import net.badlion.a.C01340_Aq;
import net.badlion.a.C01346_Aw;
import net.badlion.a.C01570_FH;
import net.badlion.a.C01723_IB;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;

class C01575_FM
implements C07049_cx<Boolean> {
    final /* synthetic */ C01340_Aq agH;
    final /* synthetic */ C06310_zu agI;
    final /* synthetic */ C01570_FH agG;

    C01575_FM(C01570_FH c01570_FH, C01340_Aq c01340_Aq, C06310_zu c06310_zu) {
        this.agG = c01570_FH;
        this.agH = c01340_Aq;
        this.agI = c06310_zu;
    }

    public void f(Boolean bl) {
        if (this.agH != null) {
            this.agH.onClick();
            return;
        }
        if (this.agI instanceof C01346_Aw) {
            ((C01346_Aw)this.agI).onClick();
        } else if (this.agI instanceof C01723_IB) {
            ((C01723_IB)this.agI).GA();
        } else if (this.agI instanceof C01322_AY) {
            ((C01322_AY)this.agI).bI(false);
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.f((Boolean)object);
    }
}

