/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import net.badlion.a.C05125_db;
import net.badlion.clientcommon.type.cosmetics.request.C06865_f;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C02736_aBG
extends Thread {
    private static final Logger LOGGER = LogManager.getLogger(C02736_aBG.class);

    public C02736_aBG() {
        super("PlayerVisibilityThread");
    }

    @Override
    public void run() {
        int n = -1;
        while (true) {
            if (C05125_db.getInstance().getPlayerVisManager().LY() && n == -1) {
                n = 5;
            }
            if (C05125_db.getInstance().getPlayerVisManager().LY() && n == 0) {
                try {
                    C06865_f c06865_f = C05125_db.getInstance().getPlayerVisManager().LZ();
                    String string = C05125_db.iR.toJson((Object)c06865_f);
                    LOGGER.debug("PlayerVisUpdateRequest: '" + string + "'");
                    String string2 = C05125_db.getInstance().getWrapper().sendPlayerUpdate(string);
                    LOGGER.debug("PlayerVisUpdate Res: '" + string2 + "'");
                    if (string2.contains("error")) {
                        LOGGER.info("Error sending player update.");
                        n = -1;
                        continue;
                    }
                    n = -1;
                }
                catch (UnsatisfiedLinkError unsatisfiedLinkError) {
                    LOGGER.info("Error sending player update: " + unsatisfiedLinkError.getMessage());
                }
            }
            try {
                if (n > 0) {
                    --n;
                }
                Thread.sleep(1000L);
                continue;
            }
            catch (InterruptedException interruptedException) {
                interruptedException.printStackTrace();
                continue;
            }
            break;
        }
    }
}

