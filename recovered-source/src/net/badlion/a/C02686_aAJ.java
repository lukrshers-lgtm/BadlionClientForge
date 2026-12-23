/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3i
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import net.badlion.a.C02680_aAD;
import net.badlion.a.C02683_aAG;
import net.badlion.clientcommon.manager.buffer.C06412_c;
import net.badlion.clientcommon.manager.buffer.C06414_e;
import net.badlion.clientcommon.util.C06909_V;
import net.badlion.clientcommon.util.C06924_aJ;
import org.joml.Vector3i;

public class C02686_aAJ {
    private static final C06924_aJ cqY = new C06924_aJ();
    private Collection<C02683_aAG> cqZ = new ArrayList<C02683_aAG>();
    private C06414_e asw;

    public void a(C06412_c c06412_c) {
        if (this.asw == null) {
            this.bpD();
            if (cqY.getByteBuffer().position() == 0) {
                return;
            }
            cqY.flip();
            this.asw = c06412_c.b(cqY.getByteBuffer());
            cqY.clear();
        }
    }

    public C06414_e bpA() {
        return this.asw;
    }

    public void bpB() {
        this.asw = null;
    }

    protected Collection<C02683_aAG> bpC() {
        return this.cqZ;
    }

    protected void a(C02683_aAG c02683_aAG) {
        this.cqZ.add(c02683_aAG);
    }

    private void bpD() {
        for (C02683_aAG c02683_aAG : this.cqZ) {
            for (C02680_aAD c02680_aAD : C02680_aAD.SKIN_FACE_TYPES) {
                if (!c02683_aAG.d(c02680_aAD)) continue;
                this.a(c02683_aAG, c02680_aAD);
            }
        }
    }

    private void a(C02683_aAG c02683_aAG, C02680_aAD c02680_aAD) {
        Vector3i vector3i = c02680_aAD.getNormal();
        switch (c02680_aAD) {
            case UP: {
                this.f(c02683_aAG.x, c02683_aAG.y, c02683_aAG.z, c02683_aAG.cqW, vector3i.x, vector3i.y, vector3i.z);
                break;
            }
            case DOWN: {
                this.e(c02683_aAG.x, c02683_aAG.y, c02683_aAG.z, c02683_aAG.cqW, vector3i.x, vector3i.y, vector3i.z);
                break;
            }
            case NORTH: {
                this.d(c02683_aAG.x, c02683_aAG.y, c02683_aAG.z, c02683_aAG.cqW, vector3i.x, vector3i.y, vector3i.z);
                break;
            }
            case SOUTH: {
                this.c(c02683_aAG.x, c02683_aAG.y, c02683_aAG.z, c02683_aAG.cqW, vector3i.x, vector3i.y, vector3i.z);
                break;
            }
            case WEST: {
                this.a(c02683_aAG.x, c02683_aAG.y, c02683_aAG.z, c02683_aAG.cqW, vector3i.x, vector3i.y, vector3i.z);
                break;
            }
            case EAST: {
                this.b(c02683_aAG.x, c02683_aAG.y, c02683_aAG.z, c02683_aAG.cqW, vector3i.x, vector3i.y, vector3i.z);
            }
        }
    }

    private void a(float f2, float f3, float f4, int n, float f5, float f6, float f7) {
        this.F(f2, f3 + 1.0f, f4 + 1.0f).hC(n).normal(f5, f6, f7);
        this.F(f2, f3 + 1.0f, f4).hC(n).normal(f5, f6, f7);
        this.F(f2, f3, f4).hC(n).normal(f5, f6, f7);
        this.F(f2, f3, f4 + 1.0f).hC(n).normal(f5, f6, f7);
    }

    private void b(float f2, float f3, float f4, int n, float f5, float f6, float f7) {
        this.F(f2 + 1.0f, f3, f4 + 1.0f).hC(n).normal(f5, f6, f7);
        this.F(f2 + 1.0f, f3, f4).hC(n).normal(f5, f6, f7);
        this.F(f2 + 1.0f, f3 + 1.0f, f4).hC(n).normal(f5, f6, f7);
        this.F(f2 + 1.0f, f3 + 1.0f, f4 + 1.0f).hC(n).normal(f5, f6, f7);
    }

    private void c(float f2, float f3, float f4, int n, float f5, float f6, float f7) {
        this.F(f2, f3 + 1.0f, f4 + 1.0f).hC(n).normal(f5, f6, f7);
        this.F(f2, f3, f4 + 1.0f).hC(n).normal(f5, f6, f7);
        this.F(f2 + 1.0f, f3, f4 + 1.0f).hC(n).normal(f5, f6, f7);
        this.F(f2 + 1.0f, f3 + 1.0f, f4 + 1.0f).hC(n).normal(f5, f6, f7);
    }

    private void d(float f2, float f3, float f4, int n, float f5, float f6, float f7) {
        this.F(f2 + 1.0f, f3 + 1.0f, f4).hC(n).normal(f5, f6, f7);
        this.F(f2 + 1.0f, f3, f4).hC(n).normal(f5, f6, f7);
        this.F(f2, f3, f4).hC(n).normal(f5, f6, f7);
        this.F(f2, f3 + 1.0f, f4).hC(n).normal(f5, f6, f7);
    }

    private void e(float f2, float f3, float f4, int n, float f5, float f6, float f7) {
        this.F(f2 + 1.0f, f3 + 1.0f, f4 + 1.0f).hC(n).normal(f5, f6, f7);
        this.F(f2 + 1.0f, f3 + 1.0f, f4).hC(n).normal(f5, f6, f7);
        this.F(f2, f3 + 1.0f, f4).hC(n).normal(f5, f6, f7);
        this.F(f2, f3 + 1.0f, f4 + 1.0f).hC(n).normal(f5, f6, f7);
    }

    private void f(float f2, float f3, float f4, int n, float f5, float f6, float f7) {
        this.F(f2, f3, f4 + 1.0f).hC(n).normal(f5, f6, f7);
        this.F(f2, f3, f4).hC(n).normal(f5, f6, f7);
        this.F(f2 + 1.0f, f3, f4).hC(n).normal(f5, f6, f7);
        this.F(f2 + 1.0f, f3, f4 + 1.0f).hC(n).normal(f5, f6, f7);
    }

    private C02686_aAJ F(float f2, float f3, float f4) {
        cqY.ec(f2);
        cqY.ec(f3);
        cqY.ec(f4);
        return this;
    }

    private C02686_aAJ hC(int n) {
        cqY.putInt(C06909_V.aligned(n));
        return this;
    }

    private void normal(float f2, float f3, float f4) {
        int n = (byte)(f2 * 127.0f) & 0xFF;
        int n2 = (byte)(f3 * 127.0f) & 0xFF;
        int n3 = (byte)(f4 * 127.0f) & 0xFF;
        int n4 = n << 24 | n2 << 16 | n3 << 8;
        cqY.putInt(C06909_V.aligned(n4));
    }
}

