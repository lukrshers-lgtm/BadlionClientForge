/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.HashSet;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04166_akW;
import net.badlion.a.C04202_alF;
import net.badlion.a.C04205_alI;
import net.badlion.a.C04209_alM;
import net.badlion.a.C04224_alb;
import net.badlion.a.C04229_alg;
import net.badlion.a.C04231_ali;
import net.badlion.a.C04233_alk;
import net.badlion.a.C04245_alw;
import net.badlion.a.C04246_alx;
import net.badlion.a.C04277_amb;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.Pair;

public class C04226_ald {
    private final C04224_alb bup;
    private final C04166_akW bsD;
    private double buq = 0.0;
    private double bur = 0.0;
    private C04205_alI bus;

    public C04226_ald(C04166_akW c04166_akW, C04224_alb c04224_alb) {
        this.bsD = c04166_akW;
        this.bup = c04224_alb;
    }

    public void a(C04233_alk c04233_alk, C04246_alx c04246_alx, C04205_alI c04205_alI, double d2, double d3, double d4, double d5) {
        double d6;
        this.buq = d4;
        this.bur = d5;
        this.bus = c04205_alI;
        if (this.a(c04205_alI, c04233_alk)) {
            return;
        }
        Pair<Double, Double> pair = this.a(c04233_alk, c04246_alx, c04205_alI, d2, d3);
        double d7 = pair.getA();
        double d8 = pair.getB();
        C05125_db.iW.aet();
        if (c04233_alk.tickOverHeads.isTrue()) {
            C05125_db.iW.s(0.0f, 0.0f, 10.0f);
        }
        C04231_ali c04231_ali = c04233_alk.f(c04205_alI);
        double d9 = d6 = c04233_alk.spinnyMap.isTrue() && c04233_alk.orientIcons.isTrue() && c04246_alx.aKW() != null ? (double)c04246_alx.aKW().aLq() : 0.0;
        if (c04231_ali != null) {
            double d10 = c04233_alk.f(c04246_alx);
            this.bsD.a(c04231_ali, d7, d8, Math.min(d10, d10 * (double)c04231_ali.getTextureWidth() / (double)c04231_ali.getTextureHeight()), d10, d6);
        } else {
            double d11;
            C04245_alw c04245_alw = c04205_alI.aLB() == C04209_alM.PUZZLE ? (C04245_alw)((Object)c04233_alk.tickStylePuzzle.getValue()) : (C04245_alw)((Object)c04233_alk.tickStyle.getValue());
            C02489_WZ c02489_WZ = c04205_alI.aLH().asColor();
            String[] stringArray = this.a(c04205_alI, c04245_alw);
            String string = stringArray[0];
            String string2 = stringArray[1];
            String string3 = stringArray[2];
            C05125_db.iW.z(d7 * this.bsD.btZ, d8 * this.bsD.btZ, 0.0);
            C05125_db.iW.A((float)d6, 0.0f, 0.0f, 1.0f);
            if (string != null) {
                d11 = c04233_alk.tickScale.getValue() / 100.0 * 0.4;
                this.bsD.a((Object)((Object)c02489_WZ) + string, 0.0, -(string3 == null ? 0.0 : d11 * 8.0) - (string2 == null ? 0.0 : d11 * 4.0), d11, C04229_alg.N05380_a.BORDER);
                if (string2 != null) {
                    this.bsD.a((Object)((Object)c02489_WZ) + string2, 0.0, -(string3 == null ? 0.0 : d11 * 8.0) + d11 * 4.0, d11, C04229_alg.N05380_a.BORDER);
                }
            }
            if (string3 != null) {
                d11 = c04233_alk.tickScale.getValue() / 100.0 * 0.8;
                this.bsD.a((Object)((Object)c02489_WZ) + string3, 0.0, (string == null ? 0.0 : d11 * 4.0) + (string2 == null ? 0.0 : d11 * 2.0), d11, C04229_alg.N05380_a.BORDER);
            }
        }
        C05125_db.iW.aeu();
    }

    public void b(C04233_alk c04233_alk, C04246_alx c04246_alx, C04205_alI c04205_alI, double d2, double d3, double d4, double d5) {
        if (c04205_alI.aLB() == null) {
            return;
        }
        this.buq = d4;
        this.bur = d5;
        this.bus = c04205_alI;
        HashSet<Integer> hashSet = new HashSet<Integer>();
        for (C04277_amb object : c04205_alI.getComponents()) {
            hashSet.add(object.aMd() + object.aMe() * 10);
        }
        C02797_aCO c02797_aCO = c04233_alk.a(c04205_alI.aLB(), false);
        for (C04277_amb c04277_amb : c04205_alI.getComponents()) {
            double d6 = d2 + c04233_alk.aKA() + c04277_amb.b(c04233_alk);
            double d7 = d3 + c04233_alk.aKA() + c04277_amb.c(c04233_alk);
            this.c(d6 + c04233_alk.e(c04246_alx) / 2.0, d7 + c04233_alk.e(c04246_alx) / 2.0, c04233_alk.c(c04246_alx), c04233_alk.c(c04246_alx), c02797_aCO);
            int n = 0;
            if (hashSet.contains(c04277_amb.aMd() + 1 + c04277_amb.aMe() * 10)) {
                this.c(d6 + c04233_alk.e(c04246_alx) / 2.0 + c04233_alk.c(c04246_alx), d7 + c04233_alk.e(c04246_alx) / 2.0, c04233_alk.e(c04246_alx), c04233_alk.c(c04246_alx), c02797_aCO);
                ++n;
            }
            if (hashSet.contains(c04277_amb.aMd() + c04277_amb.aMe() * 10 + 10)) {
                this.c(d6 + c04233_alk.e(c04246_alx) / 2.0, d7 + c04233_alk.e(c04246_alx) / 2.0 + c04233_alk.c(c04246_alx), c04233_alk.c(c04246_alx), c04233_alk.e(c04246_alx), c02797_aCO);
                ++n;
            }
            if (hashSet.contains(c04277_amb.aMd() + 1 + c04277_amb.aMe() * 10 + 10)) {
                ++n;
            }
            if (n != 3) continue;
            this.c(d6 + c04233_alk.e(c04246_alx) / 2.0 + c04233_alk.c(c04246_alx), d7 + c04233_alk.e(c04246_alx) / 2.0 + c04233_alk.c(c04246_alx), c04233_alk.e(c04246_alx), c04233_alk.e(c04246_alx), c02797_aCO);
        }
    }

    private void c(double d2, double d3, double d4, double d5, C02797_aCO c02797_aCO) {
        this.bsD.b(d2, d3, d4, d5, c02797_aCO);
        if (this.buq >= d2 && this.buq <= d2 + d4 && this.bur >= d3 && this.bur <= d3 + d5) {
            this.bup.buo = this.bus;
        }
    }

    private Pair<Double, Double> a(C04233_alk c04233_alk, C04246_alx c04246_alx, C04205_alI c04205_alI, double d2, double d3) {
        double d4;
        double d5;
        block4: {
            block3: {
                if (!c04233_alk.centerTicks.isTrue()) break block3;
                d5 = 0.0;
                d4 = 0.0;
                int n = c04205_alI.getComponents().size();
                for (C04277_amb object2 : c04205_alI.getComponents()) {
                    d5 += d2 + c04233_alk.aKA() + object2.b(c04233_alk) + c04233_alk.c(c04246_alx) / 2.0 + c04233_alk.e(c04246_alx) / 2.0;
                    d4 += d3 + c04233_alk.aKA() + object2.c(c04233_alk) + c04233_alk.c(c04246_alx) / 2.0 + c04233_alk.e(c04246_alx) / 2.0;
                }
                d5 /= (double)n;
                d4 /= (double)n;
                if (n != 3) break block4;
                HashSet hashSet = new HashSet();
                HashMap<Double, Integer> hashMap = new HashMap<Double, Integer>();
                int n2 = 0;
                double d6 = 0.0;
                for (C04277_amb c04277_amb : c04205_alI.getComponents()) {
                    double d7 = d2 + c04233_alk.aKA() + c04277_amb.b(c04233_alk) + c04233_alk.c(c04246_alx) / 2.0 + c04233_alk.e(c04246_alx) / 2.0;
                    double d8 = d3 + c04233_alk.aKA() + c04277_amb.c(c04233_alk) + c04233_alk.c(c04246_alx) / 2.0 + c04233_alk.e(c04246_alx) / 2.0;
                    int n3 = hashMap.containsKey(d8) ? (Integer)hashMap.get(d8) + 1 : 1;
                    hashSet.add(d7);
                    hashMap.put(d8, n3);
                    if (n3 <= n2) continue;
                    n2 = n3;
                    d6 = d8;
                }
                if (hashSet.size() != 2 || hashMap.keySet().size() != 2) break block4;
                d4 = d6;
                break block4;
            }
            d5 = Double.POSITIVE_INFINITY;
            d4 = Double.POSITIVE_INFINITY;
            for (C04277_amb c04277_amb : c04205_alI.getComponents()) {
                d5 = Math.min(d5, d2 + c04233_alk.aKA() + c04277_amb.b(c04233_alk) + c04233_alk.c(c04246_alx) / 2.0 + c04233_alk.e(c04246_alx) / 2.0);
                d4 = Math.min(d4, d3 + c04233_alk.aKA() + c04277_amb.c(c04233_alk) + c04233_alk.c(c04246_alx) / 2.0 + c04233_alk.e(c04246_alx) / 2.0);
            }
        }
        return Pair.of(d5, d4);
    }

    private String[] a(C04205_alI c04205_alI, C04245_alw c04245_alw) {
        String string = null;
        String string2 = null;
        String string3 = null;
        String string4 = c04205_alI.fu(true);
        if (c04245_alw == C04245_alw.ROOM_NAME || c04245_alw == C04245_alw.SECRETS_AND_NAME && string4 != null) {
            String[] stringArray = (string4 == null ? "???" : string4).split(" ");
            if (stringArray.length > 1) {
                string2 = stringArray[stringArray.length - 1];
                stringArray[stringArray.length - 1] = "";
            }
            StringBuilder stringBuilder = new StringBuilder();
            for (String string5 : stringArray) {
                stringBuilder.append(" ").append(string5);
            }
            string = stringBuilder.toString().trim();
        }
        if ((c04245_alw == C04245_alw.SECRETS || c04245_alw == C04245_alw.SECRETS_AND_NAME && c04205_alI.aLK() != -1) && (c04205_alI.aLK() != -1 || c04205_alI.aLH() != C04202_alF.OPENED)) {
            string3 = c04205_alI.aLK() == -1 ? "?/?" : c04205_alI.aLJ() + "/" + c04205_alI.aLK();
        }
        return new String[]{string, string2, string3};
    }

    private boolean a(C04205_alI c04205_alI, C04233_alk c04233_alk) {
        if (c04205_alI.aLB() == C04209_alM.SPAWN || c04205_alI.aLB() == C04209_alM.FAIRY) {
            return true;
        }
        if (c04205_alI.aLB() == C04209_alM.UNKNOWN && !c04233_alk.aKD()) {
            return true;
        }
        if (c04205_alI.aLH() == C04202_alF.OPENED && !c04233_alk.aKE()) {
            return true;
        }
        return c04233_alk.aKE() && c04205_alI.aLK() != -1 && c04205_alI.aLK() == c04205_alI.aLJ() && c04205_alI.aLH() == C04202_alF.OPENED;
    }
}

