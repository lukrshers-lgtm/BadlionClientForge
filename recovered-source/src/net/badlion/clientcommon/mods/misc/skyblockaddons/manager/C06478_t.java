/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import net.badlion.a.C02777_aBv;
import net.badlion.a.C04040_aiC;
import net.badlion.a.C04041_aiD;
import net.badlion.a.C04083_ait;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C06478_t {
    private static final Logger LOGGER = LogManager.getLogger(C06478_t.class);
    private static final ExecutorService blT = C02777_aBv.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("SkyblockAPIThread").build());

    public void gR(String string) {
        if (string != null) {
            blT.submit(() -> {
                UUID uUID = C05125_db.minecraft.UQ().WM();
                this.b(string, uUID);
            });
        }
    }

    public void b(String string, UUID uUID) {
        try {
            C04041_aiD.N05165_b n05165_b;
            String string2 = C05125_db.iR.toJson((Object)new C04040_aiC(uUID));
            LOGGER.info("Sending skyblock api request: " + string2);
            String string3 = C05125_db.getInstance().getWrapper().getLevelHeadBulk(string2);
            LOGGER.info("Got skyblock api response: " + string3);
            C04041_aiD c04041_aiD = (C04041_aiD)C05125_db.iR.fromJson(string3, C04041_aiD.class);
            if (c04041_aiD.success && (n05165_b = c04041_aiD.data.get(string)) != null) {
                C04041_aiD.N05164_a n05164_a;
                if (n05165_b.petMilestoneOresMined != 0.0) {
                    C04083_ait.bhr.aFf().oresMined = (int)n05165_b.petMilestoneOresMined;
                }
                if (n05165_b.petMilestoneSeaCreaturesKilled != 0.0) {
                    C04083_ait.bhr.aFf().seaCreaturesKilled = (int)n05165_b.petMilestoneSeaCreaturesKilled;
                }
                if ((n05164_a = n05165_b.skillProgress) != null) {
                    C04083_ait.bhg.a(n05164_a);
                }
                C04083_ait.bhr.save();
            }
        }
        catch (Throwable throwable) {
            LOGGER.error("An error occurred during a skyblock api request", throwable);
        }
    }
}

