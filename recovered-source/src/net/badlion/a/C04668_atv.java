/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C04661_ato;
import net.badlion.a.C05125_db;
import net.badlion.a.C05823_qk;
import net.badlion.a.C06223_yM;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C04668_atv
implements C07049_cx<MutableBoolean> {
    final /* synthetic */ C04661_ato bZg;

    C04668_atv(C04661_ato c04661_ato) {
        this.bZg = c04661_ato;
    }

    public void g(MutableBoolean mutableBoolean) {
        if (mutableBoolean.booleanValue() && !C04661_ato.a(this.bZg).bcv()) {
            C04661_ato.a(this.bZg).gh(true);
            C05823_qk c05823_qk = new C05823_qk(C01883_LC.b("Anti-cheat Notice", new Object[0]), C01883_LC.b("The following option may be considered an unfair advantage and may be punished: {0}* Inventory Sneak", "\n"), C01883_LC.b("Okay", new Object[0]), null, null);
            C05125_db.getInstance().fI().a((C06223_yM)c05823_qk, true);
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.g((MutableBoolean)object);
    }
}

