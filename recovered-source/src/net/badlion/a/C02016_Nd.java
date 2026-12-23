/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C02015_Nc;
import net.badlion.a.C02018_Nf;
import net.badlion.a.C05125_db;

public class C02016_Nd {
    private int id;
    private int width;
    private int height;
    private final List<C02015_Nc> attachments = new ArrayList<C02015_Nc>();

    C02016_Nd(int n, int n2, int n3) {
        this.id = n;
        this.width = n2;
        this.height = n3;
    }

    public int getId() {
        return this.id;
    }

    public C02015_Nc cd(int n) {
        return this.attachments.get(n);
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }

    void a(C02015_Nc c02015_Nc) {
        this.attachments.add(c02015_Nc);
    }

    public void as(int n, int n2) {
        if (this.width != n || this.height != n2) {
            C05125_db.jm.c(this);
            ArrayList<C02015_Nc> arrayList = new ArrayList<C02015_Nc>(this.attachments);
            this.Qd();
            this.id = C05125_db.jm.Qh();
            this.width = n;
            this.height = n2;
            for (C02015_Nc c02015_Nc : arrayList) {
                C05125_db.jm.a(this, c02015_Nc.PZ(), c02015_Nc.Qa(), c02015_Nc.Qc(), c02015_Nc.Qb());
            }
            C05125_db.jm.dl(false);
        }
    }

    public void Qd() {
        for (C02015_Nc c02015_Nc : this.attachments) {
            switch (c02015_Nc.PZ()) {
                case TEXTURE: {
                    C05125_db.iW.df(c02015_Nc.getId());
                    break;
                }
                case BUFFER: 
                case BUFFER_MULTI_SAMPLE: {
                    C02018_Nf.cg(c02015_Nc.getId());
                }
            }
        }
        this.attachments.clear();
    }
}

