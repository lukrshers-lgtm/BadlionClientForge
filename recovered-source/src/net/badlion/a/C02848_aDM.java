/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Cache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02806_aCX;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C02846_aDK;
import net.badlion.a.C02862_aDa;
import net.badlion.a.C03085_aHl;
import net.badlion.a.C03086_aHm;
import net.badlion.a.C03088_aHo;
import net.badlion.a.C03090_aHq;
import net.badlion.a.C03092_aHs;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C03445_aOa;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class C02848_aDM {
    public static final C03088_aHo cvZ = new C03088_aHo(0, 0, 0, 0, null, null, null, Collections.emptyList());
    private static final Logger LOGGER = LogManager.getLogger(C02848_aDM.class);
    private final C03086_aHm cwa = new C03086_aHm();
    private final C03085_aHl cwb = new C03085_aHl();
    private final Map<C02806_aCX, N03783_c> cwc = new HashMap<C02806_aCX, N03783_c>();
    private final Cache<N03781_a, C03088_aHo> cwd = Caffeine.newBuilder().expireAfterAccess(10L, TimeUnit.MINUTES).build();

    public N03783_c e(C02806_aCX c02806_aCX) {
        return Objects.requireNonNull(this.cwc.get(c02806_aCX));
    }

    public N03783_c f(C02806_aCX c02806_aCX) {
        return this.cwc.get(c02806_aCX);
    }

    public N03783_c al(C02804_aCV c02804_aCV) {
        return this.cwc.get(new C02806_aCX(c02804_aCV.brv(), c02804_aCV.brw()));
    }

    public C03088_aHo a(C02846_aDK c02846_aDK, N03782_b n03782_b, C02804_aCV c02804_aCV) {
        N03783_c n03783_c = this.cwc.get(c02804_aCV.brL());
        return (C03088_aHo)this.cwd.getIfPresent((Object)new N03781_a(c02846_aDK.ak(c02804_aCV), n03783_c.getDirName(), n03782_b.location));
    }

    public void a(C02846_aDK c02846_aDK, C02804_aCV c02804_aCV, C03445_aOa c03445_aOa) {
        C02806_aCX c02806_aCX = c02804_aCV.brL();
        N03783_c n03783_c = this.cwc.get(c02806_aCX);
        if (n03783_c == null) {
            n03783_c = new N03783_c(c02806_aCX);
            this.cwc.put(c02806_aCX, n03783_c);
        }
        if (n03783_c.Nd) {
            return;
        }
        n03783_c.Nd = true;
        N03783_c n03783_c2 = n03783_c;
        C05125_db.jp.l(() -> {
            try {
                n03783_c.dirName = c03445_aOa.bHJ();
                ArrayList<C03445_aOa> arrayList = new ArrayList<C03445_aOa>();
                arrayList.add(c03445_aOa);
                List<C03445_aOa> list = c03445_aOa.bur();
                if (list != null) {
                    arrayList.addAll(list);
                }
                for (C03445_aOa c03445_aOa2 : arrayList) {
                    this.a(c02846_aDK, c02804_aCV, c03445_aOa2, n03783_c2);
                }
                n03783_c.loaded = true;
            }
            catch (Exception exception) {
                LOGGER.error("Error loading cosmetic {}/{}", (Object)c02806_aCX.brw(), (Object)c02806_aCX.brv(), (Object)exception);
            }
        });
    }

    public void a(C02846_aDK c02846_aDK, N03783_c n03783_c, C02862_aDa c02862_aDa, C02804_aCV c02804_aCV) {
        C03090_aHq c03090_aHq = c02862_aDa.a(n03783_c);
        N03782_b n03782_b = c02846_aDK.b(c02862_aDa, c02804_aCV);
        if (c03090_aHq == null || c02862_aDa.a(n03783_c, n03782_b)) {
            Object object;
            Cache<N03781_a, C03088_aHo> cache;
            if (n03782_b != null) {
                cache = this.cwd;
                object = new N03781_a(c02846_aDK.ak(c02804_aCV), n03783_c.getDirName(), n03782_b.location);
                C03088_aHo c03088_aHo = (C03088_aHo)cache.getIfPresent(object);
                if (c03088_aHo == cvZ) {
                    return;
                }
                if (c03088_aHo == null) {
                    C05125_db.jp.l(() -> this.a((N03781_a)object, cache));
                    cache.put(object, (Object)cvZ);
                    return;
                }
                c03090_aHq = new C03090_aHq(c03088_aHo, n03782_b);
                if (n03782_b.cwe != -1) {
                    c03090_aHq.u(n03782_b.cwe, n03782_b.cwi);
                } else if (n03782_b.cwj) {
                    c03090_aHq.init(n03782_b.cwi);
                } else {
                    c03090_aHq.ap(n03782_b.cwf, n03782_b.cwg, n03782_b.cwh);
                }
            }
            object = C05125_db.getInstance().eY();
            cache = ((C02807_aCY)object).b(c02804_aCV.brL());
            c02862_aDa.b(n03783_c).a(c03090_aHq, cache.bIw().bIG());
        }
    }

    public void a(C02846_aDK c02846_aDK, C02804_aCV c02804_aCV, C03445_aOa c03445_aOa, N03783_c n03783_c) {
        String string = c03445_aOa.bHJ();
        C03092_aHs c03092_aHs = this.cwa.lK(c02846_aDK.ak(c02804_aCV) + n03783_c.dirName + "/" + string + ".md5mesh");
        c03092_aHs.init();
        n03783_c.a(c03092_aHs);
    }

    public void a(C02846_aDK c02846_aDK, C02862_aDa c02862_aDa, C02804_aCV c02804_aCV) {
        N03783_c n03783_c = this.cwc.get(c02804_aCV.brL());
        if (n03783_c.loaded) {
            this.a(c02846_aDK, n03783_c, c02862_aDa, c02804_aCV);
        }
    }

    private /* synthetic */ void a(N03781_a n03781_a, Cache cache) {
        C03088_aHo c03088_aHo = this.cwb.lJ(n03781_a.makeString());
        if (c03088_aHo == null) {
            return;
        }
        cache.put((Object)n03781_a, (Object)c03088_aHo);
    }

    private static final class N03781_a {
        private final String cvO;
        private final String modelName;
        private final String location;

        N03781_a(String string, String string2, String string3) {
            this.cvO = string;
            this.modelName = string2;
            this.location = string3;
        }

        String makeString() {
            return this.cvO + this.modelName + '/' + this.location;
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof N03781_a)) {
                return false;
            }
            N03781_a n03781_a = (N03781_a)object;
            if (!this.cvO.equals(n03781_a.cvO)) {
                return false;
            }
            if (!this.modelName.equals(n03781_a.modelName)) {
                return false;
            }
            return this.location.equals(n03781_a.location);
        }

        public int hashCode() {
            int n = this.cvO.hashCode();
            n = 31 * n + this.modelName.hashCode();
            n = 31 * n + this.location.hashCode();
            return n;
        }
    }

    public static class N03782_b {
        String location;
        int cwe = -1;
        int cwf;
        int cwg;
        int cwh;
        boolean cwi = true;
        boolean cwj = false;

        public N03782_b(String string) {
            this.location = string;
            this.cwj = true;
            this.cwi = false;
        }

        public N03782_b(String string, int n) {
            this.location = string;
            this.cwe = n;
        }

        public N03782_b(String string, int n, boolean bl) {
            this.location = string;
            this.cwe = n;
            this.cwi = bl;
        }

        public N03782_b(String string, int n, int n2, int n3) {
            this.location = string;
            this.cwf = n;
            this.cwg = n2;
            this.cwh = n3;
        }
    }

    public static class N03783_c {
        private final List<C03092_aHs> oZ = new ArrayList<C03092_aHs>();
        private final C02806_aCX key;
        public String dirName;
        public volatile boolean loaded;
        private volatile boolean Nd;

        public N03783_c(C02806_aCX c02806_aCX) {
            this.key = c02806_aCX;
        }

        public C02806_aCX brL() {
            return this.key;
        }

        public C03092_aHs hV(int n) {
            return this.oZ.get(n);
        }

        public String getDirName() {
            return this.dirName;
        }

        public void a(C03092_aHs c03092_aHs) {
            this.oZ.add(c03092_aHs);
        }

        public List<C03092_aHs> bve() {
            return this.oZ;
        }

        public C03374_aNI buJ() {
            return this.key.brw();
        }
    }
}

