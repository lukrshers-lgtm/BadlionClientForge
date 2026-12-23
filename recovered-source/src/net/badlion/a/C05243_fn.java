/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import net.badlion.a.C02444_Vh;
import net.badlion.a.C02450_Vn;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import org.jetbrains.annotations.NotNull;

public class C05243_fn
extends Event {
    private final int qT;
    private final int hn;
    private final int ho;
    @NotNull
    private final C02444_Vh stack;

    public C05243_fn(int n, int n2, int n3, @NotNull C02444_Vh c02444_Vh) {
        super(C06391_a.ITEM_TOOLTIP_RENDER);
        this.qT = n;
        this.hn = n2;
        this.ho = n3;
        this.stack = c02444_Vh;
    }

    public C05243_fn(int n) {
        this(n, 0, 0, C02450_Vn.aLm);
    }

    public int kX() {
        return this.qT;
    }

    public int kY() {
        return this.hn;
    }

    public int kZ() {
        return this.ho;
    }

    @NotNull
    public C02444_Vh la() {
        return this.stack;
    }
}

