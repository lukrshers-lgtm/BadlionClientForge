/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06942_ab;

public class C06986_bS<T> {
    private C02555_Xm cIG;
    private C02555_Xm qE;
    private String byh;
    private boolean cIH;

    public void t(String string, boolean bl) {
        boolean bl2;
        boolean bl3 = this.byh == string;
        boolean bl4 = bl2 = this.cIH == bl;
        if (!bl3 || !bl2) {
            C02555_Xm c02555_Xm;
            boolean bl5;
            this.byh = string;
            this.cIH = bl;
            boolean bl6 = bl5 = !bl3;
            if (bl5) {
                this.cIG = c02555_Xm = C02489_WZ.getComponentWithFormattingCodesFromParagraph(string);
            } else {
                c02555_Xm = this.cIG;
            }
            if (!bl2) {
                c02555_Xm = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().triviaAskerSolver.a(c02555_Xm, false);
            }
            if (c02555_Xm == null) {
                c02555_Xm = C06942_ab.bBb();
            }
            this.qE = c02555_Xm;
        }
    }

    public C02555_Xm kE() {
        return this.qE;
    }

    public T bBh() {
        return (T)this.qE.aju();
    }
}

