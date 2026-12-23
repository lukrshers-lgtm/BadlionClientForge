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
import java.util.ArrayList;
import net.badlion.a.C02358_UA;
import net.badlion.a.C03795_adW;
import net.badlion.a.C03798_adZ;
import net.badlion.a.C03854_aec;
import net.badlion.a.C03855_aed;
import net.badlion.a.C03871_aet;
import net.badlion.a.C03876_aey;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06910_W;
import org.lwjgl.BufferUtils;

public class C03852_aea {
    public static final byte aXB = 21;
    private C03871_aet aXC = new C03871_aet();
    private final C03854_aec[] aXD;
    private final C03854_aec[] aXE;
    private final C03795_adW aXA;
    private final byte aXF;
    public double minX;
    public double minY;
    public double minZ;
    public double maxX;
    public double maxY;
    public double maxZ;
    private int aXG;
    private int aXH;

    public C03852_aea(byte by, C03795_adW c03795_adW) {
        this.aXF = by;
        this.aXA = c03795_adW;
        this.aXD = new C03854_aec[450 / by + 1];
        this.aXE = new C03854_aec[450 / by + 1];
    }

    public void a(int n, int n2, int n3, int n4, int n5, int n6, byte by, byte by2, byte by3, byte by4, byte by5, byte by6, boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6, boolean bl7) {
        if (this.aXG == 0) {
            this.minX = n;
            this.minY = n2;
            this.minZ = n3;
            this.maxX = n + this.aXF;
            this.maxY = n2 + this.aXF;
            this.maxZ = n3 + this.aXF;
        } else {
            this.minX = Math.min(this.minX, (double)n);
            this.minY = Math.min(this.minY, (double)n2);
            this.minZ = Math.min(this.minZ, (double)n3);
            this.maxX = Math.max(this.maxX, (double)(n + this.aXF));
            this.maxY = Math.max(this.maxY, (double)(n2 + this.aXF));
            this.maxZ = Math.max(this.maxZ, (double)(n3 + this.aXF));
        }
        n = (n - this.aXA.auP()) / this.aXF;
        n3 = (n3 - this.aXA.auQ()) / this.aXF;
        int n7 = this.aXC.a(n4, n5, n6, by, by2, by3, by4, by5, by6);
        int n8 = (bl ? 1 : 0) + (bl2 ? 1 : 0) + (bl3 ? 1 : 0) + (bl4 ? 1 : 0) + (bl5 ? 1 : 0) + (bl6 ? 1 : 0);
        if (bl7) {
            C03854_aec c03854_aec = this.a(true, n2, true);
            c03854_aec.a((byte)n, (byte)n3, N04956_a.a(bl, bl2, bl3, bl4, bl5, bl6), n7);
            this.aXH += n8;
        } else {
            C03854_aec c03854_aec = this.a(false, n2, true);
            c03854_aec.a((byte)n, (byte)n3, N04956_a.a(bl, bl2, bl3, bl4, bl5, bl6), n7);
            this.aXG += n8;
        }
    }

    private C03854_aec a(boolean bl, int n, boolean bl2) {
        int n2;
        C03854_aec[] c03854_aecArray = bl ? this.aXE : this.aXD;
        C03854_aec c03854_aec = c03854_aecArray[n2 = (n - -68) / this.aXF];
        if (c03854_aec == null && bl2) {
            c03854_aecArray[n2] = c03854_aec = new C03854_aec(this.aXF, (short)n);
        }
        return c03854_aec;
    }

    public C03876_aey a(boolean bl, C03795_adW c03795_adW) {
        int n;
        int n2;
        int n3 = c03795_adW.auU() * 63 * 16 * 8;
        int n4 = c03795_adW.auV() * 63 * 16 * 8;
        int n5 = bl ? 17 : 40;
        ByteBuffer byteBuffer = BufferUtils.createByteBuffer((int)((this.aXG + this.aXH) * n5));
        ArrayList<C03876_aey.N04982_a> arrayList = new ArrayList<C03876_aey.N04982_a>();
        int n6 = this.aXA.auP();
        int n7 = this.aXA.auQ();
        C03855_aed c03855_aed = new C03855_aed(byteBuffer, this.aXF);
        int n8 = 0;
        for (C02358_UA c02358_UA : C02358_UA.values()) {
            for (C03854_aec c03854_aec : this.aXD) {
                if (c03854_aec == null) continue;
                c03854_aec.c(n04956_a -> {
                    n04956_a.offsetX = n3;
                    n04956_a.aYa = n4;
                    if (bl) {
                        n04956_a.a(byteBuffer, n6, n7, this.aXF, c02358_UA, this.aXC);
                    } else {
                        n04956_a.a(byteBuffer, n6, n7, this.aXF, c02358_UA, this.aXC, (n, n2, n3) -> {
                            if (n < 0 || n >= 64 / this.aXF || n3 < 0 || n3 >= 64 / this.aXF || n2 < -68 || n2 > 382) {
                                return false;
                            }
                            C03854_aec c03854_aec = this.a(false, n2, false);
                            if (c03854_aec == null) {
                                return false;
                            }
                            return c03854_aec.b((byte)n, (byte)n3);
                        });
                    }
                });
            }
            n2 = byteBuffer.position() / n5 - n8;
            n = c03855_aed.a(n2, n8, n6, n7, c02358_UA);
            arrayList.add(new C03876_aey.N04982_a(c02358_UA, false, n, n8));
            n8 += n;
        }
        for (C02358_UA c02358_UA : C02358_UA.values()) {
            for (C03854_aec c03854_aec : this.aXE) {
                if (c03854_aec == null) continue;
                c03854_aec.c(n04956_a -> {
                    n04956_a.offsetX = n3;
                    n04956_a.aYa = n4;
                    if (bl) {
                        n04956_a.a(byteBuffer, n6, n7, this.aXF, c02358_UA, this.aXC);
                    } else {
                        n04956_a.a(byteBuffer, n6, n7, this.aXF, c02358_UA, this.aXC, (n, n2, n3) -> {
                            if (n < 0 || n >= 64 / this.aXF || n3 < 0 || n3 >= 64 / this.aXF) {
                                return false;
                            }
                            C03854_aec c03854_aec = this.a(true, n2, false);
                            if (c03854_aec == null) {
                                return false;
                            }
                            return c03854_aec.b((byte)n, (byte)n3);
                        });
                    }
                });
            }
            n2 = byteBuffer.position() / n5 - n8;
            n = c03855_aed.a(n2, n8, n6, n7, c02358_UA);
            arrayList.add(new C03876_aey.N04982_a(c02358_UA, true, n, n8));
            n8 += n;
        }
        byteBuffer.flip();
        return new C03876_aey(arrayList, byteBuffer, C05125_db.minecraft.Vs().f(this.minX, this.minY, this.minZ, this.maxX, this.maxY, this.maxZ));
    }

    public void a(DataOutputStream dataOutputStream) {
        dataOutputStream.write(this.aXF);
        this.aXA.write(dataOutputStream);
        this.aXC.a(dataOutputStream);
        dataOutputStream.writeInt(this.aXG);
        dataOutputStream.writeInt(this.aXH);
        dataOutputStream.writeDouble(this.minX);
        dataOutputStream.writeDouble(this.minY);
        dataOutputStream.writeDouble(this.minZ);
        dataOutputStream.writeDouble(this.maxX);
        dataOutputStream.writeDouble(this.maxY);
        dataOutputStream.writeDouble(this.maxZ);
        this.a(dataOutputStream, this.aXD);
        this.a(dataOutputStream, this.aXE);
    }

    public static C03852_aea c(DataInputStream dataInputStream) {
        byte by = dataInputStream.readByte();
        C03795_adW c03795_adW = C03795_adW.b(dataInputStream);
        C03852_aea c03852_aea = new C03852_aea(by, c03795_adW);
        c03852_aea.aXC = C03871_aet.d(dataInputStream);
        c03852_aea.aXG = dataInputStream.readInt();
        c03852_aea.aXH = dataInputStream.readInt();
        c03852_aea.minX = dataInputStream.readDouble();
        c03852_aea.minY = dataInputStream.readDouble();
        c03852_aea.minZ = dataInputStream.readDouble();
        c03852_aea.maxX = dataInputStream.readDouble();
        c03852_aea.maxY = dataInputStream.readDouble();
        c03852_aea.maxZ = dataInputStream.readDouble();
        C03852_aea.a(dataInputStream, c03852_aea.aXD, c03852_aea.aXF);
        C03852_aea.a(dataInputStream, c03852_aea.aXE, c03852_aea.aXF);
        return c03852_aea;
    }

    private void a(DataOutputStream dataOutputStream, C03854_aec[] c03854_aecArray) {
        int n = 0;
        for (C03854_aec c03854_aec : c03854_aecArray) {
            if (c03854_aec == null) {
                ++n;
                continue;
            }
            dataOutputStream.writeShort(n);
            n = 0;
            c03854_aec.a(dataOutputStream);
        }
        dataOutputStream.writeShort(n);
    }

    private static void a(DataInputStream dataInputStream, C03854_aec[] c03854_aecArray, int n) {
        for (int i = 0; i < c03854_aecArray.length; ++i) {
            if ((i += dataInputStream.readShort()) >= c03854_aecArray.length) {
                return;
            }
            c03854_aecArray[i] = C03854_aec.a(dataInputStream, n);
        }
        dataInputStream.readShort();
    }

    public int getScale() {
        return this.aXF;
    }

    public static class N04956_a {
        public static final int aXI = 17;
        public static final int aXJ = 1;
        public static final int aXK = 6;
        public static final int aXL = 4;
        public static final int aXM = 4;
        public static final int aXN = 10;
        private static final float aXO = 1.0f;
        private static final float aXP = 0.8f;
        private static final float aXQ = 0.6f;
        private static final float aXR = 0.5f;
        private static final float aXS = 0.4f;
        private static final float aXT = 0.6f;
        private static final float aXU = 0.8f;
        private static final float aXV = 1.0f;
        protected byte aXW;
        protected short y;
        protected byte aXX;
        protected int colorIndex;
        protected byte aXY;
        protected int aXZ;
        protected int offsetX;
        protected int aYa;

        private void a(ByteBuffer byteBuffer, int n, int n2, int n3, int n4, byte by, byte by2) {
            byteBuffer.putFloat(n);
            byteBuffer.putFloat(n2);
            byteBuffer.putFloat(n3);
            byteBuffer.putInt(n4);
            byteBuffer.put(by);
            byteBuffer.put(by2);
            byteBuffer.put((byte)0);
            byteBuffer.put((byte)0);
        }

        private void a(ByteBuffer byteBuffer, int n, int n2, int n3, int n4, byte by) {
            byteBuffer.put((byte)C06910_W.getRed(n4));
            byteBuffer.put((byte)C06910_W.getGreen(n4));
            byteBuffer.put((byte)C06910_W.getBlue(n4));
            byteBuffer.putShort((short)(n - this.offsetX));
            byteBuffer.putShort((short)n2);
            byteBuffer.putShort((short)(n3 - this.aYa));
            byteBuffer.put(by);
        }

        public int k(int n, float f2) {
            int n2 = C06910_W.getRed(n);
            int n3 = C06910_W.getGreen(n);
            int n4 = C06910_W.getBlue(n);
            int n5 = C06910_W.getAlpha(n);
            return Integer.reverseBytes(C06910_W.S((int)((float)n2 * f2), (int)((float)n3 * f2), (int)((float)n4 * f2), (int)((float)n5 * f2)));
        }

        public void a(ByteBuffer byteBuffer, int n, int n2, byte by, C02358_UA c02358_UA, C03871_aet c03871_aet) {
            int n3;
            if (!this.b(c02358_UA)) {
                return;
            }
            if (c02358_UA == C02358_UA.UP) {
                n3 = this.k(c03871_aet.eF(this.colorIndex), 1.0f);
                this.a(byteBuffer, this.aXW * by + n, (int)this.y, this.aXX * by + n2, n3, (byte)0, by);
            }
            if (c02358_UA == C02358_UA.DOWN) {
                n3 = this.k(c03871_aet.eG(this.colorIndex), 0.5f);
                this.a(byteBuffer, this.aXW * by + n, (int)this.y, this.aXX * by + n2, n3, (byte)1, by);
            }
            if (c02358_UA == C02358_UA.NORTH) {
                n3 = this.k(c03871_aet.eH(this.colorIndex), 0.8f);
                this.a(byteBuffer, this.aXW * by + n, (int)this.y, this.aXX * by + n2, n3, (byte)2, by);
            }
            if (c02358_UA == C02358_UA.SOUTH) {
                n3 = this.k(c03871_aet.eH(this.colorIndex), 0.8f);
                this.a(byteBuffer, this.aXW * by + n, (int)this.y, this.aXX * by + n2, n3, (byte)3, by);
            }
            if (c02358_UA == C02358_UA.EAST) {
                n3 = this.k(c03871_aet.eH(this.colorIndex), 0.6f);
                this.a(byteBuffer, this.aXW * by + n, (int)this.y, this.aXX * by + n2, n3, (byte)4, by);
            }
            if (c02358_UA == C02358_UA.WEST) {
                n3 = this.k(c03871_aet.eH(this.colorIndex), 0.6f);
                this.a(byteBuffer, this.aXW * by + n, (int)this.y, this.aXX * by + n2, n3, (byte)5, by);
            }
        }

        public void b(ByteBuffer byteBuffer, int n, int n2, byte by, C02358_UA c02358_UA, C03871_aet c03871_aet) {
            int n3;
            byte by2;
            if (!this.b(c02358_UA)) {
                return;
            }
            if (c02358_UA == C02358_UA.UP) {
                by2 = c03871_aet.eI(this.colorIndex);
                n3 = this.k(c03871_aet.eG(this.colorIndex), 1.0f);
                this.a(byteBuffer, this.aXW * by + by + n, this.y + by, this.aXX * by + by + n2, n3, by2);
                this.a(byteBuffer, this.aXW * by + by + n, this.y + by, this.aXX * by + n2, n3, by2);
                this.a(byteBuffer, this.aXW * by + n, this.y + by, this.aXX * by + n2, n3, by2);
                this.a(byteBuffer, this.aXW * by + n, this.y + by, this.aXX * by + by + n2, n3, by2);
            }
            if (c02358_UA == C02358_UA.DOWN) {
                by2 = c03871_aet.eJ(this.colorIndex);
                n3 = this.k(c03871_aet.eG(this.colorIndex), 0.5f);
                this.a(byteBuffer, this.aXW * by + by + n, (int)this.y, this.aXX * by + by + n2, n3, by2);
                this.a(byteBuffer, this.aXW * by + n, (int)this.y, this.aXX * by + by + n2, n3, by2);
                this.a(byteBuffer, this.aXW * by + n, (int)this.y, this.aXX * by + n2, n3, by2);
                this.a(byteBuffer, this.aXW * by + by + n, (int)this.y, this.aXX * by + n2, n3, by2);
            }
            if (c02358_UA == C02358_UA.NORTH) {
                by2 = c03871_aet.eK(this.colorIndex);
                n3 = this.k(c03871_aet.eH(this.colorIndex), 0.8f);
                this.a(byteBuffer, this.aXW * by + by + n, this.y + by, this.aXX * by + n2, n3, by2);
                this.a(byteBuffer, this.aXW * by + by + n, (int)this.y, this.aXX * by + n2, n3, by2);
                this.a(byteBuffer, this.aXW * by + n, (int)this.y, this.aXX * by + n2, n3, by2);
                this.a(byteBuffer, this.aXW * by + n, this.y + by, this.aXX * by + n2, n3, by2);
            }
            if (c02358_UA == C02358_UA.SOUTH) {
                by2 = c03871_aet.eL(this.colorIndex);
                n3 = this.k(c03871_aet.eH(this.colorIndex), 0.8f);
                this.a(byteBuffer, this.aXW * by + by + n, this.y + by, this.aXX * by + by + n2, n3, by2);
                this.a(byteBuffer, this.aXW * by + n, this.y + by, this.aXX * by + by + n2, n3, by2);
                this.a(byteBuffer, this.aXW * by + n, (int)this.y, this.aXX * by + by + n2, n3, by2);
                this.a(byteBuffer, this.aXW * by + by + n, (int)this.y, this.aXX * by + by + n2, n3, by2);
            }
            if (c02358_UA == C02358_UA.EAST) {
                by2 = c03871_aet.eM(this.colorIndex);
                n3 = this.k(c03871_aet.eH(this.colorIndex), 0.6f);
                this.a(byteBuffer, this.aXW * by + by + n, this.y + by, this.aXX * by + by + n2, n3, by2);
                this.a(byteBuffer, this.aXW * by + by + n, (int)this.y, this.aXX * by + by + n2, n3, by2);
                this.a(byteBuffer, this.aXW * by + by + n, (int)this.y, this.aXX * by + n2, n3, by2);
                this.a(byteBuffer, this.aXW * by + by + n, this.y + by, this.aXX * by + n2, n3, by2);
            }
            if (c02358_UA == C02358_UA.WEST) {
                by2 = c03871_aet.eN(this.colorIndex);
                n3 = this.k(c03871_aet.eH(this.colorIndex), 0.6f);
                this.a(byteBuffer, this.aXW * by + n, this.y + by, this.aXX * by + by + n2, n3, by2);
                this.a(byteBuffer, this.aXW * by + n, this.y + by, this.aXX * by + n2, n3, by2);
                this.a(byteBuffer, this.aXW * by + n, (int)this.y, this.aXX * by + n2, n3, by2);
                this.a(byteBuffer, this.aXW * by + n, (int)this.y, this.aXX * by + by + n2, n3, by2);
            }
        }

        public void a(ByteBuffer byteBuffer, int n, int n2, byte by, C02358_UA c02358_UA, C03871_aet c03871_aet, C03798_adZ c03798_adZ) {
            boolean bl;
            boolean bl2;
            boolean bl3;
            boolean bl4;
            boolean bl5;
            boolean bl6;
            boolean bl7;
            boolean bl8;
            byte by2;
            if (!this.b(c02358_UA)) {
                return;
            }
            if (c02358_UA == C02358_UA.UP) {
                by2 = c03871_aet.eI(this.colorIndex);
                bl8 = c03798_adZ.isBlockAt(this.aXW, this.y + by, this.aXX - 1);
                bl7 = c03798_adZ.isBlockAt(this.aXW + 1, this.y + by, this.aXX);
                bl6 = c03798_adZ.isBlockAt(this.aXW, this.y + by, this.aXX + 1);
                bl5 = c03798_adZ.isBlockAt(this.aXW - 1, this.y + by, this.aXX);
                bl4 = c03798_adZ.isBlockAt(this.aXW + 1, this.y + by, this.aXX - 1);
                bl3 = c03798_adZ.isBlockAt(this.aXW - 1, this.y + by, this.aXX - 1);
                bl2 = c03798_adZ.isBlockAt(this.aXW + 1, this.y + by, this.aXX + 1);
                bl = c03798_adZ.isBlockAt(this.aXW - 1, this.y + by, this.aXX + 1);
                this.a(byteBuffer, this.aXW * by + by + n, this.y + by, this.aXX * by + by + n2, this.k(c03871_aet.eF(this.colorIndex), N04956_a.c(bl6, bl7, bl2) * 1.0f), by2);
                this.a(byteBuffer, this.aXW * by + by + n, this.y + by, this.aXX * by + n2, this.k(c03871_aet.eF(this.colorIndex), N04956_a.c(bl8, bl7, bl4) * 1.0f), by2);
                this.a(byteBuffer, this.aXW * by + n, this.y + by, this.aXX * by + n2, this.k(c03871_aet.eF(this.colorIndex), N04956_a.c(bl8, bl5, bl3) * 1.0f), by2);
                this.a(byteBuffer, this.aXW * by + n, this.y + by, this.aXX * by + by + n2, this.k(c03871_aet.eF(this.colorIndex), N04956_a.c(bl6, bl5, bl) * 1.0f), by2);
            }
            if (c02358_UA == C02358_UA.DOWN) {
                by2 = c03871_aet.eJ(this.colorIndex);
                bl8 = c03798_adZ.isBlockAt(this.aXW, this.y - by, this.aXX - 1);
                bl7 = c03798_adZ.isBlockAt(this.aXW + 1, this.y - by, this.aXX);
                bl6 = c03798_adZ.isBlockAt(this.aXW, this.y - by, this.aXX + 1);
                bl5 = c03798_adZ.isBlockAt(this.aXW - 1, this.y - by, this.aXX);
                bl4 = c03798_adZ.isBlockAt(this.aXW + 1, this.y - by, this.aXX - 1);
                bl3 = c03798_adZ.isBlockAt(this.aXW - 1, this.y - by, this.aXX - 1);
                bl2 = c03798_adZ.isBlockAt(this.aXW + 1, this.y - by, this.aXX + 1);
                bl = c03798_adZ.isBlockAt(this.aXW - 1, this.y - by, this.aXX + 1);
                this.a(byteBuffer, this.aXW * by + by + n, (int)this.y, this.aXX * by + by + n2, this.k(c03871_aet.eG(this.colorIndex), N04956_a.c(bl6, bl7, bl2) * 0.5f), by2);
                this.a(byteBuffer, this.aXW * by + n, (int)this.y, this.aXX * by + by + n2, this.k(c03871_aet.eG(this.colorIndex), N04956_a.c(bl6, bl5, bl) * 0.5f), by2);
                this.a(byteBuffer, this.aXW * by + n, (int)this.y, this.aXX * by + n2, this.k(c03871_aet.eG(this.colorIndex), N04956_a.c(bl8, bl5, bl3) * 0.5f), by2);
                this.a(byteBuffer, this.aXW * by + by + n, (int)this.y, this.aXX * by + n2, this.k(c03871_aet.eG(this.colorIndex), N04956_a.c(bl8, bl7, bl4) * 0.5f), by2);
            }
            if (c02358_UA == C02358_UA.NORTH) {
                by2 = c03871_aet.eK(this.colorIndex);
                bl8 = c03798_adZ.isBlockAt(this.aXW, this.y + by, this.aXX - 1);
                bl7 = c03798_adZ.isBlockAt(this.aXW + 1, this.y, this.aXX - 1);
                bl6 = c03798_adZ.isBlockAt(this.aXW, this.y - by, this.aXX - 1);
                bl5 = c03798_adZ.isBlockAt(this.aXW - 1, this.y, this.aXX - 1);
                bl4 = c03798_adZ.isBlockAt(this.aXW + 1, this.y + by, this.aXX - 1);
                bl3 = c03798_adZ.isBlockAt(this.aXW - 1, this.y + by, this.aXX - 1);
                bl2 = c03798_adZ.isBlockAt(this.aXW + 1, this.y - by, this.aXX - 1);
                bl = c03798_adZ.isBlockAt(this.aXW - 1, this.y - by, this.aXX - 1);
                this.a(byteBuffer, this.aXW * by + by + n, this.y + by, this.aXX * by + n2, this.k(c03871_aet.eH(this.colorIndex), N04956_a.c(bl8, bl7, bl4) * 0.8f), by2);
                this.a(byteBuffer, this.aXW * by + by + n, (int)this.y, this.aXX * by + n2, this.k(c03871_aet.eH(this.colorIndex), N04956_a.c(bl6, bl7, bl2) * 0.8f), by2);
                this.a(byteBuffer, this.aXW * by + n, (int)this.y, this.aXX * by + n2, this.k(c03871_aet.eH(this.colorIndex), N04956_a.c(bl6, bl5, bl) * 0.8f), by2);
                this.a(byteBuffer, this.aXW * by + n, this.y + by, this.aXX * by + n2, this.k(c03871_aet.eH(this.colorIndex), N04956_a.c(bl8, bl5, bl3) * 0.8f), by2);
            }
            if (c02358_UA == C02358_UA.SOUTH) {
                by2 = c03871_aet.eL(this.colorIndex);
                bl8 = c03798_adZ.isBlockAt(this.aXW, this.y + by, this.aXX + 1);
                bl7 = c03798_adZ.isBlockAt(this.aXW + 1, this.y, this.aXX + 1);
                bl6 = c03798_adZ.isBlockAt(this.aXW, this.y - by, this.aXX + 1);
                bl5 = c03798_adZ.isBlockAt(this.aXW - 1, this.y, this.aXX + 1);
                bl4 = c03798_adZ.isBlockAt(this.aXW + 1, this.y + by, this.aXX + 1);
                bl3 = c03798_adZ.isBlockAt(this.aXW - 1, this.y + by, this.aXX + 1);
                bl2 = c03798_adZ.isBlockAt(this.aXW + 1, this.y - by, this.aXX + 1);
                bl = c03798_adZ.isBlockAt(this.aXW - 1, this.y - by, this.aXX + 1);
                this.a(byteBuffer, this.aXW * by + by + n, this.y + by, this.aXX * by + by + n2, this.k(c03871_aet.eH(this.colorIndex), N04956_a.c(bl8, bl7, bl4) * 0.8f), by2);
                this.a(byteBuffer, this.aXW * by + n, this.y + by, this.aXX * by + by + n2, this.k(c03871_aet.eH(this.colorIndex), N04956_a.c(bl8, bl5, bl3) * 0.8f), by2);
                this.a(byteBuffer, this.aXW * by + n, (int)this.y, this.aXX * by + by + n2, this.k(c03871_aet.eH(this.colorIndex), N04956_a.c(bl6, bl5, bl) * 0.8f), by2);
                this.a(byteBuffer, this.aXW * by + by + n, (int)this.y, this.aXX * by + by + n2, this.k(c03871_aet.eH(this.colorIndex), N04956_a.c(bl6, bl7, bl2) * 0.8f), by2);
            }
            if (c02358_UA == C02358_UA.EAST) {
                by2 = c03871_aet.eM(this.colorIndex);
                bl8 = c03798_adZ.isBlockAt(this.aXW + 1, this.y + by, this.aXX);
                bl7 = c03798_adZ.isBlockAt(this.aXW + 1, this.y, this.aXX - 1);
                bl6 = c03798_adZ.isBlockAt(this.aXW + 1, this.y - by, this.aXX);
                bl5 = c03798_adZ.isBlockAt(this.aXW + 1, this.y, this.aXX + 1);
                bl4 = c03798_adZ.isBlockAt(this.aXW + 1, this.y + by, this.aXX - 1);
                bl3 = c03798_adZ.isBlockAt(this.aXW + 1, this.y + by, this.aXX + 1);
                bl2 = c03798_adZ.isBlockAt(this.aXW + 1, this.y - by, this.aXX - 1);
                bl = c03798_adZ.isBlockAt(this.aXW + 1, this.y - by, this.aXX + 1);
                this.a(byteBuffer, this.aXW * by + by + n, this.y + by, this.aXX * by + by + n2, this.k(c03871_aet.eH(this.colorIndex), N04956_a.c(bl8, bl5, bl3) * 0.6f), by2);
                this.a(byteBuffer, this.aXW * by + by + n, (int)this.y, this.aXX * by + by + n2, this.k(c03871_aet.eH(this.colorIndex), N04956_a.c(bl6, bl5, bl) * 0.6f), by2);
                this.a(byteBuffer, this.aXW * by + by + n, (int)this.y, this.aXX * by + n2, this.k(c03871_aet.eH(this.colorIndex), N04956_a.c(bl6, bl7, bl2) * 0.6f), by2);
                this.a(byteBuffer, this.aXW * by + by + n, this.y + by, this.aXX * by + n2, this.k(c03871_aet.eH(this.colorIndex), N04956_a.c(bl8, bl7, bl4) * 0.6f), by2);
            }
            if (c02358_UA == C02358_UA.WEST) {
                by2 = c03871_aet.eN(this.colorIndex);
                bl8 = c03798_adZ.isBlockAt(this.aXW - 1, this.y + by, this.aXX);
                bl7 = c03798_adZ.isBlockAt(this.aXW - 1, this.y, this.aXX - 1);
                bl6 = c03798_adZ.isBlockAt(this.aXW - 1, this.y - by, this.aXX);
                bl5 = c03798_adZ.isBlockAt(this.aXW - 1, this.y, this.aXX + 1);
                bl4 = c03798_adZ.isBlockAt(this.aXW - 1, this.y + by, this.aXX - 1);
                bl3 = c03798_adZ.isBlockAt(this.aXW - 1, this.y + by, this.aXX + 1);
                bl2 = c03798_adZ.isBlockAt(this.aXW - 1, this.y - by, this.aXX - 1);
                bl = c03798_adZ.isBlockAt(this.aXW - 1, this.y - by, this.aXX + 1);
                this.a(byteBuffer, this.aXW * by + n, this.y + by, this.aXX * by + by + n2, this.k(c03871_aet.eH(this.colorIndex), N04956_a.c(bl8, bl5, bl3) * 0.6f), by2);
                this.a(byteBuffer, this.aXW * by + n, this.y + by, this.aXX * by + n2, this.k(c03871_aet.eH(this.colorIndex), N04956_a.c(bl8, bl7, bl4) * 0.6f), by2);
                this.a(byteBuffer, this.aXW * by + n, (int)this.y, this.aXX * by + n2, this.k(c03871_aet.eH(this.colorIndex), N04956_a.c(bl6, bl7, bl2) * 0.6f), by2);
                this.a(byteBuffer, this.aXW * by + n, (int)this.y, this.aXX * by + by + n2, this.k(c03871_aet.eH(this.colorIndex), N04956_a.c(bl6, bl5, bl) * 0.6f), by2);
            }
        }

        private static float c(boolean bl, boolean bl2, boolean bl3) {
            int n = N04956_a.d(bl, bl2, bl3);
            if (n == 3) {
                return 1.0f;
            }
            if (n == 2) {
                return 0.8f;
            }
            if (n == 1) {
                return 0.6f;
            }
            return 0.4f;
        }

        private static int d(boolean bl, boolean bl2, boolean bl3) {
            if (bl && bl2) {
                return 0;
            }
            return 3 - ((bl ? 1 : 0) + (bl2 ? 1 : 0) + (bl3 ? 1 : 0));
        }

        public static byte a(boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6) {
            return (byte)((bl ? 1 : 0) | (bl2 ? 1 : 0) << 1 | (bl3 ? 1 : 0) << 2 | (bl4 ? 1 : 0) << 3 | (bl5 ? 1 : 0) << 4 | (bl6 ? 1 : 0) << 5);
        }

        private boolean b(C02358_UA c02358_UA) {
            switch (c02358_UA) {
                case UP: {
                    return (this.aXY & 1) == 1;
                }
                case DOWN: {
                    return (this.aXY >> 1 & 1) == 1;
                }
                case NORTH: {
                    return (this.aXY >> 2 & 1) == 1;
                }
                case SOUTH: {
                    return (this.aXY >> 3 & 1) == 1;
                }
                case EAST: {
                    return (this.aXY >> 4 & 1) == 1;
                }
                case WEST: {
                    return (this.aXY >> 5 & 1) == 1;
                }
            }
            throw new IllegalStateException();
        }

        public int getX() {
            return this.aXW;
        }

        public int getZ() {
            return this.aXX;
        }
    }
}

