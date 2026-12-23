/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import net.badlion.a.C03154_aJA;
import net.badlion.clientcommon.util.Internals;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class C03202_aJw {
    public static final boolean cJH = ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN;
    private static final Logger LOGGER = LogManager.getLogger(C03202_aJw.class);
    private static final Class<? extends ByteBuffer> cJI;
    private static final long ADDRESS;
    private static final long cJJ;
    private static final long cJK;
    private static final long cJL;
    private static final long cJM;
    public static final long cJN;

    private C03202_aJw() {
    }

    public static ByteBuffer iJ(int n) {
        long l = Internals.UNSAFE.allocateMemory(n);
        return C03202_aJw.e(l, n);
    }

    public static ByteBuffer e(long l, int n) {
        return C03202_aJw.a(l, -1, 0, n, n);
    }

    public static ByteBuffer a(long l, int n, int n2, int n3, int n4) {
        try {
            ByteBuffer byteBuffer = ((ByteBuffer)Internals.UNSAFE.allocateInstance(cJI)).order(ByteOrder.nativeOrder());
            Internals.UNSAFE.putLong((Object)byteBuffer, ADDRESS, l);
            Internals.UNSAFE.putInt((Object)byteBuffer, cJJ, n);
            Internals.UNSAFE.putInt((Object)byteBuffer, cJK, n2);
            Internals.UNSAFE.putInt((Object)byteBuffer, cJL, n3);
            Internals.UNSAFE.putInt((Object)byteBuffer, cJM, n4);
            return byteBuffer;
        }
        catch (Exception exception) {
            LOGGER.error("Could not instantiate buffer!", (Throwable)exception);
            throw new UnsupportedOperationException(exception);
        }
    }

    public static long getAddress0(Buffer buffer) {
        return Internals.UNSAFE.getLong((Object)buffer, ADDRESS);
    }

    public static long getAddress(Buffer buffer) {
        return C03202_aJw.getAddress0(buffer) + (long)buffer.position();
    }

    public static int a(Buffer buffer) {
        return Internals.UNSAFE.getInt((Object)buffer, cJJ);
    }

    public static void a(Buffer buffer, long l) {
        Internals.UNSAFE.putLong((Object)buffer, ADDRESS, l);
    }

    public static void a(Buffer buffer, int n) {
        Internals.UNSAFE.putLong((Object)buffer, cJJ, (long)n);
    }

    public static void b(Buffer buffer, int n) {
        Internals.UNSAFE.putLong((Object)buffer, cJM, (long)n);
    }

    public static int a(C03154_aJA c03154_aJA, int[] nArray, int n, int n2, int n3) {
        int n4 = nArray.length;
        int n5 = 0;
        switch (n) {
            case 0: {
                for (int i = 0; i < n4; ++i) {
                    int n6 = nArray[i];
                    c03154_aJA.a(n2 + n5++, (byte)(n6 * n3));
                    c03154_aJA.a(n2 + n5++, (byte)(n6 * n3 + 1));
                    c03154_aJA.a(n2 + n5++, (byte)(n6 * n3 + 2));
                    c03154_aJA.a(n2 + n5++, (byte)(n6 * n3 + 2));
                    c03154_aJA.a(n2 + n5++, (byte)(n6 * n3 + 3));
                    c03154_aJA.a(n2 + n5++, (byte)(n6 * n3));
                }
                return nArray.length;
            }
            case 1: {
                n5 = -2;
                for (int i = 0; i < n4; ++i) {
                    int n7 = nArray[i];
                    c03154_aJA.b(n2 + (n5 += 2), (short)(n7 * n3));
                    c03154_aJA.b(n2 + (n5 += 2), (short)(n7 * n3 + 1));
                    c03154_aJA.b(n2 + (n5 += 2), (short)(n7 * n3 + 2));
                    c03154_aJA.b(n2 + (n5 += 2), (short)(n7 * n3 + 2));
                    c03154_aJA.b(n2 + (n5 += 2), (short)(n7 * n3 + 3));
                    c03154_aJA.b(n2 + (n5 += 2), (short)(n7 * n3));
                }
                return nArray.length * 2;
            }
            case 2: {
                n5 = -4;
                for (int i = 0; i < n4; ++i) {
                    int n8 = nArray[i];
                    c03154_aJA.cg(n2 + (n5 += 4), n8 * n3);
                    c03154_aJA.cg(n2 + (n5 += 4), n8 * n3 + 1);
                    c03154_aJA.cg(n2 + (n5 += 4), n8 * n3 + 2);
                    c03154_aJA.cg(n2 + (n5 += 4), n8 * n3 + 2);
                    c03154_aJA.cg(n2 + (n5 += 4), n8 * n3 + 3);
                    c03154_aJA.cg(n2 + (n5 += 4), n8 * n3);
                }
                return nArray.length * 4;
            }
        }
        throw new RuntimeException("Unsupported type " + n);
    }

    static {
        cJN = Internals.UNSAFE.arrayBaseOffset(int[].class);
        try {
            ByteBuffer byteBuffer = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());
            cJI = byteBuffer.getClass();
            Field field = Buffer.class.getDeclaredField("address");
            Field field2 = Buffer.class.getDeclaredField("mark");
            Field field3 = Buffer.class.getDeclaredField("position");
            Field field4 = Buffer.class.getDeclaredField("limit");
            Field field5 = Buffer.class.getDeclaredField("capacity");
            ADDRESS = Internals.UNSAFE.objectFieldOffset(field);
            cJJ = Internals.UNSAFE.objectFieldOffset(field2);
            cJK = Internals.UNSAFE.objectFieldOffset(field3);
            cJL = Internals.UNSAFE.objectFieldOffset(field4);
            cJM = Internals.UNSAFE.objectFieldOffset(field5);
        }
        catch (Exception exception) {
            LOGGER.error("Unable to set up buffer field accessors!", (Throwable)exception);
            throw new UnsupportedOperationException(exception);
        }
    }
}

