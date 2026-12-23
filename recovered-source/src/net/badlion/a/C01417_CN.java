/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01425_CV;
import net.badlion.a.C01813_Jm;
import net.badlion.a.C02361_UD;
import net.badlion.a.C02362_UE;

public class C01417_CN
extends C01325_Ab<C01417_CN> {
    private final C01425_CV abC;

    public C01417_CN(C02362_UE c02362_UE, List<C02361_UD> list, C01813_Jm c01813_Jm) {
        this.bT("data-pack-file-tree");
        this.abC = new C01425_CV(c02362_UE, list, c01813_Jm);
        this.y(this.abC);
    }

    public void a(C02362_UE c02362_UE, List<C02361_UD> list) {
        this.abC.c(c02362_UE);
        this.abC.a(list, false);
    }
}

