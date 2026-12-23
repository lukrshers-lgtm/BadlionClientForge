/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04147_akD;
import net.badlion.a.C04166_akW;
import net.badlion.a.C04229_alg;
import net.badlion.a.C04233_alk;
import net.badlion.a.C04246_alx;
import net.badlion.a.C04473_aqL;
import net.badlion.a.C05125_db;

public class C04167_akX {
    protected final C04166_akW bsD;

    public C04167_akX(C04166_akW c04166_akW) {
        this.bsD = c04166_akW;
    }

    public void f(C04233_alk c04233_alk, C04246_alx c04246_alx, double d2, double d3, double d4, double d5) {
        Object object;
        String string;
        int n;
        int n2;
        boolean bl;
        boolean bl2 = bl = c04246_alx.aLa() >= 6;
        if (c04246_alx.lw()) {
            n2 = 279;
            n = 5;
            string = (c04233_alk.scoreInfoSimplifiedShowMimicText.isTrue() ? (Object)((Object)C02489_WZ.GRAY) + "Mimic: " : "") + (Object)((Object)C02489_WZ.GREEN) + "\u2714";
        } else {
            object = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons().aDj();
            n2 = ((C04473_aqL)object).aXp();
            n = C04083_ait.bhE.aJw();
            string = ((C04473_aqL)object).aXr() ? (c04233_alk.scoreInfoSimplifiedShowMimicText.isTrue() ? (Object)((Object)C02489_WZ.GRAY) + "Mimic: " : "") + (Object)((Object)C02489_WZ.GREEN) + "\u2714" : (c04233_alk.scoreInfoSimplifiedShowMimicText.isTrue() ? (Object)((Object)C02489_WZ.GRAY) + "Mimic: " : "") + (Object)((Object)C02489_WZ.RED) + "\u2715";
        }
        object = C02489_WZ.RED;
        C02489_WZ c02489_WZ = C02489_WZ.RED;
        if (n2 >= 300) {
            c02489_WZ = C02489_WZ.GREEN;
        } else if (n2 >= 270) {
            c02489_WZ = C02489_WZ.YELLOW;
        }
        if (n >= 5) {
            object = C02489_WZ.GREEN;
        } else if (n >= 3) {
            object = C02489_WZ.YELLOW;
        }
        this.bsD.a(c02489_WZ.toString() + n2, d2 + (double)(bl ? 20 : 25), d3 + 6.5, 1.0, C04229_alg.N05380_a.SHADOW);
        this.bsD.a(((C02489_WZ)((Object)object)).toString() + n + "c", d2 + (double)(bl ? 43 : 75), d3 + 6.5, 1.0, C04229_alg.N05380_a.SHADOW);
        if (bl) {
            this.bsD.a(string, d2 + 75.0, d3 + 6.5, 1.0, C04229_alg.N05380_a.SHADOW);
        }
        if (d5 >= d3 && d5 <= d3 + 15.0 && d4 >= d2 && d4 <= d2 + 100.0) {
            this.bsD.ad(this.b(c04246_alx));
        }
    }

    public void g(C04233_alk c04233_alk, C04246_alx c04246_alx, double d2, double d3, double d4, double d5) {
        String string;
        String string2;
        boolean bl;
        boolean bl2 = bl = c04246_alx.aLa() >= 6;
        if (c04246_alx.lw()) {
            String string3 = "\u00a77Secrets: \u00a7b20\u00a78-\u00a7e9\u00a78-\u00a7c29";
            String string4 = "\u00a77Crypts: \u00a7a5";
            String string5 = "\u00a77Mimic: \u00a7a\u2714";
            String string6 = "\u00a77Min Secrets: \u00a7a26";
            String string7 = "\u00a77Deaths: \u00a7a0";
            String string8 = "\u00a77Score: \u00a7e279";
            string2 = string3 + "    " + string4 + "    " + string5 + "".trim();
            string = string6 + "    " + string7 + "    " + string8 + "".trim();
        } else {
            C04473_aqL c04473_aqL = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons().aDj();
            C04147_akD c04147_akD = C04083_ait.bhE;
            String string9 = "\u00a77Secrets: " + (c04147_akD.aIU() == 0 ? "\u00a7b?" : "\u00a7b" + c04147_akD.aIU() + "\u00a78-\u00a7e" + (c04147_akD.aIV() - c04147_akD.aIU()) + "\u00a78-\u00a7c" + c04147_akD.aIV());
            String string10 = "\u00a77Crypts: " + (c04147_akD.aJw() >= 5 ? "\u00a7a" + c04147_akD.aJw() : (c04147_akD.aJw() > 0 ? "\u00a7e" + c04147_akD.aJw() : "\u00a7c0"));
            String string11 = c04246_alx.aLa() >= 6 ? "\u00a77Mimic: " + (bl ? "\u00a7a\u2714" : "\u00a7c\u2718") : "";
            String string12 = "\u00a77Min Secrets: " + (c04147_akD.aIU() == 0 ? "\u00a7b?" : (c04473_aqL.aXv() > c04147_akD.aIU() ? "\u00a7e" + c04473_aqL.aXv() : "\u00a7a" + c04473_aqL.aXv()));
            String string13 = "\u00a77Deaths: " + (c04473_aqL.aXw() > 0 ? "\u00a7c-" + c04473_aqL.aXw() : "\u00a7a0");
            String string14 = "\u00a77Score: " + (c04473_aqL.aXp() >= 300 ? "\u00a7a" : (c04473_aqL.aXp() >= 270 ? "\u00a7e" : "\u00a7c")) + c04473_aqL.aXp();
            string2 = string9 + "    " + string10 + "    " + string11 + "".trim();
            string = string12 + "    " + string13 + "    " + string14 + "".trim();
        }
        this.bsD.a(string2, d2 + 50.0, d3 + 5.0, 0.4, C04229_alg.N05380_a.SHADOW);
        this.bsD.a(string, d2 + 50.0, d3 + 10.0, 0.4, C04229_alg.N05380_a.SHADOW);
        if (d5 >= d3 && d5 <= d3 + 15.0 && d4 >= d2 && d4 <= d2 + 100.0) {
            this.bsD.ad(this.b(c04246_alx));
        }
    }

    private List<String> b(C04246_alx c04246_alx) {
        ArrayList<String> arrayList = new ArrayList<String>();
        if (c04246_alx.lw()) {
            arrayList.add("\u00a7fTotal score: \u00a7b279");
            arrayList.add("\u00a7fSkill score: \u00a7a100");
            arrayList.add("\u00a7fExploration score: \u00a7a84");
            arrayList.add("\u00a7fTime score: \u00a7a84");
            arrayList.add("\u00a7fBonus score: \u00a7a7");
            arrayList.add("\u00a7f");
            arrayList.add("\u00a7fSecrets Found: \u00a7b20");
            arrayList.add("\u00a7fSecrets Left: \u00a7e9");
            arrayList.add("\u00a7fTotal Secrets: \u00a7c29");
            arrayList.add("\u00a7f");
            arrayList.add("\u00a7fCrypts: \u00a7a5");
            if (c04246_alx.aLa() >= 6) {
                arrayList.add("\u00a7fMimic: \u00a7a\u2714");
            }
            arrayList.add("\u00a7f");
            arrayList.add("\u00a7fMin Secrets (s+): \u00a7a26");
            arrayList.add("\u00a7fDeath penalty: \u00a7c0");
        } else {
            C04473_aqL c04473_aqL = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons().aDj();
            C04147_akD c04147_akD = C04083_ait.bhE;
            arrayList.add("\u00a7fTotal score: \u00a7b" + c04473_aqL.aXp());
            arrayList.add("\u00a7fSkill score: \u00a7a" + c04473_aqL.aXs());
            arrayList.add("\u00a7fExploration score: \u00a7a" + c04473_aqL.aXt());
            arrayList.add("\u00a7fTime score: \u00a7a" + c04473_aqL.aXo());
            arrayList.add("\u00a7fBonus score: \u00a7a" + c04473_aqL.aXu());
            arrayList.add("\u00a7f");
            arrayList.add("\u00a7fSecrets Found: \u00a7b" + c04147_akD.aIU());
            arrayList.add("\u00a7fSecrets Left: \u00a7e" + (c04147_akD.aIU() > 0 ? Integer.valueOf(c04147_akD.aIV() - c04147_akD.aIU()) : "?"));
            arrayList.add("\u00a7fTotal Secrets: \u00a7c" + (c04147_akD.aIU() > 0 ? Integer.valueOf(c04147_akD.aIV()) : "?"));
            arrayList.add("\u00a7f");
            arrayList.add("\u00a7fCrypts: \u00a7a" + c04147_akD.aJw());
            if (c04246_alx.aLa() >= 6) {
                arrayList.add("\u00a7fMimic: " + (c04473_aqL.aXr() ? "\u00a7a\u2714" : "\u00a7c\u2718"));
            }
            arrayList.add("\u00a7f");
            arrayList.add("\u00a7fMin Secrets (s+): \u00a7a" + (c04147_akD.aIU() > 0 ? Integer.valueOf(c04473_aqL.aXv()) : "?"));
            arrayList.add("\u00a7fDeath penalty: \u00a7c" + c04473_aqL.aXw());
        }
        return arrayList;
    }
}

