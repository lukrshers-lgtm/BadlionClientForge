/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  org.apache.commons.codec.binary.Base64
 */
package net.badlion.a;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.nio.charset.StandardCharsets;
import java.util.regex.Pattern;
import org.apache.commons.codec.binary.Base64;

public class C04570_asC {
    private static final Pattern bXk = Pattern.compile("(?i)\u00a7[0-9A-FK-OR]");
    private static final Pattern bXl = Pattern.compile("^(?:\\s|\u00a7r)*|(?:\\s|\u00a7r)*$");
    private static final Pattern TD = Pattern.compile("[A-Za-z0-9_]+");
    private static final Pattern bXm = Pattern.compile("(?i)\u00a7R");
    private static final Gson aTw = new Gson();

    public static String kh(String string) {
        return bXk.matcher(string).replaceAll("");
    }

    public static String ki(String string) {
        return bXl.matcher(string).replaceAll("");
    }

    public static boolean kj(String string) {
        return TD.matcher(string).matches();
    }

    public static String kk(String string) {
        return bXm.matcher(string).replaceAll("");
    }

    public static String ke(String string) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("url", "http://textures.minecraft.net/texture/" + string);
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.add("SKIN", (JsonElement)jsonObject);
        JsonObject jsonObject3 = new JsonObject();
        jsonObject3.add("textures", (JsonElement)jsonObject2);
        return Base64.encodeBase64String((byte[])aTw.toJson((JsonElement)jsonObject3).getBytes(StandardCharsets.UTF_8));
    }
}

