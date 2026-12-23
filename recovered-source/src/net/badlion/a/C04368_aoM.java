/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import java.util.List;

final class C04368_aoM
implements Function<List<String>, Boolean> {
    C04368_aoM() {
    }

    public Boolean an(List<String> list) {
        String string = list.get(list.size() - 1);
        return string.contains("HELMET") || string.contains("CHESTPLATE") || string.contains("LEGGINGS") || string.contains("BOOTS");
    }

    public /* synthetic */ Object apply(Object object) {
        return this.an((List)object);
    }
}

