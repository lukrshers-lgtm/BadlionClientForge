/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03628_aaO;
import net.badlion.a.C03724_acE;
import net.badlion.a.C03728_acI;
import net.badlion.a.C03770_acy;
import net.badlion.a.C03786_adN;

class C03725_acF
implements C03786_adN<C03770_acy.N04868_a> {
    final /* synthetic */ C03728_acI aWm;
    final /* synthetic */ C03724_acE aWn;

    C03725_acF(C03724_acE c03724_acE, C03728_acI c03728_acI) {
        this.aWn = c03724_acE;
        this.aWm = c03728_acI;
    }

    public void b(C03770_acy.N04868_a n04868_a) {
        for (String string : this.aWm.a(C03628_aaO.aTy).aux()) {
            n04868_a.i(string);
        }
    }

    @Override
    public /* synthetic */ void accept(Object object) {
        this.b((C03770_acy.N04868_a)object);
    }
}

