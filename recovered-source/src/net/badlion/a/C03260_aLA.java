/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03287_aLb;
import net.badlion.a.C03289_aLd;
import net.badlion.a.C03290_aLe;
import net.badlion.a.C03292_aLg;
import net.badlion.a.C03293_aLh;
import net.badlion.a.C03294_aLi;
import net.badlion.a.C03295_aLj;
import net.badlion.a.C03296_aLk;
import net.badlion.a.C03298_aLm;
import net.badlion.a.C03299_aLn;
import net.badlion.a.C03301_aLp;
import net.badlion.a.C03302_aLq;
import net.badlion.a.C03303_aLr;

public enum C03260_aLA {
    UNDEFINED("", null),
    CTM("ctm", new C03289_aLd()),
    CTM_COMPACT("ctm_compact", new C03290_aLe()),
    HORIZONTAL("horizontal", new C03294_aLi()),
    VERTICAL("vertical", new C03303_aLr()),
    HORIZONTAL_AND_VERTICAL("horizontal+vertical", new C03293_aLh()),
    VERTICAL_AND_HORIZONTAL("vertical+horizontal", new C03302_aLq()),
    TOP("top", new C03301_aLp()),
    RANDOM("random", new C03298_aLm()),
    REPEAT("repeat", new C03299_aLn()),
    FIXED("fixed", new C03292_aLg()),
    OVERLAY("overlay", new C03295_aLj()),
    OVERLAY_CTM("overlay_ctm", new C03296_aLk()),
    OVERLAY_RANDOM("overlay_random", new C03296_aLk()),
    OVERLAY_REPEAT("overlay_repeat", new C03296_aLk()),
    OVERLAY_FIXED("overlay_fixed", new C03296_aLk());

    final String key;
    public final C03287_aLb strategyInstance;

    private C03260_aLA(String string2, C03287_aLb c03287_aLb) {
        this.key = string2;
        this.strategyInstance = c03287_aLb;
    }

    public String toString() {
        return this.key;
    }

    public boolean isOverlay() {
        return this == OVERLAY || this == OVERLAY_CTM || this == OVERLAY_RANDOM || this == OVERLAY_REPEAT || this == OVERLAY_FIXED;
    }
}

