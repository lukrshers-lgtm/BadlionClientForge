/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02381_UX;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C03119_aIS;
import net.badlion.a.C03126_aIZ;
import net.badlion.a.C03180_aJa;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04119_ajc;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C07010_bq;
import net.badlion.clientcommon.util.C07049_cx;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class C04096_ajF
extends C04119_ajc {
    private static final Logger LOGGER = LogManager.getLogger(C04096_ajF.class);
    private static final C02555_Xm bje = C06942_ab.b("-----------------------------------------------------", C02489_WZ.GOLD, 16);
    protected static final C02489_WZ bjf = C02489_WZ.GOLD;
    protected static final C02489_WZ bjg = C02489_WZ.YELLOW;
    private final String bjh;

    public C04096_ajF(String string, String string2, String ... stringArray) {
        super(string2, (C07049_cx<String[]>)null, stringArray);
        this.bjh = string;
    }

    @Override
    public String abM() {
        return C01883_LC.b("{0} <Player Name>", "/" + this.getCommandName());
    }

    @Override
    public void i(String[] stringArray) {
        String string = stringArray.length == 0 ? C05125_db.minecraft.UQ().getName() : stringArray[0];
        C05125_db.jp.l(() -> {
            Optional<Pair<String, UUID>> optional = C07010_bq.mz(string);
            if (!optional.isPresent()) {
                LOGGER.debug("Failed fetching UUID for name: " + string);
                return;
            }
            UUID uUID = optional.get().getB();
            LOGGER.debug("Checking Skyblock profile for player: " + uUID);
            C03126_aIZ c03126_aIZ = new C03126_aIZ();
            c03126_aIZ.uuid = uUID;
            String string2 = C05125_db.iR.toJson((Object)c03126_aIZ);
            LOGGER.debug("Checking Skyblock profile request : '" + string2 + "'");
            String string3 = C05125_db.getInstance().getWrapper().getHypixelData(string2);
            LOGGER.debug("Checking Skyblock profile response : '" + string3 + "'");
            C03180_aJa c03180_aJa = (C03180_aJa)C05125_db.iR.fromJson(string3, C03180_aJa.class);
            if (!c03180_aJa.success) {
                LOGGER.warn("Failed to fetch Skyblock profile info: " + string3);
                return;
            }
            ArrayList<C02555_Xm> arrayList = new ArrayList<C02555_Xm>();
            this.a(arrayList, optional.get(), c03180_aJa.data.profiles.get(0));
            if (arrayList.isEmpty()) {
                return;
            }
            C05125_db.minecraft.q(() -> {
                C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
                String string = (String)((Pair)optional.get()).getA();
                c02374_UQ.f(bje);
                c02374_UQ.f(C06942_ab.b(string + "'s " + this.bjh + ": ", bjf, 2));
                c02374_UQ.f(C06942_ab.bBb());
                for (C02555_Xm c02555_Xm : arrayList) {
                    c02374_UQ.f(c02555_Xm);
                }
                c02374_UQ.f(bje);
            });
        });
    }

    public abstract void a(List<C02555_Xm> var1, Pair<String, UUID> var2, C03119_aIS var3);

    protected String fe(int n) {
        return new SimpleDateFormat("mm:ss:SSS").format(new Date(n));
    }

    protected String F(double d2) {
        return String.format("%,d", (long)d2);
    }

    protected C02555_Xm D(String string, String string2) {
        return this.a(string, string2, null);
    }

    protected C02555_Xm a(String string, String string2, C02555_Xm c02555_Xm) {
        C02555_Xm c02555_Xm2 = string != null ? C06942_ab.a(string, bjf) : C06942_ab.bBb();
        C02555_Xm c02555_Xm3 = string2 != null ? C06942_ab.a(string2, bjg) : C06942_ab.bBb();
        C02555_Xm c02555_Xm4 = C06942_ab.a(c02555_Xm2, c02555_Xm3);
        if (c02555_Xm != null) {
            c02555_Xm4 = c02555_Xm4.b(C02381_UX.N03248_a.SHOW_TEXT, c02555_Xm);
        }
        return c02555_Xm4;
    }

    protected C02555_Xm b(String string, C03119_aIS.N04125_w n04125_w, int ... nArray) {
        C02555_Xm c02555_Xm = C06942_ab.a(C06942_ab.b(C01883_LC.b("All {0} Stats: {1}", string, "\n\n"), bjf, 2), C06942_ab.a(C01883_LC.b("Total {0} Experience: ", string), bjf), C06942_ab.a(this.F(n04125_w.totalExperience), bjg), C06942_ab.mp("\n\n"));
        for (int i = 0; i < nArray.length; ++i) {
            C02555_Xm c02555_Xm2 = C06942_ab.a(C06942_ab.a(C01883_LC.b("Tier {0} Kills{1}", i + 1, ": "), bjf), C06942_ab.a("" + nArray[i], bjg));
            c02555_Xm = C06942_ab.a(c02555_Xm, c02555_Xm2);
            if (i == nArray.length - 1) continue;
            c02555_Xm = C06942_ab.a(c02555_Xm, C06942_ab.mp("\n"));
        }
        return this.a(C01883_LC.b("{0}Slayer", string + " "), ": " + n04125_w.level, c02555_Xm);
    }

    protected C02555_Xm a(String string, C03119_aIS.N04125_w n04125_w) {
        return this.a(string, n04125_w.level, n04125_w.currentExperience, n04125_w.requiredExperience, n04125_w.expPercent, n04125_w.maxed);
    }

    protected C02555_Xm a(String string, C03119_aIS.N04110_h n04110_h) {
        return this.a(string, n04110_h.level, n04110_h.currentExperience, n04110_h.requiredExperience, n04110_h.expPercent, n04110_h.maxed);
    }

    protected C02555_Xm a(String string, int n, double d2, double d3, double d4, boolean bl) {
        return this.a(C01883_LC.b("{0} Level: ", string), "" + n, this.a(string, d2, d3, d4, bl));
    }

    private C02555_Xm a(String string, double d2, double d3, double d4, boolean bl) {
        C02555_Xm c02555_Xm = C06942_ab.a(C01883_LC.b("{0} Experience: {1}", string, "\n"), bjf);
        if (bl) {
            c02555_Xm = C06942_ab.b(C01883_LC.b("MAXED", new Object[0]), bjf, 2);
        } else {
            String string2 = String.format("%.2f", d4 * 100.0);
            c02555_Xm = C06942_ab.b(c02555_Xm, C06942_ab.a(this.F(d2), bjg), C06942_ab.a("/", bjf), C06942_ab.a(this.F(d3), bjg), C06942_ab.a(" (", bjf), C06942_ab.a(string2 + "%", bjg), C06942_ab.a(")", bjf));
        }
        return c02555_Xm;
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return super.isEnabled() && c04083_ait.enableStatsCommands.isTrue();
    }
}

