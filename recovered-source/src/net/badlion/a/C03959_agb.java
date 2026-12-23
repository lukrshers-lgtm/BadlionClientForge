/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.AtomicDouble
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector3d
 */
package net.badlion.a;

import com.google.common.util.concurrent.AtomicDouble;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;
import java.util.zip.Inflater;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C03897_afS;
import net.badlion.a.C03902_afX;
import net.badlion.a.C03958_aga;
import net.badlion.a.C03960_agc;
import net.badlion.a.C04007_ahW;
import net.badlion.a.C04009_ahY;
import net.badlion.a.C04069_aif;
import net.badlion.a.C04071_aih;
import net.badlion.a.C04072_aii;
import net.badlion.a.C04073_aij;
import net.badlion.a.C04078_aio;
import net.badlion.a.C05125_db;
import net.badlion.a.C05893_sA;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3d;

public class C03959_agb {
    private static final Logger LOGGER = LogManager.getLogger(C03959_agb.class);
    public final ReentrantLock bcK = new ReentrantLock(true);
    protected final Object bcL = new Object();
    private final C03897_afS jC;
    private final ConcurrentLinkedQueue<C04072_aii> bcM = new ConcurrentLinkedQueue();
    private C03902_afX bcN = C03902_afX.LOGIN;
    private final Inflater bcO = new Inflater();
    private boolean reading = false;
    private boolean bcP = false;
    private C02367_UJ bcQ;
    private Vector3d bcR;
    private float bcS;
    private float bcT;
    private final AtomicLong bcU = new AtomicLong();
    private final AtomicLong bcV = new AtomicLong();
    private final AtomicLong bcW = new AtomicLong();
    private final AtomicDouble bcX = new AtomicDouble(1.0);
    private long bcY;
    private long bcZ;
    private final AtomicReference<C04071_aih> bda = new AtomicReference<C04071_aih>(C04071_aih.END);
    private boolean bdb = false;
    private final ConcurrentLinkedQueue<C04073_aij> bdc = new ConcurrentLinkedQueue();
    private final AtomicBoolean bdd = new AtomicBoolean(false);
    private final AtomicBoolean bde = new AtomicBoolean(false);
    private String bdf = "";
    private float bdg;
    private long bdh = -1L;
    private boolean bdi;

    public C03959_agb(C03897_afS c03897_afS) {
        this.jC = c03897_afS;
    }

    public long ayH() {
        if (this.ayV()) {
            return this.bcZ + this.bcY;
        }
        return this.bcU.get();
    }

    public float ayI() {
        return this.bcX.floatValue();
    }

    public void ayJ() {
        this.bcP = false;
        this.jC.compressionThreshold = 0;
        this.bcN = C03902_afX.LOGIN;
        this.bcM.clear();
        this.bdc.clear();
        this.bdd.set(false);
        this.bde.set(false);
        this.a(C04071_aih.END);
        LOGGER.debug("fullReset() complete.");
    }

    public void ayK() {
        this.bcP = false;
        this.jC.compressionThreshold = 0;
        this.bcN = C03902_afX.LOGIN;
        this.bcM.clear();
        this.bdc.clear();
        this.bdd.set(false);
        this.bde.set(false);
        this.bcV.set(0L);
        this.bcU.set(0L);
        if (this.jC.bcq != null) {
            this.jC.bcq.aAF().ayK();
        }
        this.jC.wr().dS();
        LOGGER.debug("resetPacketReader() complete.");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void v(long l) {
        LOGGER.info("GoToTimestamp called, waiting for lock. timestamp: {}", (Object)l);
        if (this.bda.get() == C04071_aih.REWIND || this.bda.get() == C04071_aih.FAST_FORWARD) {
            return;
        }
        if (this.ayV()) {
            return;
        }
        try {
            if (C05125_db.minecraft.kA() == null || C05125_db.minecraft.UQ() == null) {
                return;
            }
            this.bcK.lock();
            this.bdb = this.bda.get() == C04071_aih.PAUSE;
            C05125_db.getInstance().fC().fZ(null);
            if (l < this.bcU.get()) {
                LOGGER.info("GoToTimestamp rewind to: {}", (Object)l);
                C04009_ahY c04009_ahY = this.jC.wr().aBP().aBI();
                if (c04009_ahY.dP()) {
                    this.bcQ = C05125_db.minecraft.Vk();
                } else {
                    this.bcR = c04009_ahY.dM();
                    this.bcS = c04009_ahY.getPitch();
                    this.bcT = c04009_ahY.getYaw();
                }
                this.jC.wr().aBO();
                this.ayK();
                this.bdi = true;
            }
            LOGGER.info("GoToTimestamp fast-forward to: {}", (Object)l);
            this.bdg = this.ayI();
            this.bcW.set(l);
            this.a(C04071_aih.FAST_FORWARD);
            this.cP(20.0f);
        }
        finally {
            this.bcK.unlock();
        }
    }

    public void ayL() {
        this.bcY = 0L;
        this.bcZ = this.bcU.get();
        this.a(C04071_aih.MANUAL_ADVANCE);
    }

    public void ayM() {
        this.a(C04071_aih.PAUSE);
    }

    public void w(long l) {
        this.bcY += l;
    }

    public void ayN() {
        for (C04072_aii object : this.ayO()) {
            this.jC.wr().b(object.aCk());
        }
        for (C04073_aij c04073_aij : this.ayP()) {
            C05125_db.getInstance().fH().LR().b(c04073_aij.aCl());
        }
    }

    private List<C04072_aii> ayO() {
        C04072_aii c04072_aii;
        if (!this.ayV()) {
            return Collections.emptyList();
        }
        this.l(this.bcM.isEmpty(), true);
        ArrayList<C04072_aii> arrayList = new ArrayList<C04072_aii>();
        while (this.ayV() && (c04072_aii = this.bcM.peek()) != null && c04072_aii.getTimestamp() <= this.bcZ + this.bcY) {
            this.bcU.set(c04072_aii.getTimestamp());
            this.bde.set(true);
            arrayList.add(this.bcM.poll());
        }
        return arrayList;
    }

    private List<C04073_aij> ayP() {
        C04073_aij c04073_aij;
        if (!this.ayV()) {
            return Collections.emptyList();
        }
        this.ayT();
        ArrayList<C04073_aij> arrayList = new ArrayList<C04073_aij>();
        while (this.ayV() && (c04073_aij = this.bdc.peek()) != null && c04073_aij.getTimestamp() <= this.bcZ + this.bcY) {
            arrayList.add(this.bdc.poll());
        }
        return arrayList;
    }

    public C04072_aii ayQ() {
        this.l(this.bcM.isEmpty(), this.bda.get() != C04071_aih.FAST_FORWARD);
        C04072_aii c04072_aii = this.bcM.poll();
        boolean bl = false;
        if (c04072_aii != null) {
            long l;
            long l2;
            long l3;
            boolean bl2;
            if (c04072_aii.aCk().dA() && this.bdi) {
                LOGGER.info("Skipping pos look");
                bl = true;
                this.bdi = false;
            }
            long l4 = c04072_aii.getTimestamp();
            C04071_aih c04071_aih = this.bda.get();
            boolean bl3 = bl2 = c04071_aih == C04071_aih.PLAY || c04071_aih == C04071_aih.FAST_FORWARD;
            if (bl2 && (l3 = (l2 = Math.round((double)(l4 - this.bcU.get()) / this.bcX.get())) - (l = System.currentTimeMillis() - this.bcV.get())) > 0L) {
                l3 = Math.min(1000L, l3);
                Thread.sleep(l3);
            }
            if (!(c04071_aih != C04071_aih.FAST_FORWARD || l4 < this.bcW.get() || this.bdb && this.bdi)) {
                LOGGER.info("FF finished, timestamp for packet is after the target!");
                if (this.bdb) {
                    this.a(C04071_aih.PAUSE);
                } else {
                    this.a(C04071_aih.PLAY);
                }
                this.cP(this.bdg);
                C05125_db.jp.b(() -> {
                    C05893_sA c05893_sA = C05125_db.getInstance().fI().r(C05893_sA.class);
                    if (c05893_sA != null) {
                        c05893_sA.f(null);
                    }
                }, 100L);
            }
            this.bcV.set(System.currentTimeMillis());
            this.bcU.set(l4);
            if (c04071_aih != C04071_aih.PAUSE) {
                this.bde.set(true);
            }
            if (c04072_aii.aCk().dB() || c04072_aii.aCk().dC()) {
                C04007_ahW c04007_ahW = C05125_db.getInstance().fC().wr();
                C02367_UJ c02367_UJ = c04007_ahW.aBS();
                if (c02367_UJ != null) {
                    this.bdf = c02367_UJ.WM().toString();
                    c04007_ahW.aBO();
                } else {
                    C02599_Yd c02599_Yd;
                    this.bdf = "";
                    if (c04072_aii.aCk().dB() && (c02599_Yd = C05125_db.minecraft.kA()) != null) {
                        c04007_ahW.fa(false);
                    }
                }
            }
        }
        if (bl) {
            if (C05125_db.getInstance().fr().is1_19AndUp()) {
                C05125_db.minecraft.q(() -> C05125_db.minecraft.k((C02508_Ws)null));
            }
            return this.ayQ();
        }
        return c04072_aii;
    }

    public C04073_aij ayR() {
        this.ayT();
        C04073_aij c04073_aij = this.bdc.peek();
        if (c04073_aij == null) {
            return null;
        }
        long l = c04073_aij.getTimestamp();
        if (this.bda.get() == C04071_aih.FAST_FORWARD) {
            if (l >= this.bcW.get()) {
                return null;
            }
            if (l >= this.bcU.get()) {
                return null;
            }
        } else {
            long l2;
            long l3 = Math.round((double)(l - this.bcU.get()) / this.bcX.get());
            long l4 = l3 - (l2 = System.currentTimeMillis() - this.bcV.get());
            if (l4 > 0L) {
                return null;
            }
        }
        this.bdc.remove();
        return c04073_aij;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void l(boolean bl, boolean bl2) {
        if (this.bcM.size() > 500 || this.reading || this.jC.bcq.aAF().aAR() && !bl) {
            return;
        }
        this.reading = true;
        if (bl || !bl2) {
            Object object = this.bcL;
            synchronized (object) {
                this.ayS();
            }
        } else {
            C03897_afS.bcg.submit(new C03960_agc(this));
        }
    }

    private void ayS() {
        if (!this.bcP && this.bcN == C03902_afX.LOGIN) {
            this.bcP = true;
            this.jC.a(this.bcM);
            this.bcN = C05125_db.getInstance().fr().is1_20_2AndUp() ? C03902_afX.CONFIGURATION : C03902_afX.PLAY;
            LOGGER.info("Added Login Success packet.");
        }
        for (int i = 0; i < 1000; ++i) {
            try {
                Object object;
                int n;
                C04078_aio c04078_aio = this.jC.bcq.aAF().aAJ();
                if (c04078_aio == null || c04078_aio.getPacketData().length == 0) break;
                if (this.jC.compressionThreshold != 0 && (n = (object = c04078_aio.getPacketData())[0] << 24 | object[1] << 16 | object[2] << 8 | object[3]) > this.jC.compressionThreshold) {
                    this.bcO.setInput((byte[])object);
                    byte[] byArray = new byte[n];
                    this.bcO.inflate(byArray);
                    this.bcO.reset();
                    c04078_aio.d(byArray);
                }
                if ((object = (Object)this.jC.a(c04078_aio, this.bcN)).dw()) continue;
                if (object.dv() || object.ayG()) {
                    this.bcN = C03902_afX.PLAY;
                }
                if (object.ayF()) {
                    this.bcN = C03902_afX.CONFIGURATION;
                }
                if (object.dt()) {
                    this.jC.compressionThreshold = object.getCompressionThreshold();
                }
                this.bcM.add(new C04072_aii(c04078_aio.getTime(), (C03958_aga)object));
                continue;
            }
            catch (Exception exception) {
                LOGGER.error("Error reading packet!", (Throwable)exception);
                this.bcM.add(new C04072_aii(-1L, null));
            }
        }
        this.reading = false;
    }

    private void ayT() {
        if (this.bdd.get()) {
            return;
        }
        if (!this.jC.ayl().aCi().isEmpty()) {
            this.bdd.set(true);
            this.bdc.addAll(this.jC.ayl().aCi());
        }
    }

    public boolean isPaused() {
        return this.bda.get() == C04071_aih.PAUSE || this.bda.get() == C04071_aih.END;
    }

    public boolean ayU() {
        return this.bda.get() == C04071_aih.END && C05125_db.getInstance().getWrapper().getActiveModProfile().getReplay().azo().azp().isRecording();
    }

    public boolean ayV() {
        return this.bda.get() == C04071_aih.MANUAL_ADVANCE;
    }

    public void cP(float f2) {
        f2 = Math.max(0.1f, f2);
        LOGGER.info("Changing playback speed to: " + f2);
        this.bcX.set((double)f2);
        this.jC.cP(f2);
    }

    public C04071_aih ayW() {
        return this.bda.get();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void a(C04071_aih c04071_aih) {
        boolean bl;
        C04071_aih c04071_aih2 = this.bda.getAndSet(c04071_aih);
        if (c04071_aih == C04071_aih.FAST_FORWARD) {
            this.bdh = -1L;
        }
        boolean bl2 = c04071_aih2 == C04071_aih.PAUSE || c04071_aih2 == C04071_aih.END;
        boolean bl3 = bl = c04071_aih == C04071_aih.PAUSE || c04071_aih == C04071_aih.END;
        if (this.jC.ayB() != null && (bl2 || c04071_aih2 == C04071_aih.MANUAL_ADVANCE) && !bl && c04071_aih != C04071_aih.MANUAL_ADVANCE) {
            C04069_aif c04069_aif = this.jC.ayB();
            synchronized (c04069_aif) {
                this.jC.ayB().notify();
            }
        }
        if (bl) {
            this.bde.set(false);
        }
        LOGGER.info("Setting playback state from {} to {}", (Object)c04071_aih2, (Object)c04071_aih);
    }

    public boolean ayX() {
        boolean bl;
        if (this.bda.get() != C04071_aih.FAST_FORWARD) {
            return false;
        }
        long l = this.bcU.get();
        if (this.bdh == -1L) {
            this.bdh = l;
            return false;
        }
        boolean bl2 = bl = l - this.bdh > 50L;
        if (bl) {
            this.bdh += 50L;
        }
        return bl;
    }

    public C02367_UJ ayY() {
        return this.bcQ;
    }

    public Vector3d ayZ() {
        return this.bcR;
    }

    public void aza() {
        this.bcQ = null;
        this.bcR = null;
    }

    public float azb() {
        return this.bcS;
    }

    public float azc() {
        return this.bcT;
    }

    public boolean azd() {
        return this.bde.get();
    }

    public String aze() {
        return this.bdf;
    }

    public void ga(String string) {
        this.bdf = string;
    }

    public ConcurrentLinkedQueue<C04072_aii> azf() {
        return this.bcM;
    }

    static /* synthetic */ void b(C03959_agb c03959_agb) {
        c03959_agb.ayS();
    }
}

