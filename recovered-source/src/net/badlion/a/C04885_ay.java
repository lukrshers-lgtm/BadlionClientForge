/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02176_Qe;
import net.badlion.a.C04726_av;
import net.badlion.clientcommon.util.C06943_ac;

class C04885_ay
implements C06943_ac<C02176_Qe> {
    final /* synthetic */ C04726_av eQ;

    C04885_ay(C04726_av c04726_av) {
        this.eQ = c04726_av;
    }

    public void a(C02176_Qe c02176_Qe) {
        c02176_Qe.render(this.eQ.width, this.eQ.height);
    }

    @Override
    public /* synthetic */ void accept(Object object) {
        this.a((C02176_Qe)object);
    }
}

