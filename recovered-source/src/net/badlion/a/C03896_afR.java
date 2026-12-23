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
import java.util.Map;
import net.badlion.a.C02953_aFL;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C03897_afS;
import net.badlion.a.C03958_aga;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.type.cosmetics.response.C06875_g;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class C03896_afR {
    protected static final Logger LOGGER = LogManager.getLogger(C03896_afR.class);
    protected final C03897_afS jC;
    protected C03958_aga bce;

    public C03896_afR(C03897_afS c03897_afS) {
        this.jC = c03897_afS;
    }

    public abstract void dE();

    public abstract void tick();

    protected void ayi() {
        for (Map.Entry<Integer, C02953_aFL> entry : C05125_db.getInstance().eY().bsF().bwL().entrySet()) {
            JsonObject jsonObject = C05125_db.iR.toJsonTree((Object)entry.getValue()).getAsJsonObject();
            C05125_db.getInstance().fC().ayl().a(new C06875_g(C05125_db.minecraft.UQ().WM(), C03374_aNI.SPRAY, entry.getValue().bwy()).r(jsonObject).f(Float.valueOf(200L - entry.getValue().bwz())));
        }
    }

    public void c(C03958_aga c03958_aga) {
        if (!C05125_db.getInstance().fC().ayw()) {
            this.bce = c03958_aga;
        }
    }

    protected void ayj() {
        if (this.bce != null) {
            C05125_db.getInstance().fC().d(this.bce);
        }
    }
}

