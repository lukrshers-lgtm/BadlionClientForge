/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import java.util.Collections;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03952_agU;
import net.badlion.a.C06031_ug;
import net.badlion.a.C06310_zu;

public class C05971_tZ
extends C06031_ug<C03952_agU> {
    public C05971_tZ(C03952_agU c03952_agU) {
        super(C01883_LC.b("Edit Effect", new Object[0]), c03952_agU);
    }

    @Override
    public Collection<C06310_zu<?>> wI() {
        return Collections.singletonList(((C03952_agU)this.value).aAC().getSettings(true));
    }

    @Override
    public void save() {
    }
}

