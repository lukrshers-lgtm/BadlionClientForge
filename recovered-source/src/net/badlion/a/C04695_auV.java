/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C04681_auH;
import net.badlion.a.C04696_auW;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C04695_auV
implements C07049_cx<MutableBoolean> {
    final /* synthetic */ C04681_auH cif;

    C04695_auV(C04681_auH c04681_auH) {
        this.cif = c04681_auH;
    }

    public void g(MutableBoolean mutableBoolean) {
        C05125_db.jn.clearCache();
        for (C04696_auW c04696_auW : C04681_auH.e(this.cif)) {
            c04696_auW.getGraphicModeSettings().jq().setValue(mutableBoolean.getValue());
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.g((MutableBoolean)object);
    }
}

