/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import net.badlion.a.C01994_NH;
import net.badlion.a.C01998_NL;
import net.badlion.a.C02000_NN;
import net.badlion.a.C02002_NP;
import net.badlion.a.C02003_NQ;
import net.badlion.a.C02005_NS;
import net.badlion.a.C02006_NT;
import net.badlion.a.C02008_NV;
import net.badlion.a.C02066_Oa;
import net.badlion.a.C02073_Oh;
import net.badlion.a.C02083_Or;
import net.badlion.a.C02088_Ow;
import net.badlion.a.C02090_Oy;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02806_aCX;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C02900_aEL;
import net.badlion.a.C02901_aEM;
import net.badlion.a.C02902_aEN;
import net.badlion.a.C02903_aEO;
import net.badlion.a.C02904_aEP;
import net.badlion.a.C02905_aEQ;
import net.badlion.a.C02906_aER;
import net.badlion.a.C02907_aES;
import net.badlion.a.C02908_aET;
import net.badlion.a.C02909_aEU;
import net.badlion.a.C02910_aEV;
import net.badlion.a.C02911_aEW;
import net.badlion.a.C02912_aEX;
import net.badlion.a.C02913_aEY;
import net.badlion.a.C02914_aEZ;
import net.badlion.a.C02968_aFa;
import net.badlion.a.C02969_aFb;
import net.badlion.a.C02970_aFc;
import net.badlion.a.C02971_aFd;
import net.badlion.a.C02972_aFe;
import net.badlion.a.C02973_aFf;
import net.badlion.a.C02974_aFg;
import net.badlion.a.C02976_aFi;
import net.badlion.a.C02978_aFk;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C03379_aNN;
import net.badlion.a.C03453_aOi;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C02899_aEK {
    private static final Logger LOGGER = LogManager.getLogger(C02899_aEK.class);
    private static final Set<C02806_aCX> cxW = new HashSet<C02806_aCX>();
    private static final Map<String, N03840_a<?>> cxX = new HashMap();

    public static void a(C02807_aCY c02807_aCY) {
        LOGGER.info("Loading particles");
        cxX.put("money_particle", new C02900_aEL(C02073_Oh.class));
        cxX.put("warden_particle", new C02911_aEW(C02088_Ow.class));
        cxX.put("sun_particle", new C02968_aFa(C02000_NN.class));
        cxX.put("moon_particle", new C02969_aFb(C02000_NN.class));
        cxX.put("dragon_fire_particle", new C02970_aFc(C02002_NP.class));
        cxX.put("fire_boots_particle", new C02971_aFd(C02008_NV.class));
        cxX.put("lightning_boots_particle", new C02972_aFe(C02000_NN.class));
        cxX.put("bubble_boots_particle", new C02973_aFf(C02000_NN.class));
        cxX.put("lightning_projectile_particle", new C02974_aFg(C01994_NH.class));
        cxX.put("fire_projectile_particle", new C02901_aEM(C01994_NH.class));
        cxX.put("bubble_projectile_particle", new C02902_aEN(C01994_NH.class));
        cxX.put("flower_particle", new C02903_aEO(C02066_Oa.class));
        cxX.put("heart_particle", new C02904_aEP(C02000_NN.class));
        cxX.put("heart_particle_alt", new C02905_aEQ(C02000_NN.class));
        cxX.put("skull_particle", new C02906_aER(C02000_NN.class));
        cxX.put("snow_particle", new C02907_aES(C02083_Or.class));
        cxX.put("water_particle", new C02908_aET(C02090_Oy.class));
        cxX.put("sun_fire_particle", new C02909_aEU(C02005_NS.class));
        Map<C02806_aCX, C03379_aNN> map = c02807_aCY.bsE();
        for (Map.Entry<C02806_aCX, C03379_aNN> entry : map.entrySet()) {
            C02806_aCX c02806_aCX = entry.getKey();
            C03379_aNN c03379_aNN = entry.getValue();
            C03453_aOi c03453_aOi = c03379_aNN.bHL();
            if (c03453_aOi == null) continue;
            if (c03453_aOi.bIU()) {
                cxX.put(C02899_aEK.g(c02806_aCX), new C02910_aEV(C02003_NQ.class, c03453_aOi));
                continue;
            }
            cxX.put(C02899_aEK.g(c02806_aCX), new C02912_aEX(C01998_NL.class, c03453_aOi));
        }
        cxX.put("power_up", new C02913_aEY(C02006_NT.class));
        cxX.put("money", new C02914_aEZ(C02976_aFi.class));
        LOGGER.info("Loaded {} particles", (Object)cxX.size());
    }

    public N03840_a<? extends C01994_NH> ar(C02804_aCV c02804_aCV) {
        return cxX.get(C02899_aEK.g(c02804_aCV.brL()));
    }

    public boolean as(C02804_aCV c02804_aCV) {
        return cxX.containsKey(C02899_aEK.g(c02804_aCV.brL()));
    }

    public boolean b(int n, C03374_aNI c03374_aNI) {
        return cxX.containsKey(C02899_aEK.g(new C02806_aCX(n, c03374_aNI)));
    }

    private static String g(C02806_aCX c02806_aCX) {
        if (cxW.contains(c02806_aCX)) {
            return null;
        }
        C03379_aNN c03379_aNN = C05125_db.getInstance().eY().a(c02806_aCX);
        if (c03379_aNN == null) {
            cxW.add(c02806_aCX);
            LOGGER.debug("No particle provider for cosmetic {}", (Object)c02806_aCX);
            return null;
        }
        String string = c03379_aNN.bHT();
        if (string != null) {
            return string;
        }
        if (c03379_aNN.bHL() != null) {
            return (Object)((Object)c02806_aCX.brw()) + "_" + c02806_aCX.brv();
        }
        LOGGER.debug("No particle provider for cosmetic {}", (Object)c02806_aCX);
        cxW.add(c02806_aCX);
        return null;
    }

    public static abstract class N03840_a<P extends C01994_NH> {
        public final Class<? extends C01994_NH> cxZ;

        public N03840_a(Class<P> clazz) {
            this.cxZ = clazz;
        }

        public abstract P b(C02978_aFk var1);
    }
}

