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
import java.util.concurrent.Executor;
import net.badlion.a.C02777_aBv;
import net.badlion.a.C05125_db;
import net.badlion.a.C05135_dl;
import net.badlion.a.C05136_dm;
import net.badlion.a.C05138_do;
import net.badlion.a.C05139_dp;
import net.badlion.a.C05140_dq;
import net.badlion.a.C05141_dr;
import net.badlion.a.C05143_dt;
import net.badlion.a.C05146_dw;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C05137_dn {
    private static final Logger LOGGER = LogManager.getLogger(C05137_dn.class);
    private static final long mj = 15000L;
    private static final Executor mk = C02777_aBv.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("Analytics Manager").build());
    private long ml = 0L;
    private boolean init = true;
    private C05136_dm glData;
    private int mm = 0;
    private boolean mn = false;
    private final C05146_dw mo = new C05146_dw();

    public void tick() {
        try {
            if (this.init) {
                this.init = false;
                this.glData = C05125_db.getInstance().getWrapper().getGlData();
                String string = C05125_db.iQ.toJson((Object)this.glData);
                LOGGER.info("GL Debug:");
                LOGGER.info(string);
            }
            if (C05125_db.getInstance().eY().bsd() == null) {
                return;
            }
            long l = System.currentTimeMillis();
            if (l >= this.ml + 15000L) {
                this.ml = System.currentTimeMillis();
                this.q(this.mm % 4 == 0 && !C05143_dt.mt);
                ++this.mm;
                this.mn = false;
            }
            if (l >= this.ml + 15000L - 1000L && this.mm % 4 == 0 && C05125_db.minecraft.kA() != null && !this.mn) {
                if (!C05143_dt.isEnabled()) {
                    C05143_dt.a(true, 1000L, true, false);
                }
                this.mn = true;
            }
        }
        catch (UnsatisfiedLinkError unsatisfiedLinkError) {
        }
        catch (Throwable throwable) {
            LOGGER.warn("Failed to send analytics : " + throwable.getMessage(), throwable);
        }
    }

    private void q(boolean bl) {
        C05135_dl c05135_dl = this.r(bl);
        if (this.glData != null) {
            c05135_dl.a(this.glData);
        }
        mk.execute(() -> {
            c05135_dl.c(this.mo.gw());
            String string = C05125_db.iR.toJson((Object)c05135_dl);
            C05125_db.getInstance().getWrapper().sendClientAnalytics(string);
        });
    }

    private C05135_dl r(boolean bl) {
        C05139_dp c05139_dp = new C05139_dp(C05125_db.minecraft.Vj());
        C05141_dr c05141_dr = new C05141_dr(bl);
        C05138_do c05138_do = new C05138_do();
        C05140_dq c05140_dq = new C05140_dq();
        return new C05135_dl(c05139_dp, c05141_dr, c05138_do, c05140_dq);
    }

    public C05146_dw gj() {
        return this.mo;
    }
}

