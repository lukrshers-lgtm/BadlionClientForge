/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02730_aBA;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C02781_aBz
extends Thread {
    private static final Logger LOGGER = LogManager.getLogger(C02781_aBz.class);
    private volatile long crH = -1L;
    private int crI = 0;

    public C02781_aBz() {
        super("HypixelLookupThread");
    }

    public void biv() {
        this.crH = System.currentTimeMillis() + 1000L;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void run() {
        while (true) {
            if (!C05125_db.iS.atB() || C05125_db.iS.bEb() || this.crH == -1L || System.currentTimeMillis() < this.crH) {
                try {
                    Thread.sleep(500L);
                }
                catch (InterruptedException interruptedException) {}
                continue;
            }
            this.crH = -1L;
            boolean bl = false;
            try {
                C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
                UUID uUID = c02374_UQ.WM();
                String string = c02374_UQ.getName();
                N03704_a n03704_a = new N03704_a(null);
                n03704_a.uuid = uUID;
                String string2 = C05125_db.getInstance().getWrapper().getHypixelData(C05125_db.iR.toJson((Object)n03704_a));
                N03706_b n03706_b = (N03706_b)C05125_db.iR.fromJson(string2, N03706_b.class);
                bl = true;
                if (n03706_b.success) {
                    LOGGER.info("Guild Lookup Success: {} members", (Object)n03706_b.data.guildMembers.size());
                    C05125_db.jp.m(new C02730_aBA(this, n03706_b, uUID, string));
                } else {
                    LOGGER.info("Guild Lookup Failed (not in a guild?)");
                }
            }
            catch (Exception exception) {
                LOGGER.info("Lookup Error: " + exception.getMessage());
            }
            finally {
                if (!bl) {
                    LOGGER.info("Lookup attempt {} failed", (Object)(this.crI + 1));
                    if (++this.crI == 3) {
                        this.crI = 0;
                    } else {
                        this.crH = System.currentTimeMillis();
                    }
                } else {
                    this.crI = 0;
                }
            }
            try {
                Thread.sleep(1000L);
            }
            catch (InterruptedException interruptedException) {
                interruptedException.printStackTrace();
                return;
            }
        }
    }

    @C02744_aBO
    private static class N03706_b {
        public boolean success;
        public N03705_b_a data = new N03705_b_a();

        private N03706_b() {
        }
    }

    @C02744_aBO
    private static class N03704_a {
        public UUID uuid;
        public String type = "GUILD_DATA";

        private N03704_a() {
        }

        /* synthetic */ N03704_a(C02730_aBA c02730_aBA) {
            this();
        }
    }

    @C02744_aBO
    public static class N03705_b_a {
        public List<UUID> guildMembers = new ArrayList<UUID>();
    }
}

