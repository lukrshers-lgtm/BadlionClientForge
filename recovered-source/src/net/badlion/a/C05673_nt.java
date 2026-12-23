/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C05592_mR;
import net.badlion.a.C05656_nc;
import net.badlion.a.C06310_zu;

public interface C05673_nt
extends Comparable<C05673_nt> {
    public String getDisplayName();

    public String getDescription();

    public Collection<C02618_Yw> sx();

    public boolean isFavorite();

    public boolean isEnabled();

    public C06310_zu<?> b(C05656_nc var1);

    public C06310_zu<?> b(C05592_mR var1);
}

