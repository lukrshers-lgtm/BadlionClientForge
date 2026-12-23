/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02998_aGD;
import net.badlion.a.C02999_aGE;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C05125_db;
import net.badlion.a.C05144_du;
import net.badlion.a.C05145_dv;
import net.badlion.a.C05823_qk;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.main.Launch;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C05143_dt {
    private static final Logger LOGGER = LogManager.getLogger(C05143_dt.class);
    private static boolean mp = false;
    private static boolean enabled = false;
    private static boolean mq;
    private static boolean mr;
    private static boolean ms;
    public static boolean mt;
    private static long mu;
    private static N06491_b mv;
    private static N06491_b mw;
    private static long mx;
    private static long my;
    private static int runCount;

    public static boolean isEnabled() {
        return enabled && C05125_db.minecraft.isMainThread();
    }

    public static void w(String string) {
        N06491_b n06491_b;
        if (!enabled || !C05125_db.minecraft.isMainThread()) {
            return;
        }
        if (mw == null) {
            mw = mv;
        }
        if ((n06491_b = (N06491_b)C05143_dt.mw.gu().get(string)) == null) {
            n06491_b = new N06491_b(string, mw);
            C05143_dt.mw.gu().put(string, n06491_b);
        }
        mw = n06491_b;
        n06491_b.start();
    }

    public static void x(String string) {
        if (!enabled || !C05125_db.minecraft.isMainThread()) {
            return;
        }
        mw.end();
        if (mw.gv() != null) {
            mw = mw.gv();
        }
    }

    public static void y(String string) {
        C05143_dt.x(null);
        C05143_dt.w(string);
    }

    public static void gm() {
        if (mp) {
            mp = false;
            enabled = true;
            mu = System.currentTimeMillis();
        }
        if (!enabled) {
            return;
        }
        mv.start();
    }

    public static void gn() {
        if (!enabled) {
            return;
        }
        mv.end();
        if (System.currentTimeMillis() - mu > mx) {
            if (mq) {
                C05125_db.getInstance().fJ().a(new C03057_aHJ().lM("Badlion Profiler").lN(C01883_LC.b("Profiler Test Complete", new Object[0])).a(C03056_aHI.N04018_a.INFO).byT());
            }
            C05143_dt.mw.gt();
            N06491_b n06491_b = mw;
            mw = null;
            mv = new N06491_b("base", null);
            enabled = false;
            if (!ms) {
                return;
            }
            String string = C05125_db.iR.toJson((Object)n06491_b);
            C02998_aGD c02998_aGD = new C02998_aGD(string, C02999_aGE.TIMINGS, C05125_db.getInstance().getWrapper().getBlcVersion(), C05125_db.minecraft.getVersionName(), Launch.OPTIFINE_LOADED, Launch.OPTIFINE_VERSION, "");
            String string2 = C05125_db.iR.toJson((Object)c02998_aGD);
            C05125_db.getInstance().getWrapper().crashData(string2);
        }
    }

    public static Map<String, String> go() {
        N06491_b n06491_b = (N06491_b)C05143_dt.mv.gu().get("render");
        if (n06491_b == null) {
            return null;
        }
        N06491_b n06491_b2 = (N06491_b)n06491_b.gu().get("entityrenderer");
        if (n06491_b2 == null) {
            return null;
        }
        N06491_b n06491_b3 = (N06491_b)n06491_b2.gu().get("render-world");
        if (n06491_b3 == null) {
            return null;
        }
        N06491_b n06491_b4 = (N06491_b)n06491_b3.gu().get("ingame-gui");
        if (n06491_b4 == null) {
            return null;
        }
        String string = "event-" + C06391_a.RENDER_GAME.getDescriptor();
        N06491_b n06491_b5 = (N06491_b)n06491_b4.gu().get(string);
        if (n06491_b5 == null) {
            return null;
        }
        Map map = n06491_b5.gu();
        HashMap<String, String> hashMap = new HashMap<String, String>(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String string2 = (String)entry.getKey();
            String string3 = string2.substring(4);
            hashMap.put(string3, ((N06491_b)entry.getValue()).mK);
        }
        return hashMap;
    }

    public static void enable() {
        C05143_dt.a(false, TimeUnit.SECONDS.toMillis(60L), false, true);
    }

    public static void a(boolean bl2, long l, boolean bl3, boolean bl4) {
        boolean bl5;
        boolean bl6 = bl5 = mr && enabled;
        if (!mp && !enabled || bl5) {
            Runnable runnable = () -> {
                long l2 = System.currentTimeMillis();
                if (my == -1L || l2 - my >= TimeUnit.HOURS.toMillis(1L)) {
                    my = l2;
                    runCount = 0;
                }
                if (runCount == 5) {
                    if (!bl2) {
                        C05125_db.getInstance().fJ().a(new C03057_aHJ().lM("Badlion Profiler").lN(C01883_LC.b("Rate limit reached. Try again in an hour.", new Object[0])).a(C03056_aHI.N04018_a.ERROR).byT());
                    }
                    return;
                }
                ++runCount;
                if (bl5) {
                    mx = 0L;
                    C05143_dt.gn();
                    mt = true;
                } else {
                    mt = false;
                }
                mp = true;
                ms = bl4;
                mx = l;
                mr = bl3;
                mq = !bl2;
            };
            if (bl2) {
                runnable.run();
                return;
            }
            C05125_db.getInstance().fI().d(new C05823_qk(C01883_LC.b("Badlion Profiler", new Object[0]), C01883_LC.b("This will run a 1 minute performance test during gameplay.{0}Please play the game as normal if experiencing issues.", "\n"), C01883_LC.b("Ok", new Object[0]), C01883_LC.b("Cancel", new Object[0]), bl -> {
                if (bl.booleanValue()) {
                    runnable.run();
                }
            }));
        } else {
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM("Badlion Profiler").lN(C01883_LC.b("Profiler already running, wait 1 minute and try again.", new Object[0])).a(C03056_aHI.N04018_a.ERROR).byT());
        }
    }

    static {
        mv = new N06491_b("base", null);
        mw = null;
        mx = 30000L;
        my = -1L;
        runCount = 0;
    }

    public static class N06492_c {
        private int size;
        private long mO = 0L;
        private int index = 0;

        private N06492_c(int n) {
            this.size = n;
        }

        public void add(long l) {
            this.mO += l;
            if (this.index >= this.size) {
                this.mO -= this.getAverage();
            } else {
                ++this.index;
            }
        }

        public long getAverage() {
            if (this.index == 0) {
                return 0L;
            }
            return this.mO / (long)this.index;
        }

        /* synthetic */ N06492_c(int n, C05144_du c05144_du) {
            this(n);
        }
    }

    public static class N06491_b {
        private transient N06491_b mA;
        private transient long mu;
        private transient N06492_c mB = new N06492_c(10000, null);
        private transient long mC;
        private transient long mD;
        private transient long mE = Long.MAX_VALUE;
        private transient long mF;
        private transient Map<String, N06491_b> mG;
        private String name;
        private String last;
        private String mH;
        private String mI;
        private String mJ;
        private String mK;
        private long mL;
        private List<N06491_b> mz;
        private List<N06490_a> mM;

        public N06491_b(String string, N06491_b n06491_b) {
            this.name = string;
            this.mA = n06491_b;
        }

        public void start() {
            this.mu = System.nanoTime();
            ++this.mL;
        }

        public void end() {
            this.mC = System.nanoTime() - this.mu;
            if (this.mC < this.mE) {
                this.mE = this.mC;
            }
            this.mF += this.mC;
            this.mB.add(this.mC);
            if (this.mC > this.mD) {
                this.mD = this.mC;
                if (this.equals(mv)) {
                    mw.gt();
                    N06490_a n06490_a = new N06490_a(mw);
                    if (ms) {
                        LOGGER.info("BLC PROFILER: MAX ROOT TIME: " + this.mH);
                        LOGGER.info(C05125_db.iR.toJson((Object)n06490_a));
                    }
                    if (this.mM == null) {
                        this.mM = new ArrayList<N06490_a>();
                    }
                    this.mM.add(n06490_a);
                }
            }
        }

        private void gt() {
            this.last = String.format(Locale.ROOT, "%.4fms", Float.valueOf((float)this.mC / 1000000.0f));
            this.mH = String.format(Locale.ROOT, "%.4fms", Float.valueOf((float)this.mD / 1000000.0f));
            this.mI = String.format(Locale.ROOT, "%.4fms", Float.valueOf((float)this.mE / 1000000.0f));
            this.mJ = String.format(Locale.ROOT, "%.4fms", Float.valueOf((float)this.mF / 1000000.0f));
            this.mK = String.format(Locale.ROOT, "%.4fms", Float.valueOf((float)this.mB.getAverage() / 1000000.0f));
            if (this.mG != null) {
                this.mz = new ArrayList<N06491_b>();
                this.mz.addAll(this.gu().values());
                Collections.sort(this.mz, new C05145_dv(this));
                for (N06491_b n06491_b : this.mz) {
                    n06491_b.gt();
                }
            }
        }

        private Map<String, N06491_b> gu() {
            if (this.mG == null) {
                this.mG = new HashMap<String, N06491_b>();
            }
            return this.mG;
        }

        public N06491_b gv() {
            return this.mA;
        }

        static /* synthetic */ N06492_c g(N06491_b n06491_b) {
            return n06491_b.mB;
        }
    }

    public static class N06490_a {
        private String name;
        private String last;
        private List<N06490_a> mz;

        public N06490_a(N06491_b n06491_b) {
            this.name = n06491_b.name;
            this.last = n06491_b.last;
            if (n06491_b.mz != null && !n06491_b.mz.isEmpty()) {
                this.mz = new ArrayList<N06490_a>();
                for (N06491_b n06491_b2 : n06491_b.mz) {
                    this.mz.add(new N06490_a(n06491_b2));
                }
            }
        }
    }
}

