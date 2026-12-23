/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.IOException;
import net.badlion.a.C02107_PO;
import net.badlion.a.C02277_SZ;
import net.badlion.a.C02394_Uk;
import net.badlion.a.C03330_aMR;
import net.badlion.a.C03410_aNs;
import net.badlion.a.C05125_db;

class C02339_Ti
implements C02394_Uk {
    final /* synthetic */ C03410_aNs aJR;
    final /* synthetic */ C03330_aMR aJK;
    final /* synthetic */ C02277_SZ aJL;

    C02339_Ti(C02277_SZ c02277_SZ, C03410_aNs c03410_aNs, C03330_aMR c03330_aMR) {
        this.aJL = c02277_SZ;
        this.aJR = c03410_aNs;
        this.aJK = c03330_aMR;
    }

    @Override
    public void c(C02107_PO c02107_PO) {
        if (this.aJR == null) {
            this.aJK.eT(false);
            try {
                this.aJK.close();
            }
            catch (IOException iOException) {
                C02277_SZ.LC().throwing((Throwable)iOException);
            }
            if (C05125_db.jV.b(this.aJK)) {
                try {
                    this.aJK.bGG();
                }
                catch (Exception exception) {
                    C02277_SZ.LC().throwing((Throwable)exception);
                }
            }
        }
    }
}

