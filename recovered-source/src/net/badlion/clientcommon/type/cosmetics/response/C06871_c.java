/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.clientcommon.type.cosmetics.response;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C03374_aNI;

@C02744_aBO
public class C06871_c {
    private int i;
    private String t;
    private JsonObject o;
    private JsonObject h;
    private List<N08430_a> d;

    public boolean bwS() {
        return this.d != null;
    }

    public C02804_aCV bwT() {
        return new C02804_aCV(this.i, C03374_aNI.valueOf(this.t), this.o, this.h);
    }

    public List<C02804_aCV> bwU() {
        ArrayList<C02804_aCV> arrayList = new ArrayList<C02804_aCV>();
        if (!this.bwS()) {
            arrayList.add(this.bwT());
            arrayList.forEach(c02804_aCV -> c02804_aCV.setActive(true));
            return arrayList;
        }
        if (this.d.isEmpty()) {
            return arrayList;
        }
        for (N08430_a n08430_a : this.d) {
            arrayList.add(n08430_a.bwT());
        }
        arrayList.forEach(c02804_aCV -> c02804_aCV.setActive(true));
        return arrayList;
    }

    @C02744_aBO
    public class N08430_a {
        private int i;
        private String t;
        private JsonObject o;
        private JsonObject h;

        public C02804_aCV bwT() {
            return new C02804_aCV(this.i, C03374_aNI.valueOf(this.t), this.o, this.h);
        }
    }
}

