/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C05760_pa;
import net.badlion.a.C05762_pc;
import net.badlion.a.C05763_pd;
import net.badlion.a.C05764_pe;
import net.badlion.a.C05765_pf;
import net.badlion.a.C05766_pg;
import net.badlion.a.C05767_ph;

public enum C05705_oY {
    PLAYER(C01883_LC.cW("Player"), C05765_pf.class),
    OVERALL(C01883_LC.cW("Overall"), C05764_pe.class),
    SLAYER(C01883_LC.cW("Slayer"), C05766_pg.class),
    CRIMSON_ISLE(C01883_LC.cW("Crimson Isles"), C05760_pa.class),
    LOADING("", C05762_pc.class),
    NO_STATS_FOUND("", C05763_pd.class);

    private final String fancyName;
    private final Class<? extends C05767_ph> providerClass;

    private C05705_oY(String string2, Class<? extends C05767_ph> clazz) {
        this.fancyName = string2;
        this.providerClass = clazz;
    }

    public Class<? extends C05767_ph> getProviderClass() {
        return this.providerClass;
    }

    public String getFancyName() {
        return C01883_LC.translate(this.fancyName, new Object[0]);
    }
}

