/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.badlion.a.C01940_MG;
import net.badlion.a.C01941_MH;
import net.badlion.a.C01943_MJ;
import net.badlion.a.C01944_MK;
import net.badlion.a.C03181_aJb;
import net.badlion.a.C03182_aJc;
import net.badlion.a.C03184_aJe;
import net.badlion.a.C05125_db;
import net.badlion.a.C05131_dh;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C01939_MF {
    private static final Logger LOGGER = LogManager.getLogger(C01944_MK.class);

    public void Pq() {
        C05131_dh c05131_dh = C05125_db.getInstance().getWrapper();
        C01943_MJ c01943_MJ = new C01943_MJ(c05131_dh.getBuildType(), C01941_MH.getCurrentOperatingSystem());
        JsonObject jsonObject = C05125_db.iR.toJsonTree((Object)c01943_MJ).getAsJsonObject();
        C03184_aJe c03184_aJe = new C03184_aJe("FEATURE_FLAG_REQUEST", jsonObject);
        JsonObject jsonObject2 = C05125_db.iR.toJsonTree((Object)c03184_aJe).getAsJsonObject();
        C03182_aJc c03182_aJc = new C03182_aJc(C05125_db.minecraft.lT().getPlayerUUID(), "feature-flag-service", jsonObject2);
        String string = C05125_db.iR.toJson((Object)c03182_aJc);
        c05131_dh.sendStreamsMessage(string);
        LOGGER.info("Sending request for feature flags: {}", (Object)string);
    }

    public void a(C03181_aJb c03181_aJb) {
        C03184_aJe c03184_aJe = (C03184_aJe)C05125_db.iR.fromJson((JsonElement)c03181_aJb.bqJ(), C03184_aJe.class);
        if (c03184_aJe.getType().equals("FEATURE_FLAG_RESPONSE")) {
            C01944_MK c01944_MK = (C01944_MK)C05125_db.iR.fromJson((JsonElement)c03184_aJe.bqJ(), C01944_MK.class);
            C01940_MG.a(c01944_MK);
        }
        LOGGER.info("Receiving response for feature flags");
    }
}

