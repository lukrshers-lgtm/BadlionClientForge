/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3f
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02379_UV;
import net.badlion.a.C02419_VI;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02490_Wa;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02513_Wx;
import net.badlion.a.C02514_Wy;
import net.badlion.a.C02515_Wz;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02654_Zf;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03255_aKw;
import net.badlion.a.C04638_atR;
import net.badlion.a.C04639_atS;
import net.badlion.a.C04708_aui;
import net.badlion.a.C04906_ayU;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05244_fo;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05284_gb;
import net.badlion.a.C05521_l;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.mods.render.C06802_dq;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C06988_bU;
import org.joml.Vector3f;
import org.lwjgl.opengl.GL11;

@C02754_aBY(bpX="4.3.2")
public class C04640_atT
extends C06681_bF {
    private static List<C04639_atS> cfC;
    @C02746_aBQ
    private N05896_a alignment = N05896_a.RIGHT;
    @C02746_aBQ
    private N05897_b mode = N05897_b.NORMAL;
    private final transient C04708_aui aUG = new C04708_aui(this);
    private final transient List<C04639_atS> cfD = new ArrayList<C04639_atS>();
    private transient String map = null;
    private final transient C06988_bU cfE = new C06988_bU(4);
    private final transient Vector3f cfF = new Vector3f();
    private final transient C02797_aCO color = new C02797_aCO();
    private transient float cfG;
    private transient int cfH = 20;

    public C04640_atT() {
        super(C01883_LC.cW("Teams Display"), C01883_LC.cW("Show your Bedwars team members' health on screen"), "Bedwars Teams", false, C02618_Yw.HYPIXEL);
        this.iconDimension = new C06935_aU(128, 128);
        this.setSection(C04906_ayU.cot);
        this.a(C05284_gb.GRAPHICS);
        this.h(new C04991_b(C05521_l.TOP_RIGHT, 0.5f, 0.5f, 234.0f, 40.0f, 1920, 1080));
        this.ccZ = false;
        this.ccX = false;
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        c02585_YP.a(C02580_YK.GENERAL).a(new C02654_Zf<N05897_b>(C01883_LC.b("Mode", new Object[0]), this.mode, N05897_b.values(), n05897_b -> {
            this.mode = n05897_b;
            this.refreshSettingsPage();
        }), this.mode == N05897_b.MINIMALISTIC ? null : new C02654_Zf<N05896_a>(C01883_LC.b("Alignment", new Object[0]), this.alignment, N05896_a.values(), n05896_a -> {
            this.alignment = n05896_a;
        }));
        return c02585_YP.r(this);
    }

    @Override
    public void init() {
        super.init();
        this.registerEvent(C06391_a.TICK_EVENT);
        this.registerEvent(C06391_a.WORLD_SWITCH);
        if (cfC == null) {
            cfC = Collections.singletonList(new C04638_atR(C05125_db.minecraft.lT().getUsername(), C05125_db.minecraft.lT().getPlayerUUID()));
        }
    }

    @Override
    public void reset() {
        this.clear();
        this.alignment = N05896_a.RIGHT;
        this.mode = N05897_b.NORMAL;
        super.reset();
    }

    @Override
    public void onEvent(Event event) {
        C02514_Wy c02514_Wy;
        C03255_aKw.N04287_b n04287_b;
        if (event instanceof C05244_fo && ((C05244_fo)event).lb()) {
            this.cfH = 20;
        }
        if (!this.apI()) {
            return;
        }
        super.onEvent(event);
        if (!(event instanceof C05223_fT)) {
            return;
        }
        if (!C05125_db.iS.atB()) {
            this.clear();
            return;
        }
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ != null) {
            this.cfH = Math.max((int)c02374_UQ.YF(), this.cfH);
        }
        if ((n04287_b = C05125_db.iS.bEc()) == null || !"bedwars".equalsIgnoreCase(n04287_b.bEl()) || n04287_b.beM() == null || n04287_b.getMode() == null || n04287_b.getMode().contains("_ONE")) {
            this.clear();
            return;
        }
        if (!Objects.equals(this.map, n04287_b.beM())) {
            this.clear();
            this.map = n04287_b.beM();
        }
        C02515_Wz c02515_Wz = c02374_UQ == null ? null : c02374_UQ.Zc();
        List<C02419_VI> list = C05125_db.minecraft.UZ().acU();
        if (c02515_Wz != null && list != null && (c02514_Wy = c02515_Wz.dr(0)) != null) {
            for (String string : c02515_Wz.agk()) {
                if (!string.endsWith("YOU")) continue;
                char c2 = string.charAt(0);
                this.cfD.clear();
                for (C02419_VI c02419_VI : list) {
                    UUID uUID = c02419_VI.getId();
                    if (uUID.equals(c02374_UQ.WM())) continue;
                    String string2 = c02419_VI.getName();
                    C02513_Wx c02513_Wx = c02515_Wz.a(string2, c02514_Wy);
                    String string3 = C02489_WZ.getTextWithoutFormattingCodes(c02419_VI.adb());
                    if (c02419_VI.adb() == null || c02513_Wx == null || string3.charAt(0) != c2) continue;
                    this.cfD.add(new C04639_atS(string2, uUID));
                }
            }
        }
    }

    @Override
    protected void eF(boolean bl) {
        C03255_aKw.N04287_b n04287_b;
        if (!(bl || (n04287_b = C05125_db.iS.bEc()) != null && "BEDWARS".equals(n04287_b.bEl()))) {
            return;
        }
        boolean bl2 = this.graphicModeSettings.iG().getValue();
        boolean bl3 = bl2 || !C05125_db.jn.Mm();
        List<C04639_atS> list = this.gv(bl);
        this.verticalAlignment = C06802_dq.TOP;
        this.fd(bl3);
        float f2 = 0.0f;
        if (list.isEmpty()) {
            f2 = this.ayg();
        } else if (this.mode == N05897_b.NORMAL) {
            f2 = this.cfG;
        }
        if (!list.isEmpty()) {
            this.aUG.c(0.0f, 0.0f, this.ayh(), f2, this.graphicModeSettings.jg());
        }
        this.fe(bl3);
        int n = 0;
        int n2 = 0;
        for (C04639_atS c04639_atS : list) {
            Optional<Integer> optional = c04639_atS.bgZ();
            if (c04639_atS.ls() == null || !optional.isPresent()) continue;
            if (this.mode == N05897_b.MINIMALISTIC) {
                if (this.mz().getQuadrant().isRightSide()) {
                    C06920_aF.glPushMatrix();
                    C06920_aF.glTranslated(this.mz().getWidth() / 4.0f, 0.0, 0.0);
                }
                n2 += this.b(c04639_atS, n2, bl3, n++);
                if (!this.mz().getQuadrant().isRightSide()) continue;
                C06920_aF.glPopMatrix();
                continue;
            }
            n2 += this.a(c04639_atS, n2, bl3, n++);
        }
        this.cfG = n2 - 7;
    }

    private int a(C04639_atS c04639_atS, int n, boolean bl, int n2) {
        int n3;
        int n4 = c04639_atS.bgZ().get();
        double d2 = Math.max(0.0, (double)(n4 - this.cfH)) / 2.0;
        this.fd(true);
        C05125_db.minecraft.UN().q(c04639_atS.bha());
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        boolean bl2 = this.alignment == N05896_a.LEFT;
        float f2 = bl2 ? (float)(this.ayh() - 40) : 0.0f;
        float f3 = d2 > 0.0 ? (float)(n + 10) : (float)n;
        C05125_db.iY.drawScaledCustomSizeModalRect(f2, f3, 8.0f, 8.0f, 8.0, 8.0, 40.0, 40.0, 64.0f, 64.0f);
        if (c04639_atS.ls().a(C02379_UV.HAT)) {
            C05125_db.iY.drawScaledCustomSizeModalRect(f2, f3, 40.0f, 8.0f, 8.0, 8.0, 40.0, 40.0, 64.0f, 64.0f);
        }
        int n5 = bl2 ? 1 : 43;
        int n6 = d2 > 0.0 ? n + 38 : n + 20;
        int n7 = 190 / (Math.max(this.cfH, 20) / 2);
        C05125_db.jl.c(C05272_gP.zW);
        for (int i = 0; i < this.cfH / 2; ++i) {
            C05125_db.iY.c(n5 + i * n7, n6, 0.0f, 0.0f, 18, 18, 18.0f, 18.0f);
        }
        double d3 = (double)Math.min(n4, this.cfH) / 2.0;
        double d4 = Math.floor(d3);
        C05125_db.jl.c(C05272_gP.zY);
        int n8 = 0;
        while ((double)n8 < d4) {
            C05125_db.iY.c(n5 + n8 * n7, n6, 0.0f, 0.0f, 18, 18, 18.0f, 18.0f);
            ++n8;
        }
        if (d4 != d3) {
            C05125_db.jl.c(C05272_gP.zX);
            C05125_db.iY.a((double)n5 + d4 * (double)n7, (double)n6, 0.0f, 0.0f, 18.0f, 18.0f, 18.0f, 18.0f);
        }
        if (d2 > 0.0) {
            n7 = 190 / (Math.max((int)d2, 20) / 2);
            C05125_db.jl.c(C05272_gP.zW);
            n8 = 0;
            while ((double)n8 < d2) {
                C05125_db.iY.c(n5 + n8 * n7, n6 - 18, 0.0f, 0.0f, 18, 18, 18.0f, 18.0f);
                ++n8;
            }
            double d5 = Math.floor(d2);
            C05125_db.jl.c(C05272_gP.Aa);
            n3 = 0;
            while ((double)n3 < d5) {
                C05125_db.iY.c(n5 + n3 * n7, n6 - 18, 0.0f, 0.0f, 18, 18, 18.0f, 18.0f);
                ++n3;
            }
            if (d5 != d2) {
                C05125_db.jl.c(C05272_gP.zZ);
                C05125_db.iY.a((double)n5 + d5 * (double)n7, (double)(n6 - 18), 0.0f, 0.0f, 18.0f, 18.0f, 18.0f, 18.0f);
            }
        }
        this.fe(true);
        this.fd(bl);
        n8 = this.getGraphicModeSettings().iG().isTrue() ? 1 : 0;
        if (n8 != 0) {
            C06920_aF.glPushMatrix();
            C06920_aF.glTranslatef(0.0f, -4.0f, 0.0f);
        }
        this.a(this.cfE.iC(n2), bl2 ? 1.0f : 22.5f, (float)(1 + n / 2), c04639_atS.getName(), n8 != 0, true, C02797_aCO.afV);
        if (n8 != 0) {
            C06920_aF.glPopMatrix();
        }
        this.fe(bl);
        int n9 = 48;
        n3 = d2 > 0.0 ? 15 : 0;
        return n9 + n3;
    }

    private int b(C04639_atS c04639_atS, int n, boolean bl, int n2) {
        int n3;
        this.fd(true);
        float f2 = 22.0f;
        C05125_db.iW.aeo();
        C05125_db.iW.dM(true);
        C05125_db.iW.adZ();
        C05125_db.ja.a(6, C02496_Wg.N03373_a.POSITION);
        for (n3 = 0; n3 <= 360; n3 += 10) {
            float f3 = 22.0f + (float)C02524_XH.dU(n3) * 22.0f;
            float f4 = (float)n + 22.0f + (float)C02524_XH.dV(n3) * 22.0f;
            C05125_db.ja.A(f3, f4, 0.0).endVertex();
        }
        C05125_db.ja.RI();
        C05125_db.iW.dd(514);
        C05125_db.iW.adZ();
        C05125_db.iW.dM(false);
        C05125_db.iW.aen();
        C05125_db.minecraft.UN().q(c04639_atS.bha());
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        C05125_db.iY.b(0, n, 8.0f, 8.0f, 8, 8, 46, 46, 64.0f, 64.0f);
        if (c04639_atS.ls().a(C02379_UV.HAT)) {
            C05125_db.iY.b(0, n, 40.0f, 8.0f, 8, 8, 46, 46, 64.0f, 64.0f);
        }
        C05125_db.iW.aeo();
        C05125_db.iW.dM(true);
        n3 = c04639_atS.bgZ().get();
        int n4 = Math.max(this.cfH, n3);
        this.cfF.x = (1.0f - Math.max(0.0f, ((float)this.cfH - (float)n3) / (float)this.cfH)) / 3.0f;
        this.cfF.y = 1.0f;
        this.cfF.z = 1.0f;
        C06910_W.g(this.cfF);
        this.color.set(this.cfF.x, this.cfF.y, this.cfF.z, 1.0f);
        this.a(0.1, 22.0f, (float)n, 0.5f, 0.5f, 0.5f);
        double d2 = 0.1 + (1.0 - (double)n3 / (double)n4) * 360.0;
        this.a(d2, 22.0f, (float)n, this.cfF.x, this.cfF.y, this.cfF.z);
        this.fe(true);
        this.fd(bl);
        String string = n3 + "/" + this.cfH;
        boolean bl2 = this.getGraphicModeSettings().iG().isTrue();
        this.a(this.cfE.iC(n2), 11.0f - (float)C05125_db.minecraft.UP().cq(string) / 2.0f, (float)(n / 2) + 22.0f - (float)(bl2 ? 1 : 0), string, bl2, true, this.color);
        this.fe(bl);
        C05125_db.iW.dM(true);
        return bl2 ? 70 : 66;
    }

    private void a(double d2, float f2, float f3, float f4, float f5, float f6) {
        C05125_db.iW.dd(515);
        GL11.glEnable((int)2848);
        if (C05125_db.getInstance().fr().is1_15AndUp() && !C05125_db.getInstance().fr().is1_17AndUp()) {
            C06920_aF.glPushMatrix(false);
            C06920_aF.identity(false);
        }
        float f7 = 360.0 >= d2 ? 1.0f : -1.0f;
        double d3 = Math.abs(360.0 - d2);
        d3 %= 360.0;
        d2 -= (double)C02524_XH.w(d2 / 360.0);
        d2 = Math.toRadians(d2);
        d3 = Math.toRadians(d3);
        C02490_Wa c02490_Wa = C05125_db.jb;
        c02490_Wa.p(4.0);
        c02490_Wa.m(3, false);
        double d4 = 0.0;
        boolean bl = false;
        while (d4 <= Math.PI * 2 && !bl) {
            double d5 = Math.min(d4, d3);
            float f8 = f2 + (float)((double)f2 * C02524_XH.sin(d2 + (double)f7 * d5));
            float f9 = f3 + f2 + (float)((double)(-f2) * C02524_XH.cos(d2 + (double)f7 * d5));
            bl = d4 >= d3;
            d5 = Math.min(d4 += Math.toRadians(10.0), d3);
            float f10 = f2 + (float)((double)f2 * C02524_XH.sin(d2 + (double)f7 * d5));
            float f11 = f3 + f2 + (float)((double)(-f2) * C02524_XH.cos(d2 + (double)f7 * d5));
            c02490_Wa.a(f8, f9, 0.0f, f10, f11, 0.0f, f4, f5, f6, 1.0f);
        }
        c02490_Wa.RI();
        c02490_Wa.p(1.0);
        if (C05125_db.getInstance().fr().is1_15AndUp() && !C05125_db.getInstance().fr().is1_17AndUp()) {
            C06920_aF.glPopMatrix(false);
        }
        GL11.glDisable((int)2848);
    }

    private void clear() {
        this.cfD.clear();
        this.map = null;
    }

    private List<C04639_atS> gv(boolean bl) {
        return this.cfD.isEmpty() && bl ? cfC : this.cfD;
    }

    private static enum N05897_b {
        NORMAL(C01883_LC.cW("Normal")),
        MINIMALISTIC(C01883_LC.cW("Minimalistic"));

        private final String name;

        private N05897_b(String string2) {
            this.name = string2;
        }

        public String toString() {
            return C01883_LC.translate(this.name, new Object[0]);
        }
    }

    private static enum N05896_a {
        LEFT(C01883_LC.cW("Left")),
        RIGHT(C01883_LC.cW("Right"));

        private final String name;

        private N05896_a(String string2) {
            this.name = string2;
        }

        public String toString() {
            return C01883_LC.translate(this.name, new Object[0]);
        }
    }
}

