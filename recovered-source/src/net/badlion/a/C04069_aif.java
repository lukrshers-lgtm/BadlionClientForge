/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C03897_afS;
import net.badlion.a.C03903_afY;
import net.badlion.a.C03959_agb;
import net.badlion.a.C04007_ahW;
import net.badlion.a.C04071_aih;
import net.badlion.a.C04072_aii;
import net.badlion.a.C04073_aij;
import net.badlion.a.C04074_aik;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C04069_aif
implements Runnable {
    private static final Logger LOGGER = LogManager.getLogger(C04069_aif.class);
    private final C03897_afS jC;
    private final AtomicBoolean bgH = new AtomicBoolean(false);
    private final AtomicBoolean bgI = new AtomicBoolean(false);
    private final AtomicBoolean bgJ = new AtomicBoolean(false);
    private final CountDownLatch bgK = new CountDownLatch(1);

    public C04069_aif(C03897_afS c03897_afS) {
        this.jC = c03897_afS;
    }

    public void ayn() {
        if (this.bgH.get()) {
            this.bgH.set(false);
            this.jC.wr().dQ();
            this.bgK.countDown();
        }
        if (this.bgK.getCount() == 0L && this.bgI.get()) {
            this.jC.ayq();
            this.bgI.set(false);
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Replay Mod", new Object[0])).lN(C01883_LC.b("There was an issue loading your Replay File, It may be corrupt!", new Object[0])).a(C03056_aHI.N04018_a.ERROR).byT());
        }
    }

    @Override
    public void run() {
        this.bgJ.set(false);
        LOGGER.info("Started replay playback thread - loading replay file.");
        try {
            this.jC.ayu().cP(1.0f);
            this.jC.aym();
        }
        catch (Exception exception) {
            LOGGER.error("Unable to load replay file {}", (Object)this.jC.bcq, (Object)exception);
            this.bgI.set(true);
            return;
        }
        LOGGER.info("Finished loading replay file. Loading replay world.");
        this.bgH.set(true);
        try {
            this.bgK.await();
        }
        catch (InterruptedException interruptedException) {
            LOGGER.debug("Interrupted while waiting for world to load, terminating.");
            return;
        }
        for (UUID uUID : this.jC.bcq.aAF().aAP()) {
            this.jC.wr().a(uUID, true);
        }
        LOGGER.info("Finished loading replay world. Starting playback.");
        this.jC.ayu().a(C04071_aih.PLAY);
        this.jC.cP(1.0f);
        this.aCf();
        LOGGER.info("Replay playback thread ended.");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void aCf() {
        this.bgJ.set(true);
        C03959_agb c03959_agb = this.jC.ayu();
        while (this.jC.ayv() == C04074_aik.PLAYBACK) {
            Object object;
            while (c03959_agb.isPaused() || c03959_agb.ayV()) {
                try {
                    object = this;
                    synchronized (object) {
                        this.wait();
                    }
                }
                catch (InterruptedException interruptedException) {
                    LOGGER.info("Playback thread killed, replay is over: {}", (Object)interruptedException.getMessage());
                    return;
                }
            }
            c03959_agb.bcK.lock();
            try {
                object = c03959_agb.ayQ();
                C04073_aij c04073_aij = c03959_agb.ayR();
                if (object != null) {
                    C04007_ahW c04007_ahW = this.jC.wr();
                    c04007_ahW.b(((C04072_aii)object).aCk());
                    if (c03959_agb.ayX()) {
                        C05125_db.minecraft.q(() -> {
                            boolean bl = C05125_db.minecraft.Vt();
                            C05125_db.minecraft.cT(false);
                            C05125_db.minecraft.tick();
                            C05125_db.minecraft.cT(bl);
                        });
                    }
                    if (((C04072_aii)object).aCk().dB()) {
                        C03903_afY.ayC();
                        C03903_afY.ayD();
                    }
                    if (c04073_aij == null) continue;
                    C05125_db.minecraft.q(() -> C05125_db.getInstance().fH().LR().b(c04073_aij.aCl()));
                    continue;
                }
                LOGGER.info("No packet found for playback, replay is over");
                if (this.jC.ayv() == C04074_aik.PLAYBACK) {
                    LOGGER.info("Finished replay playback, pausing replay...");
                    c03959_agb.a(C04071_aih.END);
                    continue;
                }
                LOGGER.info("Replay ENDED");
            }
            catch (InterruptedException interruptedException) {
                LOGGER.info("Playback thread killed, replay is over: {}", (Object)interruptedException.getMessage());
            }
            catch (Exception exception) {
                LOGGER.info("Error reading packet for replay, Ending Replay: {}", (Object)exception.getMessage());
                LOGGER.catching((Throwable)exception);
                this.bgI.set(true);
                break;
            }
            finally {
                c03959_agb.bcK.unlock();
            }
        }
    }

    public AtomicBoolean aCg() {
        return this.bgJ;
    }
}

