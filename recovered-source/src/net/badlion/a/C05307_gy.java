/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05203_f;
import net.badlion.a.C05256_g;
import net.badlion.a.C05309_h;
import net.badlion.a.C05362_i;
import net.badlion.clientcommon.mods.render.C06681_bF;

public final class C05307_gy {
    public static void g(Collection<C05203_f> collection) {
        C02608_Ym c02608_Ym = C05125_db.getInstance().getWrapper().getActiveModProfile();
        C05309_h c05309_h = C05256_g.e(collection);
        if (c05309_h != null) {
            c02608_Ym.registerBox(c05309_h);
            for (C05203_f c05203_f : collection) {
                c02608_Ym.unregisterBox(c05203_f);
                c02608_Ym.removeBox(c05203_f);
            }
            for (C05362_i c05362_i : c05309_h.getBoxes()) {
                C02613_Yr c02613_Yr = c02608_Ym.getModFromBox(c05362_i);
                if (!(c02613_Yr instanceof C06681_bF)) continue;
                ((C06681_bF)c02613_Yr).updateBox();
            }
        }
    }

    public static void a(C05362_i c05362_i) {
        C05307_gy.a(c05362_i, C05125_db.getInstance().getWrapper().getActiveModProfile());
    }

    public static void a(C05362_i c05362_i, C02608_Ym c02608_Ym) {
        Object object;
        C05203_f c05203_f;
        List<C04991_b> list = C05256_g.a(c05362_i.getParent());
        c02608_Ym.unregisterBox(c05362_i.getParent());
        c02608_Ym.removeBox(c05362_i.getParent());
        ArrayList<C05203_f> arrayList = new ArrayList<C05203_f>();
        Iterator<C04991_b> iterator = list.iterator();
        while (iterator.hasNext()) {
            c05203_f = iterator.next();
            if (((C04991_b)c05203_f).getIdentifier().equalsIgnoreCase(c05362_i.getIdentifier())) {
                c02608_Ym.registerBox(c05203_f);
                object = c02608_Ym.getModFromBox(c05203_f);
                if (object instanceof C06681_bF) {
                    ((C06681_bF)object).updateBox();
                }
                iterator.remove();
                continue;
            }
            arrayList.add(c05203_f);
        }
        if (arrayList.size() == 1) {
            c05203_f = (C05203_f)arrayList.get(0);
            c02608_Ym.registerBox(c05203_f);
            object = c02608_Ym.getModFromBox(c05203_f);
            if (object instanceof C06681_bF) {
                ((C06681_bF)object).updateBox();
            }
            return;
        }
        c05203_f = C05256_g.e(arrayList);
        if (c05203_f != null) {
            c02608_Ym.registerBox(c05203_f);
            for (C05362_i c05362_i2 : ((C05309_h)c05203_f).getBoxes()) {
                C02613_Yr c02613_Yr = c02608_Ym.getModFromBox(c05362_i2);
                if (!(c02613_Yr instanceof C06681_bF)) continue;
                ((C06681_bF)c02613_Yr).updateBox();
            }
        }
    }

    public static void b(C05309_h c05309_h) {
        C02608_Ym c02608_Ym = C05125_db.getInstance().getWrapper().getActiveModProfile();
        List<C04991_b> list = C05256_g.a(c05309_h);
        c02608_Ym.unregisterBox(c05309_h);
        c02608_Ym.removeBox(c05309_h);
        for (C04991_b c04991_b : list) {
            c02608_Ym.registerBox(c04991_b);
            C02613_Yr c02613_Yr = c02608_Ym.getModFromBox(c04991_b);
            if (!(c02613_Yr instanceof C06681_bF)) continue;
            ((C06681_bF)c02613_Yr).updateBox();
        }
    }
}

