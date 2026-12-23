/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import java.util.Comparator;
import java.util.Map;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06541_as;

class C06542_at
implements Comparator<Map.Entry<Integer, Integer>> {
    final /* synthetic */ C06541_as bLw;

    C06542_at(C06541_as c06541_as) {
        this.bLw = c06541_as;
    }

    @Override
    public int compare(Map.Entry<Integer, Integer> entry, Map.Entry<Integer, Integer> entry2) {
        if (entry.getValue() > entry2.getValue()) {
            return 1;
        }
        if (entry.getValue() < entry2.getValue()) {
            return -1;
        }
        return 0;
    }
}

