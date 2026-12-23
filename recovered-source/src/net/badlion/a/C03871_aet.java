/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.BufferUtils
 */
package net.badlion.a;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.Arrays;
import org.lwjgl.BufferUtils;

public class C03871_aet {
    private static final int MAP_SIZE = 256;
    private final int[][] aYO = new int[256][];
    private IntBuffer aYP;
    private ByteBuffer aYQ;
    private int count = 0;

    public C03871_aet() {
        this(8);
    }

    public C03871_aet(int n) {
        this.aYP = BufferUtils.createIntBuffer((int)(n * 3));
        this.aYQ = BufferUtils.createByteBuffer((int)(n * 6));
    }

    public void a(DataOutputStream dataOutputStream) {
        dataOutputStream.writeInt(this.count);
        for (int i = 0; i < this.count; ++i) {
            dataOutputStream.writeInt(this.aYP.get(i * 3));
            dataOutputStream.writeInt(this.aYP.get(i * 3 + 1));
            dataOutputStream.writeInt(this.aYP.get(i * 3 + 2));
            dataOutputStream.writeByte(this.aYQ.get(i * 6));
            dataOutputStream.writeByte(this.aYQ.get(i * 6 + 1));
            dataOutputStream.writeByte(this.aYQ.get(i * 6 + 2));
            dataOutputStream.writeByte(this.aYQ.get(i * 6 + 3));
            dataOutputStream.writeByte(this.aYQ.get(i * 6 + 4));
            dataOutputStream.writeByte(this.aYQ.get(i * 6 + 5));
        }
    }

    public static C03871_aet d(DataInputStream dataInputStream) {
        int n = dataInputStream.readInt();
        C03871_aet c03871_aet = new C03871_aet(n);
        c03871_aet.count = n;
        for (int i = 0; i < n; ++i) {
            c03871_aet.a(i, dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readByte(), dataInputStream.readByte(), dataInputStream.readByte(), dataInputStream.readByte(), dataInputStream.readByte(), dataInputStream.readByte());
        }
        return c03871_aet;
    }

    public int a(int n, int n2, int n3, byte by, byte by2, byte by3, byte by4, byte by5, byte by6) {
        int n4 = this.d(n, n2, n3, by, by2, by3, by4, by5, by6);
        if (n4 != -1) {
            return n4;
        }
        n4 = this.count++;
        this.a(n4, n, n2, n3, by, by2, by3, by4, by5, by6);
        return n4;
    }

    private void a(int n, int n2, int n3, int n4, byte by, byte by2, byte by3, byte by4, byte by5, byte by6) {
        this.eC(n);
        this.aYP.put(n * 3, n2);
        this.aYP.put(n * 3 + 1, n3);
        this.aYP.put(n * 3 + 2, n4);
        this.aYQ.put(n * 6, by);
        this.aYQ.put(n * 6 + 1, by2);
        this.aYQ.put(n * 6 + 2, by3);
        this.aYQ.put(n * 6 + 3, by4);
        this.aYQ.put(n * 6 + 4, by5);
        this.aYQ.put(n * 6 + 5, by6);
        int n5 = C03871_aet.b(n2, n3, n4, by, by2, by3, by4, by5, by6);
        int[] nArray = this.aYO[n5];
        if (nArray == null) {
            nArray = new int[]{n};
        } else {
            nArray = Arrays.copyOf(nArray, nArray.length + 1);
            nArray[nArray.length - 1] = n;
        }
        this.aYO[n5] = nArray;
    }

    private static int b(int n, int n2, int n3, byte by, byte by2, byte by3, byte by4, byte by5, byte by6) {
        int n4 = n;
        n4 = 31 * n4 + n2;
        n4 = 31 * n4 + n3;
        n4 = 31 * n4 + by;
        n4 = 31 * n4 + by2;
        n4 = 31 * n4 + by3;
        n4 = 31 * n4 + by4;
        n4 = 31 * n4 + by5;
        n4 = 31 * n4 + by6;
        n4 ^= n4 >> 16;
        n4 *= 2146121005;
        n4 ^= n4 >> 15;
        n4 *= -2073254261;
        n4 ^= n4 >> 16;
        return n4 & 0xFF;
    }

    private void eC(int n) {
        if (n * 3 + 3 > this.aYP.capacity()) {
            this.eD(n * 3 + 3 - this.aYP.capacity() + 1);
        }
        if (n * 6 + 6 > this.aYQ.capacity()) {
            this.eE(n * 6 + 6 - this.aYQ.capacity() + 1);
        }
    }

    private void eD(int n) {
        int n2 = Math.max(this.aYP.capacity() >> 1, n);
        IntBuffer intBuffer = BufferUtils.createIntBuffer((int)(this.aYP.capacity() + n2));
        intBuffer.put(this.aYP);
        intBuffer.flip();
        intBuffer.limit(intBuffer.capacity());
        this.aYP = intBuffer;
    }

    private void eE(int n) {
        int n2 = Math.max(this.aYQ.capacity() >> 1, n);
        ByteBuffer byteBuffer = BufferUtils.createByteBuffer((int)(this.aYQ.capacity() + n2));
        byteBuffer.put(this.aYQ);
        byteBuffer.flip();
        byteBuffer.limit(byteBuffer.capacity());
        this.aYQ = byteBuffer;
    }

    public boolean c(int n, int n2, int n3, byte by, byte by2, byte by3, byte by4, byte by5, byte by6) {
        return this.d(n, n2, n3, by, by2, by3, by4, by5, by6) != -1;
    }

    public int d(int n, int n2, int n3, byte by, byte by2, byte by3, byte by4, byte by5, byte by6) {
        int n4 = C03871_aet.b(n, n2, n3, by, by2, by3, by4, by5, by6);
        int[] nArray = this.aYO[n4];
        if (nArray == null) {
            return -1;
        }
        for (int n5 : nArray) {
            if (this.aYP.get(n5 * 3) != n || this.aYP.get(n5 * 3 + 1) != n2 || this.aYP.get(n5 * 3 + 2) != n3 || this.aYQ.get(n5 * 6) != by || this.aYQ.get(n5 * 6 + 1) != by2 || this.aYQ.get(n5 * 6 + 2) != by3 || this.aYQ.get(n5 * 6 + 3) != by4 || this.aYQ.get(n5 * 6 + 4) != by5 || this.aYQ.get(n5 * 6 + 5) != by6) continue;
            return n5;
        }
        return -1;
    }

    public int eF(int n) {
        return this.aYP.get(n * 3);
    }

    public int eG(int n) {
        return this.aYP.get(n * 3 + 1);
    }

    public int eH(int n) {
        return this.aYP.get(n * 3 + 2);
    }

    public byte eI(int n) {
        return this.aYQ.get(n * 6);
    }

    public byte eJ(int n) {
        return this.aYQ.get(n * 6 + 1);
    }

    public byte eK(int n) {
        return this.aYQ.get(n * 6 + 2);
    }

    public byte eL(int n) {
        return this.aYQ.get(n * 6 + 3);
    }

    public byte eM(int n) {
        return this.aYQ.get(n * 6 + 4);
    }

    public byte eN(int n) {
        return this.aYQ.get(n * 6 + 5);
    }

    public int getSize() {
        return this.count;
    }
}

