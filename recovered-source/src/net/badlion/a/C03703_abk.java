/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonPrimitive
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector3dc
 */
package net.badlion.a;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02524_XH;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02733_aBD;
import net.badlion.a.C05125_db;
import net.badlion.a.C05131_dh;
import net.badlion.a.C05246_fq;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06935_aU;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3dc;

public class C03703_abk
extends C02615_Yt {
    private static final Logger LOGGER = LogManager.getLogger(C03703_abk.class);
    private static Thread aUH;
    public static boolean initialized;

    private static synchronized void aqQ() {
        if (aUH != null) {
            return;
        }
        aUH = new C02733_aBD();
        aUH.start();
    }

    public C03703_abk() {
        super(C01883_LC.cW("Mumble Link"), C01883_LC.cW("Link Mumble 3D sound to Minecraft"), false, new C02618_Yw[0]);
        this.iconDimension = new C06935_aU(80, 80);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013917040-Mumble-Link-Mod");
        C03703_abk.aqQ();
        this.hasModOptions = false;
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.MOTION_UPDATE);
        super.init();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05246_fq && initialized && this.isEnabled()) {
            try {
                C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
                C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
                C02367_UJ c02367_UJ = C05125_db.minecraft.Vk();
                Vector3dc vector3dc = c02374_UQ.WN();
                Vector3dc vector3dc2 = c02374_UQ.WO();
                Vector3dc vector3dc3 = c02367_UJ.WN();
                Vector3dc vector3dc4 = c02367_UJ.WO();
                JsonArray jsonArray = new JsonArray();
                jsonArray.add((JsonElement)this.z(c02599_Yd.ane()));
                jsonArray.add((JsonElement)this.z(c02599_Yd.anf()));
                jsonArray.add((JsonElement)this.z(c02599_Yd.ang()));
                JsonObject jsonObject = new JsonObject();
                jsonObject.add("name", (JsonElement)new JsonPrimitive(c02374_UQ.getName()));
                jsonObject.add("worldSpawn", (JsonElement)jsonArray);
                jsonObject.add("dimension", (JsonElement)new JsonPrimitive((Number)c02374_UQ.getDimension()));
                JsonObject jsonObject2 = new JsonObject();
                jsonObject2.add("domain", (JsonElement)new JsonPrimitive("AllTalk"));
                C05131_dh c05131_dh = C05125_db.getInstance().getWrapper();
                int n = c05131_dh.updateMumbleContext(jsonObject.toString(), jsonObject2.toString());
                int n2 = c05131_dh.updateMumblePosition(Float.parseFloat(Double.toString(c02374_UQ.lO())), Float.parseFloat(Double.toString(c02374_UQ.lQ())), Float.parseFloat(Double.toString(c02374_UQ.lP())), Float.parseFloat(Double.toString(vector3dc.x())), Float.parseFloat(Double.toString(vector3dc.z())), Float.parseFloat(Double.toString(vector3dc.y())), Float.parseFloat(Double.toString(vector3dc2.x())), Float.parseFloat(Double.toString(vector3dc2.z())), Float.parseFloat(Double.toString(vector3dc2.y())), Float.parseFloat(Double.toString(c02367_UJ.lO())), Float.parseFloat(Double.toString(c02367_UJ.lQ())), Float.parseFloat(Double.toString(c02367_UJ.lP())), Float.parseFloat(Double.toString(vector3dc3.x())), Float.parseFloat(Double.toString(vector3dc3.z())), Float.parseFloat(Double.toString(vector3dc3.y())), Float.parseFloat(Double.toString(vector3dc4.x())), Float.parseFloat(Double.toString(vector3dc4.z())), Float.parseFloat(Double.toString(vector3dc4.y())));
                if (n != 0 || n2 != 0) {
                    throw new Exception("Invalid result : " + n + " | " + n2);
                }
            }
            catch (Throwable throwable) {
                LOGGER.error("Failed to update Mumble Link : " + throwable.getMessage());
            }
        }
        super.onEvent(event);
    }

    private JsonPrimitive z(double d2) {
        int n = C02524_XH.w(d2);
        if ((double)n == d2) {
            return new JsonPrimitive((Number)n);
        }
        return new JsonPrimitive((Number)d2);
    }

    static {
        initialized = false;
    }
}

