/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02118_PZ;
import net.badlion.a.C02172_Qa;
import net.badlion.a.C02399_Up;

public class C02117_PY {
    private final C02172_Qa aHd;
    private int width;
    private int height;
    private int id = -1;
    private C02399_Up aHe;
    private boolean disabled;

    public C02117_PY(C02172_Qa c02172_Qa, int n, int n2) {
        this.aHd = c02172_Qa;
        this.width = n;
        this.height = n2;
    }

    public C02172_Qa Tv() {
        return this.aHd;
    }

    public int getWidth() {
        return this.width;
    }

    protected void setWidth(int n) {
        this.width = n;
    }

    public int getHeight() {
        return this.height;
    }

    protected void setHeight(int n) {
        this.height = n;
    }

    public int getId() {
        if (this.id == -1) {
            throw new UnsupportedOperationException("Element is not set up yet!");
        }
        return this.id;
    }

    void cz(int n) {
        this.id = n;
    }

    public C02399_Up Tw() {
        return this.aHe;
    }

    public void b(C02399_Up c02399_Up) {
        this.aHe = c02399_Up;
    }

    public void b(boolean bl, String[] stringArray) {
        this.b(new C02118_PZ(this, bl, stringArray));
    }

    public boolean Tx() {
        return this.disabled;
    }

    public void setDisabled(boolean bl) {
        this.disabled = bl;
    }
}

