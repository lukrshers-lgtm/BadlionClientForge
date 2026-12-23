/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02474_WK;
import net.badlion.a.C03924_aft;
import net.badlion.a.C05125_db;

public class C03923_afs {
    private C02474_WK bbv;
    private String bbw;
    private C02474_WK bbx;
    private C02474_WK bby;
    private boolean bbz;

    C03923_afs() {
    }

    public C02474_WK axr() {
        if (this.bbv == null && !this.bbz) {
            this.bbz = true;
            C05125_db.minecraft.Vy().a(C05125_db.minecraft.lT(), new C03924_aft(this), true);
        }
        return this.bbv;
    }

    public String axs() {
        return this.bbw;
    }

    public C02474_WK axt() {
        return this.bbx;
    }

    public C02474_WK axu() {
        return this.bby;
    }

    static /* synthetic */ C02474_WK a(C03923_afs c03923_afs, C02474_WK c02474_WK) {
        c03923_afs.bbv = c02474_WK;
        return c03923_afs.bbv;
    }

    static /* synthetic */ String a(C03923_afs c03923_afs, String string) {
        c03923_afs.bbw = string;
        return c03923_afs.bbw;
    }

    static /* synthetic */ String a(C03923_afs c03923_afs) {
        return c03923_afs.bbw;
    }

    static /* synthetic */ C02474_WK b(C03923_afs c03923_afs, C02474_WK c02474_WK) {
        c03923_afs.bbx = c02474_WK;
        return c03923_afs.bbx;
    }

    static /* synthetic */ C02474_WK c(C03923_afs c03923_afs, C02474_WK c02474_WK) {
        c03923_afs.bby = c02474_WK;
        return c03923_afs.bby;
    }
}

