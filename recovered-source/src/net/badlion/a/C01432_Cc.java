/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashSet;
import net.badlion.a.C01343_At;
import net.badlion.a.C01375_BY;
import net.badlion.a.C05125_db;

class C01432_Cc
implements C01343_At.N02094_a {
    final /* synthetic */ C01375_BY aal;

    C01432_Cc(C01375_BY c01375_BY) {
        this.aal = c01375_BY;
    }

    @Override
    public void onClick() {
        String string = C01375_BY.a(this.aal).brK();
        HashSet<String> hashSet = C05125_db.getInstance().fu().hi();
        HashSet<String> hashSet2 = C05125_db.getInstance().fu().hj();
        if (hashSet2.contains(string)) {
            hashSet2.remove(string);
            hashSet.remove(C01375_BY.a(this.aal).getName());
        } else {
            hashSet2.add(string);
            hashSet.add(C01375_BY.a(this.aal).getName());
        }
        this.aal.ZH = !this.aal.ZH;
        this.aal.ZF.pS();
        C05125_db.getInstance().fB();
    }
}

