/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01809_Ji;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05263_gG;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05269_gM;
import net.badlion.clientcommon.util.C06956_ap;
import net.badlion.clientcommon.util.C07028_cc;

public class C01663_Gv<T extends C01663_Gv<?>>
extends C01325_Ab<T> {
    private float aie;
    private float afS;
    private final float aif;
    private long tL;
    private final List<String> images = new LinkedList<String>();
    private final List<Runnable> aig = new LinkedList<Runnable>();

    public C01663_Gv(float f2) {
        this.a(C01856_Kc.RENDER, C01856_Kc.MOUSE_CLICK, C01856_Kc.CURSOR_TYPE);
        this.aif = f2;
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        float f2;
        String string;
        super.a(c01739_IR);
        this.Fc();
        if (this.images.isEmpty()) {
            return;
        }
        int n = (int)Math.floor(this.afS);
        int n2 = (int)Math.ceil(this.afS);
        float f3 = (float)n - this.afS;
        float f4 = (float)n2 - this.afS;
        n2 %= this.images.size();
        C07028_cc.V((int)this.x, (int)this.y, (int)this.width, (int)this.height);
        C05269_gM<?> c05269_gM = this.nv();
        C01809_Ji c01809_Ji = c05269_gM.oe();
        if (this.images.size() > (n %= this.images.size())) {
            string = this.images.get(n);
            f2 = f3 * this.width;
            if (C05125_db.jl.lZ(string)) {
                C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                if (c01809_Ji == null || !c01809_Ji.IA()) {
                    C05265_gI.a(this.x + f2, this.y, this.width, this.height, string);
                } else {
                    C05265_gI.a(this.x + f2, this.y, this.width, this.height, c01809_Ji.IG(), c01809_Ji.II(), c01809_Ji.IH(), c01809_Ji.IJ(), new C02797_aCO(), true, string);
                }
            }
        }
        if (this.images.size() > n2) {
            string = this.images.get(n2);
            f2 = f4 * this.width;
            if (C05125_db.jl.lZ(string)) {
                C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                if (c01809_Ji == null || !c01809_Ji.IA()) {
                    C05265_gI.a(this.x + f2, this.y, this.width, this.height, string);
                } else {
                    C05265_gI.a(this.x + f2, this.y, this.width, this.height, c01809_Ji.IG(), c01809_Ji.II(), c01809_Ji.IH(), c01809_Ji.IJ(), new C02797_aCO(), true, string);
                }
            }
        }
        C07028_cc.bCZ();
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        float f2;
        Runnable runnable;
        int n4 = (int)(this.afS / (float)this.aig.size());
        int n5 = (int)(this.afS - (float)(n4 * this.aig.size()));
        int n6 = (int)Math.floor(n5);
        int n7 = (int)Math.ceil(n5);
        float f3 = n6 - n5;
        float f4 = n7 - n5;
        if (this.aig.size() > n6 && (runnable = this.aig.get(n6)) != null && C06956_ap.b(n, n2, (double)(this.x + (f2 = f3 * this.width)), this.y, (double)this.width, this.height)) {
            runnable.run();
            return true;
        }
        if (this.aig.size() > n7 && (runnable = this.aig.get(n7)) != null && C06956_ap.b(n, n2, (double)(this.x + (f2 = f4 * this.width)), this.y, (double)this.width, this.height)) {
            runnable.run();
            return true;
        }
        return false;
    }

    @Override
    public C05263_gG.N06624_a B(int n, int n2) {
        if (this.H(n, n2)) {
            return C05263_gG.N06624_a.HAND;
        }
        return super.B(n, n2);
    }

    private void Fc() {
        long l = System.nanoTime();
        float f2 = (float)(l - this.tL) / 1000000.0f;
        this.tL = l;
        this.afS = Math.abs(this.afS - this.aie) < 1.0E-6f ? this.aie : (this.afS += (this.aie - this.afS) / Math.max(1.0f, this.aif / f2));
    }

    public void aI(float f2) {
        this.aie = f2;
    }

    public void cw(String string) {
        this.a(string, null);
    }

    public void a(String string, Runnable runnable) {
        this.images.add(string);
        this.aig.add(runnable);
    }

    public void p(Collection<String> collection) {
        this.b(collection, null);
    }

    public void b(Collection<String> collection, Collection<Runnable> collection2) {
        if (collection2 != null) {
            if (collection.size() != collection2.size()) {
                throw new IllegalArgumentException("Both collections must be the same size!");
            }
            this.aig.addAll(collection2);
        } else {
            for (int i = 0; i < collection.size(); ++i) {
                this.aig.add(null);
            }
        }
        this.images.addAll(collection);
    }

    public void f(BufferedImage bufferedImage) {
        this.a(bufferedImage, null);
    }

    public void a(BufferedImage bufferedImage, Runnable runnable) {
        String string = C05125_db.jl.bAc();
        C05125_db.jl.e(string, bufferedImage);
        this.a(string, runnable);
    }

    public float Ar() {
        return this.afS;
    }

    public float Fd() {
        return this.aie;
    }

    public List<String> Fe() {
        return this.images;
    }

    public void reset() {
        this.images.clear();
        this.aig.clear();
    }
}

