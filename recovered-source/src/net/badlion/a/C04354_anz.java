/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C04304_anB;
import org.jetbrains.annotations.Nullable;

public class C04354_anz<Point extends C04304_anB<Point>> {
    @Nullable
    private final List<Point> bBr;

    private C04354_anz(@Nullable List<Point> list) {
        this.bBr = list;
    }

    public static <Point extends C04304_anB<Point>> C04354_anz<Point> am(List<Point> list) {
        return new C04354_anz<Point>(list);
    }

    public static <Point extends C04304_anB<Point>> C04354_anz<Point> aPV() {
        return new C04354_anz<Point>(null);
    }

    public boolean isSuccess() {
        return this.bBr != null;
    }

    public boolean aPW() {
        return this.bBr == null;
    }

    public List<Point> getPath() {
        if (this.bBr == null) {
            throw new IllegalStateException();
        }
        return this.bBr;
    }

    public double length() {
        if (this.aPW()) {
            return 0.0;
        }
        double d2 = 0.0;
        C04304_anB c04304_anB = null;
        for (C04304_anB c04304_anB2 : this.getPath()) {
            if (c04304_anB != null) {
                d2 += c04304_anB.a(c04304_anB2);
            }
            c04304_anB = c04304_anB2;
        }
        return d2;
    }
}

