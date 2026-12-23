/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Locale;
import net.badlion.a.C01764_Iq;
import net.badlion.a.C05496_kb;

class C05499_ke
implements C01764_Iq.N02551_a {
    final /* synthetic */ C05496_kb Cr;

    C05499_ke(C05496_kb c05496_kb) {
        this.Cr = c05496_kb;
    }

    @Override
    public void slide(C01764_Iq<?> c01764_Iq, float f) {
        C05496_kb.a(this.Cr).setValue((double)f);
        C05496_kb.b(this.Cr).ca(String.format(Locale.ROOT, "%.2f", C05496_kb.a(this.Cr).getValue()));
    }
}

