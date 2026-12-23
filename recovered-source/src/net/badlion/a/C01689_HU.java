/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C01688_HT;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C01689_HU
implements C07049_cx<MutableBoolean> {
    final /* synthetic */ C01688_HT ajX;

    C01689_HU(C01688_HT c01688_HT) {
        this.ajX = c01688_HT;
    }

    public void g(MutableBoolean mutableBoolean) {
        if (mutableBoolean.isTrue()) {
            for (C02804_aCV c02804_aCV : C05125_db.getInstance().eY().bsd().buL()) {
                if (c02804_aCV.brw() != C03374_aNI.HD_SKIN || c02804_aCV.brv() != C01688_HT.c(this.ajX).getId()) continue;
                C01688_HT.eR().debug("Enabling HD skin: " + c02804_aCV.brv());
                C05125_db.getInstance().eY().O(c02804_aCV);
                break;
            }
            C01688_HT.d(this.ajX).b(this.ajX);
        } else {
            for (C02804_aCV c02804_aCV : C05125_db.getInstance().eY().bse()) {
                if (c02804_aCV.brw() != C03374_aNI.HD_SKIN) continue;
                C01688_HT.eR().debug("Disabling HD skin: " + c02804_aCV.brv());
                C05125_db.getInstance().eY().N(c02804_aCV);
                break;
            }
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.g((MutableBoolean)object);
    }
}

