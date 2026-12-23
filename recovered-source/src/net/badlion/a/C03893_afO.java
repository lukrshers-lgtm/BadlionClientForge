/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C03890_afL;
import net.badlion.a.C05270_gN;
import net.badlion.a.C05271_gO;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C03893_afO {
    private static final Logger LOGGER = LogManager.getLogger(C03893_afO.class);
    private static final Map<String, C05270_gN> bcb = new HashMap<String, C05270_gN>();

    private C03893_afO() {
    }

    private static void A(String string, String string2) {
        bcb.put(string, C05271_gO.b(string, string2).oN());
    }

    public static String b(C03890_afL c03890_afL) {
        C05270_gN c05270_gN = bcb.get(c03890_afL.ayb());
        if (c05270_gN != null) {
            return c05270_gN.nz();
        }
        if (c03890_afL.yQ() != null) {
            c05270_gN = C05271_gO.b(c03890_afL.ayb(), c03890_afL.yQ()).oJ().oN();
            bcb.put(c03890_afL.ayb(), c05270_gN);
            return c05270_gN.nz();
        }
        LOGGER.error("Missing texture reference {}", (Object)c03890_afL.ayb());
        return c03890_afL.ayb();
    }

    static {
        C03893_afO.A("arcade", "blc/textures/gui/quickplay/arcade.png");
        C03893_afO.A("bedwars", "blc/textures/gui/quickplay/bedwars.png");
        C03893_afO.A("blitz", "blc/textures/gui/quickplay/blitz.png");
        C03893_afO.A("build_battle", "blc/textures/gui/quickplay/build_battle.png");
        C03893_afO.A("classic", "blc/textures/gui/quickplay/classic.png");
        C03893_afO.A("cvc", "blc/textures/gui/quickplay/cvc.png");
        C03893_afO.A("duels", "blc/textures/gui/quickplay/duels.png");
        C03893_afO.A("housing", "blc/textures/gui/quickplay/housing.png");
        C03893_afO.A("murder", "blc/textures/gui/quickplay/murder.png");
        C03893_afO.A("main_lobby", "blc/textures/gui/quickplay/main_lobby.png");
        C03893_afO.A("mw", "blc/textures/gui/quickplay/mw.png");
        C03893_afO.A("prototype", "blc/textures/gui/quickplay/prototype.png");
        C03893_afO.A("skyblock", "blc/textures/gui/quickplay/skyblock.png");
        C03893_afO.A("skywars", "blc/textures/gui/quickplay/skywars.png");
        C03893_afO.A("smash_heroes", "blc/textures/gui/quickplay/smash_heroes.png");
        C03893_afO.A("the_pit", "blc/textures/gui/quickplay/the_pit.png");
        C03893_afO.A("tnt", "blc/textures/gui/quickplay/tnt.png");
        C03893_afO.A("uhc", "blc/textures/gui/quickplay/uhc.png");
        C03893_afO.A("warlords", "blc/textures/gui/quickplay/warlords.png");
    }
}

