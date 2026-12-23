/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.gson.JsonElement;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.badlion.a.C02953_aFL;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C05125_db;
import net.badlion.a.C05186_ej;
import net.badlion.clientcommon.type.cosmetics.response.C06875_g;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C02735_aBF
extends Thread {
    private static final Logger LOGGER = LogManager.getLogger(C02735_aBF.class);
    private Queue<C06875_g> crO = new ConcurrentLinkedQueue<C06875_g>();

    public C02735_aBF() {
        super("PlayerUpdateThread");
    }

    @Override
    public void run() {
        while (true) {
            try {
                while (true) {
                    LOGGER.info("Waiting for player pending update...");
                    String string = C05125_db.getInstance().getWrapper().getPendingPlayerUpdate();
                    if (C05125_db.getInstance().getWrapper().getBlcVersion().contains("TEST")) {
                        LOGGER.info("Got Track Response!");
                        LOGGER.info(string);
                    }
                    C06875_g c06875_g = (C06875_g)C05125_db.iR.fromJson(string, C06875_g.class);
                    this.b(c06875_g);
                    LOGGER.info("Got pending update : '" + string + "'");
                }
            }
            catch (Exception exception) {
                LOGGER.info("Error in tracker thread: " + exception.getMessage());
                LOGGER.catching((Throwable)exception);
                continue;
            }
            break;
        }
    }

    public void b(C06875_g c06875_g) {
        if (c06875_g == null) {
            return;
        }
        if (c06875_g.bwW() != null && c06875_g.bwW().booleanValue()) {
            C05125_db.getInstance().getPlayerVisManager().LX();
        } else if (c06875_g.getUuid() != null && c06875_g.brw() != null) {
            if (c06875_g.brw().equals((Object)C03374_aNI.EMOTE)) {
                if (C05125_db.getInstance().fC().isRecording()) {
                    C05125_db.getInstance().fC().ayl().a(c06875_g);
                }
                LOGGER.info("Got message to play emote cosmetic for " + c06875_g.getUuid() + " type: " + c06875_g.brw().toString() + " cosmetic: " + c06875_g.bwX() + " infinite: " + c06875_g.isInfinite() + " keepAlive: " + c06875_g.bxa());
                this.crO.add(c06875_g);
            } else if (c06875_g.brw().equals((Object)C03374_aNI.SPRAY)) {
                LOGGER.debug("Got message to play spray cosmetic for {} type: {} cosmetic: {}  t{}", (Object)c06875_g.getUuid(), (Object)c06875_g.brw(), (Object)c06875_g.bwX(), (Object)c06875_g.bwZ());
                C02953_aFL c02953_aFL = (C02953_aFL)C05125_db.iR.fromJson((JsonElement)c06875_g.bwY(), C02953_aFL.class);
                if (c02953_aFL.isComplete()) {
                    if (C05125_db.getInstance().fC().isRecording()) {
                        C05125_db.getInstance().fC().ayl().a(c06875_g);
                    }
                    if (c06875_g.bwZ() != null) {
                        c02953_aFL.az((long)(200.0f - c06875_g.bwZ().floatValue()));
                    } else {
                        c02953_aFL.az(200L);
                    }
                    C05125_db.getInstance().eY().bsF().b(c02953_aFL);
                } else {
                    LOGGER.warn("Got incomplete spray data.");
                }
            } else if (c06875_g.brw().equals((Object)C03374_aNI.CAPE) && c06875_g.bwX() == -1) {
                C05125_db.getInstance().fH().LP().addPlayer(c06875_g.getUuid());
            }
        }
    }

    public void bpU() {
        while (!this.crO.isEmpty()) {
            C06875_g c06875_g = this.crO.poll();
            C05186_ej.a(c06875_g.getUuid(), c06875_g.bwX(), c06875_g);
        }
    }
}

