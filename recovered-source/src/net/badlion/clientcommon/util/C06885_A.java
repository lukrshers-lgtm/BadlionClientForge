/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.util;

import java.util.Locale;
import java.util.Map;
import net.badlion.a.C02489_WZ;
import net.badlion.clientcommon.util.C06887_B;
import net.badlion.clientcommon.util.C07068_t;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C06885_A {
    private static final String bCO = "blc/biomecolors.json";
    private static final Logger LOGGER = LogManager.getLogger(C06885_A.class);
    private static Map<String, C02489_WZ> cDB;

    public static C02489_WZ mm(String string) {
        if (cDB == null) {
            C06885_A.bAB();
        }
        if (cDB == null) {
            return C02489_WZ.WHITE;
        }
        string = string.toLowerCase(Locale.ROOT).replace(" ", "_");
        return cDB.get(string);
    }

    private static void bAB() {
        C07068_t.c("https://assets.badlion.net/mods/biomecolors.json", new C06887_B());
    }

    static /* synthetic */ Map B(Map map) {
        cDB = map;
        return cDB;
    }

    static /* synthetic */ Logger eR() {
        return LOGGER;
    }
}

