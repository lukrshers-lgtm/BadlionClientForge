/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C04083_ait;
import net.badlion.a.C04446_apl;
import net.badlion.a.C05125_db;

public class C04442_aph {
    private final C04446_apl bEV;
    private final String text;

    public C04442_aph(String string, C04446_apl c04446_apl) {
        this.bEV = c04446_apl;
        this.text = string;
    }

    public C04446_apl aSB() {
        return this.bEV;
    }

    public String getText() {
        return this.text;
    }

    public int getWidth() {
        int n = (int)C04083_ait.bhC.iC(this.text);
        if (this.bEV == C04446_apl.PLAYER && !C05125_db.getInstance().getWrapper().getActiveModProfile().getPlayerList().arO()) {
            n += 10;
        }
        if (this.bEV == C04446_apl.TEXT) {
            n += 4;
        }
        return n;
    }
}

