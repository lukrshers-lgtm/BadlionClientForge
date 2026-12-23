/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import net.badlion.a.C02732_aBC;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C05125_db;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C02731_aBB
extends Thread {
    private static final Logger LOGGER = LogManager.getLogger(C02731_aBB.class);
    private final BlockingQueue<UUID> crG = new LinkedBlockingQueue<UUID>();

    public C02731_aBB() {
        super("LevelheadLookupThread");
    }

    public void addPlayer(UUID uUID) {
        if (uUID.version() != 4) {
            return;
        }
        if (!this.crG.contains(uUID)) {
            this.crG.add(uUID);
        }
    }

    @Override
    public void run() {
        int n = -1;
        while (true) {
            if (!this.crG.isEmpty() && n == -1) {
                n = 5;
            }
            if (!this.crG.isEmpty() && n == 0) {
                ArrayList arrayList = new ArrayList();
                this.crG.drainTo(arrayList, 30);
                try {
                    LOGGER.debug("Checking levelhead for players: [" + StringUtils.join(arrayList, (String)", ") + "]");
                    String string = C05125_db.iR.toJson((Object)new N03640_a(arrayList, null));
                    LOGGER.debug("Checking levelhead request : '" + string + "'");
                    String string2 = C05125_db.getInstance().getWrapper().getLevelHeadBulk(string);
                    LOGGER.debug("Checking levelhead response : '" + string2 + "'");
                    N03641_b n03641_b = (N03641_b)C05125_db.iR.fromJson(string2, N03641_b.class);
                    if (n03641_b.error != null && !n03641_b.error.isEmpty()) {
                        this.crG.addAll(arrayList);
                        LOGGER.info("Error checking levelhead : " + n03641_b.error);
                        n = -1;
                        continue;
                    }
                    for (Map.Entry entry : n03641_b.data.entrySet()) {
                        C05125_db.getInstance().eY().bsc().put((UUID)entry.getKey(), (JsonObject)entry.getValue());
                    }
                    n = -1;
                }
                catch (Throwable throwable) {
                    LOGGER.info("Error checking levelhead : " + throwable.getMessage());
                }
            }
            try {
                if (n > 0) {
                    --n;
                }
                Thread.sleep(1000L);
            }
            catch (Exception exception) {
                return;
            }
        }
    }

    @C02744_aBO
    private static class N03641_b {
        private Map<UUID, JsonObject> data;
        private String error;

        private N03641_b() {
        }
    }

    @C02744_aBO
    private static class N03640_a {
        private final List<UUID> uuids;

        private N03640_a(List<UUID> list) {
            this.uuids = list;
        }

        /* synthetic */ N03640_a(List list, C02732_aBC c02732_aBC) {
            this(list);
        }
    }
}

