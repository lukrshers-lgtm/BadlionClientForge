/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import net.badlion.a.C02746_aBQ;
import org.jetbrains.annotations.NotNull;

public class C03790_adR
implements Comparable<C03790_adR> {
    @C02746_aBQ
    private final String version;

    public C03790_adR(String string) {
        if (string == null) {
            throw new IllegalArgumentException("Version can not be null");
        }
        if (!string.matches("[0-9]+(\\.[0-9]+)*")) {
            throw new IllegalArgumentException("Invalid version format");
        }
        this.version = string;
    }

    public final String get() {
        return this.version;
    }

    public int d(@NotNull C03790_adR c03790_adR) {
        String[] stringArray = this.get().split("\\.");
        String[] stringArray2 = c03790_adR.get().split("\\.");
        int n = Math.max(stringArray.length, stringArray2.length);
        for (int i = 0; i < n; ++i) {
            int n2;
            int n3 = i < stringArray.length ? Integer.parseInt(stringArray[i]) : 0;
            int n4 = n2 = i < stringArray2.length ? Integer.parseInt(stringArray2[i]) : 0;
            if (n3 < n2) {
                return -1;
            }
            if (n3 <= n2) continue;
            return 1;
        }
        return 0;
    }

    public boolean equals(Object object) {
        return this == object || object != null && this.getClass() == object.getClass() && this.d((C03790_adR)object) == 0;
    }

    public String toString() {
        return this.get();
    }

    @Override
    public /* synthetic */ int compareTo(@NotNull Object object) {
        return this.d((C03790_adR)object);
    }
}

