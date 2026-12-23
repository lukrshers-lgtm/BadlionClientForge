/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import java.util.List;

final class C04370_aoO
implements Function<List<String>, Boolean> {
    C04370_aoO() {
    }

    public Boolean an(List<String> list) {
        String string = list.get(0);
        return string.contains("Pet") || string.contains("Mount") || string.contains("Morph") || string.contains("All Skills");
    }

    public /* synthetic */ Object apply(Object object) {
        return this.an((List)object);
    }
}

