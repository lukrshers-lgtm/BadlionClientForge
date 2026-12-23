/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01980_Mu;
import net.badlion.a.C02016_Nd;
import net.badlion.a.C02143_Py;
import net.badlion.a.C05125_db;

public abstract class C01979_Mt {
    final C02016_Nd awz;
    final C02143_Py awA;
    private boolean awB = false;
    private boolean Sb = false;

    protected C01979_Mt() {
        int n = C05125_db.minecraft.UI();
        int n2 = C05125_db.minecraft.UJ();
        this.awz = C05125_db.jm.ax(n, n2);
        this.awA = new C02143_Py();
        C01980_Mu.awC.a(this);
    }

    public boolean NY() {
        if (!C01980_Mu.awC.isEnabled() || this.da()) {
            this.awB = false;
            this.Sb = false;
            return true;
        }
        this.Sb = true;
        if (!this.awB) {
            this.bind();
            return true;
        }
        return false;
    }

    public void endSection() {
        if (this.Sb && !this.awB) {
            this.My();
        }
        if (this.Sb) {
            this.render();
        }
    }

    public void bind() {
        C05125_db.jm.a(this.awz, false);
        C05125_db.iW.z(0.0f, 0.0f, 0.0f, 0.0f);
        C05125_db.iW.clear(16640);
        C05125_db.minecraft.Vb().adL();
    }

    public void My() {
        C05125_db.jm.dl(false);
    }

    public void resize(int n, int n2) {
        this.awz.as(n, n2);
        this.awB = false;
    }

    public void cleanUp() {
        C01980_Mu.awC.b(this);
        C05125_db.jm.c(this.awz);
    }

    public void render() {
        C05125_db.iW.aea();
        C02143_Py c02143_Py = C01980_Mu.awC.NZ();
        int n = this.awz.cd(0).getId();
        int n2 = this.awz.cd(1).getId();
        c02143_Py.render(n, n2);
        this.awB = true;
    }

    protected abstract boolean da();
}

