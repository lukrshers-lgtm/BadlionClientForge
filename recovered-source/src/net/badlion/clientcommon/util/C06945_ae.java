/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.RateLimiter
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  org.apache.commons.lang3.SystemUtils
 */
package net.badlion.clientcommon.util;

import com.google.common.util.concurrent.RateLimiter;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C05125_db;
import org.apache.commons.lang3.SystemUtils;

public class C06945_ae {
    private RateLimiter cEA = null;
    private RateLimiter cEB = null;
    private int cEC;
    private int cED;
    private List<Long> cEE = new ArrayList<Long>(5);
    private List<Long> cEF = new ArrayList<Long>(5);
    private boolean disabled = false;

    public C06945_ae() {
        if (SystemUtils.IS_OS_MAC_OSX || SystemUtils.IS_OS_LINUX) {
            this.disabled = true;
        }
    }

    public void reset() {
        this.cEA = null;
        this.cEB = null;
        this.cEE.clear();
        this.cEF.clear();
    }

    public boolean hz(boolean bl) {
        RateLimiter rateLimiter;
        if (this.disabled) {
            return true;
        }
        RateLimiter rateLimiter2 = rateLimiter = bl ? this.cEA : this.cEB;
        if (rateLimiter == null) {
            return true;
        }
        if (!rateLimiter.tryAcquire()) {
            return false;
        }
        long l = System.currentTimeMillis();
        List<Long> list = bl ? this.cEE : this.cEF;
        long l2 = l - 1000L;
        Iterator<Long> iterator = list.iterator();
        while (iterator.hasNext()) {
            long l3 = iterator.next();
            if (l3 >= l2) continue;
            iterator.remove();
        }
        if (list.size() >= (bl ? this.cEC : this.cED)) {
            return false;
        }
        list.add(l);
        return true;
    }

    public void kE(String string) {
        if (this.disabled) {
            return;
        }
        try {
            Field field;
            JsonObject jsonObject = (JsonObject)C05125_db.iR.fromJson(string, JsonObject.class);
            int n = jsonObject.get("clicksPerSecondLimit").getAsInt();
            JsonElement jsonElement = jsonObject.get("clicksPerSecondLimitRight");
            int n2 = jsonElement != null ? jsonElement.getAsInt() : n;
            this.cEA = n > 0 ? RateLimiter.create((double)n) : null;
            RateLimiter rateLimiter = this.cEB = n2 > 0 ? RateLimiter.create((double)n2) : null;
            if (this.cEA != null) {
                field = this.cEA.getClass().getDeclaredField("maxBurstSeconds");
                field.setAccessible(true);
                field.set(this.cEA, 0.05);
                this.cEA.setRate((double)n);
            }
            if (this.cEB != null) {
                field = this.cEB.getClass().getDeclaredField("maxBurstSeconds");
                field.setAccessible(true);
                field.set(this.cEB, 0.05);
                this.cEB.setRate((double)n2);
            }
            this.cEC = n;
            this.cED = n2;
            if (this.cEA != null || this.cEB != null) {
                C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("CPS Limiter", new Object[0])).lN(C01883_LC.b("This server has limited your CPS to {0} (left) and {1} (right) per second.", this.toString(this.cEC), this.toString(this.cED))).a(C03056_aHI.N04018_a.INFO).byT());
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
            this.cEA = null;
            this.cEB = null;
            this.cEC = -1;
            this.cED = -1;
        }
    }

    private String toString(int n) {
        return n <= 0 ? "Unlimited" : String.valueOf(n);
    }
}

