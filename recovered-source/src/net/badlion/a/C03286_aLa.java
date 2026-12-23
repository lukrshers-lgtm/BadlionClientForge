/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.Nullable;

public class C03286_aLa {
    private final List<N04327_a> cNn = new ArrayList<N04327_a>();

    public void c(Object object, @Nullable Object object2) {
        this.cNn.add(new N04327_a(object, object2, false));
    }

    public void W(Object object) {
        this.cNn.add(new N04327_a(object, null, true));
    }

    public List<N04327_a> bFx() {
        return this.cNn;
    }

    public void clear() {
        this.cNn.clear();
    }

    public static class N04327_a {
        public final Object cNo;
        public final Object cNp;
        public final boolean cNq;

        public N04327_a(Object object, Object object2, boolean bl) {
            this.cNo = object;
            this.cNp = object2;
            this.cNq = bl;
        }
    }
}

