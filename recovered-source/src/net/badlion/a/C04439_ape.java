/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.LinkedList;
import java.util.List;
import net.badlion.a.C04440_apf;

public class C04439_ape {
    private final String title;
    private final List<String> dH = new LinkedList<String>();
    private List<C04440_apf> aaB = new LinkedList<C04440_apf>();

    public C04439_ape(String string) {
        this.title = string;
    }

    public void iy(String string) {
        this.dH.add(string);
    }

    public void a(C04440_apf c04440_apf) {
        this.aaB.add(c04440_apf);
    }

    public int size() {
        return this.dH.size() + 1;
    }

    public String getTitle() {
        return this.title;
    }

    public List<String> aSz() {
        return this.dH;
    }

    public List<C04440_apf> aMi() {
        return this.aaB;
    }

    public void ao(List<C04440_apf> list) {
        this.aaB = list;
    }
}

