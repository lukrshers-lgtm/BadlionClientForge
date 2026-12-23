/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import net.badlion.a.C04991_b;
import net.badlion.a.C05203_f;
import net.badlion.a.C05309_h;
import net.badlion.a.C05362_i;
import net.badlion.a.C05521_l;

public final class C05256_g {
    public static C05309_h a(C05203_f ... c05203_fArray) {
        return C05256_g.e(Arrays.asList(c05203_fArray));
    }

    public static C05309_h e(Collection<C05203_f> collection) {
        float f2;
        if (collection.isEmpty()) {
            return null;
        }
        ArrayList<C05203_f> arrayList = new ArrayList<C05203_f>();
        for (C05203_f c05203_f : collection) {
            if (c05203_f instanceof C05309_h) {
                arrayList.addAll(C05256_g.a((C05309_h)c05203_f));
                continue;
            }
            if (c05203_f == null) continue;
            arrayList.add(c05203_f);
        }
        float f3 = 2.14748365E9f;
        float f4 = -2.14748365E9f;
        float f5 = 2.14748365E9f;
        float f6 = -2.14748365E9f;
        for (C05203_f object2 : arrayList) {
            f3 = Math.min(f3, object2.getX());
            f4 = Math.max(f4, object2.getX() + object2.getWidth());
            f5 = Math.min(f5, object2.getY());
            f6 = Math.max(f6, object2.getY() + object2.getHeight());
        }
        ArrayList arrayList2 = new ArrayList();
        for (C05203_f c05203_f : arrayList) {
            f2 = (c05203_f.getX() - f3) / (f4 - f3);
            float f7 = (c05203_f.getY() - f5) / (f6 - f5);
            float f8 = c05203_f.getWidth() / (f4 - f3);
            float f9 = c05203_f.getHeight() / (f6 - f5);
            C05362_i c05362_i = new C05362_i(f2, f7, f8, f9);
            c05362_i.setIdentifier(c05203_f.getIdentifier());
            arrayList2.add(c05362_i);
        }
        C05521_l c05521_l = C05521_l.fromDisplay((double)f3 + (double)(f4 - f3) / 2.0, (double)f5 + (double)(f6 - f5) / 2.0);
        float f10 = c05521_l.getRelativeX(f3, f4 - f3);
        f2 = c05521_l.getRelativeY(f5, f6 - f5);
        int n = c05521_l.getWidth() * C05521_l.DIMENSIONS;
        int n2 = c05521_l.getHeight() * C05521_l.DIMENSIONS;
        return new C05309_h(arrayList2, c05521_l, f10, f2, f4 - f3, f6 - f5, n, n2);
    }

    public static List<C04991_b> a(C05309_h c05309_h) {
        ArrayList<C04991_b> arrayList = new ArrayList<C04991_b>();
        for (C05362_i c05362_i : c05309_h.getBoxes()) {
            float f2 = c05362_i.getX();
            float f3 = c05362_i.getY();
            float f4 = c05362_i.getWidth();
            float f5 = c05362_i.getHeight();
            C05521_l c05521_l = C05521_l.fromDisplay((double)f2 + (double)f4 / 2.0, (double)f3 + (double)f5 / 2.0);
            float f6 = c05521_l.getRelativeX(f2, f4);
            float f7 = c05521_l.getRelativeY(f3, f5);
            int n = c05521_l.getWidth() * C05521_l.DIMENSIONS;
            int n2 = c05521_l.getHeight() * C05521_l.DIMENSIONS;
            C04991_b c04991_b = new C04991_b(c05521_l, f6, f7, f4, f5, n, n2);
            c04991_b.setIdentifier(c05362_i.getIdentifier());
            arrayList.add(c04991_b);
        }
        return arrayList;
    }
}

