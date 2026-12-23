/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;

import com.google.common.collect.ImmutableMap;
import java.util.Map;
import net.badlion.a.C04042_aiE;
import net.badlion.a.C04043_aiF;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C06436_H {
    private static final C06436_H bnS = new C06436_H();
    private static final Logger LOGGER = LogManager.getLogger(C06436_H.class);
    private volatile Map<String, Double> bnT = ImmutableMap.of();
    private long bnD = 0L;

    public static C06436_H aGF() {
        return bnS;
    }

    public void aGG() {
        if (System.currentTimeMillis() < this.bnD + 3600000L) {
            return;
        }
        this.bnD = System.currentTimeMillis();
        C05125_db.jp.l(() -> {
            try {
                String string = C05125_db.iR.toJson((Object)new C04042_aiE());
                LOGGER.info("Sending skyhelper prices request: " + string);
                String string2 = C05125_db.getInstance().getWrapper().getHypixelData(string);
                C04043_aiF c04043_aiF = (C04043_aiF)C05125_db.iR.fromJson(string2, C04043_aiF.class);
                if (c04043_aiF.success) {
                    this.bnT = ImmutableMap.copyOf(c04043_aiF.data);
                }
            }
            catch (Throwable throwable) {
                LOGGER.error("An error occurred during a skyblock api request", throwable);
            }
        });
    }

    public static double he(String string) {
        return C06436_H.aGF().bnT.getOrDefault(string, 0.0);
    }
}

