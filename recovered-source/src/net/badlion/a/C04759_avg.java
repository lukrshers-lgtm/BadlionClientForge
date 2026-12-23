/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.text.DecimalFormat;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01764_Iq;
import net.badlion.a.C04757_ave;
import net.badlion.a.C04768_avp;

class C04759_avg
implements C01764_Iq.N02551_a {
    final /* synthetic */ C04768_avp cix;
    final /* synthetic */ C01331_Ah ciz;
    final /* synthetic */ DecimalFormat ciA;
    final /* synthetic */ C04757_ave ciy;

    C04759_avg(C04757_ave c04757_ave, C04768_avp c04768_avp, C01331_Ah c01331_Ah, DecimalFormat decimalFormat) {
        this.ciy = c04757_ave;
        this.cix = c04768_avp;
        this.ciz = c01331_Ah;
        this.ciA = decimalFormat;
    }

    @Override
    public void slide(C01764_Iq<?> c01764_Iq, float f) {
        this.cix.localKeyGraphicModeSettings.js().setValue(Float.valueOf(f));
        this.ciz.ca(this.ciA.format(f));
    }
}

