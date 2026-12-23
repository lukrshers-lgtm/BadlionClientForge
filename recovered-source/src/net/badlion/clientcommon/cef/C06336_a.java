/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.cef.browser.CefBrowser
 *  org.cef.browser.CefFrame
 *  org.cef.browser.CefMessageRouter$CefMessageRouterConfig
 *  org.cef.callback.CefQueryCallback
 *  org.cef.handler.CefMessageRouterHandlerAdapter
 */
package net.badlion.clientcommon.cef;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C05099_dB;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.cef.JSCallback;
import net.badlion.clientcommon.cef.Param;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.cef.browser.CefBrowser;
import org.cef.browser.CefFrame;
import org.cef.browser.CefMessageRouter;
import org.cef.callback.CefQueryCallback;
import org.cef.handler.CefMessageRouterHandlerAdapter;

public class C06336_a
extends CefMessageRouterHandlerAdapter {
    private static final Logger LOGGER = LogManager.getLogger(C06336_a.class);
    private static final C06336_a mR = new C06336_a();
    private final Map<Integer, Map<String, Pair<Object, N07755_a>>> mS = new HashMap<Integer, Map<String, Pair<Object, N07755_a>>>();
    private final JsonParser mT = new JsonParser();

    private C06336_a() {
    }

    public static CefMessageRouter.CefMessageRouterConfig gy() {
        return new CefMessageRouter.CefMessageRouterConfig("blcQuery", "blcCancel");
    }

    @C02746_aBQ
    public boolean onQuery(CefBrowser cefBrowser, CefFrame cefFrame, long l, String string, boolean bl, CefQueryCallback cefQueryCallback) {
        String string2 = null;
        try {
            JsonObject jsonObject = this.mT.parse(string).getAsJsonObject();
            String string3 = jsonObject.get("functionName").getAsString();
            JsonElement jsonElement = jsonObject.get("args");
            JsonObject jsonObject2 = jsonElement.isJsonNull() ? null : jsonElement.getAsJsonObject();
            LOGGER.info("calling {}", (Object)string3);
            string2 = string3;
            Map<String, Pair<Object, N07755_a>> map = this.mS.get(cefBrowser.getIdentifier());
            Pair<Object, N07755_a> pair = map.get(string3);
            N07755_a n07755_a = pair.getB();
            Method method = n07755_a.method;
            int n = method.getParameterCount();
            Object[] objectArray = new Object[n];
            for (int i = 0; i < n; ++i) {
                Class<?> clazz = n07755_a.parameterTypes[i];
                Param param = n07755_a.mU[i];
                String string4 = param.value();
                JsonElement jsonElement2 = jsonObject2.get(string4);
                if (jsonElement2 == null) {
                    if (param.nullable()) continue;
                    cefQueryCallback.failure(-1, "Missing Parameter " + string4);
                    return true;
                }
                objectArray[i] = C05125_db.iR.fromJson(jsonElement2, clazz);
            }
            if (C05125_db.minecraft.isMainThread()) {
                cefQueryCallback.success(C05125_db.iR.toJson(method.invoke(pair.getA(), objectArray)));
            } else {
                C05125_db.jp.b(() -> {
                    try {
                        cefQueryCallback.success(C05125_db.iR.toJson(method.invoke(pair.getA(), objectArray)));
                    }
                    catch (Throwable throwable) {
                        cefQueryCallback.failure(-1, "Method Errored");
                        LOGGER.error("Method invocation failed {}", (Object)string3, (Object)throwable);
                    }
                }, 0L);
            }
            return true;
        }
        catch (Throwable throwable) {
            LOGGER.error("Failed to handle {}", string2, (Object)throwable);
            return false;
        }
    }

    public void a(CefBrowser cefBrowser, Object object) {
        Method[] methodArray = object.getClass().getDeclaredMethods();
        Map map = this.mS.computeIfAbsent(cefBrowser.getIdentifier(), n -> new HashMap());
        for (Method method : methodArray) {
            if (!method.isAnnotationPresent(JSCallback.class)) continue;
            JSCallback jSCallback = method.getAnnotation(JSCallback.class);
            method.setAccessible(true);
            map.put(jSCallback.value().getName(), Pair.of(object, new N07755_a(method)));
        }
    }

    public void a(CefBrowser cefBrowser, C05099_dB c05099_dB) {
        String string = c05099_dB.gN().getEventName();
        LOGGER.info("Sending event {}", (Object)string);
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("eventName", string);
        jsonObject.add("event", C05125_db.iR.toJsonTree((Object)c05099_dB));
        CefFrame cefFrame = cefBrowser.getMainFrame();
        cefFrame.executeJavaScript("blcDispatchEvent(" + jsonObject + ")", cefFrame.getURL(), 0);
    }

    public static C06336_a gz() {
        return mR;
    }

    public static class N07755_a {
        public final Method method;
        public final Param[] mU;
        public final Class<?>[] parameterTypes;

        public N07755_a(Method method) {
            this.method = method;
            this.mU = new Param[method.getParameterCount()];
            this.parameterTypes = new Class[method.getParameterCount()];
            for (Parameter parameter : method.getParameters()) {
                Param param = parameter.getAnnotation(Param.class);
                if (param == null) {
                    throw new RuntimeException("Method " + method.getName() + " does not have all its parameters annotated with Param");
                }
                this.mU[var3_3] = param;
                this.parameterTypes[var3_3] = parameter.getType();
            }
        }
    }
}

