/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02502_Wm;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03563_aQm;
import net.badlion.clientcommon.util.C06930_aP;
import net.minecraft.client.gui.Gui;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C03485_aPN
extends C02502_Wm {
    private C03563_aQm cVV;

    @Override
    public C02474_WK afq() {
        if (this.cVV == null) {
            this.cVV = new C03563_aQm(Gui.icons);
        }
        return this.cVV;
    }

    @Override
    public void a(int n, int n2, int n3, int n4, int n5, int n6, int n7, boolean bl, boolean bl2) {
        C06930_aP.a(n, n2, (float)n3, (float)n4, (float)n5, (float)n6, (float)n7, bl, bl2);
    }

    @Override
    public void a(int n, int n2, int n3, int n4, int n5, int n6, int n7, MutableBoolean mutableBoolean) {
        C06930_aP.a(n, n2, (float)n3, (float)n4, (float)n5, (float)n6, (float)n7, mutableBoolean);
    }

    @Override
    public void a(int n, int n2, int n3, int n4, int n5, int n6, int n7, boolean bl, boolean bl2, List<String> list) {
        C06930_aP.a(n, n2, n3, n4, n5, n6, n7, bl, bl2, list);
    }

    @Override
    public void a(int n, int n2, int n3, int n4, int n5, int n6, int n7, MutableBoolean mutableBoolean, List<String> list) {
        C06930_aP.a(n, n2, (float)n3, (float)n4, (float)n5, (float)n6, (float)n7, mutableBoolean, list);
    }

    @Override
    public void b(int n, int n2, float f2, float f3, int n3, int n4, float f4, float f5) {
        Gui.drawModalRectWithCustomSizedTexture(n, n2, f2, f3, n3, n4, f4, f5);
    }

    @Override
    public void f(int n, int n2, int n3, int n4, int n5) {
        Gui.drawRect(n, n2, n3, n4, n5);
    }

    @Override
    public void a(int n, int n2, int n3, int n4, C02797_aCO c02797_aCO) {
        if (!c02797_aCO.isEnabled()) {
            return;
        }
        if (c02797_aCO.bqV() == C02797_aCO.N03726_a.CHROMA || c02797_aCO.bqV() == C02797_aCO.N03726_a.GRADIENT) {
            Gui.drawChromaRect(n, n2, n3, n4, c02797_aCO);
        } else {
            this.f(n, n2, n3, n4, c02797_aCO.brd());
        }
    }

    @Override
    public void b(int n, int n2, float f2, float f3, int n3, int n4, int n5, int n6, float f4, float f5) {
        Gui.drawScaledCustomSizeModalRect(n, n2, f2, f3, n3, n4, n5, n6, f4, f5);
    }

    @Override
    public void drawScaledCustomSizeModalRect(double d2, double d3, float f2, float f3, double d4, double d5, double d6, double d7, float f4, float f5) {
        Gui.drawScaledCustomSizeModalRect(d2, d3, f2, f3, d4, d5, d6, d7, f4, f5);
    }
}

