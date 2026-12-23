/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C02475_WL;

public class C01720_Hz {
    private final List<C01720_Hz> ajs = new ArrayList<C01720_Hz>();
    private final List<C02475_WL> ajt = new ArrayList<C02475_WL>();
    private final File file;
    private boolean sz;

    public C01720_Hz(File file) {
        this.file = file;
    }

    public boolean isOpen() {
        return this.sz;
    }

    public void bX(boolean bl) {
        this.sz = bl;
    }

    public File getFile() {
        return this.file;
    }

    public boolean equals(Object object) {
        return object instanceof C01720_Hz && ((C01720_Hz)object).getFile().equals(this.getFile());
    }

    public int hashCode() {
        return this.getFile().hashCode();
    }

    public List<C01720_Hz> FP() {
        return this.ajs;
    }

    public List<C02475_WL> FQ() {
        return this.ajt;
    }
}

