/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.LinkedList;
import java.util.List;
import net.badlion.a.C04439_ape;

public class C04440_apf {
    private final C04439_ape bEU;
    private final List<String> dH = new LinkedList<String>();

    public C04440_apf(C04439_ape c04439_ape) {
        this.bEU = c04439_ape;
    }

    public void iy(String string) {
        this.dH.add(string);
    }

    public int size() {
        return this.dH.size();
    }

    public C04439_ape aSA() {
        return this.bEU;
    }

    public List<String> aSz() {
        return this.dH;
    }
}

