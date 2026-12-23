/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Date;
import net.badlion.a.C01883_LC;
import net.badlion.a.C06038_un;
import net.badlion.clientcommon.util.C07040_co;

class C06040_up
implements C07040_co<String> {
    final /* synthetic */ C06038_un Pl;

    C06040_up(C06038_un c06038_un) {
        this.Pl = c06038_un;
    }

    @Override
    public String get() {
        long l = C06038_un.a(this.Pl).getLongValue();
        return C01883_LC.b("Starting time: ", new Object[0]) + C06038_un.b(this.Pl).format(new Date(l));
    }
}

