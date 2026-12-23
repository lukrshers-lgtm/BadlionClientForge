/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.Collection;
import java.util.concurrent.Phaser;
import net.badlion.a.C05292_gj;
import net.badlion.a.C05296_gn;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class C02614_Ys {
    private static final Logger LOGGER = LogManager.getLogger(C02614_Ys.class);
    private final Phaser aRg = new Phaser(1);
    private final C05292_gj aRh;

    public C02614_Ys(C05292_gj c05292_gj) {
        this.aRh = c05292_gj;
    }

    public void a(C05296_gn c05296_gn) {
        this.aRh.a(c05296_gn);
    }

    public void f(Collection<C05296_gn> collection) {
        this.aRh.f(collection);
    }

    public void a(C05296_gn ... c05296_gnArray) {
        if (c05296_gnArray.length == 0) {
            if (LOGGER.isDebugEnabled()) {
                LOGGER.debug("Attempt to register an empty array of keybinds", (Throwable)new Exception("Stack trace"));
            }
            return;
        }
        this.aRh.a(c05296_gnArray);
    }

    public void a(C05296_gn c05296_gn, C05296_gn c05296_gn2) {
        C05292_gj c05292_gj = this.aRh;
        c05292_gj.a(c05296_gn);
        c05292_gj.a(c05296_gn2);
    }

    public void anB() {
        this.aRg.register();
    }

    public void anC() {
        this.aRg.arriveAndDeregister();
    }

    public void anD() {
        this.aRg.arriveAndAwaitAdvance();
        this.aRh.mc();
    }
}

