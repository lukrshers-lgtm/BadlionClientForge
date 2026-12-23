/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01300_AC;
import net.badlion.a.C01626_GK;
import net.badlion.a.C01628_GM;
import net.badlion.a.C01630_GO;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03069_aHV;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06310_zu;

public class C01627_GL
extends C01626_GK {
    public C01627_GL(C03069_aHV c03069_aHV, boolean bl) {
        super(bl ? c03069_aHV.bze() : c03069_aHV.bzg(), bl ? c03069_aHV.bzf() : c03069_aHV.bzh(), new C02797_aCO(-592138));
        if (bl) {
            this.adb.d(new C06310_zu[]{((C01300_AC)new C01300_AC(C05272_gP.wt).f(new C01628_GM(this, c03069_aHV))).bT("party-menu-invite-accept"), ((C01300_AC)new C01300_AC(C05272_gP.wu).f(new C01630_GO(this, c03069_aHV))).bT("party-menu-invite-deny")});
        }
    }
}

