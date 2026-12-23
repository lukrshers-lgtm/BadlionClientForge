/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;

public abstract class C01780_JF<T> {
    protected List<T> aml = new ArrayList<T>();
    protected List<T> amm = new ArrayList<T>();

    public void add(T t) {
        this.amm.add(t);
    }

    public void render() {
        if (this.aml.size() != this.amm.size() || !this.amm.containsAll(this.aml)) {
            this.JQ();
        }
        this.JP();
        this.aml = this.amm;
        this.amm = new ArrayList<T>();
    }

    protected abstract void JP();

    protected abstract void JQ();
}

