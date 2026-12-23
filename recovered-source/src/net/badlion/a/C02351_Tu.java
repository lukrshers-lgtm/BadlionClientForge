/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02107_PO;
import net.badlion.a.C02108_PP;
import net.badlion.a.C02174_Qc;
import net.badlion.a.C02348_Tr;

class C02351_Tu
implements C02174_Qc {
    final /* synthetic */ C02108_PP.N02956_a aKk;
    final /* synthetic */ C02348_Tr aKl;

    C02351_Tu(C02348_Tr c02348_Tr, C02108_PP.N02956_a n02956_a) {
        this.aKl = c02348_Tr;
        this.aKk = n02956_a;
    }

    @Override
    public int a(C02107_PO c02107_PO) {
        return c02107_PO.getWidth() - this.aKk.width - 20;
    }

    @Override
    public int b(C02107_PO c02107_PO) {
        return c02107_PO.getHeight();
    }
}

