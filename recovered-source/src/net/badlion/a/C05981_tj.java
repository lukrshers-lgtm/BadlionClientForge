/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05918_sZ;
import net.badlion.clientcommon.util.C07049_cx;

class C05981_tj
implements C07049_cx<String> {
    final /* synthetic */ C05918_sZ NY;

    C05981_tj(C05918_sZ c05918_sZ) {
        this.NY = c05918_sZ;
    }

    public void av(String string) {
        try {
            Integer n = Integer.valueOf(string);
            C05918_sZ.a(this.NY).azD().setValue((Number)n);
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

