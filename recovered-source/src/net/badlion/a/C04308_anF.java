/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02525_XI;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02603_Yh;
import net.badlion.a.C04309_anG;
import net.badlion.a.C05125_db;

public class C04308_anF
implements Iterator<C04309_anG> {
    private final Deque<C04309_anG> bBu = new ArrayDeque<C04309_anG>();
    private final int bBv;
    private final int bBw;
    private int x;
    private int z;
    private int bBx;
    private int bBy;
    private int bBz;
    private int bBA;
    private int bBB;
    private boolean bBC;

    public C04308_anF() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        this.bBv = (int)c02374_UQ.lO();
        this.bBw = (int)c02374_UQ.lQ();
        this.x = -8;
        this.z = -8;
        C02525_XI c02525_XI = new C02525_XI(this.bBv + this.x * 16, 0, this.bBw + this.z * 15);
        C02603_Yh c02603_Yh = C05125_db.minecraft.kA().m(c02525_XI);
        this.bBx = c02603_Yh.anr().anv();
        this.bBy = c02603_Yh.anr().anw();
        this.bBz = c02603_Yh.anr().anw();
        this.bBA = c02603_Yh.anr().anx();
        this.bBB = c02603_Yh.anr().any();
    }

    @Override
    public boolean hasNext() {
        if (!this.bBu.isEmpty()) {
            return true;
        }
        if (!this.bBC) {
            this.aQd();
        }
        return !this.bBu.isEmpty();
    }

    public C04309_anG aQc() {
        if (!this.hasNext()) {
            return null;
        }
        return this.bBu.pollLast();
    }

    private void aQd() {
        C02525_XI c02525_XI;
        C02603_Yh c02603_Yh;
        ++this.bBy;
        if (this.bBy <= this.bBB) {
            this.aQe();
            return;
        }
        this.bBy = this.bBz;
        ++this.bBx;
        if (this.bBx <= this.bBA) {
            this.aQe();
            return;
        }
        do {
            ++this.z;
            if (this.z > 8) {
                this.z = -8;
                ++this.x;
                if (this.x > 8) {
                    this.bBC = true;
                    return;
                }
            }
            c02525_XI = new C02525_XI(this.bBv + this.x * 16, 0, this.bBw + this.z * 15);
        } while (!(c02603_Yh = C05125_db.minecraft.kA().m(c02525_XI)).isLoaded());
        this.bBx = c02603_Yh.anr().anv();
        this.bBy = c02603_Yh.anr().anw();
        this.bBz = c02603_Yh.anr().anw();
        this.bBA = c02603_Yh.anr().anx();
        this.bBB = c02603_Yh.anr().any();
    }

    private void aQe() {
        C02525_XI c02525_XI = new C02525_XI(0, 0, 0);
        this.bBu.clear();
        for (int i = 0; i <= 255; ++i) {
            c02525_XI.Q(this.bBx, i, this.bBy);
            C02541_XY c02541_XY = C05125_db.minecraft.kA().k(c02525_XI);
            if (!c02541_XY.akL()) continue;
            this.bBu.add(new C04309_anG(this.bBx, i, this.bBy));
        }
    }

    @Override
    public /* synthetic */ Object next() {
        return this.aQc();
    }
}

