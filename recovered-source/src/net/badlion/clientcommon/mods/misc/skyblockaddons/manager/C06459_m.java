/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import java.util.function.Supplier;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02525_XI;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02603_Yh;
import net.badlion.a.C02777_aBv;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04049_aiL;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04170_aka;
import net.badlion.a.C04173_akd;
import net.badlion.a.C04175_akf;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05244_fo;

public class C06459_m
extends C04054_aiQ {
    private boolean bkM = false;
    private N07918_a bkN = null;
    private int bkO = 0;

    @C04049_aiL(aDU=5)
    private void aEN() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (c02599_Yd != null && C04617_asx.getCurrentLocation() != null && C04617_asx.getCurrentLocation().isInEnd() && c04083_ait.isEnabled() && c04083_ait.showEndstoneProtectorDisplay.isTrue()) {
            C02603_Yh c02603_Yh = c02599_Yd.m(new C02525_XI(-689, 5, -273));
            if (c02603_Yh == null || !c02603_Yh.isLoaded()) {
                this.bkM = false;
                return;
            }
            N07918_a n07918_a = null;
            for (C02367_UJ c02367_UJ : c02599_Yd.getEntities()) {
                if (!c02367_UJ.Xt()) continue;
                n07918_a = N07918_a.GOLEM_ALIVE;
                break;
            }
            if (n07918_a == null) {
                n07918_a = N07918_a.detectStage();
            }
            this.bkM = true;
            if (this.bkN != n07918_a) {
                if (n07918_a == N07918_a.NO_HEAD) {
                    this.bkO = 0;
                }
                this.bkN = n07918_a;
            }
        } else {
            this.bkM = false;
        }
    }

    public void aEO() {
        ++this.bkO;
    }

    @C04045_aiH
    private void c(C05244_fo c05244_fo) {
        if (!c05244_fo.lb()) {
            return;
        }
        this.aEP();
    }

    private void aEP() {
        this.bkN = null;
        this.bkO = 0;
        this.bkM = false;
    }

    private static void aEQ() {
        Supplier<C06459_m> supplier = () -> C04083_ait.bhv;
        C04173_akd.biM.addAll(Arrays.asList(new C04170_aka.N05315_a().aHX().a(C04175_akf.EQUALS, "ENDSTONE PROTECTOR DOWN!").aHV().a(() -> !((C06459_m)supplier.get()).bkM && ((C06459_m)supplier.get()).bkN != null).a((c04171_akb, matcher) -> {
            C06459_m c06459_m = (C06459_m)supplier.get();
            c06459_m.aEP();
            c06459_m.bkN = N07918_a.NO_HEAD;
        }).aIb(), new C04170_aka.N05315_a().a(C04175_akf.EQUALS, "You feel a tremor from beneath the earth!").aHV().a(() -> {
            if (!((C06459_m)supplier.get()).bkM && ((C06459_m)supplier.get()).bkN != null) {
                return ((C06459_m)supplier.get()).bkN != N07918_a.STAGE_5 && ((C06459_m)supplier.get()).bkN != N07918_a.GOLEM_ALIVE;
            }
            return false;
        }).a((c04171_akb, matcher) -> {
            ((C06459_m)supplier.get()).bkN = N07918_a.values()[((C06459_m)supplier.get()).bkN.ordinal() + 1];
        }).aIb(), new C04170_aka.N05315_a().a(C04175_akf.EQUALS, "BEWARE - An Endstone Protector has risen!").aHV().a(() -> !((C06459_m)supplier.get()).bkM && ((C06459_m)supplier.get()).bkN != null).a((c04171_akb, matcher) -> {
            ((C06459_m)supplier.get()).bkN = N07918_a.GOLEM_ALIVE;
        }).aIb()));
    }

    public boolean aER() {
        return this.bkM;
    }

    public N07918_a aES() {
        return this.bkN;
    }

    public int aET() {
        return this.bkO;
    }

    static {
        C06459_m.aEQ();
    }

    public static enum N07918_a {
        NO_HEAD(-1),
        STAGE_1(0),
        STAGE_2(1),
        STAGE_3(2),
        STAGE_4(3),
        STAGE_5(4),
        GOLEM_ALIVE(-1);

        private int blocksUp;
        private static N07918_a lastStage;
        private static C02554_Xl lastPos;
        private static final ExecutorService EXECUTOR;

        private N07918_a(int n2) {
            this.blocksUp = n2;
        }

        public static N07918_a detectStage() {
            C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
            if (c02599_Yd == null) {
                return lastStage;
            }
            EXECUTOR.submit(() -> {
                try {
                    if (lastStage != null && lastPos != null && c02599_Yd.k(lastPos).alX().aae()) {
                        return;
                    }
                    C02525_XI c02525_XI = new C02525_XI();
                    for (N07918_a n07918_a : N07918_a.values()) {
                        if (n07918_a.blocksUp == -1) continue;
                        for (int i = -749; i < -602; ++i) {
                            for (int j = -353; j < -202; ++j) {
                                c02525_XI.Q(i, 5 + n07918_a.blocksUp, j);
                                if (!c02599_Yd.k(c02525_XI).alX().aae()) continue;
                                lastStage = n07918_a;
                                lastPos = c02525_XI;
                                return;
                            }
                        }
                    }
                    lastStage = NO_HEAD;
                    lastPos = null;
                }
                catch (Throwable throwable) {
                    throwable.printStackTrace();
                }
            });
            return lastStage;
        }

        static {
            lastStage = null;
            lastPos = null;
            EXECUTOR = C02777_aBv.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("Stage Detection Thread").build());
        }
    }
}

