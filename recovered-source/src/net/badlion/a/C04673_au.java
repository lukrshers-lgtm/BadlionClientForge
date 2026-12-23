/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Set;
import net.badlion.a.C02115_PW;
import net.badlion.a.C02117_PY;
import net.badlion.a.C02172_Qa;
import net.badlion.a.C04726_av;
import net.minecraft.client.gui.GuiButton;

public class C04673_au
extends C02115_PW {
    private final C04726_av eJ;

    public C04673_au(int n, C04726_av c04726_av) {
        super(n);
        this.eJ = c04726_av;
    }

    @Override
    protected void a(Set<Integer> set, int n) {
        for (C02117_PY c02117_PY : this.eJ.dg()) {
            if (!set.contains(c02117_PY.getId())) continue;
            C02172_Qa c02172_Qa = c02117_PY.Tv();
            C02172_Qa.N03023_b n03023_b = c02172_Qa.TJ();
            n03023_b.cA(n);
            GuiButton guiButton = this.eJ.D(c02117_PY.getId());
            if (guiButton == null) continue;
            guiButton.xPosition = c02172_Qa.aL(c02117_PY.getWidth(), this.eJ.width);
            guiButton.yPosition = c02172_Qa.aM(c02117_PY.getHeight(), this.eJ.height);
        }
    }
}

