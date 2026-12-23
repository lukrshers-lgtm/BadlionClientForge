/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06310_zu;

public class C01600_Fl<T extends C01600_Fl<?>>
extends C01325_Ab<T> {
    public C01600_Fl() {
        this("");
    }

    public C01600_Fl(String string) {
        ((C01600_Fl)((C01600_Fl)this.bT("logo")).bT(string + "-logo")).d(new C06310_zu[]{((C01328_Ae)((C01328_Ae)((C01328_Ae)new C01328_Ae(C05272_gP.uA).bT("logo-icon")).bT(string + "-logo-icon")).bx(true)).a(C01328_Ae.N02077_a.HORIZONTAL), ((C01331_Ah)new C01331_Ah("BADLION CLIENT").bT("logo-text")).bT(string + "-logo-text")});
    }
}

