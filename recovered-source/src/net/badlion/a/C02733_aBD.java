/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import net.badlion.a.C03703_abk;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C02733_aBD
extends Thread {
    private static final Logger LOGGER = LogManager.getLogger(C02733_aBD.class);

    @Override
    public void run() {
        Thread.currentThread().setName("Mumble Thread");
        while (!Thread.currentThread().isInterrupted()) {
            block9: {
                try {
                    if (!C05125_db.getInstance().getWrapper().getActiveModProfile().getMumbleLink().isEnabled()) break block9;
                    try {
                        int n = C05125_db.getInstance().getWrapper().initMumble();
                        if (n >= 0) {
                            C03703_abk.initialized = true;
                            return;
                        }
                    }
                    catch (Exception exception) {
                        LOGGER.error("Failed to init Mumble Link : " + exception.getMessage());
                    }
                    catch (UnsatisfiedLinkError unsatisfiedLinkError) {
                        return;
                    }
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
            try {
                Thread.sleep(1000L);
            }
            catch (InterruptedException interruptedException) {
                return;
            }
        }
    }
}

