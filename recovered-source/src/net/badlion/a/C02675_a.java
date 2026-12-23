/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.badlion.a.C04991_b;
import net.badlion.a.C05097_d;
import net.badlion.a.C05203_f;
import net.badlion.a.C05309_h;
import net.badlion.a.C05468_k;
import net.badlion.a.C05521_l;

public class C02675_a {
    private final Set<C05203_f> boxes = new HashSet<C05203_f>();
    private int ca;
    private int cb;

    public boolean a(C05203_f c05203_f) {
        boolean bl = this.boxes.add(c05203_f);
        if (bl) {
            c05203_f.handleResize(this.ca, this.cb);
        }
        return bl;
    }

    public void d(Collection<C05203_f> collection) {
        for (C05203_f c05203_f : collection) {
            this.a(c05203_f);
        }
    }

    public boolean b(C05203_f c05203_f) {
        return this.boxes.remove(c05203_f);
    }

    public void aF() {
        this.boxes.clear();
    }

    public List<C05203_f> cr() {
        return new ArrayList<C05203_f>(this.boxes);
    }

    public void j(int n, int n2) {
        int n3 = (int)Math.ceil((float)n / 3.0f);
        int n4 = (int)Math.ceil((float)n2 / 3.0f);
        for (C05521_l c05521_l : C05521_l.values()) {
            c05521_l.handleResize(n3, n4);
        }
        for (C05203_f c05203_f : this.boxes) {
            c05203_f.handleResize(n3, n4);
        }
        this.ca = n3;
        this.cb = n4;
    }

    public static C05468_k<?> cs() {
        return new C05468_k<C04991_b>().a("box", C04991_b.class).a("grouped", C05309_h.class).a("computed", C05097_d.class);
    }
}

