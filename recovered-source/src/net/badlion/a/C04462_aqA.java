/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import net.badlion.a.C04495_aqh;
import net.badlion.a.C04496_aqi;
import net.badlion.a.C04513_aqz;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07027_cb;
import org.lwjgl.opengl.GL11;

public class C04462_aqA
extends C04496_aqi {
    private static final C04513_aqz bOM = new C04513_aqz(-5000, -5000, 0, 0);

    public C04462_aqA(C04495_aqh c04495_aqh) {
        super(c04495_aqh);
    }

    public void w(int n, int n2, int n3, int n4) {
        if (this.aWe().bNX == null) {
            this.x(n, n2, n3, n4);
            return;
        }
        C04513_aqz c04513_aqz = this.aWe().bNX;
        this.aWe().bNX = c04513_aqz.a(new C04513_aqz(n, n2, n3, n4));
        if (this.aWe().bNX.w < 0 || this.aWe().bNX.h < 0) {
            this.aWe().bNX = bOM;
        }
        this.aWG();
    }

    public void x(int n, int n2, int n3, int n4) {
        this.aWe().bNX = new C04513_aqz(n, n2, n3, n4);
        this.aWG();
    }

    private void aWG() {
        if (this.aWj().aWC() > 0 || this.aWe().bNX == null) {
            GL11.glDisable((int)3089);
            return;
        }
        C04513_aqz c04513_aqz = this.aWe().bNX;
        GL11.glEnable((int)3089);
        GL11.glScissor((int)((int)((double)(c04513_aqz.x * C07027_cb.bCU()) * this.aWe().bOb)), (int)((int)(((double)C05125_db.minecraft.UJ() / ((double)C07027_cb.bCU() * this.aWe().bOc) - (double)c04513_aqz.y - (double)c04513_aqz.h) * (double)C07027_cb.bCU() * this.aWe().bOc)), (int)((int)((double)(c04513_aqz.w * C07027_cb.bCU()) * this.aWe().bOb)), (int)((int)((double)(c04513_aqz.h * C07027_cb.bCU()) * this.aWe().bOc)));
    }

    public void update() {
        this.aWG();
    }

    public boolean by(int n, int n2) {
        if (this.aWe().bNX == null) {
            return true;
        }
        return this.aWe().bNX.contains(n, n2);
    }

    public boolean G(int n, int n2, int n3, int n4) {
        if (!this.aWe().bOa) {
            return false;
        }
        int n5 = 0;
        int n6 = 0;
        int n7 = (int)((double)C05125_db.minecraft.UI() / ((double)C07027_cb.bCU() * this.aWe().bOb));
        int n8 = (int)((double)C05125_db.minecraft.UJ() / ((double)C07027_cb.bCU() * this.aWe().bOc));
        if (this.aWe().bNX != null) {
            n5 = this.aWe().bNX.x;
            n6 = this.aWe().bNX.y;
            n7 = this.aWe().bNX.w;
            n8 = this.aWe().bNX.h;
        }
        return n + n3 < n5 || n2 + n4 < n6 || n > n5 + n7 || n2 > n6 + n8;
    }
}

