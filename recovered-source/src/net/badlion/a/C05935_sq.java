/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01704_Hj;
import net.badlion.a.C05925_sg;
import net.badlion.clientcommon.util.C07040_co;

class C05935_sq
implements C07040_co<Boolean> {
    final /* synthetic */ C01704_Hj MW;
    final /* synthetic */ C05925_sg MT;

    C05935_sq(C05925_sg c05925_sg, C01704_Hj c01704_Hj) {
        this.MT = c05925_sg;
        this.MW = c01704_Hj;
    }

    public Boolean oX() {
        return C05925_sg.a(this.MT) != null && this.MW.FL().file.getName().equals(C05925_sg.a((C05925_sg)this.MT).file.getName());
    }

    @Override
    public /* synthetic */ Object get() {
        return this.oX();
    }
}

