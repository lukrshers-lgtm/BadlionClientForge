/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.badlion.odin.OdinNative
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02417_VG;
import net.badlion.a.C02419_VI;
import net.badlion.a.C04965_aza;
import net.badlion.a.C04966_azb;
import net.badlion.a.C04974_azj;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06928_aN;
import net.badlion.odin.OdinNative;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;

public abstract class C04971_azg {
    private static final Logger LOGGER = LogManager.getLogger(C04971_azg.class);
    protected final C04974_azj coC;
    protected volatile long coJ = -1L;
    protected boolean coK = false;
    protected String coL = null;
    private final Map<UUID, Long> coM = new ConcurrentHashMap<UUID, Long>();
    @Nullable
    protected C06928_aN coN = null;
    protected float coO = 0.0f;
    protected float coP = 0.0f;
    protected float coQ = 0.0f;
    private Float coR = null;

    protected C04971_azg(C04974_azj c04974_azj) {
        this.coC = c04974_azj;
    }

    protected void lj(String string) {
        if (!C04965_aza.bng()) {
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        int n = this.coM.size();
        stringBuilder.append("(").append(n).append(")").append(": ");
        stringBuilder.append("[");
        this.coM.keySet().forEach(uUID -> stringBuilder.append(uUID.toString()).append(", "));
        if (n != 0) {
            stringBuilder.setLength(stringBuilder.length() - 2);
        }
        stringBuilder.append("]");
        new C04965_aza("publicProximity", string).j("publicProximityState", C04966_azb.bnB().bnx().isTrue()).j("publicProximityRoom", this.coJ).j("awaitingProximityJoin", this.coK).j("proximityLobbyId", this.coL).j("proximityOdinPeers", stringBuilder.toString()).j("hypixelLocation", C05125_db.iS.bEc()).execute();
    }

    protected void reset() {
        this.lj("reset");
        this.coQ = 0.0f;
        this.coP = 0.0f;
        this.coO = 0.0f;
        this.coN = null;
        this.bnQ();
    }

    public void bnQ() {
        this.coK = false;
        if (this.coJ != -1L) {
            if (this.coC.bob()) {
                OdinNative.getInstance().LeaveRoom(this.coJ);
            }
            this.coJ = -1L;
        }
        if (!this.coM.isEmpty()) {
            this.coM.clear();
        }
        this.coL = null;
        this.coR = null;
        if (this.coN != null) {
            this.coN.clear();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    protected void bnR() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        C02417_VG c02417_VG = C05125_db.minecraft.UZ();
        if (this.coN == null) {
            this.coN = new C06928_aN(128);
        } else {
            this.coN.clear();
        }
        try {
            if (c02374_UQ == null || c02417_VG == null || c02374_UQ.kA() == null) {
                return;
            }
            for (C02374_UQ c02374_UQ2 : c02374_UQ.kA().anh()) {
                long l;
                double d2;
                String string;
                C02419_VI c02419_VI;
                if (c02374_UQ2.lb() || !this.coM.containsKey(c02374_UQ2.WM()) || (c02419_VI = c02417_VG.o(c02374_UQ2.WM())) == null || (string = c02419_VI.adb()) != null && string.contains("[NPC] ") || (d2 = this.a(c02374_UQ, c02374_UQ2)) == 0.0 || (l = this.coM.getOrDefault(c02374_UQ2.WM(), -1L).longValue()) == -1L) continue;
                this.coN.aH(l);
                this.coN.aH(Double.doubleToLongBits(d2));
            }
        }
        finally {
            this.coN.flip();
        }
    }

    protected double a(C02374_UQ c02374_UQ, C02374_UQ c02374_UQ2) {
        double d2;
        double d3 = c02374_UQ.c(c02374_UQ2);
        d3 = this.coR != null ? (d3 /= (double)(this.coR.floatValue() * this.coR.floatValue())) : (d3 /= 400.0);
        d3 = Math.min(1.0, d3);
        if (d3 == 1.0) {
            d2 = 0.0;
        } else {
            double d4 = 20.0 * Math.log10(1.0 - d3);
            d2 = Math.pow(10.0, d4 / 20.0);
        }
        return d2;
    }

    protected boolean a(long l, UUID uUID, long l2) {
        if (l != this.coJ) {
            return false;
        }
        this.lj("trackPeer -> " + uUID.toString() + " : " + l2);
        this.coM.put(uUID, l2);
        return true;
    }

    protected boolean f(long l, long l2) {
        if (l != this.coJ) {
            return false;
        }
        this.lj("untrackPeer -> " + l2);
        this.coM.values().remove(l2);
        return true;
    }

    protected float bnS() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return 0.0f;
        }
        if (this.coR != null) {
            return (float)(c02374_UQ.lO() / (double)this.coR.floatValue());
        }
        return (float)(c02374_UQ.lO() / 20.0);
    }

    protected float bnT() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return 0.0f;
        }
        if (this.coR != null) {
            return (float)(c02374_UQ.lP() / (double)this.coR.floatValue());
        }
        return (float)(c02374_UQ.lP() / 20.0);
    }

    protected float bnU() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return 0.0f;
        }
        if (this.coR != null) {
            return (float)(c02374_UQ.lQ() / (double)this.coR.floatValue());
        }
        return (float)(c02374_UQ.lQ() / 20.0);
    }

    protected void dH(float f2) {
        if (f2 > 0.0f) {
            this.coR = Float.valueOf(f2);
        } else {
            LOGGER.warn("Received invalid voice proximity distance: {}", (Object)Float.valueOf(f2));
        }
    }

    protected abstract void update();

    protected abstract boolean bnL();
}

