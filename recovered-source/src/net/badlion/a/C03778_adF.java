/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03770_acy;
import net.badlion.a.C03773_adA;
import net.badlion.a.C03786_adN;

class C03778_adF
implements C03786_adN<C03770_acy.N04868_a> {
    final /* synthetic */ C03773_adA aWN;

    C03778_adF(C03773_adA c03773_adA) {
        this.aWN = c03773_adA;
    }

    public void b(C03770_acy.N04868_a n04868_a) {
        n04868_a.h(this.aWN.atX()).j(n04868_a.ab("tipsHover"), this.aWN.atZ(), this.aWN.aub()).send();
    }

    @Override
    public /* synthetic */ void accept(Object object) {
        this.b((C03770_acy.N04868_a)object);
    }
}

