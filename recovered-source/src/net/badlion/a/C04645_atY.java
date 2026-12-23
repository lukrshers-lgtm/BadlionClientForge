/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Locale;
import java.util.Map;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05521_l;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C07056_h;

public class C04645_atY
extends C06681_bF {
    private transient String cgA = "";
    private transient boolean cgB = true;
    private transient boolean cgC = true;
    private transient C02474_WK cgD = C05125_db.jd.dY("blc/textures/slideout/mods/showtimeicon/left_icon_active.png");
    private transient C02474_WK cgE = C05125_db.jd.dY("blc/textures/slideout/mods/showtimeicon/left_icon_inactive.png");
    private transient C02474_WK cgF = C05125_db.jd.dY("blc/textures/slideout/mods/showtimeicon/right_icon_active.png");
    private transient C02474_WK cgG = C05125_db.jd.dY("blc/textures/slideout/mods/showtimeicon/right_icon_inactive.png");
    private transient C02797_aCO labelColor = new C02797_aCO(-1);
    private transient C02797_aCO backgroundColor = new C02797_aCO(Integer.MIN_VALUE);
    private static int width = 140;
    private static int height = 34;

    public C04645_atY() {
        super(C01883_LC.cW("ShowTimeIcon"), "", false, new C02618_Yw[0]);
        this.h(new C04991_b(C05521_l.TOP_CENTER, 0.5f, 0.0f, width, height, 1920, 1080));
        this.setShowInModslist(false);
    }

    @Override
    public void init() {
        super.init();
    }

    @Override
    public void reset() {
        this.labelColor = new C02797_aCO(-1);
        this.backgroundColor = new C02797_aCO(Integer.MIN_VALUE);
        super.reset();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        this.labelColor.init();
        this.backgroundColor.init();
        return super.getSettings(c01739_IR, f2);
    }

    @Override
    public void onEvent(Event event) {
        if (!C05125_db.getInstance().getWrapper().getActiveModProfile().getCWModToggle().isEnabled()) {
            return;
        }
        if (event instanceof C05206_fC && this.isEnabled() && this.bhE()) {
            this.kM(this.he(C05125_db.getInstance().getWrapper().getActiveModProfile().getChooseMap().bhy().bhc()));
            this.aDZ();
            int n = C06910_W.c(new C06908_U(40, 43, 51, 229));
            int n2 = this.cgB ? C06910_W.c(new C06908_U(50, 82, 246, 229)) : C06910_W.c(new C06908_U(97, 97, 97, 229));
            int n3 = this.cgC ? C06910_W.c(new C06908_U(223, 47, 48, 229)) : C06910_W.c(new C06908_U(97, 97, 97, 229));
            C05125_db.iY.f(0, 0, width, height - 4, n);
            C05125_db.iY.f(0, height - 4, width / 4, height, n2);
            C05125_db.iY.f(width / 4 * 3, height - 4, width, height, n3);
            C05125_db.iY.i(width / 4, height - 4, width / 4 * 3, height, n2, n3);
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            C05125_db.iW.aeb();
            int n4 = 30;
            if (this.cgB && this.cgD != null) {
                C05125_db.jl.a(this.cgD);
                C05125_db.iY.b(5, 5, 0.0f, 0.0f, n4, 19, n4, 19, n4, 19.0f);
            } else if (!this.cgB && this.cgE != null) {
                C05125_db.jl.a(this.cgE);
                C05125_db.iY.b(5, 5, 0.0f, 0.0f, n4, 19, n4, 19, n4, 19.0f);
            }
            if (this.cgC && this.cgF != null) {
                C05125_db.jl.a(this.cgF);
                C05125_db.iY.b(105, 5, 0.0f, 0.0f, n4, 19, n4, 19, n4, 19.0f);
            } else if (!this.cgC && this.cgG != null) {
                C05125_db.jl.a(this.cgG);
                C05125_db.iY.b(105, 5, 0.0f, 0.0f, n4, 19, n4, 19, n4, 19.0f);
            }
            int n5 = 40 + (60 - C05125_db.badlionFontRenderer.a(this.cgA, 24.0f, C07056_h.N08647_a.HEADER)) / 2;
            C05125_db.badlionFontRenderer.a((float)n5, 2.0f, this.cgA, 24.0f, C07056_h.N08647_a.HEADER, this.labelColor, true);
            this.aEa();
        }
        super.onEvent(event);
    }

    private String he(int n) {
        return String.format(Locale.ROOT, "%02d:%02d", n / 60, n % 60);
    }

    public void gy(boolean bl) {
        this.cgB = bl;
    }

    public void gz(boolean bl) {
        this.cgC = bl;
    }

    public void kM(String string) {
        this.cgA = string;
    }

    public C02797_aCO bhC() {
        return this.labelColor;
    }

    @Override
    public C02797_aCO Ic() {
        return this.backgroundColor;
    }

    public void bhD() {
        this.cgB = true;
        this.cgC = true;
        this.cgA = "";
    }

    private boolean bhE() {
        return C05125_db.getInstance().getWrapper().getActiveModProfile().getChooseMap() != null && C05125_db.getInstance().getWrapper().getActiveModProfile().getChooseMap().bhy() != null;
    }
}

