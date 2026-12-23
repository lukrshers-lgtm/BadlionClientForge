/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 */
package net.badlion.a;

import net.badlion.a.C02366_UI;
import net.badlion.a.C02685_aAI;
import net.badlion.a.C02726_aAx;
import org.joml.Matrix4f;

public class C02762_aBg {
    private final C02366_UI aCO;
    private final C02685_aAI crm;
    private final C02726_aAx cqu;
    private final int aCp;
    private final Matrix4f crn;

    public C02762_aBg(C02366_UI c02366_UI, C02685_aAI c02685_aAI, C02726_aAx c02726_aAx, int n) {
        this.aCO = c02366_UI;
        this.crm = c02685_aAI;
        this.cqu = c02726_aAx;
        this.aCp = n;
        this.crn = new Matrix4f();
    }

    public C02366_UI Rc() {
        return this.aCO;
    }

    public C02685_aAI bpG() {
        return this.crm;
    }

    public C02726_aAx bpj() {
        return this.cqu;
    }

    public int bpH() {
        return this.aCp;
    }

    public Matrix4f bpI() {
        return this.crn;
    }
}

