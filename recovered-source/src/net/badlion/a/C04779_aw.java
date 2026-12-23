/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02115_PW;
import net.badlion.a.C04726_av;
import net.badlion.clientcommon.util.C06943_ac;

class C04779_aw
implements C06943_ac<C02115_PW> {
    final /* synthetic */ C04726_av eQ;

    C04779_aw(C04726_av c04726_av) {
        this.eQ = c04726_av;
    }

    public void a(C02115_PW c02115_PW) {
        c02115_PW.aI(this.eQ.width, this.eQ.height);
    }

    @Override
    public /* synthetic */ void accept(Object object) {
        this.a((C02115_PW)object);
    }
}

