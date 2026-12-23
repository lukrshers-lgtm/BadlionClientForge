/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import java.util.List;

final class C04371_aoP
implements Function<List<String>, Boolean> {
    C04371_aoP() {
    }

    public Boolean an(List<String> list) {
        String string = list.get(list.size() - 1);
        return string.contains("DUNGEON");
    }

    public /* synthetic */ Object apply(Object object) {
        return this.an((List)object);
    }
}

