/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02379_UV;
import net.badlion.a.C02381_UX;
import net.badlion.a.C02419_VI;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C03115_aIO;
import net.badlion.a.C03116_aIP;
import net.badlion.a.C04145_akB;
import net.badlion.a.C04165_akV;
import net.badlion.a.C04166_akW;
import net.badlion.a.C04200_alD;
import net.badlion.a.C04201_alE;
import net.badlion.a.C04205_alI;
import net.badlion.a.C04228_alf;
import net.badlion.a.C04229_alg;
import net.badlion.a.C04231_ali;
import net.badlion.a.C04233_alk;
import net.badlion.a.C04243_alu;
import net.badlion.a.C04246_alx;
import net.badlion.a.C04277_amb;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C06993_bZ;
import net.badlion.clientcommon.util.C07064_p;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;

public class C04199_alC
implements C04165_akV {
    private static final Logger LOGGER = LogManager.getLogger(C04199_alC.class);
    private final C04246_alx btH;
    private C02419_VI bvM;
    private final C04277_amb bvN;
    private final C07064_p bvO;
    private C04277_amb bvP = null;
    private long bvQ;
    private int deaths;
    private int bvR;
    private int bvS;
    private int bvT;
    private int bvU;
    private int bvV;
    private final ArrayList<C04201_alE> bvW;
    private C04145_akB btk;
    private int bvX = -1;
    private UUID uuid;
    private String username;
    private boolean bvY;
    private boolean bvZ;
    private C02374_UQ ri;
    private C04205_alI bwa;
    private long bwb;
    private long bwc = 0L;
    private final ArrayList<N05349_a> bwd = new ArrayList(600);
    private C02474_WK bwe;

    public C04199_alC(C02419_VI c02419_VI, C04246_alx c04246_alx) {
        this.btH = c04246_alx;
        this.bvM = c02419_VI;
        this.bvN = new C04277_amb(100000.0, 100000.0, c04246_alx);
        this.bvO = new C07064_p(0.0, C07064_p.N08660_a.LINEAR);
        this.bvQ = 0L;
        this.deaths = 0;
        this.bvS = -1;
        this.bvT = 1;
        this.bvU = 0;
        this.bvV = 0;
        this.bvW = new ArrayList();
        this.btk = null;
        this.uuid = null;
        this.username = null;
        this.bvY = false;
        this.bvZ = false;
        this.ri = null;
        this.bwa = null;
        this.bwb = System.currentTimeMillis();
    }

    public void tick() {
        this.aLi();
        C04205_alI c04205_alI = this.aLk();
        if (c04205_alI != this.bwa) {
            this.bwb = System.currentTimeMillis();
            if (c04205_alI != null) {
                c04205_alI.d(this);
            }
        }
        this.bwa = c04205_alI;
        int n = (int)((double)System.currentTimeMillis() - this.btH.aLc()) / 100;
        N05349_a n05349_a = new N05349_a(this.getYaw(), this.aLm().aMb(), this.ri == null ? 0.0 : this.ri.lP(), this.aLm().aMc(), null);
        while (this.bwd.size() < n) {
            this.bwd.add(n05349_a);
        }
    }

    private void aLi() {
        if (C05125_db.minecraft.kA() != null) {
            this.ri = this.lb() ? C05125_db.minecraft.UQ() : C05125_db.minecraft.kA().eU(this.username);
        }
        if (this.ri == null) {
            return;
        }
        this.bwe = this.ri.WA();
        if (this.uuid == null) {
            this.uuid = this.ri.WM();
        }
        this.bvZ = this.ri.a(C02379_UV.HAT);
        this.a(this.ri.WK() + 180.0f, 50L);
        this.bvN.b(this.ri.lO(), 50L);
        this.bvN.c(this.ri.lQ(), 50L);
        this.bvQ = System.currentTimeMillis();
    }

    public void fr(boolean bl) {
        if (this.uuid == null) {
            return;
        }
        C05125_db.jp.l(() -> {
            try {
                String string = C05125_db.iR.toJson((Object)new C03115_aIO(this.uuid));
                LOGGER.info("Checking bettermap secrets request: '" + string + "'");
                String string2 = C05125_db.getInstance().getWrapper().getHypixelData(string);
                LOGGER.info("Checking bettermap secrets response: '" + string2 + "'");
                C03116_aIP c03116_aIP = (C03116_aIP)C05125_db.iR.fromJson(string2, C03116_aIP.class);
                if (!c03116_aIP.success) {
                    LOGGER.warn("Error loading bettermap secrets data");
                }
                int n = c03116_aIP.data.totalSecrets;
                if (bl) {
                    this.bvS = n;
                    this.bvT = n;
                    return;
                }
                if (this.bvS == -1) {
                    this.bvS = n;
                }
                this.bvT = n;
            }
            catch (Exception exception) {
                // empty catch block
            }
        });
    }

    public int aLj() {
        return this.bvT - this.bvS;
    }

    public void a(double d2, long l) {
        double d3 = this.bvO.getValue();
        double d4 = d2 - d3;
        if (d4 > 180.0) {
            this.bvO.d(d3 + 360.0, 0L);
        }
        if (d4 < -180.0) {
            this.bvO.d(d3 - 360.0, 0L);
        }
        this.bvO.d(d2, l);
    }

    private C04205_alI aLk() {
        return this.btH.br(this.bvN.aMd(), this.bvN.aMe());
    }

    public C04205_alI aLl() {
        return this.bwa;
    }

    public C04277_amb aLm() {
        return this.bvN;
    }

    public C04277_amb aLn() {
        if (this.bvP != null) {
            return this.bvP;
        }
        return this.bvN;
    }

    public void h(String string, String string2, String string3) {
        if (this.username == null || !this.username.equals(string)) {
            this.ri = null;
        }
        this.username = string;
        if (string2 == null || string2.equals("EMPTY")) {
            return;
        }
        this.bvY = string2.equals("DEAD");
        this.btk = C04145_akB.fromDisplayName(string2);
        if (string3 != null) {
            this.bvX = C06993_bZ.mF(string3);
        }
    }

    public boolean isDead() {
        return this.bvY;
    }

    public void a(C04233_alk c04233_alk, double d2, double d3, C04166_akW c04166_akW, boolean bl) {
        this.a(c04233_alk, d2, d3, c04166_akW, bl, false);
    }

    public void a(C04233_alk c04233_alk, double d2, double d3, C04166_akW c04166_akW, boolean bl, boolean bl2) {
        if (this.bvY || c04233_alk.showHeads.getValue() == C04243_alu.OFF) {
            return;
        }
        double d4 = c04233_alk.headScale.getValue();
        double d5 = c04233_alk.headBorderThickness.getValue();
        if (c04233_alk.showHeads.getValue() == C04243_alu.ICONS || c04233_alk.showHeads.getValue() == C04243_alu.SELF_ICON && this.lb()) {
            if (this.lb()) {
                C05125_db.iW.q(0.0f, 1.0f, 0.0f);
            }
            c04166_akW.a(C04231_ali.VANILLA_MAP_PLAYER, d2, d3, d4 * 5.0 / 2.0, d4 * 7.0 / 2.0, (double)this.getYaw());
            C05125_db.iW.q(1.0f, 1.0f, 1.0f);
        } else {
            C05125_db.iW.aet();
            C05125_db.iW.z(d2 * c04166_akW.btZ, d3 * c04166_akW.btZ, 0.0);
            C05125_db.iW.A(this.aLq(), 0.0f, 0.0f, 1.0f);
            C05125_db.iW.z(-d2 * c04166_akW.btZ, -d3 * c04166_akW.btZ, 0.0);
            C04228_alf.aKv();
            c04166_akW.b(d2 - d4 - d5, d3 - d4 - d5, d4 * 2.0 + d5 * 2.0, d4 * 2.0 + d5 * 2.0, c04233_alk.b(this));
            C04228_alf.aKw();
            C05125_db.iW.adU();
            C05125_db.iW.aea();
            C05125_db.iW.n(770, 771, 1, 0);
            C05125_db.minecraft.UN().q(this.aLo());
            c04166_akW.a(d2 - d4, d3 - d4, 8.0f, 8.0f, 8, 8, d4 * 2.0, d4 * 2.0, 64.0f, 64.0f);
            if (this.bvZ) {
                c04166_akW.a(d2 - d4, d3 - d4, 40.0f, 8.0f, 8, 8, d4 * 2.0, d4 * 2.0, 64.0f, 64.0f);
            }
            C05125_db.iW.adT();
            C05125_db.iW.aeb();
            C05125_db.iW.aeu();
        }
        if (bl && c04233_alk.aKC()) {
            GL11.glDisable((int)3089);
            C05125_db.iW.aet();
            C05125_db.iW.z(d2 * c04166_akW.btZ, d3 * c04166_akW.btZ, 0.0);
            if (c04233_alk.spinnyMap.isTrue() && this.btH.aKW() != null) {
                C05125_db.iW.A(this.btH.aKW().aLq(), 0.0f, 0.0f, 1.0f);
            }
            c04166_akW.a((bl2 ? C02489_WZ.RED : "") + this.fs(true), 0.0, d4 * 1.5 + d5 * 1.5, 0.5, C04229_alg.N05380_a.BORDER);
            C05125_db.iW.aeu();
            GL11.glEnable((int)3089);
        }
    }

    public void g(double d2, double d3, double d4, double d5) {
        C05125_db.minecraft.UN().q(this.aLo());
        C05125_db.iY.drawScaledCustomSizeModalRect(d2, d3, 8.0f, 8.0f, 8.0, 8.0, d4, d5, 64.0f, 64.0f);
        if (this.bvZ) {
            C05125_db.iY.drawScaledCustomSizeModalRect(d2, d3, 40.0f, 8.0f, 8.0, 8.0, d4, d5, 64.0f, 64.0f);
        }
    }

    private C02474_WK aLo() {
        if (this.bwe != null) {
            return this.bwe;
        }
        return this.bvM.ada();
    }

    public double aLp() {
        if (this.bwc != 0L) {
            int n = (int)((double)this.bwc - this.btH.aLc()) / 100;
            double d2 = ((double)this.bwc - this.btH.aLc()) % 100.0 / 100.0;
            if (this.bwd.size() <= n) {
                return 0.0;
            }
            if (this.bwd.size() == n + 1) {
                return this.bwd.get((int)n).y;
            }
            return this.bwd.get((int)n).y * (1.0 - d2) + this.bwd.get((int)(n + 1)).y * d2;
        }
        if (this.ri != null) {
            return this.ri.lP();
        }
        return 0.0;
    }

    public float aLq() {
        if (this.bwc != 0L) {
            int n = (int)((double)this.bwc - this.btH.aLc()) / 100;
            double d2 = ((double)this.bwc - this.btH.aLc()) % 100.0 / 100.0;
            if (this.bwd.size() <= n) {
                return 0.0f;
            }
            if (this.bwd.size() == n + 1) {
                return (float)this.bwd.get((int)n).yaw;
            }
            return (float)(this.bwd.get((int)n).yaw * (1.0 - d2) + this.bwd.get((int)(n + 1)).yaw * d2);
        }
        return this.getYaw();
    }

    private float getYaw() {
        if (this.ri != null) {
            return this.ri.WK() + 180.0f;
        }
        return (float)this.bvO.getValue();
    }

    public long aLr() {
        return this.bvQ;
    }

    public void c(C02419_VI c02419_VI) {
        this.bvM = c02419_VI;
    }

    @Override
    public List<String> aKm() {
        ArrayList<String> arrayList = new ArrayList<String>();
        arrayList.add(this.fs(true));
        arrayList.add((Object)((Object)C02489_WZ.GRAY) + "Class: " + (this.btk == null ? "???" : (Object)((Object)this.btk) + (this.bvX == -1 ? "" : " " + this.bvX)));
        arrayList.add((Object)((Object)C02489_WZ.GRAY) + "Secrets: " + String.format("%,.0f", Float.valueOf(this.bvT)));
        return arrayList;
    }

    public double aLs() {
        double d2 = 10.0;
        return d2 * d2 / 4.0;
    }

    public boolean aLt() {
        return System.currentTimeMillis() - this.bwb < 2000L;
    }

    public C04145_akB aJE() {
        return this.btk;
    }

    public int aLu() {
        return this.bvX;
    }

    public int aLv() {
        return this.bvR;
    }

    public void fy(int n) {
        this.bvR = n;
    }

    public boolean lb() {
        return this.btH.aKW() == this;
    }

    public String fs(boolean bl) {
        if (bl && this.lb()) {
            return C05125_db.minecraft.UQ().getName();
        }
        return this.username;
    }

    public void M(long l) {
        this.bwc = l;
        if (l != 0L) {
            double d2 = 0.0;
            double d3 = 0.0;
            int n = (int)((double)l - this.btH.aLc()) / 100;
            double d4 = ((double)l - this.btH.aLc()) % 100.0 / 100.0;
            if (this.bwd.size() == n + 1) {
                N05349_a n05349_a = this.bwd.get(n);
                d2 = n05349_a.x;
                d3 = n05349_a.z;
            } else if (this.bwd.size() > n + 1) {
                N05349_a n05349_a = this.bwd.get(n);
                N05349_a n05349_a2 = this.bwd.get(n + 1);
                d2 = n05349_a.x * (1.0 - d4) + n05349_a2.x * d4;
                d3 = n05349_a.z * (1.0 - d4) + n05349_a2.z * d4;
            }
            if (this.bvP == null) {
                this.bvP = new C04277_amb(d2, d3, this.btH);
            } else {
                this.bvP.b(d2, 50L);
                this.bvP.c(d3, 50L);
            }
        } else {
            this.bvP = null;
        }
    }

    public void a(C04201_alE c04201_alE) {
        this.bvW.add(c04201_alE);
        ++this.bvV;
        if (c04201_alE.aLA()) {
            ++this.bvU;
        }
    }

    public C02555_Xm aLw() {
        StringBuilder stringBuilder = new StringBuilder((Object)((Object)C02489_WZ.AQUA) + "[BLC] " + (Object)((Object)C02489_WZ.DARK_GREEN) + this.fs(true));
        stringBuilder.append((Object)C02489_WZ.GRAY).append(" cleared ");
        stringBuilder.append((Object)C02489_WZ.GOLD).append(this.bvU).append("-").append(this.bvV).append((Object)C02489_WZ.GRAY).append(" rooms | ");
        stringBuilder.append((Object)C02489_WZ.GOLD).append(this.aLj()).append((Object)C02489_WZ.GRAY).append(" secrets");
        if (this.deaths > 0) {
            stringBuilder.append(" | ");
            stringBuilder.append((Object)C02489_WZ.RED).append(this.deaths).append((Object)C02489_WZ.GRAY).append(" death");
            if (this.deaths > 1) {
                stringBuilder.append("s");
            }
        }
        C02555_Xm c02555_Xm = C06942_ab.a(stringBuilder.toString(), C02489_WZ.GRAY);
        StringBuilder stringBuilder2 = new StringBuilder();
        boolean bl = true;
        for (C04201_alE c04201_alE : this.bvW) {
            if (!bl) {
                stringBuilder2.append("\n");
            }
            stringBuilder2.append(c04201_alE.c(this));
            bl = false;
        }
        c02555_Xm.c(c02555_Xm.ajx().c(C02381_UX.N03248_a.SHOW_TEXT, C06942_ab.mp(stringBuilder2.toString())));
        return c02555_Xm;
    }

    public void aLx() {
        ++this.deaths;
        this.bvY = true;
    }

    public UUID aLy() {
        return this.uuid;
    }

    public void h(double d2, double d3, double d4, double d5) {
        this.a(d5, 500L);
        this.bvN.b(d2, 500L);
        this.bvN.c(d4, 500L);
    }

    public Optional<C02374_UQ> aLz() {
        if (this.ri == null || this.ri.isDead()) {
            return Optional.empty();
        }
        return Optional.of(this.ri);
    }

    private static class N05349_a {
        final double yaw;
        final double x;
        final double y;
        final double z;

        private N05349_a(double d2, double d3, double d4, double d5) {
            this.yaw = d2;
            this.x = d3;
            this.y = d4;
            this.z = d5;
        }

        /* synthetic */ N05349_a(double d2, double d3, double d4, double d5, C04200_alD c04200_alD) {
            this(d2, d3, d4, d5);
        }
    }
}

