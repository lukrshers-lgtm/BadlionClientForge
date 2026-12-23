/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01661_Gt;
import net.badlion.a.C01662_Gu;
import net.badlion.a.C01663_Gv;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;

public class C01660_Gs
extends C01663_Gv<C01660_Gs> {
    private final C01331_Ah<?> CG;
    private final C06310_zu<?> aia;
    private final C06310_zu<?> aib;
    private C07049_cx<Float> aic;

    public C01660_Gs() {
        this(40.0f);
    }

    public C01660_Gs(float f2) {
        super(f2);
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        this.aia = new C06309_zt().bT("image-carousel-top");
        c06310_zuArray[0] = this.aia;
        c06310_zuArray[1] = ((C06309_zt)new C06309_zt().bT("image-carousel-middle")).d(new C06310_zu[]{((C01300_AC)new C01300_AC(C05272_gP.uX).c("image-carousel-middle-navigation", "image-carousel-middle-navigation-left")).f(new C01661_Gt(this)), ((C01300_AC)new C01300_AC(C05272_gP.uY).c("image-carousel-middle-navigation", "image-carousel-middle-navigation-right")).f(new C01662_Gu(this))});
        C06310_zu[] c06310_zuArray2 = new C06310_zu[1];
        C06310_zu[] c06310_zuArray3 = new C06310_zu[1];
        this.CG = (C01331_Ah)new C01331_Ah("1/1").bT("image-carousel-bottom-text");
        c06310_zuArray3[0] = this.CG;
        c06310_zuArray2[0] = ((C01325_Ab)new C01325_Ab().bT("image-carousel-bottom-container")).d(c06310_zuArray3);
        this.aib = ((C06309_zt)new C06309_zt().bT("image-carousel-bottom")).d(c06310_zuArray2);
        c06310_zuArray[2] = this.aib;
        ((C01660_Gs)this.bT("image-carousel")).d(c06310_zuArray);
    }

    public C01660_Gs F(C07049_cx<Float> c07049_cx) {
        this.aic = c07049_cx;
        return this;
    }

    @Override
    public void a(String string, Runnable runnable) {
        super.a(string, runnable);
        this.EZ();
    }

    @Override
    public void cw(String string) {
        super.cw(string);
        this.EZ();
    }

    @Override
    public void p(Collection<String> collection) {
        super.p(collection);
        this.EZ();
    }

    @Override
    public void b(Collection<String> collection, Collection<Runnable> collection2) {
        super.b(collection, collection2);
        this.EZ();
    }

    @Override
    public void aI(float f2) {
        super.aI(f2);
        this.EZ();
    }

    private void EZ() {
        int n = (int)this.Fd() + 1;
        int n2 = this.Fe().size();
        this.CG.ca(n + "/" + n2);
    }

    public C06310_zu<?> Fa() {
        return this.aia;
    }

    public C06310_zu<?> Fb() {
        return this.aib;
    }

    static /* synthetic */ C07049_cx a(C01660_Gs c01660_Gs) {
        return c01660_Gs.aic;
    }
}

