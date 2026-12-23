/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03890_afL;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06310_zu;

public class C05724_or
extends C01348_Ay<C05724_or> {
    private final C03890_afL HR;

    public C05724_or(C03890_afL c03890_afL) {
        this.HR = c03890_afL;
        ((C05724_or)((C05724_or)this.Bc()).bT("quickplay-game")).d(new C06310_zu[]{new C01328_Ae(this.HR.aya()).bT("quickplay-game-icon"), new C01331_Ah(this.HR.getName()).bT("quickplay-game-text")});
    }

    public C05724_or() {
        this.HR = null;
        ((C05724_or)((C05724_or)this.Bc()).bT("quickplay-game")).d(new C06310_zu[]{new C01328_Ae(C05272_gP.xr).bT("quickplay-game-icon"), new C01331_Ah(C01883_LC.cW("Party Mode")).bT("quickplay-game-text")});
    }

    public C03890_afL tq() {
        return this.HR;
    }
}

