/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import net.badlion.a.C03210_aKD;
import net.badlion.a.C04966_azb;
import net.badlion.a.C04967_azc;
import net.badlion.a.C04968_azd;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;

public class C04965_aza {
    private static final Logger LOGGER = LogManager.getLogger(C04965_aza.class);
    private final String source;
    private final String eventName;
    private final List<Pair<String, String>> cox = new ArrayList<Pair<String, String>>();

    public C04965_aza(String string, String string2) {
        this.source = string;
        this.eventName = string2;
    }

    public static boolean bng() {
        return C03210_aKD.bEA();
    }

    public C04965_aza j(String string, Object object) {
        this.cox.add(Pair.of(string, String.valueOf(object)));
        return this;
    }

    public void execute() {
        if (!C04965_aza.bng()) {
            return;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("source", this.source);
        jsonObject.addProperty("event", this.eventName);
        jsonObject.addProperty("voiceModEnabled", Boolean.valueOf(C04966_azb.bnB().isEnabled()));
        jsonObject.addProperty("publicProximityEnabled", Boolean.valueOf(C04966_azb.bnB().bnx().isTrue()));
        C04966_azb.bny().a(this);
        for (Pair<String, String> pair : this.cox) {
            jsonObject.addProperty(pair.getA(), pair.getB());
        }
        LOGGER.info("Voice LOG:\n" + C05125_db.iQ.toJson((JsonElement)jsonObject));
    }

    @Nullable
    public <R> R d(Callable<R> callable) {
        try {
            R r = callable.call();
            this.j("methodResult", r);
            this.execute();
            return r;
        }
        catch (Exception exception) {
            this.j("methodError", exception.getMessage());
            this.execute();
            LOGGER.throwing((Throwable)exception);
            return null;
        }
    }

    public boolean N(Runnable runnable) {
        try {
            runnable.run();
            this.execute();
            return true;
        }
        catch (Exception exception) {
            this.j("methodError", exception.getMessage());
            this.execute();
            LOGGER.throwing((Throwable)exception);
            return false;
        }
    }

    public static String d(C04968_azd c04968_azd) {
        if (c04968_azd == null) {
            return "null";
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("handle", (Number)c04968_azd.getHandle());
        jsonObject.addProperty("activePeerCount", (Number)c04968_azd.bnJ().size());
        jsonObject.addProperty("roomData", C05125_db.iR.toJson((Object)c04968_azd.bnI()));
        return C05125_db.iR.toJson((JsonElement)jsonObject);
    }

    public static String d(C04967_azc c04967_azc) {
        if (c04967_azc == null) {
            return "null";
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("handle/peerId", (Number)c04967_azc.getHandle());
        jsonObject.addProperty("mcUuid", String.valueOf(c04967_azc.bnE()));
        if (c04967_azc.bnF().isPresent()) {
            jsonObject.addProperty("peerData", C05125_db.iR.toJson((Object)c04967_azc.bnF().get()));
        } else {
            jsonObject.addProperty("peerData", "Not present");
        }
        return C05125_db.iR.toJson((JsonElement)jsonObject);
    }
}

