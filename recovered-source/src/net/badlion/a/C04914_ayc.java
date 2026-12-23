/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import net.badlion.a.C04852_axT;
import net.badlion.a.C04853_axU;
import net.badlion.a.C04915_ayd;
import net.badlion.a.C04918_ayg;
import net.badlion.a.C04919_ayh;
import net.badlion.a.C05125_db;

public class C04914_ayc
extends C04853_axU {
    public C04914_ayc(String string) {
        super(string);
    }

    @Override
    protected Collection<C04852_axT> bmB() {
        String string2 = StandardCharsets.UTF_8.decode(ByteBuffer.wrap(Base64.getDecoder().decode(this.data))).toString();
        List list = (List)C05125_db.iR.fromJson(string2, new C04915_ayd(this).getType());
        HashMap<String, C04919_ayh> hashMap = new HashMap<String, C04919_ayh>();
        for (Object object : list) {
            Object object2 = ((C04918_ayg)object).bmJ() == null ? "Imported Waypoints" : ((C04918_ayg)object).bmJ();
            C04919_ayh c04919_ayh = hashMap.computeIfAbsent((String)object2, string -> {
                C04919_ayh c04919_ayh = new C04919_ayh();
                c04919_ayh.lg((String)string);
                c04919_ayh.setName((String)string);
                return c04919_ayh;
            });
            c04919_ayh.a((C04918_ayg)object);
        }
        ArrayList arrayList = new ArrayList();
        for (Object object2 : hashMap.values()) {
            arrayList.add(((C04919_ayh)object2).bmK());
        }
        return arrayList;
    }
}

