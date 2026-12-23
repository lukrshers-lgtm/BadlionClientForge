/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02175_Qd;
import net.badlion.a.C04726_av;
import net.badlion.clientcommon.util.C06943_ac;
import net.minecraft.client.gui.GuiButton;

class C02676_aA
implements C06943_ac<C02175_Qd> {
    final /* synthetic */ C04726_av eQ;

    C02676_aA(C04726_av c04726_av) {
        this.eQ = c04726_av;
    }

    public void a(C02175_Qd c02175_Qd) {
        if (c02175_Qd.TP() == null || c02175_Qd.Tx()) {
            return;
        }
        GuiButton guiButton = this.eQ.D(c02175_Qd.getId());
        if (guiButton.isMouseOver()) {
            c02175_Qd.TP().onChange(c02175_Qd.TL());
            c02175_Qd.t(c02175_Qd.TL());
            guiButton.displayString = c02175_Qd.getText();
        }
    }

    @Override
    public /* synthetic */ void accept(Object object) {
        this.a((C02175_Qd)object);
    }
}

