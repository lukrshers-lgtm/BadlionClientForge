/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.DataOutput;
import java.util.Set;
import net.badlion.a.C02426_VP;

public interface C02425_VO {
    public static final int aLp = 1;
    public static final int aLq = 2;
    public static final int aLr = 3;
    public static final int aLs = 4;
    public static final int aLt = 5;
    public static final int aLu = 6;
    public static final int aLv = 7;
    public static final int aLw = 8;
    public static final int aLx = 9;
    public static final int aLy = 10;
    public static final int aLz = 11;
    public static final int aLA = 12;
    public static final int aLB = 99;

    public boolean ej(String var1);

    public boolean m(String var1, int var2);

    public byte getByte(String var1);

    public double getDouble(String var1);

    public String getString(String var1);

    public byte[] getByteArray(String var1);

    public short getShort(String var1);

    public int ek(String var1);

    public long getLong(String var1);

    public int[] el(String var1);

    public C02426_VP n(String var1, int var2);

    public C02426_VP em(String var1);

    public Object get(String var1);

    public C02425_VO en(String var1);

    public void setString(String var1, String var2);

    public void setByteArray(String var1, byte[] var2);

    public void setShort(String var1, short var2);

    public void o(String var1, int var2);

    public void b(String var1, int[] var2);

    public void a(String var1, C02425_VO var2);

    public void a(String var1, C02426_VP var2);

    public void eo(String var1);

    public Set<String> adz();

    public void a(String var1, DataOutput var2);

    public String toString();

    public C02425_VO adA();
}

