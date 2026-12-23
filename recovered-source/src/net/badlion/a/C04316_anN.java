/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import net.badlion.a.C04115_ajY;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class C04316_anN {
    @Nullable
    private final C04115_ajY bCh;
    private final boolean bCi;

    private C04316_anN(@Nullable C04115_ajY c04115_ajY, boolean bl) {
        this.bCh = c04115_ajY;
        this.bCi = bl;
    }

    public static C04316_anN a(@NotNull C04115_ajY c04115_ajY) {
        return new C04316_anN(c04115_ajY, false);
    }

    public static C04316_anN aQr() {
        return new C04316_anN(null, true);
    }

    public static C04316_anN aQs() {
        return new C04316_anN(null, false);
    }

    public static C04316_anN ie(String string) {
        if (string.equals("ALL")) {
            return C04316_anN.aQr();
        }
        return C04316_anN.a(C04115_ajY.valueOf(string));
    }

    public boolean b(C04115_ajY c04115_ajY) {
        return this.bCi || this.bCh != null;
    }

    public boolean c(C04115_ajY c04115_ajY) {
        return this.bCi || this.bCh == c04115_ajY;
    }
}

