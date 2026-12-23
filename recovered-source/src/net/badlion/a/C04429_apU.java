/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C01831_KD;
import net.badlion.a.C01832_KE;
import net.badlion.a.C01833_KF;
import net.badlion.a.C01834_KG;
import net.badlion.a.C01836_KI;
import net.badlion.a.C01837_KJ;
import net.badlion.a.C01878_Ky;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04049_aiL;
import net.badlion.a.C04051_aiN;
import net.badlion.a.C04053_aiP;
import net.badlion.a.C04055_aiR;
import net.badlion.a.C04170_aka;
import net.badlion.a.C04171_akb;
import net.badlion.a.C04428_apT;
import net.badlion.a.C04430_apV;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05097_d;
import net.badlion.a.C05125_db;
import net.badlion.a.C05203_f;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.util.C07045_ct;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C04429_apU
extends C04055_aiR {
    private final transient C01878_Ky apf = new C01831_KD(new C01832_KE(new C01836_KI(new C01834_KG(C01834_KG.N02625_a.CENTER).b(new C01833_KF().cJ("EPOCH_CAKE_RED").cV(true).j(1.5)).b(new C01837_KJ().r(() -> " " + this.bMO).t(() -> this.bMP))).bx(4.0f)).h(this::aVE));
    private transient String bMO = "";
    private transient C02489_WZ bMP = C02489_WZ.AQUA;
    private final transient Map<String, Map<C04428_apT, Long>> bMQ = new C04430_apV(this);
    @C02746_aBQ
    @C04051_aiN
    private MutableBoolean enabled = new MutableBoolean(false);
    @C04045_aiH
    private final transient C04170_aka.N05315_a bMR = new C04170_aka.N05315_a().aHX().b(Pattern.compile("(?:Big )?Yum! You (?:gain|refresh) \\+\\d+. (.+) for 48 hours!")).a((C04171_akb c04171_akb, Matcher matcher) -> {
        String string = matcher.group(1);
        C04428_apT.fromName(string).ifPresent(c04428_apT -> this.aVD().put((C04428_apT)((Object)((Object)c04428_apT)), System.currentTimeMillis() + 172800000L));
    });

    public C04429_apU() {
        super("CenturyCakeTimer", C04053_aiP.HUD_OTHER);
    }

    @Override
    public C02584_YO<?, ?> B(Runnable runnable) {
        return new C02657_Zi(C01883_LC.b("Century Cake Timer", new Object[0]), this.enabled);
    }

    private Map<C04428_apT, Long> aVD() {
        return this.bMQ.computeIfAbsent(C04617_asx.getProfileName(), string -> new HashMap());
    }

    private long a(C04428_apT c04428_apT) {
        return Math.max(0L, this.aVD().getOrDefault((Object)c04428_apT, 0L) - System.currentTimeMillis() / 1000L * 1000L);
    }

    @C04045_aiH
    private void a(C05206_fC c05206_fC) {
        this.e(this.apf);
    }

    private String aVE() {
        int n = 0;
        for (C04428_apT c04428_apT : C04428_apT.values()) {
            int n2 = C05125_db.minecraft.UP().cq(c04428_apT.getStat());
            if (n2 <= n) continue;
            n = n2;
        }
        StringBuilder stringBuilder = new StringBuilder();
        int n3 = 1;
        for (C04428_apT c04428_apT : C04428_apT.values()) {
            if (n3 == 0) {
                stringBuilder.append("\n");
            }
            n3 = 0;
            stringBuilder.append((Object)c04428_apT.getColor());
            stringBuilder.append(c04428_apT.getStat());
            stringBuilder.append((Object)C02489_WZ.GRAY);
            stringBuilder.append(": ");
            int n4 = C05125_db.minecraft.UP().cq(c04428_apT.getStat());
            this.a(n - n4, stringBuilder);
            long l = this.a(c04428_apT);
            stringBuilder.append((Object)this.ag(l));
            stringBuilder.append(this.af(l));
        }
        return stringBuilder.toString();
    }

    private void a(int n, StringBuilder stringBuilder) {
        int n2;
        int n3 = C05125_db.minecraft.UP().cq(" ");
        int n4 = n / n3;
        int n5 = n % n3;
        stringBuilder.append((Object)C02489_WZ.BOLD);
        for (n2 = 0; n2 < n5; ++n2) {
            stringBuilder.append(' ');
        }
        stringBuilder.append((Object)C02489_WZ.RESET);
        for (n2 = 0; n2 < n4 - n5; ++n2) {
            stringBuilder.append(' ');
        }
    }

    @C04049_aiL(aDU=20)
    private void aVF() {
        long l = 172800000L;
        for (C04428_apT c04428_apT : C04428_apT.values()) {
            long l2 = this.a(c04428_apT);
            if (l2 >= l) continue;
            l = l2;
        }
        this.bMP = this.ag(l);
        this.bMO = this.af(l);
    }

    private String af(long l) {
        if (l <= 0L) {
            return C01883_LC.b("Expired!", new Object[0]);
        }
        return C07045_ct.formatTime(l);
    }

    private C02489_WZ ag(long l) {
        if (l <= 0L) {
            return C02489_WZ.RED;
        }
        if (l <= 3600000L) {
            return C02489_WZ.YELLOW;
        }
        return C02489_WZ.GREEN;
    }

    @Override
    protected C05203_f aDY() {
        return new C05097_d(C05521_l.TOP_RIGHT, 0.9953125f, 0.56666666f, 2.0f);
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Century Cake Timer", new Object[0]);
    }

    @Override
    public void disable() {
        this.enabled.setFalse();
    }

    @Override
    public boolean isEnabled() {
        return super.isEnabled() && this.enabled.isTrue();
    }
}

