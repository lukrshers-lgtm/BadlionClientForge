/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04641_atU;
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

public class C04646_atZ
extends C06681_bF {
    private transient C02474_WK cgH = C05125_db.jd.dY("textures/entity/skeleton/skeleton.png");
    private transient C02474_WK cgI = C05125_db.jd.dY("blc/textures/slideout/mods/showusers/mhf_question.png");
    private transient C02797_aCO labelColor = new C02797_aCO(-1);
    private transient C02797_aCO backgroundColor = new C02797_aCO(Integer.MIN_VALUE);
    private transient String cfU = "";
    private transient String cfV = "";
    private transient List<C04641_atU.N05899_a> aGn = new ArrayList<C04641_atU.N05899_a>();
    private static int width = 140;
    private static int height = C04646_atZ.getHeight(7);
    private transient boolean aJo;

    private static int getHeight(int n) {
        return 28 + 32 * n + 10;
    }

    public C04646_atZ(boolean bl) {
        super(C01883_LC.cW("ShowUsers"), "", false, new C02618_Yw[0]);
        this.aJo = bl;
        if (bl) {
            this.h(new C04991_b(C05521_l.MIDDLE_LEFT, 0.0f, 0.5f, width, height, 1920, 1080));
        } else {
            this.h(new C04991_b(C05521_l.MIDDLE_RIGHT, 1.0f, 0.5f, width, height, 1920, 1080));
        }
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
    public String getName() {
        if (this.aJo) {
            return super.getName() + "-left";
        }
        return super.getName() + "-right";
    }

    @Override
    public void onEvent(Event event) {
        if (!C05125_db.getInstance().getWrapper().getActiveModProfile().getCWModToggle().isEnabled()) {
            return;
        }
        if (event instanceof C05206_fC && this.isEnabled() && this.aGn != null) {
            int n = C04646_atZ.getHeight(this.aGn.size());
            this.aDZ();
            int n2 = C06910_W.c(this.aJo ? new C06908_U(49, 82, 246, 178) : new C06908_U(189, 43, 43, 178));
            C05125_db.iY.f(0, 0, width, n / 2, n2);
            C05125_db.iY.h(0, n / 2, width, n, n2, C06910_W.c(new C06908_U(40, 43, 51, 178)));
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            C05125_db.iY.f(0, 0, width, 25, C06910_W.c(new C06908_U(40, 43, 51, 255)));
            if (!this.cfU.isEmpty()) {
                C05125_db.badlionFontRenderer.a(20.0f, 5.0f, this.cfU, 14.0f, C07056_h.N08647_a.HEADER, this.labelColor, true);
                C05125_db.badlionFontRenderer.a((float)(20 + this.kN(this.cfU) + 5), 4.0f, "[", 14.0f, C07056_h.N08647_a.HEADER, this.labelColor, true);
                C06910_W.a(new C06908_U(249, 100, 2, 255));
                C05125_db.badlionFontRenderer.a((float)(20 + this.kN(this.cfU) + 4 + 6), 5.0f, this.cfV, 14.0f, C07056_h.N08647_a.HEADER, true, false);
                C05125_db.badlionFontRenderer.a((float)(20 + this.kN(this.cfU) + 4 + 2 + this.kN(this.cfV) + 4), 4.0f, "]", 14.0f, C07056_h.N08647_a.HEADER, this.labelColor, true);
            }
            boolean bl = this.getX() + this.getWidth() / 2 <= C05125_db.minecraft.UI() / 2;
            int n3 = 33;
            for (C04641_atU.N05899_a n05899_a : this.aGn) {
                if (n05899_a.isAlive()) {
                    C02474_WK c02474_WK = C05125_db.getInstance().fo().Q(n05899_a.aLy());
                    if (c02474_WK == null) {
                        c02474_WK = C05125_db.jl.eN();
                    }
                    C05125_db.minecraft.UN().q(c02474_WK);
                } else {
                    C05125_db.minecraft.UN().q(this.cgH);
                }
                C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                double d2 = 3.0;
                C05125_db.iW.aet();
                C05125_db.iW.y(d2, d2, d2);
                if (n05899_a.isAlive()) {
                    if (bl) {
                        C05125_db.iY.b((int)(10.0 / d2), (int)((double)n3 / d2), 8.0f, 8.0f, 8, 8, 8, 8, 64.0f, 64.0f);
                    } else {
                        C05125_db.iY.b((int)((double)(width - 10 - 24) / d2), (int)((double)n3 / d2), 8.0f, 8.0f, 8, 8, 8, 8, 64.0f, 64.0f);
                    }
                } else if (bl) {
                    C05125_db.iY.b((int)(10.0 / d2), (int)((double)n3 / d2), 8.0f, 8.0f, 8, 8, 8, 8, 64.0f, 32.0f);
                } else {
                    C05125_db.iY.b((int)((double)(width - 10 - 24) / d2), (int)((double)n3 / d2), 8.0f, 8.0f, 8, 8, 8, 8, 64.0f, 32.0f);
                }
                C05125_db.iW.aeu();
                int n4 = n05899_a.bhg() == null ? -1 : n05899_a.bhg().acZ();
                String string = "\u00a7" + (n4 < 60 ? "a" : (n4 < 200 ? "e" : "4")) + n4 + "ms";
                if (bl) {
                    if (n4 > 0) {
                        C05125_db.badlionFontRenderer.a(40.0f, (float)(n3 + 11), string, 14.0f, C07056_h.N08647_a.TITLE, true, false);
                    }
                    C05125_db.badlionFontRenderer.a(40.0f, (float)n3, "\u00a7f\u00a7l" + n05899_a.getName(), 16.0f, C07056_h.N08647_a.TITLE, true, false);
                } else {
                    double d3;
                    if (n4 > 0) {
                        d3 = C05125_db.badlionFontRenderer.a(string, 14.0f, C07056_h.N08647_a.TITLE, true);
                        C05125_db.badlionFontRenderer.a((float)((int)((double)(width - 40) - d3)), (float)(n3 + 11), string, 14.0f, C07056_h.N08647_a.TITLE, true, false);
                    }
                    d3 = C05125_db.badlionFontRenderer.a("\u00a7f\u00a7l" + n05899_a.getName(), 16.0f, C07056_h.N08647_a.TITLE, true);
                    C05125_db.badlionFontRenderer.a((float)((int)((double)(width - 40) - d3)), (float)n3, "\u00a7f\u00a7l" + n05899_a.getName(), 16.0f, C07056_h.N08647_a.TITLE, true, false);
                }
                n3 += 30;
            }
            this.aEa();
        }
        super.onEvent(event);
    }

    private int kN(String string) {
        return C05125_db.badlionFontRenderer.a(string, 14.0f, C07056_h.N08647_a.HEADER);
    }

    public C02797_aCO bhC() {
        return this.labelColor;
    }

    @Override
    public C02797_aCO Ic() {
        return this.backgroundColor;
    }

    public List<C04641_atU.N05899_a> bhF() {
        return this.aGn;
    }

    public void kO(String string) {
        this.cfU = string;
    }

    public void kJ(String string) {
        this.cfV = string;
    }
}

