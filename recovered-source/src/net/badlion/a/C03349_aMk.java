/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import net.badlion.a.C03350_aMl;
import net.badlion.a.C03354_aMp;
import net.badlion.clientcommon.util.Pair;

public class C03349_aMk {
    private static final Pattern cQm = Pattern.compile("(\\d|\\))-(\\d|\\()");
    public static final C03354_aMp<C03349_aMk> cNy = new C03350_aMl();
    public final List<Pair<Integer, Integer>> ranges = new ArrayList<Pair<Integer, Integer>>();

    public C03349_aMk() {
    }

    public C03349_aMk(int n, int n2) {
        this.ranges.add(Pair.of(n, n2));
    }

    public boolean aa(int n) {
        for (Pair<Integer, Integer> pair : this.ranges) {
            if (n < pair.getA() || n > pair.getB()) continue;
            return true;
        }
        return false;
    }

    public boolean ch(int n, int n2) {
        for (Pair<Integer, Integer> pair : this.ranges) {
            if (n >= pair.getA() && n <= pair.getB()) {
                return true;
            }
            if (n2 >= pair.getA() && n2 <= pair.getB()) {
                return true;
            }
            if (n >= pair.getA() || n2 <= pair.getB()) continue;
            return true;
        }
        return false;
    }

    static /* synthetic */ Pattern wG() {
        return cQm;
    }
}

