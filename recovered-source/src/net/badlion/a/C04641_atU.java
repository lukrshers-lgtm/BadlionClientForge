/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import net.badlion.a.C02419_VI;
import net.badlion.a.C04643_atW;
import net.badlion.a.C05125_db;

public abstract class C04641_atU {
    protected List<N05900_b> cfI = Arrays.asList(new N05900_b(C04641_atU.kF("c")), new N05900_b(C04641_atU.kF("9")));
    protected String state = "NONE";
    protected String cfJ = "UNKNOWN";
    protected C04643_atW.N05908_b cfK = null;
    protected boolean cfL = false;
    protected long cfM = -1L;
    protected String cfN;
    protected long cfO = -1L;
    protected long cfP;
    protected static final String cfQ = "GoMod";
    public static String c = "\u00a7";

    public abstract void c(String var1, boolean var2);

    public abstract void b(String var1, Object var2);

    public static String kF(String string) {
        return c + string;
    }

    public static String j(String string, String string2, String string3) {
        if (string2 == null) {
            return "";
        }
        if (string3 == null) {
            return string + string2;
        }
        return string + string2 + " " + C04641_atU.kF("7") + "[" + C04641_atU.kF("e") + string3 + C04641_atU.kF("7") + "]";
    }

    public static String k(String string, String string2, String string3) {
        if (string2 == null) {
            return "";
        }
        if (string3 == null) {
            return string + string2;
        }
        return C04641_atU.kF("7") + "[" + C04641_atU.kF("e") + string3 + C04641_atU.kF("7") + "] " + string + string2;
    }

    public N05900_b kG(String string) {
        if (string.equals("RED")) {
            return this.cfI.get(0);
        }
        return this.cfI.get(1);
    }

    public N05899_a D(UUID uUID) {
        for (N05900_b n05900_b : this.cfI) {
            if (n05900_b.anh() == null) continue;
            for (N05899_a n05899_a : n05900_b.anh()) {
                if (n05899_a == null || n05899_a.aLy() == null || !n05899_a.aLy().equals(uUID)) continue;
                return n05899_a;
            }
        }
        return null;
    }

    public void kH(String string) {
        this.cfN = string;
    }

    public void bhb() {
        this.cfM = System.currentTimeMillis();
    }

    public void hc(int n) {
        this.cfP = -((long)(n * 1000) - System.currentTimeMillis());
    }

    public static String kI(String string) {
        return string.replaceAll(c + "[a-z0-9]", "");
    }

    public static int I(int n, int n2, int n3, int n4) {
        return (n4 & 0xFF) << 24 | (n & 0xFF) << 16 | (n2 & 0xFF) << 8 | n3 & 0xFF;
    }

    public static String hd(int n) {
        return String.format(Locale.ROOT, "%02d:%02d", n / 60, n % 60);
    }

    public int bhc() {
        int n;
        boolean bl;
        int n2 = (int)(System.currentTimeMillis() - this.cfP) / 1000;
        n2 = n2 < 0 ? 0 : n2;
        boolean bl2 = bl = n2 >= 3600;
        if (bl) {
            this.kG("RED").gx(false);
            this.kG("BLUE").gx(false);
        }
        if ((n = 300 + (3600 - n2)) < 0) {
            n = n2 - 3900;
        }
        return bl ? n : n2;
    }

    public String bhd() {
        return "https://static.gommehd.io/clanwar-map-bac_%s.png";
    }

    public long bhe() {
        return this.cfM;
    }

    public String bhf() {
        return this.cfN;
    }

    protected static class N05904_f {
        public static long cgf = 4000L;
        private static long cgg = 5000L;
        private static long cgh;
        private static N05901_c cgi;
        private N05899_a cgj;
        private long cgk = -1L;
        private N05901_c cgl = N05901_c.NONE;

        public N05904_f(N05899_a n05899_a) {
            this.cgj = n05899_a;
        }

        public N05901_c bht() {
            if (this.cgk + cgg < System.currentTimeMillis()) {
                this.cgl = N05901_c.NONE;
            }
            if (this.cgl != N05901_c.values()[N05901_c.values().length - 1]) {
                this.cgl = N05901_c.values()[this.cgl.ordinal() + 1];
            }
            if (this.cgl != N05901_c.NONE && this.cgl != N05901_c.KILL && this.cgj.aLy().equals(C05125_db.minecraft.lT().getPlayerUUID())) {
                this.a(this.cgl);
            }
            this.cgk = System.currentTimeMillis();
            return this.cgl;
        }

        private void a(N05901_c n05901_c) {
            cgh = System.currentTimeMillis();
            cgi = n05901_c;
        }

        public static boolean bhu() {
            return cgi != null && cgh + cgf > System.currentTimeMillis();
        }

        public static int bhv() {
            return (int)(cgh + cgf - System.currentTimeMillis());
        }

        public static N05901_c bhw() {
            return cgi;
        }
    }

    protected static class N05900_b {
        private String name;
        private String tag;
        private boolean cfW = true;
        private String cfX;
        private List<N05899_a> players = new ArrayList<N05899_a>();

        public N05900_b(String string) {
            this.cfX = string;
        }

        public void Y(String string, String string2) {
            this.name = string;
            this.tag = string2;
        }

        public String getName() {
            return this.name;
        }

        public String getTag() {
            return this.tag;
        }

        public List<N05899_a> anh() {
            return this.players;
        }

        public void aC(List<N05899_a> list) {
            this.players = list;
        }

        public void gx(boolean bl) {
            this.cfW = bl;
        }

        public boolean bhl() {
            return this.cfW;
        }

        public String bhm() {
            return this.cfX;
        }

        public String getDisplayName() {
            return this.name == null || this.tag == null ? "" : C04641_atU.j(this.cfX, this.name, this.tag);
        }
    }

    public static class N05899_a {
        private N05904_f cfR = new N05904_f(this);
        private C02419_VI bvM;
        private String name;
        private UUID uuid;
        private N05900_b cfS;
        private boolean cfT = true;
        private String cfU;
        private String cfV;

        public N05899_a(N05900_b n05900_b, String string, UUID uUID) {
            this.cfS = n05900_b;
            this.name = string;
            this.uuid = uUID;
        }

        public void Y(String string, String string2) {
            this.cfU = string;
            this.cfV = string2;
        }

        public boolean isAlive() {
            return this.cfT;
        }

        public void gw(boolean bl) {
            this.cfT = bl;
        }

        public C02419_VI bhg() {
            if (this.bvM == null && this.uuid != null) {
                this.bvM = C05125_db.minecraft.UZ().o(this.uuid);
            }
            return this.bvM;
        }

        public void kJ(String string) {
            this.cfV = string;
        }

        public N05900_b bhh() {
            return this.cfS;
        }

        public String bhi() {
            return this.cfU;
        }

        public String bhj() {
            return this.cfV;
        }

        public String getName() {
            return this.name;
        }

        public UUID aLy() {
            return this.uuid;
        }

        public N05904_f bhk() {
            return this.cfR;
        }

        public String e(boolean bl, boolean bl2, boolean bl3) {
            String string;
            String string2 = string = bl2 ? C04641_atU.kF("7") : this.cfS.bhm();
            return bl ? (bl3 ? C04641_atU.k(string, this.name, this.cfV) : C04641_atU.j(string, this.name, this.cfV)) : string + this.name;
        }
    }

    protected static enum N05902_d {
        BED_DESTROYED,
        PLAYER_KILLED;

    }

    protected static enum N05901_c {
        NONE(255, 255, 255),
        KILL(255, 255, 255),
        DOUBLEKILL(255, 255, 0),
        TRIPLEKILL(255, 85, 85),
        QUADRAKILL(255, 85, 255),
        GOMMEMODE(85, 255, 85);

        private int red;
        private int green;
        private int blue;

        private N05901_c(int n2, int n3, int n4) {
            this.red = n2;
            this.green = n3;
            this.blue = n4;
        }

        public int getRed() {
            return this.red;
        }

        public int getGreen() {
            return this.green;
        }

        public int getBlue() {
            return this.blue;
        }
    }

    protected static class N05903_e {
        private static final List<N05903_e> cfY = new ArrayList<N05903_e>();
        private N05902_d cfZ;
        private N05899_a cga;
        private String cgb;
        private N05899_a cgc;
        private N05900_b cgd;
        private long cge;

        public N05903_e(N05902_d n05902_d, N05899_a n05899_a, N05899_a n05899_a2, String string) {
            this.cfZ = n05902_d;
            this.cga = n05899_a;
            this.cgb = string;
            this.cge = System.currentTimeMillis();
            this.cgc = n05899_a2;
        }

        public N05903_e(N05902_d n05902_d, N05899_a n05899_a, N05900_b n05900_b, String string) {
            this.cfZ = n05902_d;
            this.cga = n05899_a;
            this.cgb = string;
            this.cge = System.currentTimeMillis();
            this.cgd = n05900_b;
        }

        public N05902_d bhn() {
            return this.cfZ;
        }

        public N05899_a bho() {
            return this.cga;
        }

        public N05899_a bhp() {
            return this.cgc;
        }

        public N05900_b bhq() {
            return this.cgd;
        }

        public String bhr() {
            return this.cgb;
        }

        public long getCreated() {
            return this.cge;
        }

        public static List<N05903_e> bhs() {
            return cfY;
        }

        public static void a(N05903_e n05903_e) {
            if (cfY.size() > 3) {
                cfY.remove(0);
            }
            cfY.add(n05903_e);
        }
    }
}

