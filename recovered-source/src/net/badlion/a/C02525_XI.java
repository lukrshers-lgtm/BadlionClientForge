/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 *  org.joml.Vector3i
 */
package net.badlion.a;

import net.badlion.a.C02526_XJ;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02567_Xy;
import net.badlion.a.C05125_db;
import net.badlion.a.RenderDirection;
import org.joml.Vector3d;
import org.joml.Vector3i;

public class C02525_XI
implements C02567_Xy {
    private int x;
    private int y;
    private int z;

    public C02525_XI() {
        this.x = 0;
        this.y = 0;
        this.z = 0;
    }

    public C02525_XI(int n, int n2, int n3) {
        this.x = n;
        this.y = n2;
        this.z = n3;
    }

    public C02525_XI(C02554_Xl c02554_Xl) {
        this.x = c02554_Xl.getX();
        this.y = c02554_Xl.getY();
        this.z = c02554_Xl.getZ();
    }

    @Override
    public int getX() {
        return this.x;
    }

    @Override
    public int getY() {
        return this.y;
    }

    @Override
    public int getZ() {
        return this.z;
    }

    public C02525_XI P(int n, int n2, int n3) {
        return new C02525_XI(this.x + n, this.y + n2, this.z + n3);
    }

    public C02525_XI Q(int n, int n2, int n3) {
        this.x = n;
        this.y = n2;
        this.z = n3;
        return this;
    }

    public C02525_XI dW(int n) {
        this.x = n;
        return this;
    }

    public C02525_XI dX(int n) {
        this.y = n;
        return this;
    }

    public C02525_XI dY(int n) {
        this.z = n;
        return this;
    }

    public Vector3d akh() {
        return new Vector3d((double)this.x, (double)this.y, (double)this.z);
    }

    public Vector3d a(Vector3d vector3d) {
        return vector3d.set((double)this.x, (double)this.y, (double)this.z);
    }

    @Override
    public Object ajm() {
        return C05125_db.minecraft.Vs().T(this.x, this.y, this.z).ajm();
    }

    @Override
    public int ajn() {
        return (this.getY() + this.getZ() * 31) * 31 + this.getX();
    }

    @Override
    public C02554_Xl a(RenderDirection renderDirection, int n) {
        Vector3i vector3i = renderDirection.getVector();
        int n2 = this.x + vector3i.x() * n;
        int n3 = this.y + vector3i.y() * n;
        int n4 = this.z + vector3i.z() * n;
        return new C02525_XI(n2, n3, n4);
    }

    public void a(int n, int n2, int n3, RenderDirection renderDirection) {
        Vector3i vector3i = renderDirection.getVector();
        this.x = n + vector3i.x();
        this.y = n2 + vector3i.y();
        this.z = n3 + vector3i.z();
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        C02525_XI c02525_XI = (C02525_XI)object;
        return this.x == c02525_XI.x && this.y == c02525_XI.y && this.z == c02525_XI.z;
    }

    public int hashCode() {
        return this.ajn();
    }

    public static Iterable<C02525_XI> b(C02554_Xl c02554_Xl, C02554_Xl c02554_Xl2) {
        int n = Math.min(c02554_Xl.getX(), c02554_Xl2.getX());
        int n2 = Math.min(c02554_Xl.getY(), c02554_Xl2.getY());
        int n3 = Math.min(c02554_Xl.getZ(), c02554_Xl2.getZ());
        int n4 = Math.max(c02554_Xl.getX(), c02554_Xl2.getX());
        int n5 = Math.max(c02554_Xl.getY(), c02554_Xl2.getY());
        int n6 = Math.max(c02554_Xl.getZ(), c02554_Xl2.getZ());
        return new C02526_XJ(n, n2, n3, n4, n5, n6);
    }

    @Override
    public /* synthetic */ C02567_Xy dQ(int n) {
        return this.dY(n);
    }

    @Override
    public /* synthetic */ C02567_Xy dP(int n) {
        return this.dX(n);
    }

    @Override
    public /* synthetic */ C02567_Xy dO(int n) {
        return this.dW(n);
    }

    @Override
    public /* synthetic */ C02567_Xy N(int n, int n2, int n3) {
        return this.Q(n, n2, n3);
    }

    @Override
    public /* synthetic */ C02554_Xl M(int n, int n2, int n3) {
        return this.P(n, n2, n3);
    }
}

