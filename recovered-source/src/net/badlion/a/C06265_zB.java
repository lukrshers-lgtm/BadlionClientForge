/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.UUID;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01807_Jg;
import net.badlion.a.C01809_Ji;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02379_UV;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.a.C06293_zd;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C06967_b;

public class C06265_zB
extends C06310_zu<C06265_zB>
implements C06293_zd {
    private UUID uuid;
    private final boolean WB;
    private final C06967_b kf;
    private C02474_WK WC;
    private float opacity = 1.0f;

    public C06265_zB(UUID uUID) {
        this(uUID, false);
    }

    public C06265_zB(UUID uUID, boolean bl) {
        this.uuid = uUID;
        this.WB = bl;
        this.kf = C05125_db.getInstance().fo();
        this.c(C01856_Kc.RENDER);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        C01807_Jg c01807_Jg;
        if (this.WC == null) {
            this.WC = this.kf.Q(this.uuid);
        }
        if (this.WC != null) {
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            float f2 = 64.0f;
            float f3 = C05125_db.getInstance().fr().equals((Object)C02749_aBT.v1_7) ? 32.0f : 64.0f;
            C01809_Ji c01809_Ji = this.nv().oe();
            C05265_gI.a(this.x, this.y, this.width, this.height, c01809_Ji.IG(), c01809_Ji.II(), c01809_Ji.IH(), c01809_Ji.IJ(), new C02797_aCO().dL(this.opacity), true, true, this.WC, null, 8.0f / f2, 8.0f / f3, 16.0f / f2, 16.0f / f3);
            if (!this.WB || C05125_db.minecraft.getGameSettings().ahF().contains((Object)C02379_UV.HAT)) {
                C05265_gI.a(this.x, this.y, this.width, this.height, c01809_Ji.IG(), c01809_Ji.II(), c01809_Ji.IH(), c01809_Ji.IJ(), new C02797_aCO().dL(this.opacity), true, true, this.WC, null, 40.0f / f2, 8.0f / f3, 48.0f / f2, 16.0f / f3);
            }
        }
        if ((c01807_Jg = this.nv().op()) != null) {
            if ((double)this.opacity != 1.0) {
                c01807_Jg = c01807_Jg.Iv();
                c01807_Jg.o(new C02797_aCO().K(c01807_Jg.Il()).dL(this.opacity));
            }
            this.a(c01807_Jg, this.nv().oe());
        }
    }

    public C06265_zB c(UUID uUID) {
        this.uuid = uUID;
        this.WC = null;
        return this;
    }

    @Override
    public void setOpacity(float f2) {
        this.opacity = f2;
    }

    @Override
    public void As() {
        this.opacity = 1.0f;
    }
}

