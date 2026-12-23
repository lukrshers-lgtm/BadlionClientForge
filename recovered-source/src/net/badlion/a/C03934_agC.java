/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector3d
 */
package net.badlion.a;

import net.badlion.a.C02374_UQ;
import net.badlion.a.C02501_Wl;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C03897_afS;
import net.badlion.a.C03932_agA;
import net.badlion.a.C03933_agB;
import net.badlion.a.C03935_agD;
import net.badlion.a.C03936_agE;
import net.badlion.a.C03951_agT;
import net.badlion.a.C03954_agW;
import net.badlion.a.C03964_agg;
import net.badlion.a.C03979_agv;
import net.badlion.a.C03983_agz;
import net.badlion.a.C03989_ahE;
import net.badlion.a.C04006_ahV;
import net.badlion.a.C04067_aid;
import net.badlion.a.C04068_aie;
import net.badlion.a.C05125_db;
import net.badlion.a.C05131_dh;
import net.badlion.a.C05940_sv;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3d;

public class C03934_agC
implements C03932_agA,
C03933_agB,
C03983_agz {
    private static final Logger LOGGER = LogManager.getLogger(C03934_agC.class);
    public C04068_aie bdM;
    public boolean running = false;
    public boolean cx = false;
    public boolean bdN = true;
    public long time;
    public long bdO;
    public long startTime;
    public long mC;
    public long bdP;
    public boolean bdQ;
    public boolean bdR;
    public boolean bdS;
    public int frames;
    public int bdT;
    private long bdU;
    public int error = 0;

    public C03934_agC(C04068_aie c04068_aie) {
        this.bdM = c04068_aie;
    }

    public C04068_aie azp() {
        return this.bdM;
    }

    @Override
    public void a(C03979_agv c03979_agv) {
        if (!this.running) {
            return;
        }
        C04006_ahV c04006_ahV = this.aAi();
        if (c04006_ahV != null) {
            c04006_ahV.aBI().d(c03979_agv.aAe(), c03979_agv.aAd());
            C04006_ahV.cS(c03979_agv.aAf());
            C04006_ahV.cT(C05125_db.minecraft.getGameSettings().ahn());
        }
    }

    @Override
    public void c(Vector3d vector3d) {
        if (!this.running) {
            return;
        }
        C04006_ahV c04006_ahV = this.aAi();
        if (c04006_ahV != null) {
            C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
            double d2 = c02374_UQ.bU(1.0f).y() - c02374_UQ.lP();
            c04006_ahV.aBI().n(vector3d.x, vector3d.y - d2, vector3d.z);
            this.eV(-1);
        }
    }

    @Override
    public void eV(int n) {
        if (!this.running) {
            return;
        }
        C03897_afS c03897_afS = C05125_db.getInstance().fC();
        if (n == -1) {
            c03897_afS.wr().aBO();
        } else {
            c03897_afS.wr().eX(n);
        }
    }

    @Override
    public void setTime(long l) {
        if (this.running) {
            C03897_afS c03897_afS = C05125_db.getInstance().fC();
            if (c03897_afS.ayu().ayV()) {
                if (this.mC == 0L) {
                    this.mC = l;
                }
                long l2 = this.z(l);
                long l3 = this.z(this.mC);
                int n = 0;
                while ((long)n < (l2 - l3) / 50L) {
                    C05125_db.minecraft.tick();
                    ++n;
                }
                c03897_afS.ayu().w(l - this.mC);
                this.mC = l;
                try {
                    c03897_afS.ayu().ayN();
                }
                catch (Exception exception) {
                    LOGGER.error("Error Manually polling packets", (Throwable)exception);
                }
            }
        } else {
            this.mC = l;
        }
    }

    public void y(long l) {
        if (this.running) {
            this.running = false;
            return;
        }
        C03935_agD c03935_agD = C05125_db.getInstance().fC().ayk().azm();
        this.time = c03935_agD.aAq();
        this.bdO = c03935_agD.getEndTime();
        if ((l = this.z(l + 50L)) < this.bdO - 100L && l > this.time) {
            this.time = l;
        }
        if (this.time != this.bdO) {
            this.v(this.time);
            this.running = true;
            this.cx = false;
            this.bdN = true;
            this.bdS = true;
            this.mC = 0L;
            this.bdU = -1L;
        }
    }

    public void a(C04067_aid c04067_aid) {
        if (this.running) {
            this.running = false;
            return;
        }
        C03935_agD c03935_agD = C05125_db.getInstance().fC().ayk().azm();
        this.bdT = c04067_aid.bdT;
        this.time = this.z(c03935_agD.aAq());
        this.bdO = this.z(c03935_agD.getEndTime() + 50L);
        this.frames = 0;
        if (this.time != this.bdO) {
            this.bdM.b(c04067_aid);
            this.v(this.time);
            this.running = true;
            this.cx = false;
            this.bdN = false;
            this.bdS = true;
            this.bdQ = true;
            this.bdR = false;
            this.mC = 0L;
            this.bdU = -1L;
            this.error = 0;
        }
    }

    private void v(long l) {
        C03897_afS c03897_afS = C05125_db.getInstance().fC();
        C03935_agD c03935_agD = c03897_afS.ayk().azm();
        this.mC = -1L;
        c03935_agD.a(l, this);
        if (this.mC == -1L) {
            C03989_ahE c03989_ahE = c03935_agD.a(c03935_agD.aAo(), 0);
            this.mC = c03989_ahE != null ? (long)c03989_ahE.d(C03936_agE.bdY).get().intValue() : l;
        }
        c03897_afS.ayu().v(this.mC);
    }

    public void aAg() {
        boolean bl = this.cx = !this.cx;
        if (this.cx) {
            this.bdP = System.currentTimeMillis();
        } else {
            this.startTime += System.currentTimeMillis() - this.bdP;
        }
    }

    public void cT(boolean bl) {
        this.cx = bl;
        if (this.cx) {
            this.bdP = System.currentTimeMillis();
        } else {
            this.startTime += System.currentTimeMillis() - this.bdP;
        }
    }

    public void bl(int n, int n2) {
        if (!this.running || this.frames <= 0) {
            return;
        }
        int n3 = this.bdM.aBX();
        int n4 = this.bdM.aBY();
        if (n3 != n || n4 != n2) {
            this.error = 1;
            this.stop();
        }
    }

    public void stop() {
        if (!this.running) {
            return;
        }
        this.bdU = -1L;
        this.running = false;
        this.bdN = false;
        C05125_db.getInstance().fC().ayu().ayM();
        C04006_ahV.aBE();
        C04006_ahV.aBG();
        if (!this.bdN) {
            this.bdM.stopRecording();
            C05131_dh c05131_dh = C05125_db.getInstance().getWrapper();
            if (c05131_dh.getActiveModProfile().getReplay().azx().isTrue()) {
                C05125_db.getInstance().fI().o(C05940_sv.class);
            }
        }
    }

    public void aAh() {
        this.bdQ = true;
        this.bdR = false;
        ++this.frames;
    }

    public void render() {
        if (!this.running || this.running && !this.bdN && this.cx) {
            return;
        }
        C03897_afS c03897_afS = C05125_db.getInstance().fC();
        if (c03897_afS.ayu().isPaused()) {
            if (C05125_db.minecraft.UT() != null && C05125_db.minecraft.UT().afK() == C02501_Wl.REPLAY_LOADING) {
                C05125_db.minecraft.k((C02508_Ws)null);
                return;
            }
            c03897_afS.ayu().ayL();
            this.startTime = System.currentTimeMillis();
            if (!this.bdN) {
                C05125_db.getInstance().fI().a(C05940_sv.class, true);
            }
            this.bdS = false;
        } else if (this.bdS) {
            return;
        }
        this.d(c03897_afS);
    }

    private void d(C03897_afS c03897_afS) {
        Object object;
        if (c03897_afS.ayk() == null || c03897_afS.ayk().azm() == null) {
            LOGGER.warn("Could not apply timeline because the replay data did not initialize it!");
            return;
        }
        long l = this.getTime();
        if (this.bdU != -1L && (object = c03897_afS.ayk().azm().b(this.bdU, l)) != null) {
            object.c(c03897_afS.ayk());
            this.bdO = c03897_afS.ayk().azm().getEndTime();
        }
        this.bdU = l;
        if (l >= this.bdO) {
            this.stop();
            return;
        }
        if (this.bdN) {
            c03897_afS.ayk().azm().a(l, this);
        } else if (this.bdQ) {
            c03897_afS.ayk().azm().a(l, this);
            this.bdQ = false;
        }
        for (C03951_agT c03951_agT : C03954_agW.aAD()) {
            c03951_agT.applyEffect(l);
        }
        if (C03964_agg.aAb() && !C05125_db.minecraft.VS()) {
            return;
        }
        if (this.bdM.isRecording() && this.aAn() && this.bdM.aCc()) {
            this.aAh();
        }
    }

    private C04006_ahV aAi() {
        return C05125_db.getInstance().fC().wr().aBP();
    }

    public long getTime() {
        if (this.bdN) {
            if (this.bdS) {
                return this.time;
            }
            return this.time + (System.currentTimeMillis() - this.startTime);
        }
        int n = this.frames;
        if (n < 0) {
            return this.time;
        }
        return this.time + (long)((double)n * (1000.0 / (double)this.bdT));
    }

    public int aAj() {
        if (!this.running) {
            return -1;
        }
        return (int)((float)this.mC * 20.0f / 1000.0f);
    }

    public float lY() {
        if (!this.running) {
            return 0.0f;
        }
        return (float)(this.mC * 20L) / 1000.0f % 1.0f;
    }

    private long z(long l) {
        return l / 50L * 50L;
    }

    public int aAk() {
        return (int)((float)(this.bdO - this.time) / 1000.0f * (float)this.bdT);
    }

    public long aAl() {
        long l = System.currentTimeMillis() - this.startTime;
        if (this.cx) {
            l -= System.currentTimeMillis() - this.bdP;
        }
        return l;
    }

    public long aAm() {
        long l = this.aAl();
        return (long)((double)l / (double)this.frames * (double)this.aAk()) - l;
    }

    public boolean aAn() {
        return this.bdR && !this.cx;
    }
}

