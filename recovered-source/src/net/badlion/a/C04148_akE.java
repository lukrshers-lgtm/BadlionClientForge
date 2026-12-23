/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C04145_akB;

public class C04148_akE {
    private final C04145_akB btk;
    private final String btl;
    private final String value;

    public C04148_akE(C04145_akB c04145_akB) {
        this(c04145_akB, "\u24ff", "0");
    }

    public C04148_akE(C04145_akB c04145_akB, String string, String string2) {
        this.btk = c04145_akB;
        this.btl = string;
        this.value = string2;
    }

    public String getLevel() {
        return this.btl;
    }

    public C04145_akB aJE() {
        return this.btk;
    }

    public String getValue() {
        return this.value;
    }
}

