/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C03185_aJf;
import net.badlion.a.C03188_aJi;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06943_ac;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class C03183_aJd {
    private final C03188_aJi cBH;

    public C03183_aJd(C03188_aJi c03188_aJi) {
        this.cBH = c03188_aJi;
    }

    public <I> void b(Class<I> clazz, C06943_ac<I> c06943_ac) {
        C05125_db.getInstance().fj().a(this.cBH, this.D(clazz), clazz, c06943_ac);
    }

    public <O, I> String a(O o, Class<I> clazz, C06943_ac<I> c06943_ac) {
        return C05125_db.getInstance().fj().a(this.cBH, this.D(o.getClass()), o, clazz, c06943_ac);
    }

    public <O> String a(@NotNull O o, @Nullable Runnable runnable) {
        return C05125_db.getInstance().fj().a(this.cBH, this.D(o.getClass()), o, runnable);
    }

    public <O> void L(@NotNull O o) {
        this.a(o, null);
    }

    private String D(Class<?> clazz) {
        C03185_aJf c03185_aJf = clazz.getAnnotation(C03185_aJf.class);
        if (c03185_aJf == null) {
            throw new IllegalStateException(clazz.getName() + " doesn't have a @StreamsMessageType annotation!");
        }
        return c03185_aJf.value();
    }
}

