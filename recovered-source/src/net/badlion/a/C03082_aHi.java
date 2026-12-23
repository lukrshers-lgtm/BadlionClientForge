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
import java.io.File;
import net.badlion.a.C03081_aHh;
import net.badlion.a.C03083_aHj;
import net.badlion.a.C03181_aJb;
import net.badlion.a.C03182_aJc;
import net.badlion.a.C03184_aJe;
import net.badlion.a.C05125_db;
import net.badlion.a.C06242_yf;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C03082_aHi {
    private static final Logger LOGGER = LogManager.getLogger(C03082_aHi.class);
    private boolean cAa;
    private boolean cAb;
    private boolean cAc;

    public void init() {
        File file = new File(C05125_db.minecraft.UF(), "badlion_settings.json");
        this.cAa = file.exists();
    }

    public void bya() {
        C03182_aJc c03182_aJc = new C03182_aJc(C05125_db.minecraft.lT().getPlayerUUID(), "user-api", C05125_db.iR.toJsonTree((Object)new C03184_aJe("USER_NEWLY_REGISTERED", new JsonObject())).getAsJsonObject());
        String string = C05125_db.iR.toJson((Object)c03182_aJc);
        LOGGER.debug("Sending message for new user info to stream service: " + string);
        C05125_db.jp.l(new C03083_aHj(this, string));
    }

    public void a(C03181_aJb c03181_aJb) {
        LOGGER.debug("Received message for lite access from stream service: " + c03181_aJb.bqJ().toString());
        C03081_aHh c03081_aHh = (C03081_aHh)C05125_db.iR.fromJson((JsonElement)c03181_aJb.bqJ(), C03081_aHh.class);
        C06242_yf.SP = c03081_aHh.unclaimedCount;
        if (C06242_yf.SP > 0) {
            C06242_yf.SO = true;
        }
    }

    public void d(C03181_aJb c03181_aJb) {
        LOGGER.debug("Received message for user-api from stream service: " + c03181_aJb.bqJ().toString());
        JsonObject jsonObject = (JsonObject)C05125_db.iR.fromJson((JsonElement)c03181_aJb.bqJ(), JsonObject.class);
        if ("USER_NEWLY_REGISTERED".equals(jsonObject.get("type").getAsString())) {
            this.cAb = jsonObject.get("newUser").getAsBoolean();
        }
    }

    public boolean byb() {
        if (this.cAc) {
            return false;
        }
        this.cAc = true;
        return !this.cAa && this.cAb;
    }
}

