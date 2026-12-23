/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.clientcommon.type.cosmetics.response;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02877_aDp;
import net.badlion.a.C03374_aNI;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

@C02744_aBO
public class C06869_a {
    private static final Logger LOGGER = LogManager.getLogger(C06869_a.class);
    private final List<C02804_aCV> cosmetics = new ArrayList<C02804_aCV>();
    private final transient AtomicBoolean needsUpdate = new AtomicBoolean(true);
    private transient C02877_aDp userCosmetics;
    private transient Map<C03374_aNI, List<C02804_aCV>> ownedCosmeticCache;

    public void gt() {
        LOGGER.info("Updating active cosmetics list...");
        this.ownedCosmeticCache = new EnumMap<C03374_aNI, List<C02804_aCV>>(C03374_aNI.class);
        ArrayList<C02804_aCV> arrayList = new ArrayList<C02804_aCV>();
        for (C02804_aCV c02804_aCV : this.cosmetics) {
            List list = this.ownedCosmeticCache.computeIfAbsent(c02804_aCV.brw(), c03374_aNI -> new ArrayList());
            list.add(c02804_aCV);
            if (!c02804_aCV.isActive()) continue;
            arrayList.add(c02804_aCV);
        }
        this.userCosmetics = new C02877_aDp(arrayList);
        this.needsUpdate.set(false);
    }

    public List<C02804_aCV> buL() {
        return this.cosmetics;
    }

    public void ht(boolean bl) {
        this.needsUpdate.set(bl);
    }

    public C02877_aDp bwQ() {
        if (this.needsUpdate.get()) {
            this.gt();
        }
        return this.userCosmetics;
    }

    @NotNull
    public List<C02804_aCV> i(C03374_aNI c03374_aNI) {
        List<C02804_aCV> list;
        if (this.needsUpdate.get()) {
            this.gt();
        }
        return (list = this.ownedCosmeticCache.get((Object)c03374_aNI)) != null ? list : Collections.emptyList();
    }
}

