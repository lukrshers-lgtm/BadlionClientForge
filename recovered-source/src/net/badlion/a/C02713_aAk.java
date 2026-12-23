/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Cache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  org.apache.commons.codec.digest.DigestUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferInt;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02714_aAl;
import net.badlion.a.C02716_aAn;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C02777_aBv;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C05125_db;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C02713_aAk {
    private static final Logger LOGGER = LogManager.getLogger(C02713_aAk.class);
    private final Cache<Integer, C02474_WK> cqa = Caffeine.newBuilder().expireAfterAccess(3L, TimeUnit.MINUTES).build();
    private final Set<Integer> cqb = new ConcurrentSkipListSet<Integer>();
    private final BlockingQueue<N03619_a> cqc = new LinkedBlockingQueue<N03619_a>();
    private final AtomicBoolean cqd = new AtomicBoolean(false);
    private final Executor cqe = C02777_aBv.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("Skin Upload Thread").build());

    public C02713_aAk() {
        Thread thread = new Thread((Runnable)new C02714_aAl(this), "High-Def-Skin-Thread");
        thread.setDaemon(true);
        thread.start();
    }

    public void c(String string, File file) {
        try {
            byte[] byArray;
            String string2;
            String string3 = file.getName();
            int n = string3.lastIndexOf(46);
            String string4 = string2 = n == -1 ? "" : string3.substring(n + 1);
            if (!string2.equalsIgnoreCase("png")) {
                LOGGER.warn("Invalid file detected for skin!");
                C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Invalid File", new Object[0])).lN(C01883_LC.b("Only PNG files with a maximum resolution of 1024x1024 are allowed.", new Object[0])).a(C03056_aHI.N04018_a.ERROR).aC(3000L).byT());
                return;
            }
            if (!this.cqd.compareAndSet(false, true)) {
                LOGGER.warn("You are already uploading a skin!");
                return;
            }
            try (FileInputStream fileInputStream = new FileInputStream(file);){
                byArray = DigestUtils.md5((InputStream)fileInputStream);
            }
            C05125_db.getInstance().getWrapper().submitHash(file.toString(), C02713_aAk.getHexString(byArray));
            this.cqe.execute(new C02716_aAn(this, string, file));
        }
        catch (Exception exception) {
            LOGGER.error("Something went wrong while trying to upload a skin! " + exception.getMessage(), (Throwable)exception);
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Error", new Object[0])).lN(C01883_LC.b("Something went wrong trying to upload a skin!", new Object[0])).a(C03056_aHI.N04018_a.ERROR).aC(3000L).byT());
            this.cqd.set(false);
        }
    }

    public BufferedImage l(BufferedImage bufferedImage) {
        bufferedImage = C05125_db.getInstance().fr().ordinal() >= C02749_aBT.v1_8.ordinal() ? this.m(bufferedImage) : this.n(bufferedImage);
        return bufferedImage;
    }

    private BufferedImage m(BufferedImage bufferedImage) {
        if (bufferedImage == null) {
            return null;
        }
        int n = bufferedImage.getWidth();
        int n2 = bufferedImage.getHeight();
        BufferedImage bufferedImage2 = new BufferedImage(n, n, 2);
        Graphics graphics = bufferedImage2.getGraphics();
        graphics.drawImage(bufferedImage, 0, 0, null);
        int n3 = n / 64;
        if (n / n2 == 2) {
            this.a(graphics, bufferedImage2, n3, 24, 48, 20, 52, 4, 16, 8, 20);
            this.a(graphics, bufferedImage2, n3, 28, 48, 24, 52, 8, 16, 12, 20);
            this.a(graphics, bufferedImage2, n3, 20, 52, 16, 64, 8, 20, 12, 32);
            this.a(graphics, bufferedImage2, n3, 24, 52, 20, 64, 4, 20, 8, 32);
            this.a(graphics, bufferedImage2, n3, 28, 52, 24, 64, 0, 20, 4, 32);
            this.a(graphics, bufferedImage2, n3, 32, 52, 28, 64, 12, 20, 16, 32);
            this.a(graphics, bufferedImage2, n3, 40, 48, 36, 52, 44, 16, 48, 20);
            this.a(graphics, bufferedImage2, n3, 44, 48, 40, 52, 48, 16, 52, 20);
            this.a(graphics, bufferedImage2, n3, 36, 52, 32, 64, 48, 20, 52, 32);
            this.a(graphics, bufferedImage2, n3, 40, 52, 36, 64, 44, 20, 48, 32);
            this.a(graphics, bufferedImage2, n3, 44, 52, 40, 64, 40, 20, 44, 32);
            this.a(graphics, bufferedImage2, n3, 48, 52, 44, 64, 52, 20, 56, 32);
        }
        graphics.dispose();
        int[] nArray = ((DataBufferInt)bufferedImage2.getRaster().getDataBuffer()).getData();
        this.b(nArray, n, n3, 0, 0, 32, 16);
        this.a(nArray, n, n3, 32, 0, 64, 32);
        this.b(nArray, n, n3, 0, 16, 64, 32);
        this.a(nArray, n, n3, 0, 32, 16, 48);
        this.a(nArray, n, n3, 16, 32, 40, 48);
        this.a(nArray, n, n3, 40, 32, 56, 48);
        this.a(nArray, n, n3, 0, 48, 16, 64);
        this.b(nArray, n, n3, 16, 48, 48, 64);
        this.a(nArray, n, n3, 48, 48, 64, 64);
        return bufferedImage2;
    }

    private BufferedImage n(BufferedImage bufferedImage) {
        if (bufferedImage == null) {
            return null;
        }
        int n = bufferedImage.getWidth();
        int n2 = bufferedImage.getWidth() / 2;
        BufferedImage bufferedImage2 = new BufferedImage(n, n2, 2);
        Graphics graphics = bufferedImage2.getGraphics();
        graphics.drawImage(bufferedImage, 0, 0, null);
        graphics.dispose();
        int[] nArray = ((DataBufferInt)bufferedImage2.getRaster().getDataBuffer()).getData();
        this.b(nArray, n, bufferedImage.getWidth() / 64, 0, 0, 32, 16);
        this.a(nArray, n, bufferedImage.getWidth() / 64, 32, 0, 64, 32);
        this.b(nArray, n, bufferedImage.getWidth() / 64, 0, 16, 64, 32);
        return bufferedImage2;
    }

    private void a(Graphics graphics, BufferedImage bufferedImage, int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9) {
        graphics.drawImage(bufferedImage, n2 * n, n3 * n, n4 * n, n5 * n, n6 * n, n7 * n, n8 * n, n9 * n, null);
    }

    private void a(int[] nArray, int n, int n2, int n3, int n4, int n5, int n6) {
        if (!this.a(nArray, n, n3 *= n2, n4 *= n2, n5 *= n2, n6 *= n2)) {
            for (int i = n3; i < n5; ++i) {
                for (int j = n4; j < n6; ++j) {
                    int n7 = i + j * n;
                    nArray[n7] = nArray[n7] & 0xFFFFFF;
                }
            }
        }
    }

    private void b(int[] nArray, int n, int n2, int n3, int n4, int n5, int n6) {
        n4 *= n2;
        n5 *= n2;
        n6 *= n2;
        for (int i = n3 *= n2; i < n5; ++i) {
            for (int j = n4; j < n6; ++j) {
                int n7 = i + j * n;
                nArray[n7] = nArray[n7] | 0xFF000000;
            }
        }
    }

    private boolean a(int[] nArray, int n, int n2, int n3, int n4, int n5) {
        for (int i = n2; i < n4; ++i) {
            for (int j = n3; j < n5; ++j) {
                int n6 = nArray[i + j * n];
                if ((n6 >> 24 & 0xFF) >= 128) continue;
                return true;
            }
        }
        return false;
    }

    public C02474_WK hz(int n) {
        return (C02474_WK)this.cqa.getIfPresent((Object)n);
    }

    public C02474_WK G(UUID uUID) {
        List<C02804_aCV> list;
        List<C02804_aCV> list2 = list = C05125_db.minecraft.lT().getPlayerUUID().equals(uUID) ? C05125_db.getInstance().eY().bse() : C05125_db.getInstance().eY().H(uUID);
        if (list != null) {
            for (C02804_aCV c02804_aCV : list) {
                if (c02804_aCV.brw() != C03374_aNI.HD_SKIN) continue;
                C02474_WK c02474_WK = (C02474_WK)this.cqa.getIfPresent((Object)c02804_aCV.brv());
                if (c02474_WK == null && !this.cqb.contains(c02804_aCV.brv())) {
                    String string = c02804_aCV.brx().get("skinUrl").getAsJsonPrimitive().getAsString();
                    this.i(c02804_aCV.brv(), string);
                }
                return c02474_WK;
            }
        }
        return null;
    }

    public void boZ() {
        this.cqa.invalidateAll();
        this.cqc.clear();
        this.cqb.clear();
    }

    public void i(int n, String string) {
        if (this.cqa.getIfPresent((Object)n) == null && !this.cqb.contains(n)) {
            this.cqb.add(n);
            this.cqc.add(new N03619_a(n, string));
        }
    }

    public AtomicBoolean bpa() {
        return this.cqd;
    }

    private static String getHexString(byte[] byArray) {
        StringBuilder stringBuilder = new StringBuilder(byArray.length * 2);
        for (int i = 0; i < byArray.length; ++i) {
            stringBuilder.append(Integer.toString((byArray[i] & 0xFF) + 256, 16).substring(1));
        }
        return stringBuilder.toString();
    }

    static /* synthetic */ BlockingQueue a(C02713_aAk c02713_aAk) {
        return c02713_aAk.cqc;
    }

    static /* synthetic */ Cache b(C02713_aAk c02713_aAk) {
        return c02713_aAk.cqa;
    }

    static /* synthetic */ Set c(C02713_aAk c02713_aAk) {
        return c02713_aAk.cqb;
    }

    static /* synthetic */ Logger vV() {
        return LOGGER;
    }

    static /* synthetic */ AtomicBoolean d(C02713_aAk c02713_aAk) {
        return c02713_aAk.cqd;
    }

    private static class N03619_a {
        private final int id;
        private final String url;

        public N03619_a(int n, String string) {
            this.id = n;
            this.url = string;
        }

        public String getUrl() {
            return this.url;
        }

        public int getId() {
            return this.id;
        }
    }
}

