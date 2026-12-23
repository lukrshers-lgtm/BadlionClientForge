/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

final class C03320_aMH
implements Function<Map<Integer, Set<String>>, Map<Integer, Set<String>>> {
    C03320_aMH() {
    }

    public Map<Integer, Set<String>> apply(Map<Integer, Set<String>> map) {
        for (Integer n : map.keySet()) {
            Set<String> set = map.get(n);
            HashSet<String> hashSet = new HashSet<String>();
            for (String string : set) {
                StringBuilder stringBuilder = new StringBuilder();
                for (char c : string.toCharArray()) {
                    if (stringBuilder.length() != 0 && Character.isUpperCase(c)) {
                        stringBuilder.append("_");
                    }
                    stringBuilder.append(Character.toLowerCase(c));
                }
                hashSet.add(stringBuilder.toString());
            }
            map.put(n, hashSet);
        }
        return map;
    }
}

