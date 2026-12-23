/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import net.badlion.a.C03341_aMc$N04384_a;
import net.badlion.a.C03345_aMg;
import net.badlion.a.C03354_aMp;

final class C03346_aMh
implements C03354_aMp<C03345_aMg> {
    C03346_aMh() {
    }

    public C03345_aMg k(String string, C03341_aMc$N04384_a c03341_aMc$N04384_a) {
        String string2;
        String[] stringArray = string.split(":");
        int n = -1;
        if (stringArray.length == 1) {
            string2 = "minecraft:" + stringArray[0];
        } else if (stringArray[1].contains("=")) {
            string2 = "minecraft:" + stringArray[0];
            n = 1;
        } else {
            string2 = stringArray[0] + ":" + stringArray[1];
            n = 2;
        }
        HashMap<String, Set<String>> hashMap = null;
        if (n != -1) {
            hashMap = new HashMap<String, Set<String>>();
            for (int i = n; i < stringArray.length; ++i) {
                String[] stringArray2 = stringArray[i].split("=");
                if (stringArray2.length == 1) continue;
                String string3 = stringArray2[0];
                String string4 = stringArray2[1];
                HashSet<String> hashSet = new HashSet<String>(Arrays.asList(string4.split(",")));
                hashMap.put(string3, hashSet);
            }
        }
        return new C03345_aMg(string2, hashMap);
    }

    @Override
    public /* synthetic */ Object parse(String string, C03341_aMc$N04384_a c03341_aMc$N04384_a) {
        return this.k(string, c03341_aMc$N04384_a);
    }
}

