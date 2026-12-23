/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collections;
import java.util.List;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01418_CO;
import net.badlion.a.C01421_CR;
import net.badlion.a.C01813_Jm;
import net.badlion.a.C02361_UD;
import net.badlion.a.C02362_UE;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06288_zY;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C06942_ab;

public class C01425_CV
extends C06310_zu<C01425_CV> {
    private final C01328_Ae<?> CF;
    private final C06288_zY<?> abK;
    private final C06309_zt abI;
    private final C01813_Jm textData;

    public C01425_CV(C02362_UE c02362_UE, List<C02361_UD> list, C01813_Jm c01813_Jm) {
        this.textData = c01813_Jm;
        this.bT("data-pack-file-tree-folder");
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        this.CF = (C01328_Ae)((C01328_Ae)((C01328_Ae)((C01328_Ae)new C01328_Ae(C05272_gP.zd).bT("data-pack-file-tree-folder-icon")).bj(true)).p(c01813_Jm.Ji(), c01813_Jm.Ji())).a(c01813_Jm.getTextColor());
        c06310_zuArray[0] = this.CF;
        this.abK = (C06288_zY)((C06288_zY)new C06288_zY(C06942_ab.bBb()).bT("data-pack-file-tree-folder-name")).a(c01813_Jm);
        c06310_zuArray[1] = this.abK;
        this.abI = (C06309_zt)new C06309_zt().bT("data-pack-file-tree-folder-childs");
        c06310_zuArray[2] = this.abI;
        this.d(c06310_zuArray);
        this.c(c02362_UE);
        this.a(list, true);
    }

    public void c(C02362_UE c02362_UE) {
        if (c02362_UE != null) {
            this.CF.f(false, true);
            this.abK.c(c02362_UE.Wu());
            this.abK.oA();
        } else {
            this.CF.f(true, true);
            this.abK.c((C02555_Xm)null);
        }
    }

    public void a(List<C02361_UD> list, boolean bl) {
        if (!bl) {
            for (C06310_zu<?> object : this.abI.getChildren()) {
                object.rE();
            }
            this.abI.Bi();
        }
        if (list != null && list.size() > 0) {
            Collections.sort(list, C01421_CR.COMPARATOR);
            for (C02361_UD c02361_UD : list) {
                if (c02361_UD.Wq() == C02361_UD.N03224_a.DIRECTORY) {
                    this.abI.y(new C01421_CR(c02361_UD, this.textData));
                    continue;
                }
                this.abI.y(new C01418_CO(c02361_UD, this.textData));
            }
        }
    }
}

