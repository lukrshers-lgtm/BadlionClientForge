/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.util.Arrays;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C05125_db;
import org.jetbrains.annotations.NotNull;

public final class C02450_Vn {
    public static final C02444_Vh aLm = C05125_db.minecraft.UX().aaE();

    private C02450_Vn() {
        throw new IllegalStateException();
    }

    @NotNull
    public static C02444_Vh[] cT(int n) {
        Object[] objectArray = new C02444_Vh[n];
        Arrays.fill(objectArray, aLm);
        return objectArray;
    }
}

