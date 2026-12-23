/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Comparator;
import net.badlion.a.C01883_LC;
import net.badlion.a.C04364_aoI;
import net.badlion.a.C05270_gN;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05653_nZ;
import net.badlion.a.C05707_oa;
import net.badlion.a.C05708_ob;
import net.badlion.a.C05709_oc;
import net.badlion.a.C05710_od;
import net.badlion.a.C05711_oe;
import net.badlion.a.C05712_of;

public enum C05652_nY {
    ALPHABETICAL(C01883_LC.cW("Sort by Alphabetical"), C05272_gP.vY, new C05653_nZ()),
    RARITY(C01883_LC.cW("Sort by Rarity"), C05272_gP.vx, new C05707_oa()),
    ITEM_WORTH(C01883_LC.cW("Sort by Item Worth"), C05272_gP.vZ, new C05708_ob()),
    AVG_AH(C01883_LC.cW("Average AH Price"), C05272_gP.vZ, new C05709_oc()),
    AVG_BIN(C01883_LC.cW("Average BIN Price"), C05272_gP.vZ, new C05710_od()),
    BAZAAR_SELL(C01883_LC.cW("Bazaar Sell Price"), C05272_gP.vZ, new C05711_oe()),
    BAZAAR_BUY(C01883_LC.cW("Bazaar Buy Price"), C05272_gP.vZ, new C05712_of());

    private final String text;
    private final C05270_gN texture;
    private final Comparator<C04364_aoI> comparator;

    private C05652_nY(String string2, C05270_gN c05270_gN, Comparator<C04364_aoI> comparator) {
        this.text = string2;
        this.texture = c05270_gN;
        this.comparator = comparator;
    }

    public String getText() {
        return C01883_LC.translate(this.text, new Object[0]);
    }

    public C05270_gN getTexture() {
        return this.texture;
    }

    public Comparator<C04364_aoI> getComparator() {
        return this.comparator;
    }
}

