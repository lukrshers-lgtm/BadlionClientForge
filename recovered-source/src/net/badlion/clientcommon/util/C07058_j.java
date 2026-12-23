/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  org.apache.commons.codec.digest.DigestUtils
 *  org.apache.commons.lang3.SystemUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL30
 */
package net.badlion.clientcommon.util;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.nio.channels.Channels;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import javax.imageio.ImageIO;
import net.badlion.a.C01931_Ly;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02524_XH;
import net.badlion.a.C05125_db;
import net.badlion.a.C05131_dh;
import net.badlion.a.C05147_dx;
import net.badlion.a.C05270_gN;
import net.badlion.a.C05424_jI;
import net.badlion.a.C05425_jJ;
import net.badlion.a.C05439_jX;
import net.badlion.clientcommon.hooks.C06407_o;
import net.badlion.clientcommon.type.cosmetics.load.AVIFInfo;
import net.badlion.clientcommon.util.C06967_b;
import net.badlion.clientcommon.util.C07059_k;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.commons.lang3.SystemUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;

public abstract class C07058_j {
    private static final N08653_d cCE = new N08653_d(-1, null);
    private static final ExecutorService cCF = Executors.newFixedThreadPool(C02524_XH.O(Runtime.getRuntime().availableProcessors() / 3, 2, 4), new ThreadFactoryBuilder().setNameFormat("Badlion Texture Thread %d").build());
    protected static final Logger LOGGER = LogManager.getLogger(C07058_j.class);
    private static final File cCG = new File(C05125_db.minecraft.UF(), "assets/images");
    private static final IntBuffer cCH = BufferUtils.createIntBuffer((int)250);
    private final AtomicInteger cCI = new AtomicInteger(0);
    protected final Map<String, N08653_d> cCJ = new ConcurrentHashMap<String, N08653_d>(200, 0.75f, C01931_Ly.arN);
    protected final Map<String, C05147_dx> cCK = new ConcurrentHashMap<String, C05147_dx>(200, 0.75f, C01931_Ly.arN);
    protected boolean lF = false;
    protected boolean cCL = true;
    private final Map<String, N08651_b> cCM = new ConcurrentHashMap<String, N08651_b>();
    private final Queue<N08652_c> cCN = new ConcurrentLinkedDeque<N08652_c>();
    private final Queue<Runnable> cCO = new ConcurrentLinkedDeque<Runnable>();
    private int cCP = 4;

    public void init() {
        GL11.glGenTextures((IntBuffer)cCH);
    }

    public void bAb() {
        Object object;
        int n = 0;
        int n2 = 1;
        if (C05125_db.getInstance().fI().p(C05439_jX.class) || C05125_db.getInstance().fI().p(C05425_jJ.class) || C05125_db.getInstance().fI().p(C05424_jI.class)) {
            n2 *= 4;
        }
        while (n < n2 * this.cCP && !this.cCN.isEmpty()) {
            object = this.cCN.poll();
            ++n;
            if (((N08652_c)object).cCQ) {
                this.a((N08652_c)object);
                continue;
            }
            cCF.execute(() -> this.c((N08652_c)object));
        }
        for (n = 0; n < n2 && !this.cCO.isEmpty(); ++n) {
            object = this.cCO.poll();
            if (object == null) continue;
            object.run();
        }
    }

    public void id(int n) {
        this.cCP = n;
    }

    public boolean lZ(String string) {
        return this.mb(string) != -1;
    }

    public final boolean c(C05270_gN c05270_gN) {
        return this.lZ(c05270_gN.nz());
    }

    public final C05147_dx ma(String string) {
        return this.cCK.get(string);
    }

    protected final int mb(String string) {
        int n = this.mc(string);
        if (n != -1) {
            C05125_db.iW.aen();
            C05125_db.iW.cw(n);
            return n;
        }
        return -1;
    }

    public int mc(String string) {
        N08653_d n08653_d = this.cCJ.get(string);
        if (n08653_d != null && n08653_d != cCE) {
            return n08653_d.Da();
        }
        C05147_dx c05147_dx = this.cCK.get(string);
        if (c05147_dx != null) {
            return c05147_dx.P(0);
        }
        return -1;
    }

    public boolean md(String string) {
        N08653_d n08653_d = this.cCJ.get(string);
        if (n08653_d != null && n08653_d != cCE) {
            return true;
        }
        return this.cCK.containsKey(string);
    }

    public boolean isRegistered(String string) {
        return this.cCJ.containsKey(string);
    }

    public void e(String string, BufferedImage bufferedImage) {
        N08651_b n08651_b = this.cCM.get(string);
        if (n08651_b != null) {
            n08651_b.deleted = false;
        } else {
            this.cCM.put(string, new N08651_b(null));
        }
        C05125_db.jp.l(() -> this.a(string, bufferedImage, bufferedImage.getWidth(), bufferedImage.getHeight(), true, true, true));
    }

    public long s(BufferedImage bufferedImage) {
        return 0L;
    }

    public void aD(long l) {
    }

    private boolean me(String string) {
        N08651_b n08651_b = this.cCM.get(string);
        if (n08651_b != null && n08651_b.deleted) {
            this.cCM.remove(string);
            return false;
        }
        return true;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void a(String string, ByteBuffer[] byteBufferArray, AVIFInfo aVIFInfo, boolean bl, boolean bl2, boolean bl3) {
        Object object;
        block9: {
            if (this.me(string)) break block9;
            C05131_dh c05131_dh = C05125_db.getInstance().getWrapper();
            for (ByteBuffer byteBuffer : byteBufferArray) {
                c05131_dh.deleteResource(byteBuffer);
            }
            return;
        }
        try {
            object = new int[byteBufferArray.length];
            int n = aVIFInfo.getWidth();
            int n2 = aVIFInfo.getHeight();
            C07058_j.bAd();
            for (int i = 0; i < byteBufferArray.length; ++i) {
                int n3 = GL11.glGenTextures();
                GL11.glBindTexture((int)3553, (int)n3);
                GL11.glTexImage2D((int)3553, (int)0, (int)32856, (int)n, (int)n2, (int)0, (int)6408, (int)5121, (ByteBuffer)byteBufferArray[i]);
                if (bl3 && (C05125_db.iW.aeB() || SystemUtils.IS_OS_MAC_OSX)) {
                    GL30.glGenerateMipmap((int)3553);
                    GL11.glTexParameteri((int)3553, (int)10241, (int)(bl ? 9987 : 9984));
                } else {
                    GL11.glTexParameteri((int)3553, (int)10241, (int)(bl ? 9729 : 9728));
                }
                GL11.glTexParameteri((int)3553, (int)33085, (int)6);
                GL11.glTexParameteri((int)3553, (int)10240, (int)(bl2 ? 9729 : 9728));
                GL11.glTexParameteri((int)3553, (int)10242, (int)33071);
                GL11.glTexParameteri((int)3553, (int)10243, (int)33071);
                object[i] = n3;
            }
            C05125_db.getInstance().fp().gj().b("image-allocation-avif", 4L * (long)n * (long)n2 * (long)byteBufferArray.length);
            C05125_db.iW.cw(0);
            this.cCK.put(string, new C05147_dx((int[])object, new N08650_a(n, n2)));
            this.cCM.remove(string);
        }
        catch (Throwable throwable) {
            C05131_dh c05131_dh = C05125_db.getInstance().getWrapper();
            for (ByteBuffer byteBuffer : byteBufferArray) {
                c05131_dh.deleteResource(byteBuffer);
            }
            throw throwable;
        }
        object = C05125_db.getInstance().getWrapper();
        for (ByteBuffer byteBuffer : byteBufferArray) {
            object.deleteResource(byteBuffer);
        }
    }

    private void a(String string, BufferedImage bufferedImage, int n, int n2, boolean bl, boolean bl2, boolean bl3) {
        ByteBuffer byteBuffer;
        long l;
        if (!this.me(string)) {
            return;
        }
        if (C05125_db.getInstance().fr().is1_14AndUp()) {
            l = this.s(bufferedImage);
            byteBuffer = null;
        } else {
            l = 0L;
            byteBuffer = ByteBuffer.allocateDirect(bufferedImage.getWidth() * bufferedImage.getHeight() * 4);
            C07058_j.a(byteBuffer, bufferedImage);
        }
        this.cCO.add(() -> {
            if (!this.me(string)) {
                this.aD(l);
                return;
            }
            this.a(string, byteBuffer, n, n2, bl, bl2, bl3, l);
        });
    }

    private void a(String string, ByteBuffer byteBuffer, int n, int n2, boolean bl, boolean bl2, boolean bl3, long l) {
        C07058_j.bAd();
        int n3 = cCH.hasRemaining() ? cCH.get() : GL11.glGenTextures();
        C05125_db.iW.cw(n3);
        if (l != 0L) {
            GL11.glTexImage2D((int)3553, (int)0, (int)32856, (int)n, (int)n2, (int)0, (int)6408, (int)5121, (long)l);
            this.aD(l);
        } else {
            GL11.glTexImage2D((int)3553, (int)0, (int)32856, (int)n, (int)n2, (int)0, (int)6408, (int)5121, (ByteBuffer)byteBuffer);
        }
        if (bl3 && (C05125_db.iW.aeB() || SystemUtils.IS_OS_MAC_OSX)) {
            GL30.glGenerateMipmap((int)3553);
            GL11.glTexParameteri((int)3553, (int)10241, (int)(bl ? 9987 : 9984));
        } else {
            GL11.glTexParameteri((int)3553, (int)10241, (int)(bl ? 9729 : 9728));
        }
        GL11.glTexParameteri((int)3553, (int)10242, (int)33071);
        GL11.glTexParameteri((int)3553, (int)10243, (int)33071);
        GL11.glTexParameteri((int)3553, (int)10240, (int)(bl2 ? 9729 : 9728));
        GL11.glTexParameteri((int)3553, (int)33085, (int)6);
        C05125_db.iW.cw(0);
        N08650_a n08650_a = new N08650_a(n, n2);
        this.cCJ.put(string, new N08653_d(n3, n08650_a));
        this.cCM.remove(string);
        C05125_db.getInstance().fp().gj().b("image-allocation", 4L * (long)n * (long)n2);
    }

    public String bAc() {
        return "badlion_resource_" + this.cCI.getAndIncrement();
    }

    public String mf(String string) {
        return this.s(string, false);
    }

    public String s(String string, boolean bl) {
        String string2 = this.bAc();
        return this.d(string2, string, bl);
    }

    public String ad(String string, String string2) {
        return this.d(string, string2, false);
    }

    public String d(String string, String string2, boolean bl) {
        return this.a(string, string2, true, true, true, bl);
    }

    public String a(String string, String string2, boolean bl, boolean bl2) {
        return this.a(string, string2, bl, bl2, true);
    }

    public String a(String string, String string2, boolean bl, boolean bl2, boolean bl3) {
        return this.a(string, string2, bl, bl2, bl3, false);
    }

    public String a(String string, String string2, boolean bl, boolean bl2, boolean bl3, boolean bl4) {
        return this.a(string, "minecraft", string2, bl, bl2, bl3, bl4);
    }

    public String a(String string, String string2, String string3, boolean bl, boolean bl2, boolean bl3, boolean bl4) {
        return this.a(string, string2, string3, bl, bl2, bl3, bl4, false);
    }

    public String a(String string, String string2, String string3, boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5) {
        if (!this.cCJ.containsKey(string)) {
            N08651_b n08651_b;
            this.cCJ.put(string, cCE);
            N08652_c n08652_c = new N08652_c(string, string2, string3, bl4, bl, bl2, bl3);
            if (bl5) {
                n08652_c.hy(true);
            }
            if ((n08651_b = this.cCM.get(n08652_c.key)) != null) {
                n08651_b.deleted = false;
            } else {
                this.cCM.put(n08652_c.key, new N08651_b(null));
                this.cCN.add(n08652_c);
            }
        }
        return string;
    }

    public void mg(String string) {
        N08653_d n08653_d = this.cCJ.remove(string);
        if (n08653_d != null && n08653_d != cCE) {
            C05125_db.iW.df(n08653_d.aaS);
            C05125_db.getInstance().fp().gj().c("image-allocation", 4L * (long)n08653_d.hL.height * (long)n08653_d.hL.width);
            return;
        }
        C05147_dx c05147_dx = this.cCK.remove(string);
        long l = 0L;
        if (c05147_dx != null) {
            for (int n : c05147_dx.gx()) {
                C05125_db.iW.df(n);
                l += 4L * (long)c05147_dx.eK().width * (long)c05147_dx.eK().height;
            }
        }
        C05125_db.getInstance().fp().gj().c("image-allocation-avif", l);
        N08651_b n08651_b = this.cCM.get(string);
        if (n08651_b != null) {
            n08651_b.deleted = true;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void a(N08652_c n08652_c) {
        String string = n08652_c.tg;
        try {
            BufferedImage bufferedImage = null;
            if (string.endsWith(".avif")) {
                if (n08652_c.tk) {
                    throw new IllegalStateException("Cannot load avif from remote (or can we?)");
                }
                AVIFInfo aVIFInfo = new AVIFInfo();
                InputStream inputStream = C07072_x.ae(n08652_c.domain, string);
                if (inputStream != null) {
                    ByteBuffer byteBuffer;
                    try {
                        byteBuffer = C07058_j.i(inputStream);
                    }
                    finally {
                        C07072_x.M(inputStream);
                    }
                    C05131_dh c05131_dh = C05125_db.getInstance().getWrapper();
                    ByteBuffer[] byteBufferArray = c05131_dh.loadResource(byteBuffer, aVIFInfo);
                    C05125_db.jp.m(() -> this.a(n08652_c.key, byteBufferArray, aVIFInfo, n08652_c.th, n08652_c.ti, n08652_c.tj));
                    return;
                }
            } else if (n08652_c.tk) {
                bufferedImage = C07058_j.kK(string);
            } else {
                InputStream inputStream = C07072_x.ae(n08652_c.domain, string);
                if (inputStream != null) {
                    bufferedImage = C06407_o.readBufferedImage(inputStream);
                }
            }
            if (bufferedImage == null) {
                LOGGER.info("Failed to Load Resource: {} /assets/{}/{}", (Object)n08652_c.key, (Object)n08652_c.domain, (Object)string);
                this.cCJ.remove(n08652_c.key);
                this.cCM.remove(n08652_c.key);
                return;
            }
            this.a(n08652_c.key, bufferedImage, bufferedImage.getWidth(), bufferedImage.getHeight(), n08652_c.th, n08652_c.ti, n08652_c.tj);
        }
        catch (Exception exception) {
            if (!n08652_c.cCQ || n08652_c.bAg() >= 3) {
                this.cCJ.remove(n08652_c.key);
                this.cCM.remove(n08652_c.key);
                LOGGER.warn("Something went wrong loading Badlion resource: {}", (Object)string, (Object)exception);
            }
            LOGGER.warn("Something went wrong loading Badlion resource: {}  but retrying! {}", (Object)string, (Object)exception);
            C05125_db.jp.b(() -> this.a(n08652_c), 100L);
        }
    }

    public void a(String string, N08653_d n08653_d) {
        this.cCJ.put(string, n08653_d);
    }

    public static int a(int n, ByteBuffer byteBuffer, int n2, int n3, boolean bl, boolean bl2) {
        C07058_j.a(n, 0, n2, n3, 1.0f);
        return C07058_j.a(n, byteBuffer, n2, n3, 0, 0, bl, bl2);
    }

    public static int b(int n, BufferedImage bufferedImage, boolean bl, boolean bl2) {
        C07058_j.a(n, 0, bufferedImage.getWidth(), bufferedImage.getHeight(), 1.0f);
        return C07058_j.b(n, bufferedImage, 0, 0, bl, bl2);
    }

    private static void a(int n, int n2, int n3, int n4, float f2) {
        C05125_db.iW.df(n);
        C05125_db.iW.cw(n);
        GL11.glTexImage2D((int)3553, (int)0, (int)32856, (int)n3, (int)n4, (int)0, (int)32993, (int)33639, (IntBuffer)null);
    }

    private static int b(int n, BufferedImage bufferedImage, int n2, int n3, boolean bl, boolean bl2) {
        C05125_db.iW.cw(n);
        C07058_j.b(bufferedImage, n2, n3, bl, bl2);
        if (C05125_db.iW.aeB() || SystemUtils.IS_OS_MAC_OSX) {
            GL30.glGenerateMipmap((int)3553);
        } else {
            GL11.glTexParameteri((int)3553, (int)10241, (int)9729);
            GL11.glTexParameteri((int)3553, (int)10240, (int)9729);
        }
        return n;
    }

    private static int a(int n, ByteBuffer byteBuffer, int n2, int n3, int n4, int n5, boolean bl, boolean bl2) {
        C05125_db.iW.cw(n);
        C07058_j.a(byteBuffer, n2, n3, n4, n5, bl, bl2);
        if (C05125_db.iW.aeB() || SystemUtils.IS_OS_MAC_OSX) {
            GL30.glGenerateMipmap((int)3553);
        } else {
            GL11.glTexParameteri((int)3553, (int)10241, (int)9729);
            GL11.glTexParameteri((int)3553, (int)10240, (int)9729);
        }
        return n;
    }

    private static void b(BufferedImage bufferedImage, int n, int n2, boolean bl, boolean bl2) {
        int n3 = bufferedImage.getWidth();
        int n4 = bufferedImage.getHeight();
        int n5 = 0x400000 / n3;
        int[] nArray = new int[n5 * n3];
        GL11.glTexParameteri((int)3553, (int)10241, (int)9987);
        C07058_j.setTextureClamped(bl2);
        for (int i = 0; i < n3 * n4; i += n3 * n5) {
            int n6 = i / n3;
            int n7 = Math.min(n5, n4 - n6);
            int n8 = n3 * n7;
            bufferedImage.getRGB(0, n6, n3, n7, nArray, 0, n3);
            C07058_j.b(nArray, n8);
            GL11.glTexSubImage2D((int)3553, (int)0, (int)n, (int)(n2 + n6), (int)n3, (int)n7, (int)32993, (int)33639, (IntBuffer)C06407_o.ape);
        }
    }

    private static void a(ByteBuffer byteBuffer, int n, int n2, int n3, int n4, boolean bl, boolean bl2) {
        int n5 = 0x400000 / n;
        GL11.glTexParameteri((int)3553, (int)10241, (int)9987);
        C07058_j.setTextureClamped(bl2);
        for (int i = 0; i < n * n2; i += n * n5) {
            int n6 = i / n;
            int n7 = Math.min(n5, n2 - n6);
            GL11.glTexSubImage2D((int)3553, (int)0, (int)n3, (int)(n4 + n6), (int)n, (int)n7, (int)32993, (int)33639, (ByteBuffer)byteBuffer);
        }
    }

    private static void hx(boolean bl) {
        int n;
        int n2;
        if (bl) {
            n2 = 9987;
            n = 9729;
        } else {
            n2 = 9986;
            n = 9728;
        }
        GL11.glTexParameteri((int)3553, (int)10241, (int)n2);
        GL11.glTexParameteri((int)3553, (int)10240, (int)n);
    }

    private static void setTextureClamped(boolean bl) {
        if (bl) {
            GL11.glTexParameteri((int)3553, (int)10242, (int)10496);
            GL11.glTexParameteri((int)3553, (int)10243, (int)10496);
        } else {
            GL11.glTexParameteri((int)3553, (int)10242, (int)10497);
            GL11.glTexParameteri((int)3553, (int)10243, (int)10497);
        }
    }

    private static void b(int[] nArray, int n) {
        C07058_j.f(nArray, 0, n);
    }

    private static void f(int[] nArray, int n, int n2) {
        int[] nArray2 = nArray;
        if (C05125_db.minecraft.getGameSettings().agt()) {
            nArray2 = C07058_j.r(nArray);
        }
        C06407_o.ape.clear();
        C06407_o.ape.put(nArray2, n, n2);
        C06407_o.ape.position(0).limit(n2);
    }

    private static int[] r(int[] nArray) {
        int[] nArray2 = new int[nArray.length];
        for (int i = 0; i < nArray.length; ++i) {
            int n = nArray[i] >> 24 & 0xFF;
            int n2 = nArray[i] >> 16 & 0xFF;
            int n3 = nArray[i] >> 8 & 0xFF;
            int n4 = nArray[i] & 0xFF;
            int n5 = (n2 * 30 + n3 * 59 + n4 * 11) / 100;
            int n6 = (n2 * 30 + n3 * 70) / 100;
            int n7 = (n2 * 30 + n4 * 70) / 100;
            nArray2[i] = n << 24 | n5 << 16 | n6 << 8 | n7;
        }
        return nArray2;
    }

    public static BufferedImage kK(String string) {
        BufferedImage bufferedImage = null;
        if (!cCG.exists() && !cCG.mkdirs()) {
            LOGGER.warn("Unable to create './assets/images/' directories");
        }
        File file = new File(cCG, DigestUtils.shaHex((String)string));
        try {
            if (file.exists()) {
                bufferedImage = ImageIO.read(file);
                return bufferedImage;
            }
        }
        catch (IOException iOException) {
            LOGGER.warn("Unable to load image from cache, but file exists", (Throwable)iOException);
        }
        try {
            URL uRL = new URL(string);
            bufferedImage = C07072_x.b(uRL);
            ImageIO.write((RenderedImage)bufferedImage, "png", file);
        }
        catch (IOException iOException) {
            LOGGER.warn("Unable to load image from URL", (Throwable)iOException);
        }
        return bufferedImage;
    }

    public abstract C02474_WK eN();

    public abstract boolean a(C02474_WK var1);

    public abstract boolean a(C02474_WK var1, boolean var2);

    public abstract boolean b(C02474_WK var1);

    public abstract void d(C02474_WK var1);

    public abstract N08650_a c(C02474_WK var1);

    public N08650_a mh(String string) {
        N08653_d n08653_d = this.cCJ.get(string);
        if (n08653_d != null && n08653_d != cCE) {
            return n08653_d.hL;
        }
        C05147_dx c05147_dx = this.cCK.get(string);
        if (c05147_dx != null) {
            return c05147_dx.eK();
        }
        return null;
    }

    private static void bAd() {
        GL11.glPixelStorei((int)3314, (int)0);
        GL11.glPixelStorei((int)3316, (int)0);
        GL11.glPixelStorei((int)3315, (int)0);
        GL11.glPixelStorei((int)3317, (int)4);
    }

    public static void a(ByteBuffer byteBuffer, BufferedImage bufferedImage) {
        byteBuffer.clear();
        int n = bufferedImage.getWidth();
        int n2 = bufferedImage.getHeight();
        int[] nArray = C06407_o.getPixelData(bufferedImage);
        for (int i = 0; i < n2; ++i) {
            for (int j = 0; j < n; ++j) {
                int n3 = nArray[i * n + j];
                byteBuffer.put((byte)(n3 >> 16 & 0xFF));
                byteBuffer.put((byte)(n3 >> 8 & 0xFF));
                byteBuffer.put((byte)(n3 & 0xFF));
                byteBuffer.put((byte)(n3 >> 24 & 0xFF));
            }
        }
        byteBuffer.flip();
    }

    public static ByteBuffer i(InputStream inputStream) {
        ByteBuffer byteBuffer = ByteBuffer.allocateDirect(inputStream.available());
        Channels.newChannel(inputStream).read(byteBuffer);
        return byteBuffer;
    }

    public C02474_WK bAe() {
        return C06967_b.cCg;
    }

    public boolean bAf() {
        return !this.cCN.isEmpty() || !this.cCO.isEmpty() || !this.cCM.isEmpty();
    }

    private /* synthetic */ void c(N08652_c n08652_c) {
        if (!this.me(n08652_c.key)) {
            return;
        }
        this.a(n08652_c);
    }

    private static final class N08651_b {
        private volatile boolean deleted;

        private N08651_b() {
        }

        /* synthetic */ N08651_b(C07059_k c07059_k) {
            this();
        }
    }

    public static class N08650_a {
        private final int width;
        private final int height;

        public N08650_a(int n, int n2) {
            this.width = n;
            this.height = n2;
        }

        public int getWidth() {
            return this.width;
        }

        public int getHeight() {
            return this.height;
        }
    }

    public static final class N08653_d {
        private final int aaS;
        private final N08650_a hL;

        public N08653_d(int n, N08650_a n08650_a) {
            this.aaS = n;
            this.hL = n08650_a;
        }

        public int Da() {
            return this.aaS;
        }
    }

    private static class N08652_c {
        private final String key;
        private final String domain;
        private final String tg;
        private final boolean tk;
        private final boolean th;
        private final boolean ti;
        private final boolean tj;
        private boolean cCQ = false;
        private int cCR = 0;

        public N08652_c(String string, String string2, String string3, boolean bl, boolean bl2, boolean bl3, boolean bl4) {
            this.key = string;
            this.domain = string2;
            this.tg = string3;
            this.tk = bl;
            this.th = bl2;
            this.ti = bl3;
            this.tj = bl4;
        }

        public void hy(boolean bl) {
            this.cCQ = bl;
        }

        public int bAg() {
            return this.cCR++;
        }
    }
}

