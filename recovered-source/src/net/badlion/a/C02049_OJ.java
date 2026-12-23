/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C02475_WL;

public class C02049_OJ {
    private final File file;
    private final List<C02049_OJ> ajs = new ArrayList<C02049_OJ>();
    private final List<C02475_WL> aDZ = new ArrayList<C02475_WL>();

    public C02049_OJ(File file) {
        this.file = file;
    }

    public synchronized C02049_OJ i(File file) {
        C02049_OJ c02049_OJ = new C02049_OJ(file);
        this.ajs.add(c02049_OJ);
        return c02049_OJ;
    }

    public synchronized void b(C02475_WL c02475_WL) {
        this.aDZ.add(c02475_WL);
    }

    public File getFile() {
        return this.file;
    }

    public C02049_OJ j(File file) {
        if (this.file.getName().equals(file.getName())) {
            return this;
        }
        for (C02049_OJ c02049_OJ : this.ajs) {
            C02049_OJ c02049_OJ2 = c02049_OJ.j(file);
            if (c02049_OJ2 == null) continue;
            return c02049_OJ2;
        }
        return null;
    }

    public List<C02049_OJ> FP() {
        return this.ajs;
    }

    public List<C02475_WL> RB() {
        return this.aDZ;
    }
}

