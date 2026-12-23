/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01739_IR;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05270_gN;
import net.badlion.a.C06264_zA;
import net.badlion.clientcommon.util.C07028_cc;

public class C01535_EZ
extends C06264_zA {
    private final C05270_gN texture;

    public C01535_EZ(C05270_gN c05270_gN, C02797_aCO c02797_aCO, C02797_aCO c02797_aCO2, C02797_aCO c02797_aCO3, C02797_aCO c02797_aCO4) {
        super(c02797_aCO, c02797_aCO2, c02797_aCO3, c02797_aCO4);
        this.texture = c05270_gN;
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        C02797_aCO c02797_aCO = new C02797_aCO(0x40FFFFFF);
        float f2 = this.width;
        float f3 = 300.0f;
        float f4 = 285.0f;
        float f5 = f4 / f3;
        float f6 = f2 * f5;
        C07028_cc.V((int)this.x, (int)this.y, (int)this.width, (int)this.height);
        C05265_gI.a(this.width / 2.0f - f2 / 2.0f, 0.0f, f2, f6, 0.0f, 0.0f, 0.0f, 0.0f, c02797_aCO, c02797_aCO, c02797_aCO, c02797_aCO, true, false, null, this.texture.nz(), 0.0f, 0.0f, 1.0f, 1.0f);
        C07028_cc.bCZ();
        super.a(c01739_IR);
    }
}

