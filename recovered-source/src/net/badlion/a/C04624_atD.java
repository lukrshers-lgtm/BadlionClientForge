/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01764_Iq;
import net.badlion.a.C01883_LC;
import net.badlion.a.C04661_ato;
import net.badlion.a.C05125_db;
import net.badlion.a.C05823_qk;
import net.badlion.a.C06223_yM;

class C04624_atD
implements C01764_Iq.N02551_a {
    final /* synthetic */ C04661_ato bZg;

    C04624_atD(C04661_ato c04661_ato) {
        this.bZg = c04661_ato;
    }

    @Override
    public void slide(C01764_Iq<?> c01764_Iq, float f) {
        if (!C04661_ato.e(this.bZg)) {
            C04661_ato.b(this.bZg, true);
            C05823_qk c05823_qk = new C05823_qk(C01883_LC.b("Anticheat Notice", new Object[0]), C01883_LC.b("The following option may be considered an unfair advantage and may be punished: {0}* Fly Speed", "\n"), C01883_LC.b("Okay", new Object[0]), null, null);
            C05125_db.getInstance().fI().a((C06223_yM)c05823_qk, true);
        }
        C04661_ato.f(this.bZg).setValue((double)f);
    }
}

