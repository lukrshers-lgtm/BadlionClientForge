/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Comparator;
import java.util.Map;
import net.badlion.a.C03773_adA;
import net.badlion.a.C03824_adz;

class C03775_adC
implements Comparator<Map.Entry<String, C03824_adz>> {
    final /* synthetic */ C03773_adA aWN;

    C03775_adC(C03773_adA c03773_adA) {
        this.aWN = c03773_adA;
    }

    @Override
    public int compare(Map.Entry<String, C03824_adz> entry, Map.Entry<String, C03824_adz> entry2) {
        return entry2.getValue().b(entry.getValue());
    }
}

