/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.LongBuffer;
import java.nio.ShortBuffer;
import net.badlion.a.C03155_aJB;
import net.badlion.a.C03205_aJz;

public interface C03154_aJA
extends C03205_aJz {
    public Class<? extends C03155_aJB> bDw();

    public ByteOrder order();

    public long bDo();

    public long iF(int var1);

    public int bDp();

    public int limit();

    public int position();

    public int capacity();

    public int remaining();

    public boolean hasRemaining();

    public C03154_aJA bDq();

    public C03154_aJA iG(int var1);

    public C03154_aJA iH(int var1);

    public C03154_aJA iI(int var1);

    public C03154_aJA bDr();

    public C03154_aJA bDs();

    public C03154_aJA bDt();

    public C03154_aJA bDu();

    public C03154_aJA bDx();

    public C03154_aJA cf(int var1, int var2);

    public C03154_aJA bDy();

    public C03154_aJA bDz();

    public byte get();

    public C03154_aJA l(byte var1);

    public char getChar();

    public C03154_aJA m(char var1);

    public short getShort();

    public C03154_aJA d(short var1);

    public int getInt();

    public C03154_aJA iK(int var1);

    public float getFloat();

    public C03154_aJA ef(float var1);

    public double getDouble();

    public C03154_aJA az(double var1);

    public long getLong();

    public C03154_aJA aQ(long var1);

    public byte get(int var1);

    public C03154_aJA a(int var1, byte var2);

    public char getChar(int var1);

    public C03154_aJA a(int var1, char var2);

    public short getShort(int var1);

    public C03154_aJA b(int var1, short var2);

    public int getInt(int var1);

    public C03154_aJA cg(int var1, int var2);

    public float getFloat(int var1);

    public C03154_aJA p(int var1, float var2);

    public double getDouble(int var1);

    public C03154_aJA a(int var1, double var2);

    public long getLong(int var1);

    public C03154_aJA k(byte[] var1);

    public C03154_aJA l(byte[] var1);

    public C03154_aJA a(int var1, long var2);

    public C03154_aJA i(ByteBuffer var1);

    public C03154_aJA a(C03154_aJA var1);

    public C03154_aJA a(int var1, ByteBuffer var2, int var3, int var4);

    public C03154_aJA a(int var1, C03154_aJA var2, int var3, int var4);

    public ByteBuffer bDA();

    public ByteBuffer bDB();

    public ShortBuffer asShortBuffer();

    public IntBuffer asIntBuffer();

    public FloatBuffer asFloatBuffer();

    public DoubleBuffer asDoubleBuffer();

    public LongBuffer asLongBuffer();
}

