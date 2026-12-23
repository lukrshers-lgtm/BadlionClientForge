/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import net.badlion.a.C02809_aCa;
import net.badlion.a.C02813_aCe;
import net.badlion.a.C02818_aCj;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06974_bG;
import net.badlion.clientcommon.util.C06975_bH;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C06973_bF {
    private static final Logger LOGGER = LogManager.getLogger(C06973_bF.class);
    private static final C06973_bF cIq = new C06973_bF();
    private final AtomicBoolean cIr = new AtomicBoolean(false);
    private final AtomicLong cIs = new AtomicLong(-1L);

    private C06973_bF() {
    }

    public void bCC() {
        this.W(new C06974_bG(this));
    }

    public void W(Runnable runnable) {
        if (this.cIr.compareAndSet(false, true) && System.currentTimeMillis() - 3000L > this.cIs.get()) {
            C05125_db.jp.l(new C06975_bH(this, runnable));
        } else {
            runnable.run();
        }
    }

    public void bCD() {
        JsonObject jsonObject;
        int n = 1;
        while (true) {
            LOGGER.debug("Calling getWebPermissions()");
            String string = C05125_db.getInstance().getWrapper().getWebPermissions();
            LOGGER.debug("Received json in permissionworker: " + string);
            jsonObject = new JsonParser().parse(string).getAsJsonObject();
            if (!jsonObject.has("error") && jsonObject.has("permissions")) break;
            int n2 = this.ie(n);
            try {
                Thread.sleep(n2 * 1000);
            }
            catch (InterruptedException interruptedException) {
                interruptedException.printStackTrace();
            }
            if (n2 >= 210) continue;
            ++n;
        }
        List<String> list = C05125_db.getInstance().getWrapper().getPermissions();
        for (JsonElement jsonElement : jsonObject.get("permissions").getAsJsonArray()) {
            LOGGER.debug("Adding permission: " + jsonElement.getAsString());
            list.add(jsonElement.getAsString());
        }
        if (list.contains("insider")) {
            C05125_db.jF.a(C02809_aCa.BLC, new C02818_aCj(C02809_aCa.BLC, "Premium", "LC:INSIDER", "prem_256.png"));
        } else {
            Iterator iterator = C05125_db.jF.MM().get((Object)C02809_aCa.BLC).iterator();
            while (iterator.hasNext()) {
                if (!"Premium".equals(((C02813_aCe)iterator.next()).getName())) continue;
                iterator.remove();
            }
        }
    }

    private int ie(int n) {
        if (n <= 1) {
            return n;
        }
        int n2 = 1;
        int n3 = 1;
        for (int i = 2; i < n; ++i) {
            int n4 = n2;
            n2 += n3;
            n3 = n4;
        }
        return n2;
    }

    public static C06973_bF bCE() {
        return cIq;
    }

    static /* synthetic */ AtomicLong a(C06973_bF c06973_bF) {
        return c06973_bF.cIs;
    }

    static /* synthetic */ AtomicBoolean b(C06973_bF c06973_bF) {
        return c06973_bF.cIr;
    }
}

