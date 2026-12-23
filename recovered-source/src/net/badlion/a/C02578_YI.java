/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.File;
import java.util.List;
import java.util.concurrent.Callable;
import net.badlion.a.C02573_YD;
import net.badlion.a.C02608_Ym;
import net.badlion.clientcommon.util.Pair;

class C02578_YI
implements Callable<C02608_Ym> {
    final /* synthetic */ File acT;
    final /* synthetic */ List aRV;
    final /* synthetic */ C02573_YD aRQ;

    C02578_YI(C02573_YD c02573_YD, File file, List list) {
        this.aRQ = c02573_YD;
        this.acT = file;
        this.aRV = list;
    }

    public C02608_Ym aou() {
        Pair pair = C02573_YD.a(this.aRQ, this.acT);
        if (((Boolean)pair.getA()).booleanValue()) {
            return (C02608_Ym)pair.getB();
        }
        C02573_YD.vV().info("Failed to load mod profile, trying to load a backup if there is one.");
        for (File file : this.aRV) {
            if (!file.getName().startsWith(this.acT.getName())) continue;
            C02573_YD.vV().info("Found backup mod profile trying to load that...");
            pair = C02573_YD.a(this.aRQ, file);
            if (((Boolean)pair.getA()).booleanValue()) {
                C02573_YD.vV().info("Successfully loaded backup mod profile: " + file.getName());
                return (C02608_Ym)pair.getB();
            }
            C02573_YD.vV().info("Failed to load backup mod profile: " + file.getName());
        }
        return null;
    }

    @Override
    public /* synthetic */ Object call() {
        return this.aou();
    }
}

