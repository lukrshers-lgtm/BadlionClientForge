/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashSet;
import net.badlion.a.C01343_At;
import net.badlion.a.C01387_Bk;
import net.badlion.a.C05125_db;

class C01393_Bq
implements C01343_At.N02094_a {
    final /* synthetic */ C01387_Bk ZI;

    C01393_Bq(C01387_Bk c01387_Bk) {
        this.ZI = c01387_Bk;
    }

    @Override
    public void onClick() {
        String string = this.ZI.Cf.brK();
        HashSet<String> hashSet = C05125_db.getInstance().fu().hi();
        HashSet<String> hashSet2 = C05125_db.getInstance().fu().hj();
        if (hashSet2.contains(string)) {
            hashSet2.remove(string);
            hashSet.remove(this.ZI.Cf.getName());
        } else {
            hashSet2.add(string);
            hashSet.add(this.ZI.Cf.getName());
        }
        this.ZI.ZH = !this.ZI.ZH;
        this.ZI.ZF.pS();
        C05125_db.getInstance().fB();
    }
}

