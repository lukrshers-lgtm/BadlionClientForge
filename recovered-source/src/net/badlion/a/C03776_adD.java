/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03770_acy;
import net.badlion.a.C03773_adA;
import net.badlion.a.C03786_adN;
import net.badlion.a.C03824_adz;

class C03776_adD
implements C03786_adN<C03770_acy.N04868_a> {
    final /* synthetic */ String aWO;
    final /* synthetic */ C03824_adz aWP;
    final /* synthetic */ C03773_adA aWN;

    C03776_adD(C03773_adA c03773_adA, String string, C03824_adz c03824_adz) {
        this.aWN = c03773_adA;
        this.aWO = string;
        this.aWP = c03824_adz;
    }

    public void b(C03770_acy.N04868_a n04868_a) {
        n04868_a.h(this.aWO, this.aWP.atR()).j(n04868_a.ab("coinsHover"), this.aWO, this.aWP.atT(), this.aWP.atV()).send();
    }

    @Override
    public /* synthetic */ void accept(Object object) {
        this.b((C03770_acy.N04868_a)object);
    }
}

