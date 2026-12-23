/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01428_CY;
import net.badlion.a.C01483_Da;
import net.badlion.a.C01796_JV;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C04851_axS;
import net.badlion.a.C04852_axT;
import net.badlion.a.C04895_ayJ;
import net.badlion.a.C04900_ayO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05264_gH;
import net.badlion.a.C06285_zV;
import net.badlion.a.C06310_zu;
import net.badlion.a.C06312_zw;

public class C04898_ayM
extends C01428_CY
implements C06285_zV.N07684_b {
    private static boolean col = false;
    private final C04852_axT Fu;

    public C04898_ayM(float f2, C04852_axT c04852_axT, Runnable runnable, C02613_Yr c02613_Yr, Runnable runnable2) {
        this.Fu = c04852_axT;
        ((C01428_CY)this.a(new C01796_JV(C06312_zw.N07716_b.ROW, C06312_zw.N07717_c.FLEX_START))).h(f2, 0.0f, f2, Float.MAX_VALUE);
        this.a((C01483_Da c01483_Da, C01483_Da c01483_Da2, C01428_CY c01428_CY) -> {
            runnable2.run();
            C05125_db.jp.b(() -> this.Hv.zG().aV(16), 0L);
            return true;
        });
        this.c((C01483_Da c01483_Da, C01483_Da c01483_Da2, C01428_CY c01428_CY) -> {
            C04851_axS c04851_axS;
            C05125_db.jp.b(runnable, 0L);
            if (!(c01428_CY instanceof C04898_ayM)) {
                return false;
            }
            C04898_ayM c04898_ayM = (C04898_ayM)c01428_CY;
            boolean bl = c04898_ayM.Fu instanceof C04900_ayO || c04852_axT instanceof C04900_ayO;
            C04851_axS c04851_axS2 = ((C04895_ayJ)c01483_Da.BP()).bmW();
            C04851_axS c04851_axS3 = c04851_axS = c01483_Da2 == null ? null : ((C04895_ayJ)c01483_Da2.BP()).bmW();
            if (bl && c04898_ayM.Fu != c04852_axT) {
                if (!col) {
                    col = true;
                    C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Copying instead of moving!", new Object[0])).lN(C01883_LC.b("When drag-dropping a waypoint into/outof a synced group it will copy instead of move!", new Object[0])).hw(true).a(C03056_aHI.N04018_a.WARNING).byT());
                }
                c04851_axS2 = new C04851_axS(c04851_axS2);
            } else {
                c04852_axT.b(c04851_axS2);
            }
            int n = c04851_axS == null ? 0 : c04898_ayM.Fu.bmv().indexOf(c04851_axS) + 1;
            c04898_ayM.Fu.a(n, c04851_axS2);
            return true;
        });
        this.b((C01483_Da c01483_Da, C01483_Da c01483_Da2, C01428_CY c01428_CY) -> c01428_CY instanceof C04898_ayM);
        for (C04851_axS c04851_axS : this.Fu.bmv()) {
            this.d(new C01483_Da(C04895_ayJ.a(f2, c04851_axS, this.Fu, runnable, c02613_Yr)));
        }
    }

    @Override
    public void aK(String string) {
    }

    @Override
    public String BS() {
        return null;
    }

    @Override
    public void reset() {
    }

    public C01428_CY lh(String string) {
        throw new UnsupportedOperationException();
    }

    public C01428_CY r(String ... stringArray) {
        throw new UnsupportedOperationException();
    }

    @Override
    public /* synthetic */ C06310_zu c(String[] stringArray) {
        return this.r(stringArray);
    }

    @Override
    public /* synthetic */ C06310_zu bT(String string) {
        return this.lh(string);
    }

    @Override
    public /* synthetic */ C05264_gH b(String[] stringArray) {
        return this.r(stringArray);
    }

    @Override
    public /* synthetic */ C05264_gH an(String string) {
        return this.lh(string);
    }
}

