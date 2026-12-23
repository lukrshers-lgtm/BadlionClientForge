/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01428_CY;
import net.badlion.a.C01483_Da;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C04852_axT;
import net.badlion.a.C04896_ayK;
import net.badlion.a.C05125_db;
import net.badlion.a.C06285_zV;

public class C04897_ayL
extends C01428_CY
implements C06285_zV.N07684_b {
    private final List<C04852_axT> coi;
    private final List<C04896_ayK> coj;
    private final Runnable cok;

    public C04897_ayL(float f2, List<C04852_axT> list, Runnable runnable, C02613_Yr c02613_Yr, Runnable runnable2) {
        this.bT("waypoint-group-list-elm");
        this.h(f2, 0.0f, f2, Float.MAX_VALUE);
        this.coi = list;
        this.cok = runnable2;
        this.a((C01483_Da c01483_Da, C01483_Da c01483_Da2, C01428_CY c01428_CY) -> {
            for (C04896_ayK c04896_ayK : this.coj) {
                c04896_ayK.aKJ();
            }
            C05125_db.jp.b(() -> this.Hv.zG().aV(16), 0L);
            return true;
        });
        this.c((C01483_Da c01483_Da, C01483_Da c01483_Da2, C01428_CY c01428_CY) -> {
            C05125_db.jp.b(runnable, 0L);
            if (!(c01428_CY instanceof C04897_ayL)) {
                return false;
            }
            C04852_axT c04852_axT = ((C04896_ayK)c01483_Da.BP()).bmX();
            C04852_axT c04852_axT2 = c01483_Da2 == null ? null : ((C04896_ayK)c01483_Da2.BP()).bmX();
            list.remove(c04852_axT);
            int n = c04852_axT2 == null ? 0 : list.indexOf(c04852_axT2) + 1;
            list.add(n, c04852_axT);
            return true;
        });
        this.e((C01483_Da c01483_Da, C01483_Da c01483_Da2, C01428_CY c01428_CY) -> c01428_CY == this);
        this.bR(false);
        ArrayList<C04896_ayK> arrayList = new ArrayList<C04896_ayK>();
        for (C04852_axT c04852_axT : this.coi) {
            C04896_ayK c04896_ayK = C04896_ayK.a(f2, runnable, c04852_axT, this.coi, c02613_Yr, this::bmY);
            arrayList.add(c04896_ayK);
            this.d(new C01483_Da(c04896_ayK));
        }
        this.coj = arrayList;
    }

    @Override
    public void aK(String string) {
    }

    @Override
    public String BS() {
        return "";
    }

    @Override
    public void reset() {
    }

    public void bmY() {
        for (C04896_ayK c04896_ayK : this.coj) {
            c04896_ayK.bmY();
        }
        if (this.cok == null) {
            return;
        }
        this.cok.run();
    }
}

