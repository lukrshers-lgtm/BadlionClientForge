/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;
import net.badlion.a.C04304_anB;

public class C04306_anD
implements C04304_anB<C04306_anD> {
    private final int x;
    private final int y;
    private final int z;
    private final List<C04306_anD> bBt = new ArrayList<C04306_anD>();

    public C04306_anD(int n, int n2, int n3) {
        this.x = n;
        this.y = n2;
        this.z = n3;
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

    @Override
    public Stream<C04306_anD> aPZ() {
        return this.bBt.stream();
    }

    public void a(C04306_anD c04306_anD) {
        this.bBt.add(c04306_anD);
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        C04306_anD c04306_anD = (C04306_anD)object;
        return this.x == c04306_anD.x && this.y == c04306_anD.y && this.z == c04306_anD.z;
    }

    public int hashCode() {
        return Objects.hash(this.x, this.y, this.z);
    }

    public void a(DataOutputStream dataOutputStream) {
        dataOutputStream.writeInt(this.x);
        dataOutputStream.writeInt(this.y);
        dataOutputStream.writeInt(this.z);
    }

    public static C04306_anD f(DataInputStream dataInputStream) {
        return new C04306_anD(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readInt());
    }
}

