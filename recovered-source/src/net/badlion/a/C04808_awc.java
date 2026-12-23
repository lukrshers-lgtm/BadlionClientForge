/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.a;

import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04807_awb;
import org.apache.commons.lang3.mutable.MutableDouble;

public class C04808_awc {
    @C02746_aBQ
    private final MutableDouble cursorScale = new MutableDouble(1.0);
    @C02746_aBQ
    private final C02797_aCO cursorColor = new C02797_aCO(-65536);
    @C02746_aBQ
    private final C02797_aCO gridLineColor = new C02797_aCO(-16777216);
    @C02746_aBQ
    private final MutableDouble gridLineWidth = new MutableDouble(1.0);
    @C02746_aBQ
    private C04807_awb cursorType = C04807_awb.ARROW;

    public C02797_aCO bjJ() {
        return this.cursorColor;
    }

    public MutableDouble bjK() {
        return this.cursorScale;
    }

    public C02797_aCO bjL() {
        return this.gridLineColor;
    }

    public MutableDouble bjM() {
        return this.gridLineWidth;
    }

    public C04807_awb bjN() {
        return this.cursorType;
    }

    public void b(C04807_awb c04807_awb) {
        this.cursorType = c04807_awb;
    }
}

