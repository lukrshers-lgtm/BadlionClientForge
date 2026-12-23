/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Cache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  com.google.common.collect.ImmutableSet
 */
package net.badlion.a;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.common.collect.ImmutableSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02373_UP;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02480_WQ;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C05125_db;

public class C04322_anT {
    private static final Pattern bCD = Pattern.compile("(?:From:|To:) (?:\\[.*?] )?(?<name>\\w{1,16})");
    private static final Set<String> bCE = ImmutableSet.of((Object)"7732c5e4-1800-3b90-a70f-727d2969254b", (Object)"d5eb6a2a-3f10-3d6b-ba6a-4d46bb58a5cb", (Object)"bc74cb05-2758-3395-93ec-70452a983604");
    private static final Cache<UUID, C04322_anT> bCF;
    private static final Object bCG;
    private static Cache<UUID, Object> bCH;
    private final UUID bCI;
    private final UUID from;
    private final UUID bCJ;
    private final boolean bCK;
    private final boolean bCL;

    private C04322_anT(UUID uUID, UUID uUID2, UUID uUID3, boolean bl, boolean bl2) {
        this.bCI = uUID;
        this.from = uUID2;
        this.bCJ = uUID3;
        this.bCK = bl2;
        this.bCL = !bl && !bl2;
    }

    public UUID aQL() {
        return this.bCI;
    }

    public UUID aQM() {
        return this.from;
    }

    public UUID aQN() {
        return this.bCJ;
    }

    public boolean aQO() {
        return this.bCK;
    }

    public boolean aQP() {
        return this.bCL;
    }

    public static void aQQ() {
        bCH = Caffeine.newBuilder().expireAfterWrite(30L, TimeUnit.MINUTES).build();
    }

    public static void aQR() {
        C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
        if (c02599_Yd == null) {
            return;
        }
        List<C02367_UJ> list = c02599_Yd.getEntities();
        for (C02367_UJ c02367_UJ : list) {
            if (!c02367_UJ.WP() || !c02367_UJ.zM() || ((C02373_UP)c02367_UJ).cI(4).isEmpty()) continue;
            List<C02367_UJ> list2 = C05125_db.minecraft.kA().e(c02367_UJ.lO() - 0.1, c02367_UJ.lP() - 2.0, c02367_UJ.lQ() - 0.1, c02367_UJ.lO() + 0.1, c02367_UJ.lP() + 2.0, c02367_UJ.lQ() + 0.1);
            C02367_UJ c02367_UJ2 = null;
            C02367_UJ c02367_UJ3 = null;
            C02367_UJ c02367_UJ4 = null;
            Object object2 = null;
            Object object3 = null;
            for (C02367_UJ c02367_UJ5 : list2) {
                String string;
                C02425_VO c02425_VO;
                Object object;
                if (!c02367_UJ5.WP() || !c02367_UJ5.zM()) continue;
                if (c02367_UJ5.WQ()) {
                    object = C02480_WQ.ey(c02367_UJ5.WR());
                    if (((String)object).startsWith("From: ")) {
                        c02367_UJ3 = c02367_UJ5;
                        object2 = object;
                        continue;
                    }
                    if (!((String)object).equals("CLICK TO OPEN") && !((String)object).startsWith("To: ")) continue;
                    c02367_UJ4 = c02367_UJ5;
                    object3 = object;
                    continue;
                }
                object = ((C02373_UP)c02367_UJ5).cI(4);
                if (object.isEmpty() || (c02425_VO = object.aaO()) == null || (string = c02425_VO.en("SkullOwner").getString("Id")) == null || !bCE.contains(string)) continue;
                c02367_UJ2 = c02367_UJ5;
            }
            if (c02367_UJ2 == null || c02367_UJ3 == null || c02367_UJ4 == null || c02367_UJ2.lP() > c02367_UJ3.lP() || c02367_UJ3.lP() > c02367_UJ4.lP()) {
                bCH.put((Object)c02367_UJ.WM(), bCG);
                continue;
            }
            Matcher matcher = bCD.matcher((CharSequence)object2);
            if (!matcher.matches()) continue;
            C04322_anT c04322_anT = new C04322_anT(c02367_UJ2.WM(), c02367_UJ3.WM(), c02367_UJ4.WM(), matcher.group("name").equals(C05125_db.minecraft.UQ().getName()), ((String)object3).equals("CLICK TO OPEN"));
            bCF.put((Object)c02367_UJ2.WM(), (Object)c04322_anT);
            bCF.put((Object)c02367_UJ3.WM(), (Object)c04322_anT);
            bCF.put((Object)c02367_UJ4.WM(), (Object)c04322_anT);
        }
    }

    public static C04322_anT H(C02367_UJ c02367_UJ) {
        if (!c02367_UJ.WP() || !c02367_UJ.zM()) {
            return null;
        }
        if (bCH.getIfPresent((Object)c02367_UJ.WM()) != null) {
            return null;
        }
        return (C04322_anT)bCF.getIfPresent((Object)c02367_UJ.WM());
    }

    public static boolean I(C02367_UJ c02367_UJ) {
        if (!c02367_UJ.WP() || !c02367_UJ.zM()) {
            return false;
        }
        if (bCH.getIfPresent((Object)c02367_UJ.WM()) != null) {
            return false;
        }
        C04322_anT c04322_anT = (C04322_anT)bCF.getIfPresent((Object)c02367_UJ.WM());
        return c04322_anT != null && !c04322_anT.aQO();
    }

    static {
        bCG = new Object();
        bCF = Caffeine.newBuilder().expireAfterWrite(30L, TimeUnit.SECONDS).build();
        bCH = Caffeine.newBuilder().expireAfterWrite(30L, TimeUnit.MINUTES).build();
    }
}

