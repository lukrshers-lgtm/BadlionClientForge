/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01487_De;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;

public class C01459_DC<T>
extends C01487_De<T, C01459_DC<T>> {
    private final C07049_cx<T> acO;
    private final T value;
    protected boolean Hx = false;

    public C01459_DC(T t, C07049_cx<T> c07049_cx) {
        this.value = t;
        this.acO = c07049_cx;
        this.a(C01856_Kc.RENDER, C01856_Kc.MOUSE_CLICK, C01856_Kc.MOUSE_HOVER, C01856_Kc.CURSOR_TYPE);
        this.Ba();
        this.bT("lite-dropdown-segment");
    }

    @Override
    public void onClick() {
        this.acO.update(this.value);
    }

    public C01459_DC<T> aY(int n) {
        super.aH(n);
        for (C06310_zu<?> c06310_zu : this.getChildren()) {
            c06310_zu.g(n + 1, true);
        }
        return this;
    }

    @Override
    public T getValue() {
        return this.value;
    }

    @Override
    public /* synthetic */ C06310_zu aH(int n) {
        return this.aY(n);
    }
}

