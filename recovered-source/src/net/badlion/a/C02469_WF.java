/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

public interface C02469_WF {
    public boolean aic();

    public boolean aid();

    public boolean aie();

    public boolean aif();

    public boolean aig();

    public void aih();

    public boolean aii();

    public boolean aij();

    public N03343_a aik();

    public boolean ail();

    public int aim();

    default public boolean ain() {
        return this.aif() || this.aii();
    }

    public static enum N03343_a {
        ALL,
        DECREASED,
        MINIMAL;

        public static final N03343_a[] VALUES;

        static {
            VALUES = N03343_a.values();
        }
    }
}

