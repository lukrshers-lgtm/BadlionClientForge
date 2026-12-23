/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import net.badlion.a.C04852_axT;
import net.badlion.a.C04927_ayp;
import net.badlion.a.C04932_ayu;
import net.badlion.clientcommon.util.Pair;

public abstract class C04926_ayo {
    private static final Pair<String, Class<C04926_ayo>>[] cnz = new Pair[]{Pair.of("BLC", C04927_ayp.class), Pair.of("CSV", C04932_ayu.class)};
    protected final Collection<C04852_axT> cnA;

    public static Pair<String, Class<C04926_ayo>>[] bmM() {
        return cnz;
    }

    public C04926_ayo(Collection<C04852_axT> collection) {
        this.cnA = collection;
    }

    public abstract String bmN();
}

