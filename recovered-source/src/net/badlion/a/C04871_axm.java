/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04238_alp;
import net.badlion.a.C04867_axi;
import net.badlion.a.C05125_db;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.util.C06988_bU;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C04871_axm
extends C04867_axi {
    @C02746_aBQ
    private final C02797_aCO rtaColor = new C02797_aCO(-11011336);
    @C02746_aBQ
    private final C02797_aCO igtColor = new C02797_aCO(-382);
    @C02746_aBQ
    private final MutableBoolean prefixes = new MutableBoolean(true);
    private final transient C06988_bU clF = new C06988_bU(4);
    private transient long mC = -1L;
    private transient long time;

    public C04871_axm() {
        super("Timer", C05521_l.TOP_RIGHT, 1910, 10, 149, 43);
    }

    @Override
    protected void a(C04238_alp<?> c04238_alp) {
        c04238_alp.b(new C02659_Zk(C01883_LC.b("Real Time Text", new Object[0]), this.rtaColor).eA(true), new C02659_Zk(C01883_LC.b("In-Game Time Text", new Object[0]), this.igtColor).eA(true), new C02657_Zi(C01883_LC.b("Show Prefixes", new Object[0]), this.prefixes));
    }

    @Override
    public void reset() {
        super.reset();
        this.rtaColor.setColor(-11011336);
        this.igtColor.setColor(-382);
        this.prefixes.setTrue();
    }

    @Override
    protected void eF(boolean bl) {
        if (this.blg().isRunning()) {
            if (!C05125_db.minecraft.Vt() && C05125_db.minecraft.kA() != null && C05125_db.minecraft.UQ() != null) {
                if (this.mC == -1L) {
                    this.mC = System.currentTimeMillis();
                } else {
                    long l = System.currentTimeMillis();
                    this.time += l - this.mC;
                    this.mC = l;
                }
            } else {
                this.mC = -1L;
            }
        }
        int n = 2;
        int n2 = 2;
        long l = this.blm();
        long l2 = this.bln();
        if (!this.blg().isRunning() && this.blg().bld() == -1L) {
            l2 = -1L;
            l = -1L;
        }
        if (this.rtaColor.isEnabled()) {
            if (this.prefixes.isTrue()) {
                this.a(this.clF.iC(0), (float)n, (float)n2, "RTA:", this.rtaColor);
                n += 24;
            }
            this.a(this.clF.iC(1), (float)n, (float)n2, this.formatTime(l), this.rtaColor);
            n = 2;
            n2 += 10;
        }
        if (this.igtColor.isEnabled()) {
            if (this.prefixes.isTrue()) {
                this.a(this.clF.iC(2), (float)n, (float)n2, "IGT:", this.igtColor);
                n += 24;
            }
            this.a(this.clF.iC(3), (float)n, (float)n2, this.formatTime(l2), this.igtColor);
            n2 += 10;
        }
        this.clD = this.prefixes.isTrue() ? 149 : 100;
        this.clE = n2 * 2;
    }

    public void bll() {
        this.mC = -1L;
        this.time = 0L;
    }

    public String formatTime(long l) {
        if (l == -1L) {
            return "xx:xx.xxx";
        }
        long l2 = l / 60000L % 60L;
        long l3 = l / 1000L % 60L;
        long l4 = l % 1000L;
        return String.format("%02d:%02d.%03d", l2, l3, l4);
    }

    public long blm() {
        if (this.blg().bld() != -1L) {
            return this.blg().bld();
        }
        return System.currentTimeMillis() - this.blg().blc();
    }

    public long bln() {
        return this.time;
    }
}

