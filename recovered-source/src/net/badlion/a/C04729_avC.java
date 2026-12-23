/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.BitSet;
import java.util.concurrent.ThreadLocalRandom;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04768_avp;
import net.badlion.a.C05203_f;
import net.badlion.a.C05265_gI;
import net.badlion.clientcommon.mods.render.keystrokes.animations.C06815_e;
import net.badlion.clientcommon.util.C06920_aF;

public class C04729_avC
implements C06815_e {
    private final BitSet ciN = new BitSet(64);
    private long ciO = System.nanoTime();
    private int count = 0;

    @Override
    public void a(C04768_avp c04768_avp, float f2, C02797_aCO c02797_aCO) {
        long l = System.nanoTime();
        while (l - this.ciO > 10000000L) {
            this.bjx();
            if (this.count < 64) {
                int n = ThreadLocalRandom.current().nextInt(2) + 3;
                if (this.ciN.get(C04729_avC.ap(n, 7))) {
                    while (this.ciN.get(C04729_avC.ap(n = ThreadLocalRandom.current().nextInt(8), 7))) {
                    }
                }
                this.ciN.set(C04729_avC.ap(n, 7));
                ++this.count;
            }
            this.ciO += 10000000L;
        }
        C06920_aF.glPushMatrix();
        C05203_f c05203_f = c04768_avp.mz();
        C06920_aF.glScalef(c05203_f.getWidth() / 8.0f, c05203_f.getHeight() / 8.0f, 1.0f);
        C06920_aF.glRotatef(180.0f, 0.0f, 0.0f, 1.0f);
        C06920_aF.glTranslatef(-8.0f, -8.0f, 0.0f);
        this.H(c02797_aCO);
        C06920_aF.glPopMatrix();
    }

    private void H(C02797_aCO c02797_aCO) {
        for (int i = 0; i < 8; ++i) {
            for (int j = 0; j < 8; ++j) {
                if (!this.ciN.get(C04729_avC.ap(i, j))) continue;
                C05265_gI.a((float)i, (float)j, 1.0f, 1.0f, c02797_aCO);
            }
        }
    }

    private void bjx() {
        for (int i = 0; i < 8; ++i) {
            for (int j = 0; j < 8; ++j) {
                boolean bl;
                boolean bl2;
                boolean bl3 = this.ciN.get(C04729_avC.ap(i, j));
                if (!bl3) continue;
                boolean bl4 = bl2 = j == 0;
                if (bl2) continue;
                boolean bl5 = this.ciN.get(C04729_avC.ap(i, j - 1));
                if (!bl5) {
                    this.ciN.set(C04729_avC.ap(i, j - 1));
                    this.ciN.clear(C04729_avC.ap(i, j));
                    continue;
                }
                if (i > 0 && !(bl = this.ciN.get(C04729_avC.ap(i - 1, j - 1)))) {
                    this.ciN.set(C04729_avC.ap(i - 1, j - 1));
                    this.ciN.clear(C04729_avC.ap(i, j));
                    continue;
                }
                if (i >= 7 || (bl = this.ciN.get(C04729_avC.ap(i + 1, j - 1)))) continue;
                this.ciN.set(C04729_avC.ap(i + 1, j - 1));
                this.ciN.clear(C04729_avC.ap(i, j));
            }
        }
    }

    private static int ap(int n, int n2) {
        return n2 * 8 + n;
    }
}

