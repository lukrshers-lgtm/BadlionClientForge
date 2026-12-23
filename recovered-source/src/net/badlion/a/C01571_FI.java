/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01570_FH;
import net.badlion.a.C01764_Iq;
import net.badlion.a.C01768_Iu;
import net.badlion.a.C01769_Iv;

class C01571_FI
implements C01764_Iq.N02551_a {
    final /* synthetic */ C01764_Iq.N02551_a agE;
    final /* synthetic */ C01769_Iv agF;
    final /* synthetic */ C01570_FH agG;

    C01571_FI(C01570_FH c01570_FH, C01764_Iq.N02551_a n02551_a, C01769_Iv c01769_Iv) {
        this.agG = c01570_FH;
        this.agE = n02551_a;
        this.agF = c01769_Iv;
    }

    @Override
    public void slide(C01764_Iq<?> c01764_Iq, float f) {
        if (this.agE != null) {
            this.agE.slide(c01764_Iq, f);
        }
        if (this.agF.Gv() != null) {
            this.agF.Gv().ck(this.agG.a((C01768_Iu<?>)c01764_Iq));
        }
    }
}

