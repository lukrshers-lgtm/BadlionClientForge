/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C04681_auH;
import net.badlion.a.C04685_auL;
import net.badlion.a.C04696_auW;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C04691_auR
implements C07049_cx<MutableBoolean> {
    final /* synthetic */ C04685_auL cih;

    C04691_auR(C04685_auL c04685_auL) {
        this.cih = c04685_auL;
    }

    public void g(MutableBoolean mutableBoolean) {
        C05125_db.jn.clearCache();
        for (C04696_auW c04696_auW : C04681_auH.c(this.cih.cif)) {
            c04696_auW.getGraphicModeSettings().jn().setValue(mutableBoolean.getValue());
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.g((MutableBoolean)object);
    }
}

