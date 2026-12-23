/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01797_JW;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C05125_db;
import net.badlion.a.C05269_gM;
import net.badlion.a.C06269_zF;
import net.badlion.a.C06270_zG;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C06920_aF;

public class C06268_zE
extends C01325_Ab<C06268_zE> {
    private final C01797_JW WI;
    private N07663_a WJ = N07663_a.LEFT;

    public C06268_zE(C01797_JW c01797_JW, int n, int n2) {
        this.WI = c01797_JW;
        ((C06268_zE)this.bT("info-popup")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("info-popup-header")).d(new C06310_zu[]{new C01331_Ah(this.WI.getTitle()).bT("info-popup-header-title")}), new C01331_Ah(this.WI.getDescription()).bT("info-popup-description"), ((C06309_zt)new C06309_zt().bT("info-popup-footer")).d(new C06310_zu[]{((C01312_AO)((C01312_AO)new C01312_AO(C01883_LC.b("Previous", new Object[0])).bT("info-popup-footer-previous")).f(n == 1, true)).f(new C06269_zF(this)), ((C01312_AO)new C01312_AO((n == n2 ? C01883_LC.b("Done", new Object[0]) : C01883_LC.b("Next", new Object[0])) + " (" + n + "/" + n2 + ")").bT("info-popup-footer-next tab-active")).f(new C06270_zG(this))})});
        this.c(C01856_Kc.TICK);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        if (this.x == 0.0f && this.y == 0.0f) {
            this.tick();
        }
        super.a(c01739_IR);
        C06920_aF.glTranslated(0.0, 0.0, 1.0);
        C05269_gM<?> c05269_gM = this.nv();
        C06310_zu<?> c06310_zu = this.WI.BP();
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        float f7 = 0.0f;
        float f8 = 0.0f;
        float f9 = 0.0f;
        float f10 = 0.0f;
        float f11 = 0.0f;
        float f12 = 0.0f;
        float f13 = 0.0f;
        switch (this.WJ) {
            case LEFT: {
                f2 = this.x;
                f3 = f2 - 10.0f;
                f4 = f2;
                f5 = c06310_zu.y + c06310_zu.height / 2.0f - 10.0f;
                f6 = f5 + 10.0f;
                f7 = f5 + 20.0f;
                f8 = f2;
                f9 = f3 + 2.0f;
                f10 = f4;
                f11 = f5 + 2.0f;
                f12 = f6;
                f13 = f7 - 2.0f;
                break;
            }
            case TOP: {
                f2 = c06310_zu.x + c06310_zu.width / 2.0f;
                f3 = f2 - 10.0f;
                f4 = f2 + 10.0f;
                f5 = this.y - 10.0f;
                f7 = f6 = f5 + 10.0f;
                f8 = f2;
                f9 = f3 + 2.0f;
                f10 = f4 - 2.0f;
                f11 = f5 + 2.0f;
                f12 = f6;
                f13 = f7;
                break;
            }
            case RIGHT: {
                f3 = f2 = this.x + this.width;
                f4 = f2 + 10.0f;
                f5 = c06310_zu.y + c06310_zu.height / 2.0f - 10.0f;
                f6 = f5 + 20.0f;
                f7 = f5 + 10.0f;
                f8 = f2;
                f9 = f3;
                f10 = f4 - 2.0f;
                f11 = f5 + 2.0f;
                f12 = f6 - 2.0f;
                f13 = f7;
                break;
            }
            case BOTTOM: {
                f2 = c06310_zu.x + c06310_zu.width / 2.0f - 10.0f;
                f3 = f2 + 10.0f;
                f4 = f2 + 20.0f;
                f5 = this.y + this.height;
                f6 = f5 + 10.0f;
                f7 = f5;
                f8 = f2 + 2.0f;
                f9 = f3;
                f10 = f4 - 2.0f;
                f11 = f5;
                f12 = f6 - 2.0f;
                f13 = f7;
            }
        }
        C05125_db.iW.aea();
        C05125_db.iW.aW(770, 771);
        C05125_db.iW.aeo();
        C06910_W.a(c05269_gM.op().Io().Ay());
        C05125_db.ja.a(4, C02496_Wg.N03373_a.POSITION);
        C05125_db.ja.A(f2, f5, 0.0).endVertex();
        C05125_db.ja.A(f3, f6, 0.0).endVertex();
        C05125_db.ja.A(f4, f7, 0.0).endVertex();
        C05125_db.ja.RI();
        C06910_W.a(c05269_gM.getColor().Ay());
        C05125_db.ja.a(4, C02496_Wg.N03373_a.POSITION);
        C05125_db.ja.A(f8, f11, 0.0).endVertex();
        C05125_db.ja.A(f9, f12, 0.0).endVertex();
        C05125_db.ja.A(f10, f13, 0.0).endVertex();
        C05125_db.ja.RI();
        C05125_db.iW.aej();
        C05125_db.iW.aen();
        C05125_db.iW.aeb();
        C05125_db.iW.dg(7424);
        C06920_aF.glTranslated(0.0, 0.0, -1.0);
    }

    @Override
    public void tick() {
        super.tick();
        C06310_zu<?> c06310_zu = this.WI.BP();
        float f2 = c06310_zu.x + c06310_zu.width + 20.0f;
        float f3 = c06310_zu.y;
        int n = C05125_db.minecraft.UI();
        int n2 = C05125_db.minecraft.UJ();
        this.WJ = N07663_a.LEFT;
        if (f2 + this.width > (float)n) {
            f2 = c06310_zu.x - this.width - 20.0f;
            this.WJ = N07663_a.RIGHT;
            if (f2 < 0.0f) {
                f2 = c06310_zu.x;
                f3 = c06310_zu.y + c06310_zu.height + 20.0f;
                this.WJ = N07663_a.TOP;
            }
        }
        if (f3 + this.height > (float)n2) {
            if (this.WJ == N07663_a.TOP) {
                f3 = c06310_zu.y - this.height - 20.0f;
                this.WJ = N07663_a.BOTTOM;
            } else {
                f3 = c06310_zu.y + c06310_zu.height - this.height;
            }
        }
        this.moveTo(f2, f3);
    }

    @Override
    public void f(float f2, float f3, float f4, float f5) {
    }

    private static enum N07663_a {
        TOP,
        RIGHT,
        BOTTOM,
        LEFT;

    }
}

