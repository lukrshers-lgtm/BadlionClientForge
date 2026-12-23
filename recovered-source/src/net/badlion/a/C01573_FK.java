/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01570_FH;
import net.badlion.a.C01764_Iq;
import net.badlion.a.C01768_Iu;

class C01573_FK
implements C01764_Iq.N02551_a {
    final /* synthetic */ C01764_Iq.N02551_a agE;
    final /* synthetic */ C01570_FH agG;

    C01573_FK(C01570_FH c01570_FH, C01764_Iq.N02551_a n02551_a) {
        this.agG = c01570_FH;
        this.agE = n02551_a;
    }

    @Override
    public void slide(C01764_Iq<?> c01764_Iq, float f) {
        if (this.agE != null) {
            this.agE.slide(c01764_Iq, f);
        }
        if (C01570_FH.a(this.agG) != null) {
            C01570_FH.a(this.agG).ca(this.agG.a((C01768_Iu<?>)c01764_Iq));
        }
    }
}

