/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.stream.Stream;

public interface C04304_anB<Point extends C04304_anB<Point>> {
    public int getX();

    public int getY();

    public int getZ();

    public Stream<Point> aPZ();

    default public double a(Point Point2) {
        return this.ag(Point2.getX(), Point2.getY(), Point2.getZ());
    }

    default public double ag(int n, int n2, int n3) {
        return Math.sqrt(Math.pow(n - this.getX(), 2.0) + Math.pow(n2 - this.getY(), 2.0) + Math.pow(n3 - this.getZ(), 2.0));
    }
}

