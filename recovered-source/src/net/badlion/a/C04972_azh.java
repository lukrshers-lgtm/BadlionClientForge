/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.concurrent.atomic.AtomicInteger;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C04939_azA;
import net.badlion.a.C04953_azO;
import net.badlion.a.C04966_azb;
import net.badlion.a.C04969_aze;
import net.badlion.a.C04971_azg;
import net.badlion.a.C04974_azj;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C04972_azh
extends C04971_azg {
    private static final Logger LOGGER = LogManager.getLogger(C04972_azh.class);
    private final AtomicInteger coS = new AtomicInteger(0);
    private C02374_UQ coT;
    private boolean coU = false;

    public C04972_azh(C04974_azj c04974_azj) {
        super(c04974_azj);
    }

    @Override
    protected void update() {
        if (this.bnL()) {
            this.coN = null;
            this.bnQ();
            return;
        }
        if (this.coJ != -1L) {
            this.bnR();
            this.coC.bog().UpdateProximityData(this.coN.slice());
            float f2 = this.bnS();
            float f3 = this.bnT();
            float f4 = this.bnU();
            if (f2 != this.coO || f3 != this.coP || f4 != this.coQ) {
                this.coO = f2;
                this.coP = f3;
                this.coQ = f4;
                C04966_azb.coy.execute(() -> {
                    long l = this.coJ;
                    if (this.coC.bob() && l != -1L) {
                        this.coC.bog().UpdatePosition(l, f2, f3, f4);
                    }
                });
            }
        } else if (!this.coU) {
            C05125_db.minecraft.b("badlion:vp", new byte[]{1});
            this.coU = true;
        }
    }

    @Override
    public boolean bnL() {
        if (C04969_aze.atB() || C05125_db.minecraft.kA() == null || C05125_db.minecraft.Vu()) {
            return true;
        }
        return !C04966_azb.bnB().bnx().isTrue();
    }

    @Override
    public void bnQ() {
        super.bnQ();
        this.coT = null;
        this.coU = false;
    }

    public void c(C04966_azb c04966_azb) {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == this.coT) {
            return;
        }
        this.coT = c02374_UQ;
        this.coU = false;
        if (c04966_azb.bnx().isTrue() && !C05125_db.iS.atB()) {
            if (this.coJ != -1L) {
                this.lj("leaveProximity");
                super.bnQ();
            }
            C05125_db.minecraft.b("badlion:vp", new byte[]{1});
            this.coU = true;
        }
    }

    public void a(String string, String string2, float f2) {
        this.lj("joinProximityPre");
        int n = this.coS.incrementAndGet();
        C04966_azb.bnA().a(new C04953_azO(string, string2, null), C04939_azA.class, (I c04939_azA) -> C05125_db.jp.m(() -> {
            if (!c04939_azA.isSuccess()) {
                LOGGER.error("ProximityTokenRequest ERROR: {}", (Object)c04939_azA.getError());
                return;
            }
            if (n != this.coS.get()) {
                return;
            }
            if (this.bnL() || !this.coC.bob()) {
                return;
            }
            long l = this.coC.bog().JoinRoom(c04939_azA.box(), 0.0f, 0.0f, 0.0f, true, true);
            this.lj("joinProximityPost -> " + l);
            if (l == -1L) {
                LOGGER.error("Odin JoinRoom returned -1 for public proximity room!");
            }
            this.coJ = l;
            this.dH(f2);
        }));
    }

    public void dI(float f2) {
        if (this.coJ != -1L) {
            this.dH(f2);
        }
    }
}

