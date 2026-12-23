/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.C05152_eB;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;

public class C05151_eA {
    private static final Comparator<C05152_eB> pE = Comparator.comparingInt(c05152_eB -> c05152_eB.index);
    public String name;
    public String action = "";
    public final Map<String, C05152_eB> pF = new HashMap<String, C05152_eB>();
    public final List<C05152_eB> pG = new ArrayList<C05152_eB>();
    public Matrix4f[] pH;
    public boolean enabled = false;
    private boolean initialized;

    public C05151_eA(String string) {
        this.name = string;
    }

    public void b(C05152_eB c05152_eB) {
        this.pF.put(c05152_eB.name, c05152_eB);
        this.pG.add(c05152_eB);
    }

    public void kf() {
        if (!this.initialized) {
            for (C05152_eB c05152_eB : this.pF.values()) {
                if (!c05152_eB.pI.isEmpty()) {
                    c05152_eB.pJ = this.pF.get(c05152_eB.pI);
                    c05152_eB.pP.set((Matrix4fc)c05152_eB.pJ.pN).invert().mul((Matrix4fc)c05152_eB.pN);
                    continue;
                }
                c05152_eB.pP.set((Matrix4fc)c05152_eB.pN);
            }
            this.pG.sort(pE);
            this.pH = new Matrix4f[this.pG.size()];
            this.initialized = true;
        }
    }

    public void kg() {
        for (C05152_eB c05152_eB : this.pG) {
            this.pH[c05152_eB.index] = c05152_eB.kh();
        }
    }
}

