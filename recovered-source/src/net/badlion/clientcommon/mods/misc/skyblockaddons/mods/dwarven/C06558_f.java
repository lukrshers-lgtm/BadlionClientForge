/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02460_Vx;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02525_XI;
import net.badlion.a.C02540_XX;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02787_aCE;
import net.badlion.a.C02791_aCI;
import net.badlion.a.C02792_aCJ;
import net.badlion.a.C02793_aCK;
import net.badlion.a.C02794_aCL;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03255_aKw;
import net.badlion.a.C03686_abT;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05227_fX;
import net.badlion.a.C05228_fY;
import net.badlion.a.C05239_fj;
import net.badlion.a.C05270_gN;
import net.badlion.a.C05272_gP;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06454_h;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.DwarvenMinesScoreboard;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C07022_cB;

public class C06558_f
extends C04054_aiQ {
    private static final List<C04617_asx> bRd = Arrays.asList(C04617_asx.JUNGLE_TEMPLE, C04617_asx.MINES_OF_DIVAN, C04617_asx.GOBLIN_QUEEN_DEN, C04617_asx.LOST_PRECURSOR_CITY, C04617_asx.KHAZAD_DUM, C04617_asx.FAIRY_GROTTO);
    private static final List<C04617_asx> bRe = Arrays.asList(C04617_asx.JUNGLE_TEMPLE, C04617_asx.MINES_OF_DIVAN, C04617_asx.GOBLIN_QUEEN_DEN, C04617_asx.LOST_PRECURSOR_CITY, C04617_asx.KHAZAD_DUM);
    private static final List<N08057_a> bRf = new ArrayList<N08057_a>();
    private static boolean bRg = false;
    private final transient List<N08057_a> bRh = new ArrayList<N08057_a>();
    private transient boolean bRi;
    private transient C02599_Yd qA;
    private transient int adj = 0;
    private transient boolean bRj = false;

    public C06558_f() {
        this.bRh.add(new N08057_a(514, 106, 515, C04617_asx.CRYSTAL_NUCLEUS));
        this.bRh.add(new N08057_a(550, 116, 550, C04617_asx.PRECURSOR_REMNANTS));
        this.bRh.add(new N08057_a(475, 116, 552, C04617_asx.GOBLIN_HOLDOUT));
        this.bRh.add(new N08057_a(474, 116, 474, C04617_asx.JUNGLE));
        this.bRh.add(new N08057_a(551, 116, 474, C04617_asx.MITHRIL_DEPOSITS));
    }

    @Override
    public boolean isEnabled() {
        C04617_asx c04617_asx = C04617_asx.getCurrentLocation();
        return super.isEnabled() && C04054_aiQ.getSkyblockAddons().showCrystalHollowsWaypoints.isTrue() && c04617_asx != null && c04617_asx.isCrystalHollows();
    }

    @C04045_aiH(aDS=true)
    private void b(C05239_fj c05239_fj) {
        C03255_aKw.N04287_b n04287_b = c05239_fj.kQ();
        if (n04287_b == null || !"SKYBLOCK".equals(n04287_b.bEl()) || !"crystal_hollows".equals(n04287_b.getMode())) {
            return;
        }
        this.e(n04287_b.getServer(), C03686_abT.asj());
    }

    @C04045_aiH
    private void c(C05228_fY c05228_fY) {
        C02460_Vx c02460_Vx = C05125_db.minecraft.getRenderManager();
        for (N08057_a n08057_a : this.bRh) {
            this.a(c02460_Vx, n08057_a);
        }
        for (N08057_a n08057_a : bRf) {
            this.a(c02460_Vx, n08057_a);
        }
    }

    @C04045_aiH
    private void f(C05223_fT c05223_fT) {
        ++this.adj;
        if (this.adj > 20) {
            this.adj = 0;
            if (this.bRj) {
                return;
            }
            C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
            if (c02374_UQ == null) {
                return;
            }
            for (C02367_UJ c02367_UJ : C05125_db.minecraft.kA().getEntities()) {
                if (!c02367_UJ.WP() || c02367_UJ.f(c02374_UQ) > 400.0 || !c02367_UJ.WQ() || !C02489_WZ.getTextWithoutFormattingCodes(c02367_UJ.WR()).equals("King Yolkar")) continue;
                this.bRj = true;
                N08057_a n08057_a = new N08057_a("\u00a76King Yolkar\u00a7r", (int)c02367_UJ.lO(), (int)c02367_UJ.lP() + 2, (int)c02367_UJ.lQ(), C05272_gP.yc.nz());
                this.a(n08057_a, "KING_YOLKAR");
                C05125_db.jp.b(() -> {
                    bRf.add(n08057_a);
                    C02555_Xm c02555_Xm = C06942_ab.a(C06942_ab.b("[Skyblock] ", C02489_WZ.AQUA, 2), C06942_ab.a(C01883_LC.b("{0} waypoint was added!", n08057_a.getName()), C02489_WZ.GREEN));
                    C05125_db.minecraft.UQ().f(c02555_Xm);
                }, 50L);
            }
        }
    }

    private void a(C02460_Vx c02460_Vx, N08057_a n08057_a) {
        double d2;
        double d3;
        C04083_ait c04083_ait = C04054_aiQ.getSkyblockAddons();
        double d4 = (double)n08057_a.getX() - c02460_Vx.act();
        double d5 = Math.sqrt(d4 * d4 + (d3 = (double)n08057_a.getY() - c02460_Vx.acu()) * d3 + (d2 = (double)n08057_a.getZ() - c02460_Vx.acv()) * d2);
        C02489_WZ c02489_WZ = d5 > 100.0 ? C02489_WZ.RED : (d5 > 50.0 ? C02489_WZ.YELLOW : C02489_WZ.GREEN);
        String string = (c04083_ait.dwarvenMinesWaypointsDynamicColor.isTrue() ? c02489_WZ.toString() : "") + (int)d5 + "m\u00a7r";
        double d6 = (double)C05125_db.minecraft.getGameSettings().agr() * 12.0;
        if (d5 > d6) {
            d4 = d4 / d5 * d6;
            d3 = d3 / d5 * d6;
            d2 = d2 / d5 * d6;
            d5 = d6;
        }
        float f2 = ((float)d5 * 0.1f + 1.0f) * 0.0266f;
        boolean bl = c04083_ait.dwarvenMinesWaypointsFocusOnAim.isFalse() || c04083_ait.dwarvenMinesWaypointsFocusOnAim.isTrue() && C07022_cB.j(n08057_a.getX(), n08057_a.getY(), n08057_a.getZ(), 10.0);
        C02797_aCO c02797_aCO = c04083_ait.dwarvenMinesWaypointText;
        C02797_aCO c02797_aCO2 = c04083_ait.dwarvenMinesWaypointBackground;
        ArrayList<C07022_cB.N08611_a> arrayList = new ArrayList<C07022_cB.N08611_a>();
        if (c04083_ait.dwarvenMinesWaypointsDynamicColor.isTrue()) {
            String string2 = (bl ? n08057_a.getName() + " " : "") + "[" + string + "]";
            arrayList.add(new C07022_cB.N08611_a(string2, c02797_aCO));
        } else {
            String string3 = (bl ? n08057_a.getName() + " " : "") + "[";
            arrayList.add(new C07022_cB.N08611_a(string3, c02797_aCO));
            string3 = C02489_WZ.getTextWithoutFormattingCodes(string);
            arrayList.add(new C07022_cB.N08611_a(string3, c04083_ait.dwarvenMinesWaypointsDistanceColor));
            string3 = "]";
            arrayList.add(new C07022_cB.N08611_a(string3, c02797_aCO));
        }
        C07022_cB.a(arrayList, c04083_ait.dwarvenMinesWaypointsBadlionFont.booleanValue(), c04083_ait.dwarvenMinesWaypointsTextShadow.booleanValue(), d4, d3 + 1.5, d2, f2, c02797_aCO2);
    }

    public void h(C04617_asx c04617_asx) {
        if (!this.isEnabled() || !c04617_asx.isCrystalHollows()) {
            return;
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return;
        }
        C02599_Yd c02599_Yd = c02374_UQ.kA();
        if (c02599_Yd == null) {
            return;
        }
        if (!bRd.contains((Object)c04617_asx)) {
            return;
        }
        boolean bl = false;
        for (N08057_a n08057_a : bRf) {
            if (c04617_asx == C04617_asx.FAIRY_GROTTO && this.o(c02374_UQ)) {
                bl = true;
                break;
            }
            if (n08057_a.aXR() == null || n08057_a.aXR() != c04617_asx) continue;
            bl = true;
            break;
        }
        if (bl) {
            return;
        }
        if (!bRg) {
            bRg = true;
            C05125_db.jp.l(() -> this.a(c02599_Yd, c02374_UQ, c04617_asx));
        }
    }

    private void a(C02599_Yd c02599_Yd, C02374_UQ c02374_UQ, C04617_asx c04617_asx) {
        C02554_Xl c02554_Xl = this.i(c04617_asx);
        C05270_gN c05270_gN = null;
        switch (c04617_asx) {
            case JUNGLE_TEMPLE: {
                c05270_gN = C05272_gP.yb;
                break;
            }
            case MINES_OF_DIVAN: {
                c05270_gN = C05272_gP.xY;
                break;
            }
            case GOBLIN_QUEEN_DEN: {
                c05270_gN = C05272_gP.xV;
                break;
            }
            case LOST_PRECURSOR_CITY: {
                c05270_gN = C05272_gP.ya;
                break;
            }
            case KHAZAD_DUM: {
                c05270_gN = C05272_gP.xX;
                break;
            }
            case FAIRY_GROTTO: {
                c05270_gN = C05272_gP.xW;
                break;
            }
            case DRAGONS_LAIR: {
                c05270_gN = C05272_gP.xZ;
            }
        }
        String string = c05270_gN == null ? "" : c05270_gN.nz();
        N08057_a n08057_a = c02554_Xl != null ? new N08057_a(c02599_Yd, c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ(), c04617_asx, string) : new N08057_a(c02599_Yd, (int)c02374_UQ.lO(), (int)c02374_UQ.lP(), (int)c02374_UQ.lQ(), c04617_asx, string);
        N08057_a n08057_a2 = n08057_a;
        if (bRe.contains((Object)c04617_asx)) {
            this.a(n08057_a2, c04617_asx.name());
        }
        C05125_db.jp.b(() -> {
            bRf.add(n08057_a2);
            C02555_Xm c02555_Xm = C06942_ab.a(C06942_ab.b("[Skyblock] ", C02489_WZ.AQUA, 2), C06942_ab.a(C01883_LC.b("{0} waypoint was added!", n08057_a2.getName()), C02489_WZ.GREEN));
            C05125_db.minecraft.UQ().f(c02555_Xm);
            bRg = false;
        }, 50L);
    }

    private boolean o(C02374_UQ c02374_UQ) {
        for (N08057_a n08057_a : bRf) {
            C02554_Xl c02554_Xl;
            if (n08057_a.aXR() != C04617_asx.FAIRY_GROTTO || !(c02374_UQ.b(c02554_Xl = C05125_db.minecraft.Vs().T(n08057_a.getX(), n08057_a.getY(), n08057_a.getZ())) < 40000.0)) continue;
            return true;
        }
        return false;
    }

    public List<N08057_a> aXP() {
        return bRf;
    }

    private C02554_Xl i(C04617_asx c04617_asx) {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        C02599_Yd c02599_Yd = c02374_UQ.kA();
        String string = "";
        String string2 = "";
        String string3 = "";
        int n = -1;
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        boolean bl = C05125_db.getInstance().fr().is1_14AndUp();
        switch (c04617_asx) {
            case JUNGLE_TEMPLE: {
                string = "minecraft:" + (bl ? "polished_granite" : "stone");
                string2 = "minecraft:jungle_fence";
                n = 2;
                n4 = -1;
                break;
            }
            case MINES_OF_DIVAN: {
                string = "minecraft:" + (bl ? "lime_wool" : "wool");
                string2 = "minecraft:quartz_block";
                string3 = "lime";
                n4 = -1;
                break;
            }
            case GOBLIN_QUEEN_DEN: {
                string = "minecraft:cauldron";
                string2 = "minecraft:" + (bl ? "acacia_wood" : "log2");
                n3 = -1;
                break;
            }
            case LOST_PRECURSOR_CITY: {
                string = "minecraft:" + (bl ? "gray_terracotta" : "stained_hardened_clay");
                string2 = "minecraft:stone_button";
                string3 = "gray";
                n2 = -1;
                break;
            }
            case KHAZAD_DUM: 
            case FAIRY_GROTTO: 
            case DRAGONS_LAIR: {
                return null;
            }
        }
        if (bl) {
            string3 = "";
            n = -1;
        }
        Iterable<C02525_XI> iterable = C02525_XI.b(new C02525_XI((int)c02374_UQ.lO() - 100, (int)c02374_UQ.lP() - 100, (int)c02374_UQ.lQ() - 100), new C02525_XI((int)c02374_UQ.lO() + 100, (int)c02374_UQ.lP() + 100, (int)c02374_UQ.lQ() + 100));
        for (C02554_Xl c02554_Xl : iterable) {
            C02525_XI c02525_XI;
            C02540_XX c02540_XX;
            C02541_XY c02541_XY = c02599_Yd.k(c02554_Xl);
            if (c02541_XY == null || (c02540_XX = c02541_XY.alX()) == null || c02540_XX.akL() || !c02541_XY.alX().akZ().equals(string) || !(bl || !string3.isEmpty() && c02541_XY.aml() != null && c02541_XY.aml().getName().equals(string3) || n != -1 && c02541_XY.amg() == n) && n != -1 || !c02599_Yd.k(c02525_XI = new C02525_XI(c02554_Xl.getX() + n2, c02554_Xl.getY() + n3, c02554_Xl.getZ() + n4)).alX().akZ().equals(string2)) continue;
            return c02554_Xl;
        }
        return null;
    }

    @C04045_aiH
    private void c(C05227_fX c05227_fX) {
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (this.qA == null) {
            this.qA = c02599_Yd;
        } else if (!this.qA.equals(c02599_Yd)) {
            bRf.clear();
            this.qA = c02599_Yd;
        }
        this.aXQ();
    }

    private void a(N08057_a n08057_a, String string) {
        C03255_aKw.N04287_b n04287_b = C05125_db.iS.bEc();
        if (n04287_b == null) {
            return;
        }
        String string2 = n04287_b.getServer();
        if (string2 == null) {
            return;
        }
        C02787_aCE c02787_aCE = new C02787_aCE(string2, string, n08057_a.x, n08057_a.y, n08057_a.z);
        C06454_h.g("CH_ADD_WAYPOINT", new C02792_aCJ(c02787_aCE, C03686_abT.asj()));
    }

    private void aXQ() {
        if (!this.bRi) {
            return;
        }
        C06454_h.g("CH_LEFT_SERVER", new C02791_aCI());
        this.bRi = false;
    }

    private void e(String string, long l) {
        C06454_h.g("CH_JOINED_SERVER", new C02794_aCL(string, l));
        this.bRi = true;
    }

    private boolean jH(String string) {
        for (N08057_a n08057_a : bRf) {
            if (!string.equals(n08057_a.name)) continue;
            return true;
        }
        return false;
    }

    private boolean j(C04617_asx c04617_asx) {
        for (N08057_a n08057_a : bRf) {
            if (n08057_a.bRk != c04617_asx) continue;
            return true;
        }
        return false;
    }

    public void c(String string, JsonObject jsonObject) {
        C02793_aCK c02793_aCK = (C02793_aCK)C05125_db.iR.fromJson((JsonElement)jsonObject, C02793_aCK.class);
        C05125_db.jp.b(() -> {
            block18: for (C02787_aCE c02787_aCE : c02793_aCK.bmv()) {
                Object object;
                String string;
                String string2 = c02787_aCE.getName();
                C05270_gN c05270_gN = null;
                switch (string2) {
                    case "JUNGLE_TEMPLE": {
                        c05270_gN = C05272_gP.yb;
                        break;
                    }
                    case "MINES_OF_DIVAN": {
                        c05270_gN = C05272_gP.xY;
                        break;
                    }
                    case "GOBLIN_QUEEN_DEN": {
                        c05270_gN = C05272_gP.xV;
                        break;
                    }
                    case "LOST_PRECURSOR_CITY": {
                        c05270_gN = C05272_gP.ya;
                        break;
                    }
                    case "KHAZAD_DUM": {
                        c05270_gN = C05272_gP.xX;
                        break;
                    }
                    case "KING_YOLKAR": {
                        break;
                    }
                    default: {
                        continue block18;
                    }
                }
                int n = (int)c02787_aCE.getX();
                int n2 = (int)c02787_aCE.getY();
                int n3 = (int)c02787_aCE.getZ();
                if (c05270_gN == null) {
                    string = "\u00a76King Yolkar\u00a7r";
                    if (this.jH(string)) continue;
                    object = new N08057_a(string, n, n2, n3, C05272_gP.yc.nz());
                } else {
                    C04617_asx c04617_asx;
                    string = c05270_gN.nz();
                    try {
                        c04617_asx = C04617_asx.valueOf(string2);
                        if (this.j(c04617_asx)) {
                        }
                    }
                    catch (IllegalArgumentException illegalArgumentException) {}
                    continue;
                    object = new N08057_a(this.qA, n, n2, n3, c04617_asx, string);
                }
                bRf.add((N08057_a)object);
            }
        }, 50L);
    }

    public static class N08057_a {
        private C02599_Yd qA = null;
        private final int x;
        private final int y;
        private final int z;
        private C04617_asx bRk = null;
        private String bRl = null;
        private String name = null;

        public N08057_a(int n, int n2, int n3, C04617_asx c04617_asx) {
            this.x = n;
            this.y = n2;
            this.z = n3;
            this.bRk = c04617_asx;
            this.bRl = "";
        }

        public N08057_a(C02599_Yd c02599_Yd, int n, int n2, int n3, C04617_asx c04617_asx, String string) {
            this.qA = c02599_Yd;
            this.x = n;
            this.y = n2;
            this.z = n3;
            this.bRk = c04617_asx;
            this.bRl = string;
        }

        public N08057_a(String string, int n, int n2, int n3, String string2) {
            this.name = string;
            this.x = n;
            this.y = n2;
            this.z = n3;
            this.bRl = string2;
        }

        public C04617_asx aXR() {
            return this.bRk;
        }

        public String getName() {
            if (this.name != null) {
                return this.name;
            }
            return DwarvenMinesScoreboard.jJ(this.bRk.name().toLowerCase().replace("_", " "));
        }

        public int getX() {
            return this.x;
        }

        public int getY() {
            return this.y;
        }

        public int getZ() {
            return this.z;
        }

        public C02599_Yd kA() {
            return this.qA;
        }

        public String aXS() {
            return this.bRl;
        }
    }
}

