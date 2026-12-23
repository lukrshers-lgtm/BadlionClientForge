/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.badlion.a.C03339_aMa;
import net.badlion.a.C03341_aMc;
import net.badlion.a.C03343_aMe;
import org.jetbrains.annotations.Nullable;

public class C03340_aMb
extends C03343_aMe {
    private static C03340_aMb cPZ = null;
    private final Map<String, C03339_aMa> cQa = new ConcurrentHashMap<String, C03339_aMa>();
    private final Map<Object, Object[]> cNm = new ConcurrentHashMap<Object, Object[]>();
    private static volatile boolean active = false;
    private Map<String, String> cQb;

    @Override
    protected void bED() {
    }

    @Override
    protected void bGn() {
        super.bGn();
        HashMap<String, String> hashMap = new HashMap<String, String>();
        for (Map.Entry<String, String> entry : this.bGs().getProperties().entrySet()) {
            String string = entry.getKey();
            String string2 = entry.getValue();
            hashMap.put("block/" + string, string2);
        }
        this.cQb = Collections.unmodifiableMap(hashMap);
    }

    public static void update(boolean bl) {
        active = bl;
    }

    @Nullable
    public static C03340_aMb bGo() {
        if (cPZ == null) {
            cPZ = C03341_aMc.b("natural.properties", C03340_aMb.class);
        }
        return cPZ;
    }

    public C03339_aMa mU(String string) {
        if (this.cQb == null) {
            return C03339_aMa.NONE;
        }
        C03339_aMa c03339_aMa = this.cQa.get(string);
        if (c03339_aMa == null) {
            String string2 = this.cQb.get(string);
            c03339_aMa = C03339_aMa.fromOption(string2);
            this.cQa.put(string, c03339_aMa);
        }
        return c03339_aMa;
    }

    public Object c(Object object, int n) {
        Object[] objectArray = this.cNm.get(object);
        if (objectArray == null) {
            return null;
        }
        return objectArray[n];
    }

    public void a(Object object, Object object2, int n) {
        Object[] objectArray = this.cNm.get(object);
        if (objectArray == null) {
            objectArray = new Object[8];
            this.cNm.put(object, objectArray);
        }
        objectArray[n] = object2;
    }

    public static void clearCache() {
        C03340_aMb c03340_aMb = C03340_aMb.bGo();
        if (c03340_aMb != null) {
            c03340_aMb.cNm.clear();
        }
        cPZ = null;
    }

    public static boolean bGp() {
        return active;
    }
}

