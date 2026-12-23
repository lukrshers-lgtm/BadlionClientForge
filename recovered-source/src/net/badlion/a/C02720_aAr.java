/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.BufferedReader;
import java.io.Reader;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Callable;
import net.badlion.a.C02717_aAo;
import net.badlion.a.C02718_aAp;
import net.badlion.a.C02721_aAs;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07072_x;

class C02720_aAr
implements Callable<Set<C02717_aAo>> {
    final /* synthetic */ C02718_aAp cqr;

    C02720_aAr(C02718_aAp c02718_aAp) {
        this.cqr = c02718_aAp;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Set<C02717_aAo> bph() {
        if (!C02718_aAp.xs().isFile()) {
            return Collections.emptySet();
        }
        try (BufferedReader bufferedReader = C07072_x.w(C02718_aAp.xs());){
            Set set = (Set)C05125_db.iR.fromJson((Reader)bufferedReader, new C02721_aAs(this).getType());
            return set;
        }
        catch (Exception exception) {
            C02718_aAp.eR().error("Failed to load skins", (Throwable)exception);
            return Collections.emptySet();
        }
    }

    @Override
    public /* synthetic */ Object call() {
        return this.bph();
    }
}

