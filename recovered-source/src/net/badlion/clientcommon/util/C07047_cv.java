/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

public class C07047_cv<L, M, R> {
    private final L left;
    private final M middle;
    private final R right;

    private C07047_cv(L l, M m, R r) {
        this.left = l;
        this.middle = m;
        this.right = r;
    }

    public L getLeft() {
        return this.left;
    }

    public M getMiddle() {
        return this.middle;
    }

    public R getRight() {
        return this.right;
    }

    public static <L, M, R> C07047_cv<L, M, R> b(L l, M m, R r) {
        return new C07047_cv<L, M, R>(l, m, r);
    }
}

