/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02177_Qf;
import net.badlion.a.C04726_av;
import net.badlion.clientcommon.util.C06943_ac;

class C04832_ax
implements C06943_ac<C02177_Qf> {
    final /* synthetic */ C04726_av eQ;

    C04832_ax(C04726_av c04726_av) {
        this.eQ = c04726_av;
    }

    public void a(C02177_Qf c02177_Qf) {
        c02177_Qf.render(this.eQ.width, this.eQ.height);
    }

    @Override
    public /* synthetic */ void accept(Object object) {
        this.a((C02177_Qf)object);
    }
}

