/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02417_VG;
import net.badlion.a.C02419_VI;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C03255_aKw;
import net.badlion.a.C03880_afB;
import net.badlion.a.C03881_afC;
import net.badlion.a.C03882_afD;
import net.badlion.a.C03929_afy;
import net.badlion.a.C03930_afz;
import net.badlion.a.C05125_db;
import net.badlion.a.C05165_eO;
import net.badlion.a.C05172_eV;
import net.badlion.a.C05224_fU;
import net.badlion.a.C05253_fx;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C03879_afA {
    private static final Logger LOGGER = LogManager.getLogger(C03879_afA.class);
    private static final Pattern bbJ = Pattern.compile("^[a-zA-Z0-9_-]{3,16}$");
    private C02599_Yd bbK;
    private final HashMap<String, C03930_afz> bbL = new HashMap();
    private final HashMap<Integer, C03880_afB> bbM = new HashMap();

    public void atQ() {
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (this.bbK != c02599_Yd) {
            this.bbK = c02599_Yd;
            this.bbL.clear();
            this.bbM.clear();
        }
        if (c02599_Yd != null) {
            for (C02374_UQ c02374_UQ : c02599_Yd.anh()) {
                long l;
                if (c02374_UQ.YH() != 10) continue;
                long l2 = System.currentTimeMillis();
                if (!this.bbL.containsKey(c02374_UQ.getName()) || (l = l2 - this.bbL.get(c02374_UQ.getName()).axC()) < 15000L) continue;
                this.bbL.remove(c02374_UQ.getName());
                return;
            }
        }
    }

    public void a(C05172_eV c05172_eV) {
        C02367_UJ c02367_UJ = c05172_eV.kw();
        if (c02367_UJ.WF()) {
            List<C02374_UQ> list = C05125_db.minecraft.kA().anh();
            if (list == null) {
                return;
            }
            double d2 = -1.0;
            C02374_UQ c02374_UQ = null;
            for (C02374_UQ c02374_UQ2 : list) {
                double d3 = c02367_UJ.f(c02374_UQ2);
                if (!(d3 <= 30.0) || d2 != -1.0 && !(d3 < d2)) continue;
                d2 = d3;
                c02374_UQ = c02374_UQ2;
            }
            if (c02374_UQ != null && !this.bbM.containsKey(c02367_UJ.WC())) {
                this.bbM.put(c02367_UJ.WC(), new C03880_afB(c02367_UJ.lO(), c02367_UJ.lP(), c02367_UJ.lQ(), c02374_UQ));
            }
        }
    }

    public void a(C05253_fx c05253_fx) {
        C02367_UJ c02367_UJ = c05253_fx.lu();
        if (c02367_UJ instanceof C02374_UQ) {
            C02374_UQ c02374_UQ = (C02374_UQ)c02367_UJ;
            this.a(C05125_db.minecraft.UQ(), c02374_UQ, C03881_afC.MELEE);
        }
    }

    public void p(C02367_UJ c02367_UJ) {
        if (this.bbM.containsKey(c02367_UJ.WC())) {
            C02374_UQ c02374_UQ = null;
            double d2 = 0.0;
            Object object = C05125_db.minecraft.kA().anh().iterator();
            while (object.hasNext()) {
                double d3;
                C02374_UQ c02374_UQ2 = object.next();
                if (c02374_UQ2.getName().equals(C05125_db.minecraft.UQ().getName()) || !c02367_UJ.XG().B(c02367_UJ.Xl(), c02367_UJ.Xm(), c02367_UJ.Xn()).C(1.0, 1.0, 1.0).b(c02374_UQ2.XG().C(0.3, 0.3, 0.3)) || (d3 = c02367_UJ.f(c02374_UQ2)) >= d2 && d2 != 0.0) continue;
                c02374_UQ = c02374_UQ2;
                d2 = d3;
            }
            if (c02374_UQ != null && ((C03880_afB)(object = this.bbM.get(c02367_UJ.WC()))).axE() != null && ((C03880_afB)object).axE().WC() == C05125_db.minecraft.UQ().WC()) {
                this.a(this.bbM.get(c02367_UJ.WC()).axE(), c02374_UQ, C03881_afC.THROWABLE);
            }
            this.bbM.remove(c02367_UJ.WC());
        }
    }

    public void c(C05165_eO c05165_eO) {
        String string;
        Object object;
        Object object2;
        Object object3;
        String string2 = c05165_eO.kE().ajp();
        String string3 = C02489_WZ.getTextWithoutFormattingCodes(this.axD());
        if (string3.isEmpty() || string2.split(" ").length == 0) {
            return;
        }
        C03882_afD c03882_afD = C03929_afy.axA().axy();
        if (c03882_afD.getEnabled().isTrue() && ((Matcher)(object3 = Pattern.compile("(?<!\\S)([a-zA-Z0-9_-]{3,16})(?!\\S).*?killed|slain by.*?(?<!\\S).*?(" + string3 + ").*?(?!\\S)").matcher(string2))).find() && (object2 = ((Matcher)object3).group(1)) != null && (object = this.bbL.remove(object2)) != null) {
            try {
                C03929_afy.axA().a(C03881_afC.PLAYER_KILL);
            }
            catch (Exception exception) {
                LOGGER.throwing((Throwable)exception);
            }
            return;
        }
        object3 = "(\\w{1,16}).+ (by|of|to|for|with) (" + string3 + ")";
        object2 = Pattern.compile((String)object3).matcher(string2);
        object = bbJ.matcher(string2.split(" ")[0]);
        if (((Matcher)object).matches() && ((Matcher)object2).find() && !(string = ((Matcher)object2).group(1)).equals(string3)) {
            try {
                C03930_afz c03930_afz = this.bbL.get(string);
                if (c03930_afz == null) {
                    return;
                }
                C03881_afC c03881_afC = c03930_afz.axB();
                C03929_afy.axA().a(c03881_afC);
            }
            catch (Exception exception) {
                LOGGER.throwing((Throwable)exception);
            }
        }
    }

    public void a(C05224_fU c05224_fU) {
        C02555_Xm c02555_Xm = c05224_fU.kE();
        if (c02555_Xm == null) {
            return;
        }
        if (C03929_afy.axA().axz().getEnabled().isFalse()) {
            return;
        }
        C03255_aKw c03255_aKw = C05125_db.getInstance().getActiveModProfile().getHypixelDetector();
        if (!c03255_aKw.atB()) {
            return;
        }
        C03255_aKw.N04287_b n04287_b = c03255_aKw.bEc();
        if (n04287_b == null || !"bedwars".equalsIgnoreCase(n04287_b.bEl()) || n04287_b.beM() == null) {
            return;
        }
        String string = c02555_Xm.ajr();
        if (string.contains("\u00a76\u00a7lVICTORY!")) {
            try {
                C03929_afy.axA().a(C03881_afC.BEDWARS_WIN);
            }
            catch (Exception exception) {
                LOGGER.throwing((Throwable)exception);
            }
        }
    }

    public void a(C02374_UQ c02374_UQ, C02374_UQ c02374_UQ2, C03881_afC c03881_afC) {
        C02374_UQ c02374_UQ3 = C05125_db.minecraft.UQ();
        String string = C02489_WZ.getTextWithoutFormattingCodes(c02374_UQ2.getName());
        if (c02374_UQ2.WC() != c02374_UQ3.WC()) {
            if (this.bbL.containsKey(c02374_UQ2.getName())) {
                if (c02374_UQ.WC() != c02374_UQ3.WC()) {
                    this.bbL.remove(string);
                } else {
                    this.bbL.put(string, new C03930_afz(c03881_afC));
                }
            } else if (c02374_UQ.WC() == c02374_UQ3.WC()) {
                this.bbL.put(string, new C03930_afz(c03881_afC));
            }
        }
    }

    private String axD() {
        C02417_VG c02417_VG = C05125_db.minecraft.UZ();
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02417_VG == null) {
            if (c02374_UQ == null) {
                return "";
            }
            return c02374_UQ.getName();
        }
        List<C02419_VI> list = c02417_VG.acU();
        if (list == null) {
            return "";
        }
        for (C02419_VI c02419_VI : list) {
            if (c02419_VI.getId() == null || !C05125_db.minecraft.lT().getPlayerUUID().equals(c02419_VI.getId())) continue;
            return c02419_VI.getName();
        }
        return c02374_UQ == null ? "" : c02374_UQ.getName();
    }
}

