/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import com.google.gson.JsonElement;
import net.badlion.a.C02788_aCF;
import net.badlion.a.C03181_aJb;
import net.badlion.a.C03182_aJc;
import net.badlion.a.C03184_aJe;
import net.badlion.a.C04083_ait;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.C06558_f;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C06454_h {
    private static final Logger LOGGER = LogManager.getLogger(C06558_f.class);

    public static void b(C03181_aJb c03181_aJb) {
        C03184_aJe c03184_aJe = (C03184_aJe)C05125_db.iR.fromJson((JsonElement)c03181_aJb.bqJ(), C03184_aJe.class);
        String string = c03184_aJe.getType();
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        switch (string) {
            case "CH_SET_WAYPOINT": 
            case "CH_SET_WAYPOINTS": {
                c04083_ait.aDh().c(string, c03184_aJe.bqJ());
                break;
            }
            case "BETTERMAP_BROADCAST_DATA_CLIENTBOUND": {
                C02788_aCF c02788_aCF = (C02788_aCF)C05125_db.iR.fromJson((JsonElement)c03184_aJe.bqJ(), C02788_aCF.class);
                C04083_ait.bhE.aJB().ifPresent(c04246_alx -> c04246_alx.aLf().a(c02788_aCF));
            }
        }
    }

    public static void g(String string, Object object) {
        C05125_db.jp.l(() -> {
            try {
                C03184_aJe c03184_aJe = new C03184_aJe(string, C05125_db.iR.toJsonTree(object).getAsJsonObject());
                C03182_aJc c03182_aJc = new C03182_aJc(C05125_db.minecraft.lT().getPlayerUUID(), "client-sync-service", C05125_db.iR.toJsonTree((Object)c03184_aJe).getAsJsonObject());
                String string2 = C05125_db.iR.toJson((Object)c03182_aJc);
                LOGGER.debug("Sending request to client sync service: {}", (Object)string2);
                C05125_db.getInstance().getWrapper().sendStreamsMessage(string2);
            }
            catch (Exception exception) {
                LOGGER.catching((Throwable)exception);
            }
        });
    }
}

