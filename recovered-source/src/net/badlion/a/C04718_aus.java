/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C02675_a;
import net.badlion.a.C04717_aur;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C04718_aus
implements C07049_cx<MutableBoolean> {
    final /* synthetic */ C04717_aur chM;

    C04718_aus(C04717_aur c04717_aur) {
        this.chM = c04717_aur;
    }

    public void g(MutableBoolean mutableBoolean) {
        if (C04717_aur.a(this.chM).getValue().booleanValue()) {
            C02675_a c02675_a = C05125_db.getInstance().getModProfileManager().aoo();
            if (mutableBoolean.getValue().booleanValue()) {
                c02675_a.a(C04717_aur.b(this.chM));
            } else {
                c02675_a.b(C04717_aur.b(this.chM));
            }
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.g((MutableBoolean)object);
    }
}

