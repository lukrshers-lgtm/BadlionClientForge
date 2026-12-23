/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Collection;
import net.badlion.a.C01712_Hr;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03935_agD;
import net.badlion.a.C03936_agE;
import net.badlion.a.C03989_ahE;
import net.badlion.a.C03990_ahF;
import net.badlion.a.C06032_uh;
import net.badlion.a.C06310_zu;

public class C06035_uk
extends C06032_uh {
    private C01712_Hr OQ;
    private C01712_Hr OS;

    public C06035_uk(float f2, C03935_agD c03935_agD, C03990_ahF c03990_ahF, C03989_ahE c03989_ahE) {
        super(C01883_LC.b("Edit Time Keyframe", new Object[0]), f2, c03935_agD, c03990_ahF, c03989_ahE);
    }

    @Override
    public Collection<C06310_zu<?>> wI() {
        Collection<C06310_zu<?>> collection = super.wI();
        int n = ((C03989_ahE)this.value).d(C03936_agE.bdY).get();
        this.OQ = ((C01712_Hr)((C01712_Hr)((C01712_Hr)((C01712_Hr)new C01712_Hr(C01883_LC.b("Timeline Minutes", new Object[0]), null).bT("replay-edit-popup-entry")).aM(1.0f)).D(0.0f, (float)((int)this.Ow) / 60.0f)).aN((float)n / 60000.0f)).a(new DecimalFormat("0"));
        collection.addAll(Arrays.asList(this.OQ, this.OS = ((C01712_Hr)((C01712_Hr)((C01712_Hr)((C01712_Hr)new C01712_Hr(C01883_LC.b("Timeline Seconds", new Object[0]), null).bT("replay-edit-popup-entry")).aM(0.1f)).D(0.0f, 60.0f)).aN((float)n / 1000.0f % 60.0f)).a(new DecimalFormat("0.0"))));
        return collection;
    }

    @Override
    public void save() {
        ((C03989_ahE)this.value).b(C03936_agE.bdY, (int)this.OQ.getValue() * 60000 + (int)(this.OS.getValue() * 1000.0f));
        super.save();
    }
}

