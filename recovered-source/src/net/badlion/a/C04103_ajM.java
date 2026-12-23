/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.LinkedList;
import net.badlion.a.C03786_adN;
import net.badlion.a.C04100_ajJ;

class C04103_ajM
implements C03786_adN<JsonObject> {
    final /* synthetic */ int bqc;
    final /* synthetic */ C04100_ajJ bpZ;

    C04103_ajM(C04100_ajJ c04100_ajJ, int n) {
        this.bpZ = c04100_ajJ;
        this.bqc = n;
    }

    public void l(JsonObject jsonObject) {
        if (jsonObject == null) {
            return;
        }
        if (jsonObject.get("success").getAsBoolean()) {
            if (C04100_ajJ.c(this.bpZ) == null) {
                int n = jsonObject.get("totalPages").getAsInt();
                C04100_ajJ.a(this.bpZ, new LinkedList());
                for (int i = 0; i < n + 1; ++i) {
                    C04100_ajJ.c(this.bpZ).add(i);
                }
            }
            if (C04100_ajJ.d(this.bpZ) == 0L) {
                C04100_ajJ.a(this.bpZ, jsonObject.get("lastUpdated").getAsLong());
            }
            this.bpZ.bpG = jsonObject.get("totalAuctions").getAsInt();
            long l = System.currentTimeMillis();
            JsonArray jsonArray = jsonObject.get("auctions").getAsJsonArray();
            for (int i = 0; i < jsonArray.size(); ++i) {
                JsonObject jsonObject2 = jsonArray.get(i).getAsJsonObject();
                C04100_ajJ.a(this.bpZ, jsonObject2);
            }
            this.bpZ.bpL = (int)(System.currentTimeMillis() - l);
        } else {
            C04100_ajJ.c(this.bpZ).addLast(this.bqc);
        }
    }

    @Override
    public /* synthetic */ void accept(Object object) {
        this.l((JsonObject)object);
    }
}

