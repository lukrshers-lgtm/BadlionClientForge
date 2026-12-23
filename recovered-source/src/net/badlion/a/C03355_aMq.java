/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.badlion.a.C02474_WK;
import net.badlion.a.C03341_aMc;
import net.badlion.a.C03345_aMg;
import net.badlion.a.C03347_aMi;
import net.badlion.a.C03349_aMk;
import net.badlion.a.C03351_aMm;
import net.badlion.a.C03352_aMn;
import net.badlion.a.C03354_aMp;
import net.badlion.a.C03356_aMr;
import net.badlion.a.C03357_aMs;
import net.badlion.a.C03359_aMu;
import net.badlion.a.C03361_aMw;
import net.badlion.a.C03363_aMy;
import net.badlion.clientcommon.util.C06908_U;

public class C03355_aMq {
    public static final C03354_aMp<Boolean> cQo = (string, n04384_a) -> {
        if ("true".equals(string)) {
            return true;
        }
        if ("false".equals(string)) {
            return false;
        }
        throw new Exception();
    };
    public static final C03354_aMp<Integer> cQp = (string, n04384_a) -> Integer.parseInt(string);
    public static final C03354_aMp<Float> cQq = (string, n04384_a) -> Float.valueOf(Float.parseFloat(string));
    public static final C03354_aMp<C06908_U> cQr = (string, n04384_a) -> {
        int n = Integer.valueOf(string.substring(0, 2), 16);
        int n2 = Integer.valueOf(string.substring(2, 4), 16);
        int n3 = Integer.valueOf(string.substring(4, 6), 16);
        return new C06908_U(n, n2, n3);
    };
    public static final C03354_aMp<String> cQs = (string, n04384_a) -> string;
    public static final C03354_aMp<C02474_WK> cQt = (string, n04384_a) -> C03341_aMc.ak("minecraft", string);
    public static final C03354_aMp<C02474_WK> cQu = (string, n04384_a) -> C03341_aMc.ak("minecraft/optifine/" + n04384_a.bGq(), string);
    public static final C03354_aMp<C03349_aMk> cQv = C03349_aMk.cNy;
    public static final C03354_aMp<C03352_aMn> cQw = C03352_aMn.cNy;
    public static final C03354_aMp<C03345_aMg> cQx = C03345_aMg.cNy;
    public static final C03354_aMp<C03361_aMw> cQy = C03361_aMw.cNy;
    public static final C03354_aMp<C03351_aMm> cQz = (string, n04384_a) -> new C03351_aMm(string);
    public static final C03354_aMp<String> cQA = (string, n04384_a) -> {
        String[] stringArray = string.split(":");
        if (stringArray.length == 1) {
            return "minecraft:" + stringArray[0];
        }
        return string;
    };
    public static final C03354_aMp<C03363_aMy> cQB = new C03356_aMr();
    public static final C03354_aMp<C03357_aMs> cQC = C03357_aMs.cNy;
    public static final C03354_aMp<C03347_aMi> cQD = C03347_aMi.cNy;
    public static final C03354_aMp<C03359_aMu> cQE = C03359_aMu.cNy;

    public static <V> C03354_aMp<V> q(V[] VArray) {
        return (string, n04384_a) -> {
            for (Object object : VArray) {
                if (!object.toString().equalsIgnoreCase(string)) continue;
                return object;
            }
            throw new Exception("Allowed values: " + Arrays.toString(VArray));
        };
    }

    public static <V> C03354_aMp<List<V>> a(C03354_aMp<V> c03354_aMp) {
        return (string, n04384_a) -> {
            String[] stringArray = string.split("\\s+");
            ArrayList arrayList = new ArrayList();
            for (String string2 : stringArray) {
                arrayList.add(c03354_aMp.parse(string2, n04384_a));
            }
            return arrayList;
        };
    }

    public static <V> C03354_aMp<Set<V>> b(C03354_aMp<V> c03354_aMp) {
        return (string, n04384_a) -> new HashSet(C03355_aMq.a(c03354_aMp).parse(string, n04384_a));
    }

    public static C03354_aMp<C02474_WK> na(String string) {
        return (string2, n04384_a) -> C03341_aMc.ak(string, string2);
    }

    public static <K, V> C03354_aMp<Map<K, V>> b(C03354_aMp<K> c03354_aMp, C03354_aMp<V> c03354_aMp2) {
        return (string, n04384_a) -> {
            Map<String, String> map = n04384_a.getProperties();
            HashMap hashMap = new HashMap();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String string2 = entry.getKey();
                if (!string2.startsWith(string)) continue;
                hashMap.put(c03354_aMp.parse(string2.substring(string.length()), n04384_a), c03354_aMp2.parse(entry.getValue(), n04384_a));
            }
            return hashMap;
        };
    }

    public static <V> C03354_aMp<Map<String, V>> c(C03354_aMp<V> c03354_aMp) {
        return C03355_aMq.b(cQs, c03354_aMp);
    }

    public static <V> C03354_aMp<V> a(C03354_aMp<V> c03354_aMp, Function<V, V> function) {
        return (string, n04384_a) -> {
            Object t = c03354_aMp.parse(string, n04384_a);
            return function.apply(t);
        };
    }
}

