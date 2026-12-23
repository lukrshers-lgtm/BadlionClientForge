/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import net.badlion.a.C02491_Wb;
import net.badlion.a.C02677_aAA;
import net.badlion.a.C02724_aAv;
import net.badlion.a.C02725_aAw;
import net.badlion.a.C02726_aAx;
import net.badlion.a.C02728_aAz;
import net.badlion.a.C02771_aBp;
import net.badlion.a.C02777_aBv;
import net.badlion.a.C03679_abM;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class C02678_aAB {
    private static final Logger LOGGER = LogManager.getLogger(C02678_aAB.class);
    private static final int cqQ = 20;
    private final Queue<C02728_aAz> cqR = new ConcurrentLinkedQueue<C02728_aAz>();
    private final ExecutorService cjS = C02777_aBv.newFixedThreadPool(8, new ThreadFactoryBuilder().setNameFormat("skin-overlay-compile-thread-%d").build());
    private final C02725_aAw cqS;

    public C02678_aAB(C02725_aAw c02725_aAw) {
        this.cqS = c02725_aAw;
    }

    public void update() {
        C03679_abM c03679_abM = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkinsMod();
        C02677_aAA c02677_aAA = c03679_abM.asc();
        for (int i = 0; i < 20 && !this.cqR.isEmpty(); ++i) {
            C02728_aAz c02728_aAz = this.cqR.poll();
            this.cjS.execute(() -> {
                try {
                    C02724_aAv c02724_aAv = c02728_aAz.bpx();
                    C02771_aBp c02771_aBp = c02728_aAz.bpz();
                    boolean bl = c02728_aAz.bpy();
                    for (C02491_Wb.N03367_a n03367_a : C02491_Wb.N03367_a.BODY_PARTS) {
                        C02726_aAx c02726_aAx = this.cqS.a(n03367_a, bl);
                        if (c02726_aAx == null || !c02726_aAx.a(c02771_aBp)) continue;
                        c02726_aAx.a(c02677_aAA, c02724_aAv, c02771_aBp);
                    }
                    c02724_aAv.finish();
                }
                catch (Exception exception) {
                    LOGGER.error("Could not compile skin overlay!", (Throwable)exception);
                }
                finally {
                    c02728_aAz.cleanUp();
                }
            });
        }
    }

    public void a(@NotNull C02728_aAz c02728_aAz) {
        this.cqR.add(c02728_aAz);
    }

    public void clear() {
        C02728_aAz c02728_aAz;
        while ((c02728_aAz = this.cqR.poll()) != null) {
            c02728_aAz.cleanUp();
        }
    }
}

