/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Collection;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01700_Hf;
import net.badlion.a.C01712_Hr;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03988_ahD;
import net.badlion.a.C06026_ub;
import net.badlion.a.C06031_ug;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;

public class C06025_ua
extends C06031_ug<C03988_ahD> {
    private final float Ow;
    private C01712_Hr Ox;
    private C01712_Hr Oy;
    private String Oz = "";

    public C06025_ua(float f2, C03988_ahD c03988_ahD) {
        super(C01883_LC.b("Edit Jump Frame", new Object[0]), c03988_ahD);
        this.Ow = f2;
        this.Oz = c03988_ahD.getTarget();
    }

    @Override
    public Collection<C06310_zu<?>> wI() {
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        this.Ox = ((C01712_Hr)((C01712_Hr)((C01712_Hr)((C01712_Hr)new C01712_Hr(C01883_LC.b("Minutes", new Object[0]), null).bT("replay-edit-popup-entry")).aM(1.0f)).D(0.0f, (float)((int)this.Ow) / 60.0f)).aN((int)(((C03988_ahD)this.value).getTime() / 60000L))).a(new DecimalFormat("0"));
        c06310_zuArray[0] = this.Ox;
        this.Oy = ((C01712_Hr)((C01712_Hr)((C01712_Hr)((C01712_Hr)new C01712_Hr(C01883_LC.b("Seconds", new Object[0]), null).bT("replay-edit-popup-entry")).aM(0.1f)).D(0.0f, 60.0f)).aN((float)((C03988_ahD)this.value).getTime() / 1000.0f % 60.0f)).a(new DecimalFormat("0.0"));
        c06310_zuArray[1] = this.Oy;
        c06310_zuArray[2] = ((C06309_zt)new C06309_zt().bT("replay-edit-popup-entry")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Target timeline", new Object[0])).bT("replay-edit-popup-entry-text"), new C01700_Hf(((C03988_ahD)this.value).getTarget(), false, new C06026_ub(this)).bT("replay-edit-popup-entry-partial")});
        return Arrays.asList(c06310_zuArray);
    }

    @Override
    public void save() {
        ((C03988_ahD)this.value).setTime((int)this.Ox.getValue() * 60000 + (int)(this.Oy.getValue() * 1000.0f));
        ((C03988_ahD)this.value).setTarget(this.Oz);
    }

    static /* synthetic */ String a(C06025_ua c06025_ua, String string) {
        c06025_ua.Oz = string;
        return c06025_ua.Oz;
    }
}

