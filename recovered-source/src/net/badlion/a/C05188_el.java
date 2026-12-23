/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.badlion.a.C05156_eF;
import net.badlion.a.C05189_em;

public class C05188_el {
    public String name;
    public C05156_eF.N06506_a oY;
    public List<C05189_em> oZ;

    public C05188_el(String string, C05156_eF.N06506_a n06506_a) {
        this.name = string;
        this.oY = n06506_a;
        this.oZ = new ArrayList<C05189_em>();
    }

    public void a(C05156_eF.N06506_a n06506_a) {
        this.oY = n06506_a;
        this.delete();
        this.b(n06506_a);
    }

    public void b(C05156_eF.N06506_a n06506_a) {
        Map<String, C05156_eF.N06508_c> map = C05156_eF.c(n06506_a);
        ArrayList<C05189_em> arrayList = new ArrayList<C05189_em>();
        for (Map.Entry<String, C05156_eF.N06508_c> entry : map.entrySet()) {
            C05156_eF.N06508_c n06508_c = entry.getValue();
            C05189_em c05189_em = new C05189_em(entry.getKey(), n06508_c);
            if (c05189_em.name.startsWith("prop_")) {
                arrayList.add(c05189_em);
                continue;
            }
            this.oZ.add(c05189_em);
        }
        this.oZ.addAll(arrayList);
        this.oY.release();
    }

    public void delete() {
        for (C05189_em c05189_em : this.oZ) {
            c05189_em.delete();
        }
        this.oZ.clear();
    }
}

