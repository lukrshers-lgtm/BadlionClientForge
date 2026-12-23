/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.BufferedWriter;
import java.io.IOException;
import java.util.Set;
import net.badlion.a.C02718_aAp;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07072_x;

class C02719_aAq
implements Runnable {
    final /* synthetic */ Set cqq;
    final /* synthetic */ C02718_aAp cqr;

    C02719_aAq(C02718_aAp c02718_aAp, Set set) {
        this.cqr = c02718_aAp;
        this.cqq = set;
    }

    @Override
    public void run() {
        try (BufferedWriter bufferedWriter = C07072_x.v(C02718_aAp.xs());){
            C05125_db.iR.toJson((Object)this.cqq, (Appendable)bufferedWriter);
        }
        catch (IOException iOException) {
            C02718_aAp.eR().error("Failed to save skins", (Throwable)iOException);
        }
    }
}

