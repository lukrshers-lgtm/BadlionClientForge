/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import java.util.List;

final class C04373_aoR
implements Function<List<String>, Boolean> {
    C04373_aoR() {
    }

    public Boolean an(List<String> list) {
        String string = list.get(list.size() - 1);
        return string.contains("REFORGE STONE");
    }

    public /* synthetic */ Object apply(Object object) {
        return this.an((List)object);
    }
}

