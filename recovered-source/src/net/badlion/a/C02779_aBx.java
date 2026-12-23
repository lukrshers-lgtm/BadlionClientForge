/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02871_aDj;
import net.badlion.a.C02877_aDp;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.type.cosmetics.response.C06871_c;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C02779_aBx
extends Thread {
    private static final Logger LOGGER = LogManager.getLogger(C02779_aBx.class);
    private final BlockingQueue<UUID> crG = new LinkedBlockingDeque<UUID>();

    public C02779_aBx() {
        super("CosmeticLookupThread");
    }

    public void addPlayer(UUID uUID) {
        if (uUID.equals(C05125_db.minecraft.lT().getPlayerUUID())) {
            List<C02804_aCV> list = C05125_db.getInstance().eY().bse();
            if (list != null) {
                C02877_aDp c02877_aDp = new C02877_aDp(list);
                C05125_db.getInstance().eY().bsb().put((Object)uUID, (Object)c02877_aDp);
                C05125_db.getInstance().eY().a(uUID, list);
                C05125_db.getInstance().eY().a(c02877_aDp);
            } else if (!this.crG.contains(uUID)) {
                this.crG.add(uUID);
            }
        } else if (!this.crG.contains(uUID)) {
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
                ArrayList<UUID> arrayList = new ArrayList<UUID>();
                this.crG.drainTo(arrayList);
                try {
                    LOGGER.debug("Checking players: [{}]", (Object)StringUtils.join(arrayList, (String)", "));
                    String string = C05125_db.iR.toJson((Object)new N03700_a(arrayList));
                    LOGGER.debug("Checking Players Req: '{}'", (Object)string);
                    String string2 = C05125_db.getInstance().getWrapper().checkCosmeticsBulk(string);
                    LOGGER.debug("Checking Players Res: '{}'", (Object)string2);
                    if (string2.contains("error")) {
                        this.crG.addAll(arrayList);
                        LOGGER.info("Error checking players.");
                        n = -1;
                        continue;
                    }
                    List<C06871_c> list = ((N03701_b)C05125_db.iR.fromJson(string2, N03701_b.class)).bpS();
                    int n2 = 0;
                    for (UUID uUID : arrayList) {
                        if (list.get(n2) != null) {
                            List<C02804_aCV> list2 = list.get(n2).bwU();
                            Iterator<C02804_aCV> iterator = list2.iterator();
                            while (iterator.hasNext()) {
                                C02804_aCV c02804_aCV = iterator.next();
                                if (c02804_aCV.brw() == null) {
                                    iterator.remove();
                                    continue;
                                }
                                this.L(c02804_aCV);
                            }
                            C05125_db.getInstance().eY().bsb().put((Object)uUID, (Object)new C02877_aDp(list2));
                            C05125_db.getInstance().eY().a(uUID, list2);
                        }
                        ++n2;
                    }
                    n = -1;
                }
                catch (UnsatisfiedLinkError unsatisfiedLinkError) {
                    LOGGER.error("Error checking capes: ", (Throwable)unsatisfiedLinkError);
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
                LOGGER.catching((Throwable)interruptedException);
                continue;
            }
            break;
        }
    }

    public void L(C02804_aCV c02804_aCV) {
        if (c02804_aCV.brz() != null) {
            switch (c02804_aCV.brw()) {
                case CAPE: {
                    try {
                        c02804_aCV.a((C02871_aDj)C05125_db.iR.fromJson((JsonElement)c02804_aCV.brz(), C02871_aDj.class));
                        break;
                    }
                    catch (Exception exception) {
                        LOGGER.info("Failed to load users cloak data: " + exception.getMessage());
                        LOGGER.catching((Throwable)exception);
                    }
                }
            }
        }
    }

    @C02744_aBO
    public class N03701_b {
        private List<C06871_c> d;

        public List<C06871_c> bpS() {
            return this.d;
        }
    }

    @C02744_aBO
    public class N03700_a {
        private List<UUID> uuids;

        public N03700_a(List<UUID> list) {
            this.uuids = list;
        }
    }
}

