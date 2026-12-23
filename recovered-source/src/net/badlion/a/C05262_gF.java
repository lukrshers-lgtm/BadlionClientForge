/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import net.badlion.a.C05125_db;
import net.badlion.a.C05263_gG;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C05262_gF
implements C05263_gG {
    private static final Logger LOGGER = LogManager.getLogger(C05262_gF.class);
    private C05263_gG.N06624_a dh = C05263_gG.N06624_a.NORMAL;

    @Override
    public void a(C05263_gG.N06624_a n06624_a) {
    }

    @Override
    public boolean b(C05263_gG.N06624_a n06624_a) {
        if (this.dh == n06624_a) {
            return true;
        }
        return this.c(n06624_a);
    }

    @Override
    public void cL() {
        if (this.dh == C05263_gG.N06624_a.NORMAL) {
            return;
        }
        this.c(C05263_gG.N06624_a.NORMAL);
    }

    private boolean c(C05263_gG.N06624_a n06624_a) {
        try {
            String string = C05125_db.getInstance().getWrapper().setCursor("{\"cursorType\": " + n06624_a.ordinal() + "}");
            JsonObject jsonObject = (JsonObject)C05125_db.iR.fromJson(string, JsonObject.class);
            if (jsonObject.has("error")) {
                LOGGER.error("Failed to enable cursor : " + jsonObject.get("error").getAsString());
                return false;
            }
            if (jsonObject.has("success")) {
                boolean bl = jsonObject.get("success").getAsBoolean();
                if (bl) {
                    this.dh = n06624_a;
                } else {
                    LOGGER.error("Failed to enable cursor : Success = false");
                }
                return bl;
            }
            LOGGER.error("Failed to enable cursor : Invalid json");
            return false;
        }
        catch (UnsatisfiedLinkError unsatisfiedLinkError) {
            return false;
        }
        catch (Exception exception) {
            LOGGER.error("Failed to enable cursor : " + exception.getMessage(), (Throwable)exception);
            return false;
        }
    }
}

