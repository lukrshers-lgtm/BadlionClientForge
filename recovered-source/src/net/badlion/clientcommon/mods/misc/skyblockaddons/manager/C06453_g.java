/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.EnumUtils
 *  org.joml.Vector3dc
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04170_aka;
import net.badlion.a.C04171_akb;
import net.badlion.a.C04175_akf;
import net.badlion.a.C04610_asq;
import net.badlion.a.C04613_ast;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05163_eM;
import org.apache.commons.lang3.EnumUtils;
import org.joml.Vector3dc;

public class C06453_g
extends C04054_aiQ {
    private final List<N07911_c> bkf = new ArrayList<N07911_c>();
    private N07910_b bkg = null;
    private N07909_a bkh = null;
    @C04045_aiH
    private final C04170_aka.N05315_a bki = new C04170_aka.N05315_a().aHX().a(C04175_akf.CONTAINS, "You placed a crystal!").aHV().a((C04171_akb c04171_akb, Matcher matcher) -> C05125_db.jp.a(this::aEG, 300L));

    public void aEF() {
        int n;
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return;
        }
        C04617_asx c04617_asx = C04617_asx.getCurrentLocation();
        if (c04617_asx != C04617_asx.ISLAND) {
            return;
        }
        ArrayList<N07911_c> arrayList = new ArrayList<N07911_c>();
        for (N07911_c object2 : this.bkf) {
            if (object2.getTime() + 3000L <= System.currentTimeMillis()) {
                arrayList.add(object2);
                if (object2.aEH() != N07910_b.BEACON_BUFF) continue;
                this.bkh = null;
                continue;
            }
            if (object2.aEH() == N07910_b.BEACON_BUFF && this.bkh == null) {
                arrayList.add(object2);
                continue;
            }
            int n2 = object2.aEH() == N07910_b.BEACON_BUFF ? this.bkh.getRange() : object2.aEH().getRange();
            this.a(object2.getX(), object2.getY(), object2.lg(), n2);
        }
        for (N07911_c n07911_c : arrayList) {
            this.bkf.remove(n07911_c);
        }
        C02444_Vh c02444_Vh = c02374_UQ.YN().abn();
        if (c02444_Vh.isEmpty()) {
            return;
        }
        String string = C04610_asq.ad(c02444_Vh);
        if (string == null) {
            return;
        }
        N07910_b n07910_b = null;
        N07909_a n07909_a = null;
        String string2 = C02489_WZ.getTextWithoutFormattingCodes(c02444_Vh.getDisplayName());
        if (c02444_Vh.kC().aae()) {
            if ("MITHRIL_CRYSTAL".equals(string)) {
                this.bkg = n07910_b = N07910_b.MYTHRIL_CRYSTAL;
            } else if ("FARM_CRYSTAL".equalsIgnoreCase(string)) {
                this.bkg = n07910_b = N07910_b.FARMING_CRYSTAL;
            }
        } else if (string.startsWith("BEACON_") && Character.isDigit(string.charAt(string.length() - 1))) {
            n07910_b = N07910_b.BEACON_BUFF;
            this.bkh = n07909_a = (N07909_a)EnumUtils.getEnum(N07909_a.class, (String)string2.split("Beacon ")[1]);
        }
        if (n07910_b == null) {
            return;
        }
        if (n07910_b == N07910_b.BEACON_BUFF) {
            if (n07909_a == null) {
                return;
            }
            n = n07909_a.getRange();
        } else {
            n = n07910_b.getRange();
        }
        this.a(c02374_UQ.lO(), c02374_UQ.lP(), c02374_UQ.lQ(), n);
    }

    @C04045_aiH
    private void a(C05163_eM c05163_eM) {
        if (c05163_eM.kC().aay() && this.bkh != null) {
            C02554_Xl c02554_Xl = c05163_eM.kB();
            this.bkf.add(new N07911_c((double)c02554_Xl.getX() + 0.5, c02554_Xl.getY() + 1, (double)c02554_Xl.getZ() + 0.5, N07910_b.BEACON_BUFF));
        }
    }

    public void aEG() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null || this.bkg == null) {
            return;
        }
        N07911_c n07911_c = null;
        int n = (int)c02374_UQ.lO();
        int n2 = (int)c02374_UQ.lP();
        int n3 = (int)c02374_UQ.lQ();
        for (C02367_UJ object : C05125_db.minecraft.kA().e(n - 5, n2 - 5, n3 - 5, n + 5, n2 + 5, n3 + 5)) {
            String string;
            if (!object.WP() || object.XF() == null || (string = C04610_asq.X(object)) == null || !string.equals(this.bkg.getTexture())) continue;
            n07911_c = new N07911_c(object.lO(), object.lP(), object.lQ(), this.bkg);
            this.bkg = null;
            break;
        }
        if (n07911_c == null) {
            return;
        }
        for (N07911_c n07911_c2 : this.bkf) {
            if (n07911_c2.getX() != n07911_c.getX() || n07911_c2.lg() != n07911_c.lg()) continue;
            return;
        }
        this.bkf.add(n07911_c);
    }

    private void a(double d2, double d3, double d4, int n) {
        C05125_db.iW.aet();
        C05125_db.iW.dM(false);
        C05125_db.iW.adZ();
        C05125_db.iW.aea();
        C05125_db.iW.n(770, 771, 1, 0);
        C05125_db.iW.adU();
        C05125_db.iW.aeo();
        C02496_Wg c02496_Wg = C05125_db.ja;
        Vector3dc vector3dc = C05125_db.ja.aff();
        C04613_ast c04613_ast = new C04613_ast(d2 - (double)n - 0.5, d3 + 0.05, d4 - (double)n - 0.5, d2 + (double)n + 0.5, d3 + 0.05, d4 + (double)n + 0.5).W(0.002f, 0.002f, 0.002f).X(-vector3dc.x(), -vector3dc.y(), -vector3dc.z());
        C02797_aCO c02797_aCO = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().radiusShowcaseColor;
        c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_COLOR);
        c02496_Wg.A(c04613_ast.maxX, c04613_ast.minY, c04613_ast.maxZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.maxX, c04613_ast.maxY, c04613_ast.maxZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.minX, c04613_ast.maxY, c04613_ast.maxZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.minX, c04613_ast.minY, c04613_ast.maxZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.minX, c04613_ast.minY, c04613_ast.minZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.minX, c04613_ast.maxY, c04613_ast.minZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.maxX, c04613_ast.maxY, c04613_ast.minZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.maxX, c04613_ast.minY, c04613_ast.minZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.minX, c04613_ast.maxY, c04613_ast.minZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.minX, c04613_ast.maxY, c04613_ast.maxZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.maxX, c04613_ast.maxY, c04613_ast.maxZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.maxX, c04613_ast.maxY, c04613_ast.minZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.minX, c04613_ast.minY, c04613_ast.maxZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.minX, c04613_ast.minY, c04613_ast.minZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.maxX, c04613_ast.minY, c04613_ast.minZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.maxX, c04613_ast.minY, c04613_ast.maxZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.maxX, c04613_ast.minY, c04613_ast.maxZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.maxX, c04613_ast.minY, c04613_ast.minZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.maxX, c04613_ast.maxY, c04613_ast.minZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.maxX, c04613_ast.maxY, c04613_ast.maxZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.minX, c04613_ast.minY, c04613_ast.minZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.minX, c04613_ast.minY, c04613_ast.maxZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.minX, c04613_ast.maxY, c04613_ast.maxZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.A(c04613_ast.minX, c04613_ast.maxY, c04613_ast.minZ).B(c02797_aCO.bra(), c02797_aCO.brb(), c02797_aCO.brc(), c02797_aCO.getAlpha()).endVertex();
        c02496_Wg.RI();
        C05125_db.iW.aen();
        C05125_db.iW.adZ();
        C05125_db.iW.dM(true);
        C05125_db.iW.aeb();
        C05125_db.iW.aeu();
    }

    public static class N07911_c {
        private final double x;
        private final double y;
        private final double z;
        private final N07910_b bkj;
        private final long time;

        public N07911_c(double d2, double d3, double d4, N07910_b n07910_b) {
            this.x = d2;
            this.y = d3;
            this.z = d4;
            this.bkj = n07910_b;
            this.time = System.currentTimeMillis();
        }

        public double getX() {
            return this.x;
        }

        public double getY() {
            return this.y;
        }

        public double lg() {
            return this.z;
        }

        public N07910_b aEH() {
            return this.bkj;
        }

        public long getTime() {
            return this.time;
        }
    }

    public static enum N07909_a {
        I(120),
        II(125),
        III(130),
        IV(135),
        V(140);

        private final int range;

        private N07909_a(int n2) {
            this.range = n2;
        }

        public int getRange() {
            return this.range;
        }
    }

    public static enum N07910_b {
        MYTHRIL_CRYSTAL(40, "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMzdjYmEyMzNmZmM0NTdiMzMwNTIyOGIyNWYzNWMwMjMzNTYxMWM5ZWZiNzY2OThiNWU5NGMwZDU0MWI1ZjQifX19"),
        FARMING_CRYSTAL(8, "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZDY2YTgyYWUxOTEwODNmODE3OGY0MjUwZjVlNzNlNDAwOGFiMDk4ZjBlZGUxYzBhZTVmNmE3ZjI2MTM2MzBjZiJ9fX0="),
        BEACON_BUFF(120, null);

        private final int range;
        private final String texture;

        private N07910_b(int n2, String string2) {
            this.range = n2;
            this.texture = string2;
        }

        public int getRange() {
            return this.range;
        }

        public String getTexture() {
            return this.texture;
        }
    }
}

