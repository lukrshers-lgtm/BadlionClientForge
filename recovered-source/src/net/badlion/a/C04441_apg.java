/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.LinkedList;
import java.util.List;
import net.badlion.a.C02419_VI;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C04442_aph;
import net.badlion.a.C04443_api;
import net.badlion.a.C04446_apl;
import net.badlion.a.C05125_db;

public class C04441_apg {
    private final List<C04442_aph> dH = new LinkedList<C04442_aph>();

    public int size() {
        return this.dH.size();
    }

    public void a(C04442_aph c04442_aph) {
        this.dH.add(c04442_aph);
    }

    public List<C04442_aph> aSz() {
        return this.dH;
    }

    public int getMaxWidth() {
        int n = 0;
        boolean bl = false;
        for (C04442_aph c04442_aph : this.dH) {
            C02419_VI c02419_VI;
            C04443_api.N05640_a n05640_a;
            if (!bl && c04442_aph.aSB() == C04446_apl.PLAYER && C05125_db.getInstance().eY().bsf() && (n05640_a = C04443_api.iB(C02489_WZ.getTextWithoutFormattingCodes(c04442_aph.getText()))) != null && n05640_a.getPlayerName() != null && (c02419_VI = C05125_db.minecraft.UZ().eb(n05640_a.getPlayerName())) != null && C05125_db.getInstance().eY().I(c02419_VI.getId())) {
                bl = true;
            }
            n = Math.max(n, c04442_aph.getWidth());
        }
        if (bl) {
            n += 10;
        }
        return n;
    }
}

