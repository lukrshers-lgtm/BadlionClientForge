/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C03255_aKw;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import org.jetbrains.annotations.Nullable;

public class C05239_fj
extends Event {
    private final C03255_aKw.N04287_b qP;

    public C05239_fj(C03255_aKw.N04287_b n04287_b) {
        super(C06391_a.HYPIXEL_CHANGE_LOCATION);
        this.qP = n04287_b;
    }

    @Nullable
    public C03255_aKw.N04287_b kQ() {
        return this.qP;
    }
}

