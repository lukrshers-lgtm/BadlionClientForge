/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.annotations.SerializedName
 */
package net.badlion.a;

import com.google.gson.JsonArray;
import com.google.gson.annotations.SerializedName;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.List;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04849_axQ;
import net.badlion.a.C04851_axS;
import net.badlion.a.C04852_axT;
import net.badlion.a.C04853_axU;
import net.badlion.a.C04934_ayw;
import net.badlion.a.C05125_db;

public class C04913_ayb
extends C04853_axU {
    public C04913_ayb(String string) {
        super(string);
    }

    @Override
    protected Collection<C04852_axT> bmB() {
        String string = StandardCharsets.UTF_8.decode(ByteBuffer.wrap(Base64.getDecoder().decode(this.data))).toString();
        N06224_b n06224_b = (N06224_b)C05125_db.iR.fromJson(string, N06224_b.class);
        ArrayList<C04852_axT> arrayList = new ArrayList<C04852_axT>();
        for (N06223_a n06223_a : n06224_b.data) {
            C04852_axT c04852_axT = new C04852_axT();
            c04852_axT.lc(n06223_a.name);
            C04849_axQ c04849_axQ = c04852_axT.bmy();
            if (n06223_a.location != null) {
                Object object = null;
                for (C04617_asx.N05870_b n05870_b : C04617_asx.N05870_b.values()) {
                    if (!n05870_b.matches(n06223_a.location)) continue;
                    object = n05870_b;
                    break;
                }
                if (object != null) {
                    c04849_axQ.a((C04617_asx.N05870_b)((Object)object));
                } else {
                    c04849_axQ.b(C04934_ayw.TYPE).setValue(false);
                }
            } else {
                c04849_axQ.b(C04934_ayw.TYPE).setValue(false);
            }
            for (JsonArray jsonArray : n06223_a.points) {
                C04851_axS c04851_axS = new C04851_axS();
                c04851_axS.B(jsonArray.get(0).getAsInt());
                c04851_axS.C(jsonArray.get(1).getAsInt());
                c04851_axS.D(jsonArray.get(2).getAsInt());
                if (jsonArray.size() == 4) {
                    c04851_axS.setName(jsonArray.get(3).getAsString());
                } else {
                    c04851_axS.setName("");
                }
                c04852_axT.a(c04851_axS);
            }
            arrayList.add(c04852_axT);
        }
        return arrayList;
    }

    @C02744_aBO
    private static class N06223_a {
        @SerializedName(value="package")
        public String name;
        public String location;
        public Boolean active;
        public List<JsonArray> points;

        private N06223_a() {
        }
    }

    @C02744_aBO
    private static class N06224_b {
        public List<N06223_a> data;

        private N06224_b() {
        }
    }
}

