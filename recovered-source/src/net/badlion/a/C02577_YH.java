/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.io.FilenameUtils
 */
package net.badlion.a;

import java.io.File;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02572_YC;
import net.badlion.a.C02573_YD;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06943_ac;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.commons.io.FilenameUtils;

class C02577_YH
implements Runnable {
    final /* synthetic */ C02572_YC aRS;
    final /* synthetic */ C02608_Ym aRT;
    final /* synthetic */ C06943_ac aRU;
    final /* synthetic */ C02573_YD aRQ;

    C02577_YH(C02573_YD c02573_YD, C02572_YC c02572_YC, C02608_Ym c02608_Ym, C06943_ac c06943_ac) {
        this.aRQ = c02573_YD;
        this.aRS = c02572_YC;
        this.aRT = c02608_Ym;
        this.aRU = c06943_ac;
    }

    @Override
    public void run() {
        try {
            if (!C02573_YD.c(this.aRQ).add(this.aRS.randomUUID())) {
                return;
            }
            if (C07072_x.x(C02573_YD.d(this.aRQ)) < 1024L) {
                if (C05125_db.kK || C05125_db.jl == null) {
                    C02573_YD.vV().warn("You are low on disk space, Badlion Client did not save your settings");
                } else {
                    C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Mod Profile", new Object[0])).lN(C01883_LC.b("You are low on disk space, Badlion Client did not save your settings.", new Object[0])).a(C03056_aHI.N04018_a.WARNING).byT());
                }
                return;
            }
            C02573_YD.vV().info("Saving mod profile to config: {}", (Object)this.aRS.getName());
            String string = null;
            if (this.aRT != null) {
                string = C02573_YD.a(this.aRQ, this.aRT);
            }
            this.aRQ.a(new File(C02573_YD.d(this.aRQ), FilenameUtils.getName((String)(this.aRS.getName() + ".zip"))), C02573_YD.e(this.aRQ).toJson((Object)this.aRS), string);
        }
        catch (Exception exception) {
            C02573_YD.vV().info("Failed to save mod profile: {}", (Object)this.aRS.getName());
            C02573_YD.vV().catching((Throwable)exception);
            if (!C05125_db.kK && C05125_db.jl != null) {
                C05125_db.getInstance().fJ().a(new C03057_aHJ().a(C03056_aHI.N04018_a.ERROR).lM(C01883_LC.b("Mod Profiles", new Object[0])).lN(C01883_LC.b("Failed to save profile {0}", this.aRS.getName())).byT());
            }
        }
        finally {
            C02573_YD.c(this.aRQ).remove(this.aRS.randomUUID());
            if (this.aRU != null) {
                this.aRU.accept(this.aRT);
            }
        }
    }
}

