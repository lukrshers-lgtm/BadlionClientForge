/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.Nullable
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import net.badlion.a.C02473_WJ;
import net.badlion.a.C02474_WK;
import net.badlion.a.C03343_aMe;
import net.badlion.a.C03344_aMf;
import net.badlion.a.C03355_aMq;
import net.badlion.a.C03416_aNy;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.hooks.C06407_o;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public class C03262_aLC
extends C03343_aMe {
    private static final Logger LOGGER = LogManager.getLogger(C03262_aLC.class);
    private final C03344_aMf<C02474_WK> cNE = new C03344_aMf();
    private final C03344_aMf<C02474_WK> cNF = new C03344_aMf();
    private final C03344_aMf<Integer> cNG = new C03344_aMf();
    private final C03344_aMf<Integer> cNH = new C03344_aMf();
    private final C03344_aMf<Integer> cNa = new C03344_aMf();
    private final C03344_aMf<Integer> cNb = new C03344_aMf();
    private final C03344_aMf<Integer> cNI = new C03344_aMf<Integer>(1);
    private final C03344_aMf<Boolean> cNJ = new C03344_aMf<Boolean>(false);
    private final C03344_aMf<Integer> cNK = new C03344_aMf<Integer>(0);
    private int alI = -1;
    private N04295_a[] cNL;
    private int cNM;
    private ByteBuffer cNN;
    private ByteBuffer cNO;

    @Override
    protected void bED() {
        this.a("from", this.cNE, C03355_aMq.cQu);
        this.a("to", this.cNF, C03355_aMq.cQt);
        this.a("x", this.cNG, C03355_aMq.cQp);
        this.a("y", this.cNH, C03355_aMq.cQp);
        this.a("w", this.cNa, C03355_aMq.cQp);
        this.a("h", this.cNb, C03355_aMq.cQp);
        this.a("duration", this.cNI, C03355_aMq.cQp);
        this.a("interpolate", this.cNJ, C03355_aMq.cQo);
        this.a("skip", this.cNK, C03355_aMq.cQp);
    }

    public boolean init() {
        int n;
        Integer n2;
        this.alI = C05125_db.minecraft.UN().b(this.cNF.get(), true);
        if (this.alI == -1) {
            LOGGER.error("Failed to load image {}", (Object)this.cNF.get());
            return false;
        }
        BufferedImage bufferedImage = this.a(this.cNE);
        if (bufferedImage == null) {
            return false;
        }
        LOGGER.info("Loading custom animation from {} to {}", (Object)this.cNE.get(), (Object)this.cNF.get());
        int[] nArray = C06407_o.getPixelData(bufferedImage);
        int n3 = Math.max(nArray.length / (this.cNb.get() * this.cNa.get() * 4), 1);
        if (nArray.length % n3 != 0) {
            LOGGER.error("Invalid texture length {}", (Object)this.cNE.get());
        }
        int n4 = nArray.length / n3;
        Map<String, String> map = this.bGs().getProperties();
        if (map.get("tile.0") != null) {
            int n5 = 0;
            while (map.get("tile." + n5) != null) {
                n4 = n5 + 1;
                ++n5;
            }
        }
        int n6 = (n2 = this.cNI.get()) != null ? n2 : 1;
        ArrayList<N04295_a> arrayList = new ArrayList<N04295_a>();
        for (int i = 0; i < n4; ++i) {
            String string = map.get("tile." + i);
            int n7 = C03262_aLC.M(string, i);
            String string2 = map.get("duration." + i);
            n = Math.max(C03262_aLC.M(string2, n6), 1);
            arrayList.add(new N04295_a(n7, n));
        }
        this.cNL = arrayList.toArray(new N04295_a[0]);
        this.cNN = BufferUtils.createByteBuffer((int)(nArray.length * 4));
        for (int n8 : nArray) {
            n = n8 >> 24 & 0xFF;
            int n9 = n8 >> 16 & 0xFF;
            int n10 = n8 >> 8 & 0xFF;
            int n11 = n8 & 0xFF;
            this.cNN.put((byte)n9);
            this.cNN.put((byte)n10);
            this.cNN.put((byte)n11);
            this.cNN.put((byte)n);
        }
        this.cNN.flip();
        if (Boolean.TRUE.equals(this.cNJ.get())) {
            this.cNO = BufferUtils.createByteBuffer((int)(nArray.length * 4));
        }
        return true;
    }

    @Nullable
    private BufferedImage a(C03344_aMf<C02474_WK> c03344_aMf) {
        try {
            C02473_WJ c02473_WJ = C05125_db.minecraft.UO().o(c03344_aMf.get());
            if (c02473_WJ == null) {
                LOGGER.error("Failed to load custom animation from {}", (Object)c03344_aMf.get());
                return null;
            }
            return C06407_o.readBufferedImage(c02473_WJ.getInputStream());
        }
        catch (IOException iOException) {
            LOGGER.error("Failed to load custom animation to {}", (Object)c03344_aMf.get());
            return null;
        }
    }

    private boolean bFC() {
        N04295_a n04295_a = this.bFD();
        if (n04295_a == null) {
            return false;
        }
        ++n04295_a.counter;
        if (n04295_a.counter < n04295_a.duration) {
            return Boolean.TRUE.equals(this.cNJ.get());
        }
        n04295_a.counter = 0;
        ++this.cNM;
        if (this.cNM >= this.cNL.length) {
            this.cNM = 0;
        }
        return true;
    }

    @Nullable
    private N04295_a bFD() {
        return this.iV(this.cNM);
    }

    @Nullable
    private N04295_a iV(int n) {
        if (this.cNL.length == 0) {
            return null;
        }
        if (n < 0 || n >= this.cNL.length) {
            n = 0;
        }
        return this.cNL[n];
    }

    void bey() {
        if (this.bFC()) {
            N04295_a n04295_a = this.bFD();
            if (n04295_a == null) {
                return;
            }
            boolean bl = C03416_aNy.aa(this.cNF.get());
            int n = this.cNa.get() * this.cNb.get() * 4;
            if (bl) {
                int n2 = n * n04295_a.index;
                if (n2 + n <= this.cNN.limit() && Boolean.TRUE.equals(this.cNJ.get()) && n04295_a.counter > 0) {
                    int n3 = Objects.requireNonNull(this.cNK.get(), "Interpolate skip should not be null here");
                    if (n3 <= 1 || n04295_a.counter % n3 == 0) {
                        N04295_a n04295_a2 = this.iV(this.cNM + 1);
                        if (n04295_a2 == null) {
                            return;
                        }
                        this.a(n04295_a, n, n2, n04295_a2);
                    }
                } else if (n2 + n <= this.cNN.limit()) {
                    this.cNN.position(n2);
                    GL11.glBindTexture((int)3553, (int)this.alI);
                    GL11.glTexSubImage2D((int)3553, (int)0, (int)this.cNG.get(), (int)this.cNH.get(), (int)this.cNa.get(), (int)this.cNb.get(), (int)6408, (int)5121, (ByteBuffer)this.cNN);
                    GL11.glBindTexture((int)3553, (int)0);
                }
            }
        }
    }

    private void a(N04295_a n04295_a, int n, int n2, N04295_a n04295_a2) {
        double d2 = 1.0 * (double)n04295_a.counter / (double)n04295_a.duration;
        int n3 = n * n04295_a2.index;
        if (n3 + n <= this.cNN.limit()) {
            this.cNO.clear();
            for (int i = 0; i < n; ++i) {
                int n4 = this.cNN.get(n2 + i) & 0xFF;
                int n5 = this.cNN.get(n3 + i) & 0xFF;
                int n6 = this.a(n4, n5, d2);
                this.cNO.put((byte)n6);
            }
            this.cNO.flip();
            GL11.glBindTexture((int)3553, (int)this.alI);
            GL11.glTexSubImage2D((int)3553, (int)0, (int)this.cNG.get(), (int)this.cNH.get(), (int)this.cNa.get(), (int)this.cNb.get(), (int)6408, (int)5121, (ByteBuffer)this.cNO);
            GL11.glBindTexture((int)3553, (int)0);
        }
    }

    public C03344_aMf<C02474_WK> bFE() {
        return this.cNF;
    }

    public int bFF() {
        return this.alI;
    }

    private int a(int n, int n2, double d2) {
        return (int)((double)n * (1.0 - d2) + (double)n2 * d2);
    }

    private static int M(String string, int n) {
        try {
            return Integer.parseInt(string);
        }
        catch (NumberFormatException numberFormatException) {
            return n;
        }
    }

    private static class N04295_a {
        private final int index;
        private final int duration;
        private int counter;

        public N04295_a(int n, int n2) {
            this.index = n;
            this.duration = n2;
            this.counter = 0;
        }
    }
}

