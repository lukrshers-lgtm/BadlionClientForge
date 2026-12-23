/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.util.LinkedList;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import net.badlion.a.C02462_Vz;
import net.badlion.a.C02777_aBv;
import net.badlion.a.C03896_afR;
import net.badlion.a.C03898_afT;
import net.badlion.a.C03899_afU;
import net.badlion.a.C03900_afV;
import net.badlion.a.C03901_afW;
import net.badlion.a.C03902_afX;
import net.badlion.a.C03934_agC;
import net.badlion.a.C03955_agX;
import net.badlion.a.C03958_aga;
import net.badlion.a.C03959_agb;
import net.badlion.a.C03961_agd;
import net.badlion.a.C03963_agf;
import net.badlion.a.C04007_ahW;
import net.badlion.a.C04009_ahY;
import net.badlion.a.C04069_aif;
import net.badlion.a.C04070_aig;
import net.badlion.a.C04071_aih;
import net.badlion.a.C04072_aii;
import net.badlion.a.C04074_aik;
import net.badlion.a.C04078_aio;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07072_x;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class C03897_afS {
    public static final String bcf = "~~replay~~";
    private static final Logger LOGGER = LogManager.getLogger(C03897_afS.class);
    public static final ExecutorService bcg = C02777_aBv.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("Replay Save Thread").build());
    public static String bch = "";
    public static volatile boolean bci;
    private C04074_aik bcj = C04074_aik.NONE;
    protected boolean bck;
    protected long bcl;
    protected long bcm = -1L;
    protected int compressionThreshold;
    private final C03959_agb bcn;
    private final C03961_agd bco;
    private final Lock bcp;
    public C03955_agX bcq;
    protected Map<Integer, String> bcr;
    private int bcs;
    protected C03896_afR bct;
    protected C04007_ahW Nh;
    private C04069_aif bcu;
    private ExecutorService bcv;
    private ExecutorService bcw;
    private Future<?> bcx;
    private C03963_agf bcy;
    private C04070_aig bcz = new C04070_aig();
    private int bcA = -1;
    private String bcB;
    protected final Queue<Pair<Integer, C03902_afX>> bcC = new LinkedList<Pair<Integer, C03902_afX>>();

    protected C03897_afS() {
        this.bcp = new ReentrantLock();
        this.bcn = new C03959_agb(this);
        this.bco = new C03961_agd(this);
    }

    public C03963_agf ayk() {
        return this.bcy;
    }

    public C04070_aig ayl() {
        return this.bcz;
    }

    public void aym() {
        Objects.requireNonNull(this.bcq, "Current replay file is null");
        this.bcy = this.bcq.aAI();
        this.bcz = this.bcq.b(this.bcy);
    }

    public void ayn() {
        if (this.bcu != null) {
            this.bcu.ayn();
        }
    }

    public void ayo() {
        if (this.bcj == C04074_aik.PLAYBACK) {
            this.bcn.a(C04071_aih.PAUSE);
        }
    }

    public void ayp() {
        if (this.bcj == C04074_aik.PLAYBACK) {
            this.bcn.a(C04071_aih.PLAY);
        }
    }

    public void cP(float f2) {
        if (this.bcj == C04074_aik.PLAYBACK && f2 != 0.0f) {
            this.Nh.p(f2);
        }
    }

    public void fZ(String string) {
        this.bcB = string;
    }

    public void q(File file) {
        LOGGER.info("Start playback called: status: {} file: {}", (Object)this.bcj, (Object)file.getAbsolutePath());
        LOGGER.info("Start playback called: saving: {} currentReplayFile: {}", (Object)this.bck, (Object)this.bcq);
        if (this.bcj == C04074_aik.NONE && !this.bck && this.bcq == null) {
            this.bcj = C04074_aik.PLAYBACK;
            this.dI();
            try {
                this.bcq = new C03955_agX(file);
            }
            catch (IOException iOException) {
                LOGGER.error("Failed to load replay file {}", (Object)file, (Object)iOException);
                return;
            }
            this.bcv = C02777_aBv.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("Packet Replay Thread").build());
            this.bcw = C02777_aBv.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("Player Replay Thread").build());
            this.bcu = new C04069_aif(this);
            this.bcx = this.bcv.submit(this.bcu);
        }
    }

    public void ayq() {
        LOGGER.info("End playback called: status: {}", (Object)this.bcj);
        if (this.bcj == C04074_aik.PLAYBACK) {
            this.bcj = C04074_aik.NONE;
            this.bcx.cancel(true);
            this.bcv.shutdown();
            this.bcw.shutdown();
            try {
                this.bcv.awaitTermination(Long.MAX_VALUE, TimeUnit.MILLISECONDS);
                this.bcw.awaitTermination(Long.MAX_VALUE, TimeUnit.MILLISECONDS);
            }
            catch (InterruptedException interruptedException) {
                throw new IllegalStateException("Interrupted while waiting for executor termination", interruptedException);
            }
            this.bcu = null;
            this.bcv = null;
            this.bcw = null;
            this.bcn.ayJ();
            this.Nh.dR();
            this.Nh.a((C04009_ahY)null);
            this.bcB = null;
            if (this.bcq != null) {
                this.bcq.a(this.bcy.azj());
                this.bcq.j(this.bcy.azk());
                this.bcq.q(this.bcy.azl());
                this.bcq.a(this.bcz);
                this.bcq.aAG();
                this.bcq = null;
                this.bcy = null;
            }
            this.bcz = new C04070_aig();
            this.dJ();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void startRecording() {
        if (this.bcj != C04074_aik.RECORDING && !this.bck) {
            LOGGER.info("---------------------------");
            LOGGER.info("| Starting recording now! |");
            LOGGER.info("---------------------------");
            this.bcj = C04074_aik.RECORDING;
            this.compressionThreshold = 0;
            long l = 0L;
            if (this.bcm != -1L) {
                l = System.currentTimeMillis() - this.bcm;
                this.bcm = -1L;
            }
            this.bcl = C05125_db.getInstance().getWrapper().getActiveModProfile().getReplay().aAa() ? this.bcl + l : System.currentTimeMillis();
            bcg.submit(new C03898_afT(this));
            if (this.dH()) {
                LOGGER.info("Generating login packets because the user is already in-game!");
                this.bcl -= 100L;
                Lock lock = this.bcp;
                lock.lock();
                try {
                    this.bct.dE();
                }
                finally {
                    lock.unlock();
                }
            }
        }
    }

    public void stopRecording() {
        if (this.bcj == C04074_aik.RECORDING && this.bcq != null) {
            LOGGER.info("-------------------------");
            LOGGER.info("| Ending recording now! |");
            LOGGER.info("-------------------------");
            this.bcj = C04074_aik.NONE;
            if (!C05125_db.getInstance().getWrapper().getActiveModProfile().getReplay().isPaused()) {
                this.bck = true;
                this.bco.m(true, true);
            } else {
                this.bcm = System.currentTimeMillis();
                this.bcz.aCj().add(this.bcm - this.bcl);
            }
        } else if (this.bcj.equals((Object)C04074_aik.RECORDING)) {
            this.bcj = C04074_aik.NONE;
            this.compressionThreshold = 0;
            this.bco.azi();
        }
    }

    public boolean isRecording() {
        return this.bcj == C04074_aik.RECORDING;
    }

    public void b(File file, String string) {
        if (this.bcj != C04074_aik.RECORDING) {
            return;
        }
        try {
            this.a(Files.readAllBytes(file.toPath()), string);
        }
        catch (IOException iOException) {
            // empty catch block
        }
    }

    public void a(byte[] byArray, String string) {
        if (this.bcj != C04074_aik.RECORDING) {
            return;
        }
        int n = ++this.bcs;
        bcg.submit(new C03899_afU(this, string, byArray, n));
    }

    public void b(byte[] byArray) {
        if (!this.bcj.equals((Object)C04074_aik.RECORDING)) {
            return;
        }
        int n = ++this.bcs;
        bcg.submit(new C03900_afV(this, byArray, n));
    }

    public void d(C03958_aga c03958_aga) {
        this.a(c03958_aga, c03958_aga.ds());
    }

    public void e(C03958_aga c03958_aga) {
        Lock lock = this.bcp;
        lock.lock();
        try {
            this.a(c03958_aga, c03958_aga.ds());
        }
        finally {
            lock.unlock();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void a(C03958_aga c03958_aga, C03958_aga c03958_aga2) {
        Lock lock = this.bcp;
        lock.lock();
        try {
            this.a(c03958_aga, c03958_aga.ds());
            this.a(c03958_aga2, c03958_aga2.ds());
        }
        finally {
            lock.unlock();
        }
    }

    public void a(C03958_aga c03958_aga, byte[] byArray) {
        this.bco.a(c03958_aga, byArray);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void b(C03958_aga c03958_aga, byte[] byArray) {
        Lock lock = this.bcp;
        lock.lock();
        try {
            this.a(c03958_aga, byArray);
        }
        finally {
            lock.unlock();
        }
    }

    private C03955_agX ayr() {
        this.bcq = new C03955_agX();
        return this.bcq;
    }

    private C03955_agX r(File file) {
        this.bcq = new C03955_agX(file);
        return this.bcq;
    }

    public C03896_afR ays() {
        return this.bct;
    }

    public Lock ayt() {
        return this.bcp;
    }

    public C04007_ahW wr() {
        return this.Nh;
    }

    public C03959_agb ayu() {
        return this.bcn;
    }

    public C04074_aik ayv() {
        return this.bcj;
    }

    public boolean ayw() {
        return this.bcj == C04074_aik.PLAYBACK && this.Nh.aBQ();
    }

    public boolean ayx() {
        C03959_agb c03959_agb = this.bcn;
        if (c03959_agb == null) {
            return false;
        }
        return c03959_agb.ayW() == C04071_aih.FAST_FORWARD;
    }

    public void ayy() {
        if (this.bcj == C04074_aik.RECORDING) {
            this.stopRecording();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean B(String string, String string2) {
        boolean bl;
        InputStream inputStream;
        block11: {
            if (!this.ayw()) {
                return false;
            }
            C03955_agX c03955_agX = this.bcq;
            if (c03955_agX == null) {
                return false;
            }
            if (string2.equals(this.bcB)) {
                return true;
            }
            inputStream = null;
            inputStream = c03955_agX.aAF().gi(string2);
            if (inputStream != null) break block11;
            boolean bl2 = false;
            C07072_x.M(inputStream);
            return bl2;
        }
        try {
            C03934_agC c03934_agC = C05125_db.getInstance().getWrapper().getActiveModProfile().getReplay().azo();
            if (c03934_agC.running) {
                c03934_agC.cT(true);
            } else {
                this.ayo();
            }
            C02462_Vz c02462_Vz = C05125_db.minecraft.Va();
            File file = new File(c02462_Vz.acJ(), string2);
            if (!file.isFile()) {
                file = File.createTempFile("badlion-pack", ".zip");
                file.deleteOnExit();
                C07072_x.a(inputStream, file);
            }
            c02462_Vz.a(file, new C03901_afW(this, c03934_agC));
            this.bcB = string2;
            bl = true;
        }
        catch (Exception exception) {
            try {
                LOGGER.error("Could not apply resource pack", (Throwable)exception);
            }
            catch (Throwable throwable) {
                C07072_x.M(inputStream);
                throw throwable;
            }
            C07072_x.M(inputStream);
            return false;
        }
        C07072_x.M(inputStream);
        return bl;
    }

    public void a(C04074_aik c04074_aik) {
        this.bcj = c04074_aik;
    }

    public int ayz() {
        return ++this.bcA;
    }

    public long ayA() {
        return this.bcl;
    }

    public C04069_aif ayB() {
        return this.bcu;
    }

    public void a(C03958_aga c03958_aga) {
    }

    public abstract C03958_aga a(C04078_aio var1, C03902_afX var2);

    public abstract boolean dH();

    public abstract void dI();

    public abstract void dJ();

    protected abstract void a(ConcurrentLinkedQueue<C04072_aii> var1);

    static /* synthetic */ C03961_agd b(C03897_afS c03897_afS) {
        return c03897_afS.bco;
    }

    static /* synthetic */ C03955_agX a(C03897_afS c03897_afS, File file) {
        return c03897_afS.r(file);
    }

    static /* synthetic */ C03955_agX c(C03897_afS c03897_afS) {
        return c03897_afS.ayr();
    }
}

