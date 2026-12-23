/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02506_Wq;
import net.badlion.a.C05125_db;
import net.badlion.a.C05265_gI;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C06920_aF;

public class C01653_Gl
extends C06310_zu<C01653_Gl> {
    private final C01730_II XN;
    private int version;
    private long ahL;
    private boolean XL = false;
    private long tL = System.nanoTime();
    private int index = 1;
    private boolean ahM = true;

    public C01653_Gl(long l) {
        this.ahL = l;
        this.XN = (C01730_II)new C01730_II(this.getText(), new String[0]).a(C01731_IJ.N02504_a.DOWN);
        this.y(this.XN);
        this.a(new C01856_Kc[]{C01856_Kc.RENDER});
    }

    public boolean a(long l, int n) {
        this.version = n;
        boolean bl = this.XL = n != C05125_db.minecraft.getProtocolVersion();
        if (this.AQ() && l != this.ahL) {
            this.ahL = l;
            this.XN.cA(this.getText());
            this.XN.Bl();
        }
        return false;
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        int n;
        float f2;
        int n2 = 0;
        if (this.ahL == -2L) {
            long l = System.nanoTime();
            f2 = (float)(l - this.tL) / 1000000.0f;
            if (f2 > 125.0f) {
                this.tL = l;
                if (this.ahM) {
                    ++this.index;
                    if (this.index == 4) {
                        this.ahM = false;
                    }
                } else {
                    --this.index;
                    if (this.index == 1) {
                        this.ahM = true;
                    }
                }
            }
            n2 = 1;
            n = this.index;
        } else {
            n = this.ahL < 0L || this.XL ? 5 : (this.ahL < 150L ? 0 : (this.ahL < 300L ? 1 : (this.ahL < 600L ? 2 : (this.ahL < 1000L ? 3 : 4))));
        }
        C05125_db.iW.adU();
        C05125_db.iW.aea();
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        float f3 = this.width / 10.0f;
        C06920_aF.glPushMatrix();
        C06920_aF.glScaled(f3, f3, 1.0);
        float f4 = n2 * 10;
        f2 = 176 + n * 8;
        float f5 = 256.0f;
        float f6 = 256.0f;
        C02474_WK c02474_WK = C05125_db.iY.afq();
        if (C05125_db.getInstance().fr().is1_20_2AndUp()) {
            C02506_Wq c02506_Wq = C05125_db.iY.dm(n);
            c02474_WK = c02506_Wq.afD();
            f4 = c02506_Wq.x();
            f2 = c02506_Wq.y();
            f5 = c02506_Wq.afG();
            f6 = c02506_Wq.afH();
        }
        C05125_db.minecraft.UN().q(c02474_WK);
        C05265_gI.a(this.x / f3, this.y / f3, f4, f2, 10.0f, 8.0f, f5, f6);
        C06920_aF.glPopMatrix();
    }

    private String getText() {
        int n = C05125_db.minecraft.getProtocolVersion();
        String string = this.ahL == -2L ? C01883_LC.b("Pinging...", new Object[0]) : (this.version == n ? (this.ahL == -1L ? C01883_LC.b("No connection", new Object[0]) : C01883_LC.b("{0} ms", this.ahL)) : (n > this.version ? C01883_LC.b("Server out of date!", new Object[0]) : C01883_LC.b("Client out of date!", new Object[0])));
        return string;
    }
}

