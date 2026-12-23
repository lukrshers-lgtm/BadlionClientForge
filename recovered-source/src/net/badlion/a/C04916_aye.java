/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.List;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C04852_axT;
import net.badlion.a.C04853_axU;
import net.badlion.a.C04919_ayh;
import net.badlion.a.C05125_db;

public class C04916_aye
extends C04853_axU {
    public C04916_aye(String string) {
        super(string);
    }

    @Override
    protected Collection<C04852_axT> bmB() {
        String string = StandardCharsets.UTF_8.decode(ByteBuffer.wrap(Base64.getDecoder().decode(this.data))).toString();
        N06228_a n06228_a = (N06228_a)C05125_db.iR.fromJson(string, N06228_a.class);
        ArrayList<C04852_axT> arrayList = new ArrayList<C04852_axT>();
        for (C04919_ayh c04919_ayh : n06228_a.categories) {
            arrayList.add(c04919_ayh.bmK());
        }
        return arrayList;
    }

    @C02744_aBO
    private static class N06228_a {
        public List<C04919_ayh> categories;

        private N06228_a() {
        }
    }
}

