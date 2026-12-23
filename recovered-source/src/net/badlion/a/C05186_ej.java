/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  com.google.gson.JsonObject
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.google.gson.JsonObject;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executor;
import net.badlion.a.C02027_No;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02777_aBv;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.emotes.emotes.Emote;
import net.badlion.clientcommon.type.cosmetics.request.C06864_e;
import net.badlion.clientcommon.type.cosmetics.response.C06869_a;
import net.badlion.clientcommon.type.cosmetics.response.C06875_g;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C05186_ej {
    private static final Logger LOGGER = LogManager.getLogger(C05186_ej.class);
    private static final Executor oL = C02777_aBv.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("Emote Message Thread").build());
    private static int oM;
    private static long oN;

    private C05186_ej() {
    }

    public static boolean V(String string) {
        if ("default".equals(string)) {
            return true;
        }
        if ("AFK_start".equals(string) || "AFK_idle".equals(string)) {
            return false;
        }
        C06869_a c06869_a = C05125_db.getInstance().eY().bsd();
        if (c06869_a == null) {
            return false;
        }
        List<C02804_aCV> list = c06869_a.i(C03374_aNI.EMOTE);
        for (C02804_aCV c02804_aCV : list) {
            Emote emote = C05125_db.getInstance().fk().Z(c02804_aCV.brv());
            if (emote == null) {
                LOGGER.debug("Unknown emote found: {}", (Object)c02804_aCV.brv());
                continue;
            }
            if (!emote.id.equals(string)) continue;
            return true;
        }
        return false;
    }

    public static boolean X(int n) {
        if (n == 11) {
            return true;
        }
        C06869_a c06869_a = C05125_db.getInstance().eY().bsd();
        if (c06869_a == null) {
            return false;
        }
        List<C02804_aCV> list = c06869_a.i(C03374_aNI.EMOTE);
        for (C02804_aCV c02804_aCV : list) {
            if (c02804_aCV.brv() != n) continue;
            return true;
        }
        return false;
    }

    public static int aa(String string) {
        return C05125_db.getInstance().fk().ac(string);
    }

    public static String Y(int n) {
        Emote emote = C05125_db.getInstance().fk().Z(n);
        return emote.id;
    }

    public static void d(int n, boolean bl) {
        C05186_ej.a(n, bl, 0);
    }

    public static void a(int n, boolean bl, int n2) {
        LOGGER.info("Send Emote Called: {}", (Object)n);
        if (n == -1) {
            C06864_e c06864_e = new C06864_e(C03374_aNI.EMOTE, n, new JsonObject());
            C05125_db.getInstance().eY().a(c06864_e);
            return;
        }
        if (!C05186_ej.X(n)) {
            LOGGER.info("User does not own emote: {}", (Object)n);
            return;
        }
        LOGGER.info("Sending emote id: {}", (Object)n);
        if (n > 0) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("infinite", Boolean.valueOf(bl));
            jsonObject.addProperty("running", Boolean.valueOf(C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getAllowRunningInEmotes().booleanValue()));
            jsonObject.addProperty("keepAlive", (Number)n2);
            C06864_e c06864_e = new C06864_e(C03374_aNI.EMOTE, n, jsonObject);
            C05125_db.getInstance().eY().a(c06864_e);
            LOGGER.info("Sent emote to server: {}, infinite: {}, keepAlive: {}", (Object)n, (Object)bl, (Object)n2);
            if (n2 == 2) {
                if (oN == -1L) {
                    oN = System.currentTimeMillis();
                }
                ++oM;
            } else if (n2 == 1) {
                long l = System.currentTimeMillis() - oN;
                JsonObject jsonObject2 = new JsonObject();
                jsonObject2.addProperty("mc_version", C05125_db.minecraft.getVersionName());
                jsonObject2.addProperty("emote_id", (Number)n);
                jsonObject2.addProperty("infinite_emote", Boolean.valueOf(bl));
                jsonObject2.addProperty("times_played", (Number)oM);
                jsonObject2.addProperty("time_emoted", (Number)l);
                C05125_db.getInstance().fn().a(C02027_No.CLIENT_EMOTE_PLAYED, jsonObject2);
                oM = 0;
                oN = -1L;
            }
        }
    }

    public static void a(UUID uUID, int n, C06875_g c06875_g) {
        if (!C05125_db.getInstance().getWrapper().getActiveModProfile().getEmoteSettings().isEnabled()) {
            return;
        }
        LOGGER.info("Play Emote Called: {} emoteId: {}  infinite: {}", (Object)uUID, (Object)n, (Object)c06875_g.isInfinite());
        if (C05125_db.minecraft.kA() != null) {
            LOGGER.debug("World is not null");
            C02374_UQ c02374_UQ = C05125_db.minecraft.kA().q(uUID);
            if (c02374_UQ == null) {
                LOGGER.info("Received emote request for unknown player!");
                return;
            }
            if (c06875_g.bxa() == 1) {
                c02374_UQ.Zg();
                return;
            }
            if (c06875_g.bxa() == 2) {
                c02374_UQ.cC();
                return;
            }
            Emote emote = C05125_db.getInstance().fk().Z(n);
            if (emote != null) {
                if (c06875_g.isInfinite()) {
                    emote.setInfinite();
                } else {
                    emote.resetLoops();
                }
                emote.supportsRunning = c06875_g.isRunning();
                c02374_UQ.a(emote, c06875_g.bwZ());
            }
        }
    }

    public static Executor jU() {
        return oL;
    }

    static {
        oN = -1L;
    }
}

