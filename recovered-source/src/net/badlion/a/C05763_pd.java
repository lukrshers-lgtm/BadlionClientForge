/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collections;
import java.util.List;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03119_aIS;
import net.badlion.a.C05706_oZ;
import net.badlion.a.C05767_ph;
import net.badlion.a.C06310_zu;

public class C05763_pd
extends C05767_ph {
    public C05763_pd(C05706_oZ c05706_oZ) {
        super(c05706_oZ);
    }

    @Override
    public List<C06310_zu<?>> a(C03119_aIS c03119_aIS) {
        return Collections.singletonList(new C01331_Ah(C01883_LC.b("No Data Found!", new Object[0])).bT("sba-profile-viewer-loading-text"));
    }
}

