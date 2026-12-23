/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C03630_aaQ;
import net.badlion.a.C05203_f;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.lang3.mutable.MutableBoolean;

class C03631_aaR
implements C07049_cx<MutableBoolean> {
    final /* synthetic */ C03630_aaQ aTS;

    C03631_aaR(C03630_aaQ c03630_aaQ) {
        this.aTS = c03630_aaQ;
    }

    public void g(MutableBoolean mutableBoolean) {
        this.aTS.dr();
        C03630_aaQ.a(this.aTS);
        int n = C03630_aaQ.b(this.aTS);
        double d = this.aTS.getScaleX();
        boolean bl = mutableBoolean != null && mutableBoolean.booleanValue() && this.aTS.customBar.booleanValue();
        double d2 = bl ? d * 0.99 : this.aTS.getScaleY();
        C05203_f c05203_f = this.aTS.aDT();
        c05203_f.setSize(c05203_f.getWidth(), n);
        this.aTS.h(d, d2);
        this.aTS.refreshSettingsPage();
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.g((MutableBoolean)object);
    }
}

