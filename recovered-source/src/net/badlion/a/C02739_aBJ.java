/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import net.badlion.a.C03181_aJb;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06454_h;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C02739_aBJ
extends Thread {
    private static final Logger LOGGER = LogManager.getLogger(C02739_aBJ.class);

    public C02739_aBJ() {
        super("StreamsServiceThread");
    }

    @Override
    public void run() {
        try {
            Thread.sleep(1000L);
        }
        catch (InterruptedException interruptedException) {
            // empty catch block
        }
        while (true) {
            try {
                String string = C05125_db.getInstance().getWrapper().getStreamsMessage();
                LOGGER.debug("New Streams Message: {}", (Object)string);
                C03181_aJb c03181_aJb = (C03181_aJb)C05125_db.iR.fromJson(string, C03181_aJb.class);
                this.c(c03181_aJb);
            }
            catch (Exception exception) {
                LOGGER.error("Error fetching new stream message", (Throwable)exception);
            }
            try {
                Thread.sleep(1L);
            }
            catch (InterruptedException interruptedException) {
                return;
            }
        }
    }

    private void c(C03181_aJb c03181_aJb) {
        switch (c03181_aJb.bzE()) {
            case "featureflagservice": {
                C05125_db.getInstance().fg().a(c03181_aJb);
                break;
            }
            case "partyservice": {
                C05125_db.getInstance().fl().a(c03181_aJb);
                break;
            }
            case "notifications": {
                C05125_db.getInstance().fJ().g(c03181_aJb.bqJ());
                break;
            }
            case "friendservice": {
                C05125_db.getInstance().eZ().a(c03181_aJb);
                break;
            }
            case "chatservice": {
                C05125_db.jF.a(c03181_aJb);
                break;
            }
            case "liteaccess": {
                C05125_db.getInstance().ff().a(c03181_aJb);
                break;
            }
            case "user-api": {
                C05125_db.getInstance().ff().d(c03181_aJb);
                break;
            }
            case "cosmeticservice": {
                C05125_db.getInstance().fh().a(c03181_aJb);
                break;
            }
            case "clientsyncservice": {
                C06454_h.b(c03181_aJb);
                break;
            }
            case "surveyservice": {
                C05125_db.getInstance().fm().a(c03181_aJb);
                break;
            }
            case "modprofileservice": {
                C05125_db.getInstance().fU().a(c03181_aJb);
                break;
            }
            default: {
                if (C05125_db.getInstance().fj().e(c03181_aJb)) break;
                LOGGER.error("Unknown service message: {}", (Object)c03181_aJb.bzE());
            }
        }
    }
}

