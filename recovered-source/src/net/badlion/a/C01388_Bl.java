/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C01387_Bk;
import net.badlion.a.C01389_Bm;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C01388_Bl
implements C07049_cx<MutableBoolean> {
    final /* synthetic */ C01387_Bk ZI;

    C01388_Bl(C01387_Bk c01387_Bk) {
        this.ZI = c01387_Bk;
    }

    public void g(MutableBoolean mutableBoolean) {
        C01389_Bm c01389_Bm = new C01389_Bm(this);
        C02807_aCY c02807_aCY = C05125_db.getInstance().eY();
        if (mutableBoolean.booleanValue()) {
            c02807_aCY.b(this.ZI.Cf, (C07049_cx<Boolean>)c01389_Bm);
        } else {
            c02807_aCY.a(this.ZI.Cf, (C07049_cx<Boolean>)c01389_Bm);
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.g((MutableBoolean)object);
    }
}

