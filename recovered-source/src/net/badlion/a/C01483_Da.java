/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01428_CY;
import net.badlion.a.C06310_zu;

public class C01483_Da {
    private C01428_CY aci;
    private C01428_CY acj;
    private final C06310_zu<?> VI;
    private int ack;
    private Object key;
    private boolean abX = true;
    private boolean acl = true;
    private boolean acm = false;
    private boolean acn = false;

    public C01483_Da(C06310_zu<?> c06310_zu) {
        this.VI = c06310_zu;
    }

    public void e(C01428_CY c01428_CY) {
        this.aci = c01428_CY;
    }

    public void f(C01428_CY c01428_CY) {
        this.acj = c01428_CY;
    }

    public C01483_Da bT(boolean bl) {
        this.abX = bl;
        return this;
    }

    public C01483_Da bU(boolean bl) {
        this.acl = bl;
        return this;
    }

    public C01483_Da bV(boolean bl) {
        this.acm = bl;
        return this;
    }

    public C01483_Da bW(boolean bl) {
        this.acn = bl;
        return this;
    }

    public <T> C01483_Da g(T t) {
        this.key = t;
        return this;
    }

    public C01483_Da aW(int n) {
        this.ack = n;
        return this;
    }

    public <T> T getKey() {
        return (T)this.key;
    }

    public boolean Do() {
        return this.abX;
    }

    public boolean Dp() {
        return this.acl;
    }

    public boolean Dq() {
        return this.acm;
    }

    public boolean Dr() {
        return this.acn;
    }

    public C06310_zu<?> BP() {
        return this.VI;
    }

    public C01428_CY Ds() {
        return this.aci;
    }

    public C01428_CY Dt() {
        return this.acj;
    }

    public int Du() {
        return this.ack;
    }

    public boolean H(int n, int n2) {
        return this.VI != null && this.VI.H(n, n2);
    }
}

