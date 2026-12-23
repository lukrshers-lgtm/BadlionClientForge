/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01299_AB;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01343_At;
import net.badlion.a.C01482_DZ;
import net.badlion.a.C01658_Gq;
import net.badlion.a.C01659_Gr;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03370_aNE;
import net.badlion.a.C05102_dE;
import net.badlion.a.C05116_dS;
import net.badlion.a.C05125_db;
import net.badlion.a.C05405_iq;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.Pair;

public class C01657_Gp
extends C01325_Ab<C01657_Gp> {
    private final C03056_aHI ahT;
    private final C03370_aNE ahU = new C03370_aNE(0.0f, 10.0f);
    private Long ahV;
    private Long ahW;
    private boolean ahX = false;

    public C01657_Gp(C03056_aHI c03056_aHI) {
        this("", c03056_aHI);
    }

    public C01657_Gp(String string, C03056_aHI c03056_aHI) {
        this.ahT = c03056_aHI;
        this.c("notification-element", string + "-notification-element");
        if (this.ahT.getTexture() != null) {
            this.y((C06310_zu)((C01328_Ae)new C01328_Ae(c03056_aHI.getTexture()).bT("notification-element-icon")).a(c03056_aHI.getTextureColor()));
        } else if (this.ahT.getUuid() != null) {
            this.y((C06310_zu<?>)new C01482_DZ(this.ahT.getUuid(), this.ahT.getTextureColor()).bT("notification-element-icon"));
        }
        this.d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("notification-element-text")).d(new C06310_zu[]{new C01331_Ah(c03056_aHI.getTitle()).bT("notification-element-text-title"), new C01331_Ah(c03056_aHI.getDescription()).c("notification-element-text-text", string + "-notification-element-text-text")}), new C01299_AB("notification-element").f(new C01658_Gq(this))});
        if (c03056_aHI.byQ().size() > 0) {
            Object t = new C06309_zt().bT("notification-element-buttons");
            for (Pair<String, C01343_At.N02094_a> pair : c03056_aHI.byQ()) {
                ((C06310_zu)t).y((C06310_zu<?>)new C01312_AO("notification-element-button", pair.getA()).f(this.i(pair.getB())));
            }
            this.y((C06310_zu<?>)t);
        }
        this.ahU.g(Float.valueOf(1.0f));
        this.Wg = false;
        this.a(C01856_Kc.TICK, C01856_Kc.MOUSE_CLICK);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        float f2;
        C05116_dS c05116_dS;
        this.ahU.update();
        long l = System.currentTimeMillis();
        if (this.ahV == null) {
            this.ahV = l;
            this.ahW = this.ahV + this.ahT.byR();
        }
        C05102_dE c05102_dE = C05125_db.getInstance().fu();
        if (l > this.ahW) {
            this.ahX = true;
            this.ahU.g(Float.valueOf(0.0f));
        }
        if ((c05116_dS = c05102_dE.hF()) == C05116_dS.TOP_LEFT || c05116_dS == C05116_dS.BOTTOM_LEFT) {
            float f3 = this.width + this.sU;
            f2 = this.ahU.bHp().floatValue() * f3 - this.width;
        } else {
            f2 = (float)C05125_db.minecraft.UI() - ((float)C05125_db.minecraft.UI() - this.sU) * this.ahU.bHp().floatValue();
        }
        if (f2 != this.x) {
            this.moveTo(f2, this.y);
        }
        super.a(c01739_IR);
    }

    @Override
    public void tick() {
        if (this.ahX && this.ahU.isFinished()) {
            this.EY();
        }
        super.tick();
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        return this.H(n, n2);
    }

    private void EY() {
        ((C05405_iq)this.Hv).a(this);
    }

    public C01343_At.N02094_a i(C01343_At.N02094_a n02094_a) {
        if (this.ahT.byS()) {
            return new C01659_Gr(this, n02094_a);
        }
        return n02094_a;
    }

    static /* synthetic */ void b(C01657_Gp c01657_Gp) {
        c01657_Gp.EY();
    }
}

