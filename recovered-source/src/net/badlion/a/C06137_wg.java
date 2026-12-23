/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01343_At;
import net.badlion.a.C05125_db;
import net.badlion.a.C06076_vY;
import net.badlion.a.C06136_wf;
import net.badlion.a.C06223_yM;

class C06137_wg
implements C01343_At.N02094_a {
    final /* synthetic */ C06136_wf QT;

    C06137_wg(C06136_wf c06136_wf) {
        this.QT = c06136_wf;
    }

    @Override
    public void onClick() {
        C06223_yM c06223_yM = C05125_db.getInstance().fI().k(C06076_vY.class);
        if (c06223_yM != null) {
            c06223_yM.g(C06136_wf.class);
        }
        this.QT.close();
    }
}

