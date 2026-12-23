/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collection;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01514_EE;
import net.badlion.a.C01518_EI;
import net.badlion.a.C01519_EJ;
import net.badlion.a.C01525_EP;
import net.badlion.a.C01712_Hr;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03981_agx;
import net.badlion.a.C04006_ahV;
import net.badlion.a.C04065_aib;
import net.badlion.a.C04066_aic;
import net.badlion.a.C06039_uo;
import net.badlion.a.C06040_up;
import net.badlion.a.C06041_uq;
import net.badlion.a.C06042_ur;
import net.badlion.a.C06043_us;
import net.badlion.a.C06044_ut;
import net.badlion.a.C06045_uu;
import net.badlion.a.C06046_uv;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;

public class C06038_un
extends C06046_uv<C04066_aic> {
    private long currentTime;
    private long Oe;
    private DateFormat OZ = new SimpleDateFormat("mm:ss");
    private C01518_EI<?> Pa;
    private C01712_Hr Pb;
    private C01712_Hr Pc;
    private C01712_Hr Pd;
    private C01712_Hr Pe;
    private C01519_EJ Pf;
    private C01514_EE<?> Pg;
    private C01514_EE<?> Ph;
    private C01514_EE<?> Pi;
    private C01514_EE<?> Pj;
    private final C07049_cx<String> Pk = new C06039_uo(this);

    public C06038_un(long l, long l2) {
        super(C01883_LC.b("Create Circle Preset", new Object[0]));
        this.currentTime = l;
        this.Oe = l2;
        this.setup();
    }

    @Override
    public Collection<C06310_zu<?>> wI() {
        C03981_agx c03981_agx = this.wt();
        C06310_zu[] c06310_zuArray = new C06310_zu[10];
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        c06310_zuArray2[0] = new C01331_Ah(C01883_LC.b("Duration (seconds)", new Object[0])).bT("replay-edit-popup-entry-text");
        this.Pa = (C01518_EI)((C06310_zu)((C01518_EI)new C01518_EI("", String.valueOf(5.0)).z(this.Pk)).c(C01525_EP.aff)).bT("replay-edit-popup-entry-partial");
        c06310_zuArray2[1] = this.Pa;
        c06310_zuArray[0] = ((C06309_zt)new C06309_zt().bT("replay-edit-popup-entry")).d(c06310_zuArray2);
        this.Pb = ((C01712_Hr)((C01712_Hr)((C01712_Hr)((C01712_Hr)((C01712_Hr)new C01712_Hr(C01883_LC.b("Starting time", new Object[0]), null).a(new C06041_uq(this))).bT("replay-edit-popup-entry")).aM(0.1f)).D(0.0f, (float)this.Oe / 1000.0f)).aN((float)this.currentTime / 1000.0f)).p(new C06040_up(this));
        c06310_zuArray[1] = this.Pb;
        this.Pc = ((C01712_Hr)((C01712_Hr)((C01712_Hr)((C01712_Hr)((C01712_Hr)new C01712_Hr(C01883_LC.b("Radius", new Object[0]), null).a(new C06042_ur(this))).bT("replay-edit-popup-entry")).aM(0.1f)).D(1.0f, 50.0f)).aN(5.0f)).a(new DecimalFormat("0.00"));
        c06310_zuArray[2] = this.Pc;
        this.Pd = ((C01712_Hr)((C01712_Hr)((C01712_Hr)((C01712_Hr)((C01712_Hr)new C01712_Hr(C01883_LC.b("Start rotation", new Object[0]), null).a(new C06043_us(this))).bT("replay-edit-popup-entry")).aM(1.0f)).D(0.0f, 360.0f)).aN(0.0f)).a(new DecimalFormat("0.00"));
        c06310_zuArray[3] = this.Pd;
        this.Pe = ((C01712_Hr)((C01712_Hr)((C01712_Hr)((C01712_Hr)((C01712_Hr)new C01712_Hr(C01883_LC.b("Rotation amount", new Object[0]), null).a(new C06044_ut(this))).bT("replay-edit-popup-entry")).aM(1.0f)).D(0.0f, 360.0f)).aN(360.0f)).a(new DecimalFormat("0.00"));
        c06310_zuArray[4] = this.Pe;
        C06310_zu[] c06310_zuArray3 = new C06310_zu[2];
        c06310_zuArray3[0] = new C01331_Ah(C01883_LC.b("Frame count", new Object[0])).bT("replay-edit-popup-entry-text");
        this.Pf = (C01519_EJ)new C01519_EJ(null, new C06045_uu(this)).cl(String.valueOf(10)).g(1).h(100).bT("replay-edit-popup-entry-partial");
        c06310_zuArray3[1] = this.Pf;
        c06310_zuArray[5] = ((C06309_zt)new C06309_zt().bT("replay-edit-popup-entry")).d(c06310_zuArray3);
        C06310_zu[] c06310_zuArray4 = new C06310_zu[2];
        c06310_zuArray4[0] = new C01331_Ah(C01883_LC.b("X Position", new Object[0])).bT("replay-edit-popup-entry-text");
        this.Pg = (C01514_EE)new C01514_EE(c03981_agx.bdJ.x, this.Pk).bT("replay-edit-popup-entry-partial");
        c06310_zuArray4[1] = this.Pg;
        c06310_zuArray[6] = ((C06309_zt)new C06309_zt().bT("replay-edit-popup-entry")).d(c06310_zuArray4);
        C06310_zu[] c06310_zuArray5 = new C06310_zu[2];
        c06310_zuArray5[0] = new C01331_Ah(C01883_LC.b("Y Position", new Object[0])).bT("replay-edit-popup-entry-text");
        this.Ph = (C01514_EE)new C01514_EE(c03981_agx.bdJ.y, this.Pk).bT("replay-edit-popup-entry-partial");
        c06310_zuArray5[1] = this.Ph;
        c06310_zuArray[7] = ((C06309_zt)new C06309_zt().bT("replay-edit-popup-entry")).d(c06310_zuArray5);
        C06310_zu[] c06310_zuArray6 = new C06310_zu[2];
        c06310_zuArray6[0] = new C01331_Ah(C01883_LC.b("Z Position", new Object[0])).bT("replay-edit-popup-entry-text");
        this.Pi = (C01514_EE)new C01514_EE(c03981_agx.bdJ.z, this.Pk).bT("replay-edit-popup-entry-partial");
        c06310_zuArray6[1] = this.Pi;
        c06310_zuArray[8] = ((C06309_zt)new C06309_zt().bT("replay-edit-popup-entry")).d(c06310_zuArray6);
        C06310_zu[] c06310_zuArray7 = new C06310_zu[2];
        c06310_zuArray7[0] = new C01331_Ah(C01883_LC.b("Pitch", new Object[0])).bT("replay-edit-popup-entry-text");
        this.Pj = (C01514_EE)new C01514_EE(0.0, this.Pk).bT("replay-edit-popup-entry-partial");
        c06310_zuArray7[1] = this.Pj;
        c06310_zuArray[9] = ((C06309_zt)new C06309_zt().bT("replay-edit-popup-entry")).d(c06310_zuArray7);
        return Arrays.asList(c06310_zuArray);
    }

    protected C04066_aic wO() {
        try {
            long l = (long)(Double.parseDouble(this.Pa.Eg().DU()) * 1000.0);
            long l2 = this.Pb.getLongValue();
            double d2 = this.Pc.getValue();
            float f2 = this.Pd.getValue();
            float f3 = this.Pe.getValue();
            int n = this.Pf.getValue();
            double d3 = Double.parseDouble(this.Pg.Eg().DU());
            double d4 = Double.parseDouble(this.Ph.Eg().DU());
            double d5 = Double.parseDouble(this.Pi.Eg().DU());
            float f4 = Float.parseFloat(this.Pj.Eg().DU());
            C03981_agx c03981_agx = new C03981_agx(d3, d4, d5, 0.0f, f4, C04006_ahV.aBD());
            return new C04066_aic(l2, l2 + l, c03981_agx, d2, f2, f3, n);
        }
        catch (Exception exception) {
            return null;
        }
    }

    @Override
    protected /* synthetic */ C04065_aib wP() {
        return this.wO();
    }

    static /* synthetic */ C01712_Hr a(C06038_un c06038_un) {
        return c06038_un.Pb;
    }

    static /* synthetic */ DateFormat b(C06038_un c06038_un) {
        return c06038_un.OZ;
    }
}

