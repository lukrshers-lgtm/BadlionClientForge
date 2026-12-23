/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C03891_afM;
import net.badlion.a.C05125_db;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07036_ck;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class C05684_oD
extends C06223_yM {
    private static final Logger LOGGER = LogManager.getLogger(C05684_oD.class);
    @NotNull
    private final List<C03891_afM> HX;
    private final C01325_Ab<?> HY;
    private final C01331_Ah<?> HZ;

    public C05684_oD(@NotNull List<C03891_afM> list) {
        this.aM(true);
        this.HX = list;
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        this.HZ = (C01331_Ah)new C01331_Ah("").bT("quickplay-game-party-banner-txt");
        c06310_zuArray[0] = this.HZ;
        this.HY = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("quickplay-game-party-banner")).d(c06310_zuArray);
        C06309_zt c06309_zt = (C06309_zt)((C06309_zt)new C06309_zt().bT("quickplay-game-party-anchor")).y(this.HY);
        this.p(c06309_zt);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
        this.tu();
    }

    private void tu() {
        long l = System.currentTimeMillis();
        C05125_db.jp.l(() -> {
            try {
                int n;
                double d2 = C05125_db.getInstance().getWrapper().getActiveModProfile().getQuickPlay().axW().doubleValue();
                double d3 = 4.0;
                double d4 = 0.5;
                ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
                List<C03891_afM> list = this.HX;
                C03891_afM c03891_afM = null;
                if (d2 > 0.0) {
                    while ((double)l > (double)System.currentTimeMillis() - d2 * 1000.0) {
                        if (C05125_db.getInstance().fI().p(C05684_oD.class)) {
                            n = threadLocalRandom.nextInt(list.size());
                            c03891_afM = list.get(n);
                            this.ba(c03891_afM.aye() + " - " + c03891_afM.getName());
                            C05125_db.minecraft.q(() -> C05125_db.minecraft.a(C07036_ck.LAVADROP, 1.0f));
                            long l2 = (long)(0.2 * (double)(System.currentTimeMillis() - l));
                            if (l2 < 30L) {
                                l2 = 30L;
                            }
                            if (l2 > 1000L) {
                                l2 = 1000L;
                            }
                            Thread.sleep(l2);
                            continue;
                        }
                        return;
                    }
                } else {
                    n = threadLocalRandom.nextInt(list.size());
                    c03891_afM = list.get(n);
                    this.ba(c03891_afM.aye() + " - " + c03891_afM.getName());
                }
                C05125_db.minecraft.q(() -> C05125_db.minecraft.a(C07036_ck.LVLUP, 1.0f));
                String string = c03891_afM.aye() + " - " + c03891_afM.getName();
                while ((double)l > (double)System.currentTimeMillis() - (d2 + d3) * 1000.0) {
                    if (C05125_db.getInstance().fI().p(C05684_oD.class)) {
                        if (this.HZ.getText().equals(string)) {
                            this.ba("");
                        } else {
                            this.ba(string);
                        }
                        Thread.sleep((long)(d4 * 1000.0));
                        continue;
                    }
                    return;
                }
                if (C05125_db.getInstance().fI().p(C05684_oD.class)) {
                    C03891_afM c03891_afM2 = c03891_afM;
                    C05125_db.minecraft.q(() -> {
                        C05125_db.minecraft.UQ().dP(c03891_afM2.ayd());
                        C05125_db.getInstance().fI().zW();
                    });
                }
            }
            catch (InterruptedException interruptedException) {
                Thread.currentThread().interrupt();
            }
            catch (Exception exception) {
                LOGGER.error("Error while spinning party mode spinner", (Throwable)exception);
            }
        });
    }

    private void ba(String string) {
        C05125_db.minecraft.q(() -> {
            this.HZ.ca(string);
            this.HY.Bl();
        });
    }
}

