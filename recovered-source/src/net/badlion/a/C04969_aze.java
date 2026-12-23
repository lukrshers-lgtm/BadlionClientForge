/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import net.badlion.a.C03255_aKw;
import net.badlion.a.C04939_azA;
import net.badlion.a.C04946_azH;
import net.badlion.a.C04966_azb;
import net.badlion.a.C04971_azg;
import net.badlion.a.C04974_azj;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C04969_aze
extends C04971_azg {
    private static final Logger LOGGER = LogManager.getLogger(C04969_aze.class);

    public C04969_aze(C04974_azj c04974_azj) {
        super(c04974_azj);
    }

    public static boolean atB() {
        return C05125_db.iS.atB();
    }

    @Override
    protected void update() {
        if (this.bnL()) {
            this.coN = null;
            this.bnQ();
            return;
        }
        C03255_aKw.N04287_b n04287_b = C05125_db.iS.bEc();
        if (n04287_b == null || n04287_b.getServer() == null || "limbo".equals(n04287_b.getServer())) {
            this.bnQ();
            return;
        }
        String string = n04287_b.getServer();
        if ("SMP".equals(string)) {
            UUID uUID = C05125_db.iS.bEh();
            if (uUID == null) {
                this.bnQ();
                return;
            }
            string = "smp-" + uUID;
        }
        if (this.coK) {
            return;
        }
        if (!Objects.equals(this.coL, string)) {
            this.lj("leaveProximity");
            this.bnQ();
            this.coL = string;
            this.li(this.coL);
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
        }
    }

    private void li(String string) {
        this.lj("joinProximityPre");
        if (this.coK) {
            LOGGER.warn("Tried to join another public proximity room while awaiting response!");
            return;
        }
        this.coK = true;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        C05125_db.jp.b(() -> {
            if (this.coK && Objects.equals(string, this.coL) && !atomicBoolean.getAndSet(true)) {
                this.coK = false;
                this.coL = null;
                LOGGER.warn("ProximityTokenRequest timed out! {}", (Object)string);
            }
        }, TimeUnit.SECONDS.toMillis(10L));
        C04966_azb.bnA().a(new C04946_azH("proximity:" + string), C04939_azA.class, (I c04939_azA) -> C05125_db.jp.m(() -> {
            if (atomicBoolean.getAndSet(true)) {
                return;
            }
            if (!this.coK) {
                return;
            }
            this.coK = false;
            if (!c04939_azA.isSuccess()) {
                LOGGER.error("ProximityTokenRequest ERROR: {}", (Object)c04939_azA.getError());
                return;
            }
            if (this.bnL() || !this.coC.bob() || !Objects.equals(string, this.coL)) {
                return;
            }
            long l = this.coC.bog().JoinRoom(c04939_azA.box(), 0.0f, 0.0f, 0.0f, true, true);
            this.lj("joinProximityPost -> " + l);
            if (l == -1L) {
                LOGGER.error("Odin JoinRoom returned -1 for public proximity room!");
            }
            this.coJ = l;
        }));
    }

    @Override
    public boolean bnL() {
        if (!C04969_aze.atB()) {
            return true;
        }
        return !C04966_azb.bnB().bnx().isTrue();
    }
}

