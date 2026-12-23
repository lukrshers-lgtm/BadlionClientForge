/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.Objects;
import net.badlion.a.C01837_KJ;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02437_Va;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04049_aiL;
import net.badlion.a.C04051_aiN;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04389_aoh;
import net.badlion.a.C04392_aok;
import net.badlion.a.C04393_aol;
import net.badlion.a.C04569_asB;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05234_fe;
import net.badlion.a.C05265_gI;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C04388_aog
extends C04054_aiQ {
    private final transient C01837_KJ bDu = new C01837_KJ().l(3.0);
    private transient C04393_aol bDv;
    private transient N05577_a bDw;
    @C04051_aiN
    @C02746_aBQ
    private MutableBoolean enabled = new MutableBoolean(true);

    private boolean aQZ() {
        return "Quad Link Legacy - Wizardman".equals(C04569_asB.bbc().orElse(null));
    }

    @Override
    public C02584_YO<?, ?> B(Runnable runnable) {
        return new C02657_Zi(C01883_LC.b("Rift Wizardman 4 In A Row Solver", new Object[0]), this.enabled);
    }

    @C04049_aiL(aDU=5)
    private void aRa() {
        if (!this.aQZ()) {
            this.bDw = null;
            this.bDv = null;
            return;
        }
        C04393_aol c04393_aol = this.aRb();
        if (c04393_aol.equals(this.bDv) || this.bDv != null && this.bDv.aRk() > c04393_aol.aRk()) {
            return;
        }
        this.bDv = c04393_aol;
        this.bDw = null;
        if (this.bDv.aRk() % 2 == 0) {
            return;
        }
        C05125_db.jp.l(() -> {
            C04392_aok c04392_aok = new C04392_aok();
            int n = c04392_aok.b(c04393_aol);
            int n2 = c04392_aok.d(c04393_aol);
            C05125_db.jp.m(() -> {
                if (Objects.equals(this.bDv, c04393_aol)) {
                    this.bDw = new N05577_a(n2, n, c04393_aol.aRk(), null);
                }
            });
        });
    }

    private C04393_aol aRb() {
        C04393_aol c04393_aol = new C04393_aol();
        C02437_Va c02437_Va = C04569_asB.bbb().orElse(null);
        C02444_Vh c02444_Vh = c02437_Va.cJ(18);
        if (c02444_Vh.isEmpty()) {
            return c04393_aol;
        }
        String string = C02489_WZ.getTextWithoutFormattingCodes(c02444_Vh.getDisplayName()).split(":")[0].split(" ")[0];
        for (int i = 0; i < 6; ++i) {
            for (int j = 0; j < 7; ++j) {
                C02444_Vh c02444_Vh2 = c02437_Va.cJ(j + 46 - 9 * i);
                if (c02444_Vh2.isEmpty() || c02444_Vh2.kC().aaC().orElse(null) == C02449_Vm.ITEM_FRAME || c02444_Vh2.kC().aaC().orElse(null) == C02449_Vm.PAINTING) continue;
                String string2 = C02489_WZ.getTextWithoutFormattingCodes(c02444_Vh2.getDisplayName()).split(" ")[0];
                if (string.equals(string2)) {
                    c04393_aol.gh(j);
                    c04393_aol.aRi();
                    continue;
                }
                c04393_aol.aRi();
                c04393_aol.gh(j);
            }
        }
        c04393_aol.aRi();
        return c04393_aol;
    }

    @C04045_aiH
    private void c(C05234_fe c05234_fe) {
        if (!this.aQZ()) {
            return;
        }
        if (this.bDv == null) {
            return;
        }
        if (this.bDv.aRk() % 2 == 0) {
            this.bDu.cL("Wizardman's move!");
        } else if (this.bDw == null) {
            this.bDu.cL("Loading best move...");
        } else {
            this.bDu.cL(this.bDw.getString());
        }
        this.bDu.clearCache();
        this.bDu.r((float)C05125_db.minecraft.UK() / 2.0f - this.bDu.getWidth() / 2.0f, (float)C05125_db.minecraft.UL() - this.bDu.getHeight() - 30.0f, -1.0f, -1.0f);
    }

    @Override
    public boolean isEnabled() {
        if (!super.isEnabled() || C04617_asx.getCurrentLocation() != C04617_asx.WIZARDMAN_BUREAU || this.enabled.isFalse()) {
            return false;
        }
        if (!this.aQZ()) {
            this.bDw = null;
            this.bDv = null;
            return false;
        }
        return true;
    }

    public void a(int n, float f2, float f3, C02444_Vh c02444_Vh) {
        if (!this.isEnabled() || this.bDw == null) {
            return;
        }
        int n2 = n % 9;
        int n3 = n / 9;
        if (n2 == this.bDw.aRd() + 1 && n3 <= 6) {
            C05265_gI.c(f2, f3, 16.0f, 16.0f, 0.0f, 0.0f, 0.0f, 0.0f, C02797_aCO.bAL);
        }
    }

    private static class N05577_a {
        private final int bDx;
        private final int bDy;
        private final int bDz;

        private N05577_a(int n, int n2, int n3) {
            this.bDx = n;
            this.bDy = n2;
            this.bDz = n3;
        }

        public int aRc() {
            return this.bDx;
        }

        public int aRd() {
            return this.bDy;
        }

        public String getString() {
            if (this.bDx == 0) {
                return "Draw (if no blunder)";
            }
            int n = 22 - Math.abs(this.bDx) - this.bDz / 2;
            if (this.bDx > 0) {
                return "Player win in " + n + " moves!";
            }
            return "Wizardman win in " + n + " moves!";
        }

        /* synthetic */ N05577_a(int n, int n2, int n3, C04389_aoh c04389_aoh) {
            this(n, n2, n3);
        }
    }
}

