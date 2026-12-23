/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Cache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  com.google.gson.JsonElement
 *  org.joml.Vector3d
 *  org.joml.Vector3dc
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.gson.JsonElement;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C03258_aKz;
import net.badlion.a.C04083_ait;
import net.badlion.a.C05125_db;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class C06577_i {
    private static final Pattern bGm = Pattern.compile("\\w+'s Chum Bucket");
    private static final Pattern bGn = Pattern.compile("\\w+'s Chumcap Bucket");
    private static final Pattern bGo = Pattern.compile("(10|[0-9])\\/10 Chums( FULL!)?");
    private static final int bGp = 7;
    private static Cache<UUID, N08083_a> bCF;
    private transient C04083_ait skyblockAddons;

    public C06577_i() {
        bCF = Caffeine.newBuilder().expireAfterWrite(30L, TimeUnit.SECONDS).build();
    }

    public boolean isEnabled() {
        if (this.skyblockAddons == null) {
            this.skyblockAddons = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        }
        return this.skyblockAddons.enableChumBucketHider.isTrue();
    }

    private boolean N(C02367_UJ c02367_UJ) {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        double d2 = Math.sqrt(c02374_UQ.f(c02367_UJ) * 7.0);
        Vector3d vector3d = new Vector3d(c02367_UJ.lO() - c02374_UQ.lO(), c02367_UJ.lP() - c02374_UQ.lP(), c02367_UJ.lQ() - c02374_UQ.lQ());
        double d3 = c02374_UQ.WN().angle((Vector3dc)vector3d);
        return Math.abs(d3) < Math.PI / d2;
    }

    private boolean O(C02367_UJ c02367_UJ) {
        C02444_Vh c02444_Vh = c02367_UJ.XF();
        if (c02444_Vh != null && c02444_Vh.aaN()) {
            C02425_VO c02425_VO = c02444_Vh.aaO();
            if (c02425_VO == null) {
                return false;
            }
            String string = "";
            if (C05125_db.getInstance().fr().is1_21AndUp() && c02425_VO.ej("components")) {
                C02425_VO c02425_VO2 = c02425_VO.en("components");
                if (c02425_VO2.ej("minecraft:custom_name")) {
                    String string2 = c02425_VO2.getString("minecraft:custom_name");
                    try {
                        string = new C03258_aKz((JsonElement)C05125_db.iR.fromJson(string2, JsonElement.class)).mN("extra").iR(0).mN("text").bEw().orElse("");
                    }
                    catch (Exception exception) {
                        return false;
                    }
                }
            } else if (c02425_VO.ej("display")) {
                C02425_VO c02425_VO3 = c02425_VO.en("display");
                string = c02425_VO3.getString("Name");
            }
            return string.contains("Chum Bucket") || string.contains("Chumcap Bucket");
        }
        return false;
    }

    public boolean P(C02367_UJ c02367_UJ) {
        String string;
        if (c02367_UJ == null || !this.isEnabled()) {
            return true;
        }
        N08083_a n08083_a = (N08083_a)bCF.getIfPresent((Object)c02367_UJ.WM());
        if (n08083_a != null) {
            if (this.skyblockAddons.enableChumBucketHiderShowBucket.isTrue() && c02367_UJ.WC() == n08083_a.bGs.WC()) {
                return true;
            }
            return this.skyblockAddons.enableChumBucketHiderShowWhenLooking.isTrue() && this.N(n08083_a.bGs);
        }
        if (c02367_UJ.WP() && c02367_UJ.WQ() && (bGm.matcher(string = C02489_WZ.getTextWithoutFormattingCodes(c02367_UJ.WR())).matches() || bGn.matcher(string).matches())) {
            C02367_UJ c02367_UJ2 = null;
            C02367_UJ c02367_UJ3 = null;
            List<C02367_UJ> list = c02367_UJ.kA().e(c02367_UJ.lO() - 0.1, c02367_UJ.lP() - 1.0, c02367_UJ.lQ() - 0.1, c02367_UJ.lO() + 0.1, c02367_UJ.lP() + 1.0, c02367_UJ.lQ() + 0.1);
            for (C02367_UJ c02367_UJ4 : list) {
                if (!c02367_UJ4.WP()) continue;
                if (c02367_UJ4.WQ() && bGo.matcher(C02489_WZ.getTextWithoutFormattingCodes(c02367_UJ4.WR())).matches()) {
                    c02367_UJ2 = c02367_UJ4;
                    continue;
                }
                if (c02367_UJ4.WQ() || !this.O(c02367_UJ4)) continue;
                c02367_UJ3 = c02367_UJ4;
            }
            if (c02367_UJ2 != null && c02367_UJ3 != null) {
                N08083_a n08083_a2 = new N08083_a(c02367_UJ, c02367_UJ2, c02367_UJ3);
                bCF.put((Object)c02367_UJ.WM(), (Object)n08083_a2);
                bCF.put((Object)c02367_UJ2.WM(), (Object)n08083_a2);
                bCF.put((Object)c02367_UJ3.WM(), (Object)n08083_a2);
            }
            return false;
        }
        return true;
    }

    private class N08083_a {
        public C02367_UJ bGq;
        public C02367_UJ bGr;
        public C02367_UJ bGs;

        public N08083_a(C02367_UJ c02367_UJ, C02367_UJ c02367_UJ2, C02367_UJ c02367_UJ3) {
            this.bGq = c02367_UJ;
            this.bGr = c02367_UJ2;
            this.bGs = c02367_UJ3;
        }
    }
}

