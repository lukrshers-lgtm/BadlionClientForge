/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.util.Iterator;
import java.util.stream.Stream;
import net.badlion.a.C04304_anB;
import net.badlion.a.C04353_any;
import net.badlion.a.C04354_anz;
import org.jetbrains.annotations.NotNull;

public interface C04305_anC<Point extends C04304_anB<Point>>
extends Iterable<Point> {
    public Stream<Point> aQa();

    @Override
    @NotNull
    default public Iterator<Point> iterator() {
        return this.aQa().iterator();
    }

    default public Point ah(int n, int n2, int n3) {
        C04304_anB c04304_anB = null;
        double d2 = Double.POSITIVE_INFINITY;
        for (C04304_anB c04304_anB2 : this) {
            double d3 = c04304_anB2.ag(n, n2, n3);
            if (!(d3 < d2)) continue;
            d2 = d3;
            c04304_anB = c04304_anB2;
        }
        return (Point)c04304_anB;
    }

    default public C04354_anz<Point> a(int n, int n2, int n3, int n4, int n5, int n6, double d2) {
        Point Point2 = this.ah(n, n2, n3);
        Point Point3 = this.ah(n4, n5, n6);
        return C04353_any.a(Point2, Point3, d2);
    }
}

