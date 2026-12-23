/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.badlion.a;

import com.google.common.base.Predicate;
import net.badlion.a.C01883_LC;
import net.badlion.a.C04364_aoI;
import net.badlion.a.C04366_aoK;
import net.badlion.a.C05270_gN;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05639_nL;
import net.badlion.a.C05640_nM;
import net.badlion.a.C05641_nN;
import net.badlion.a.C05642_nO;
import net.badlion.a.C05643_nP;
import net.badlion.a.C05644_nQ;
import net.badlion.a.C05645_nR;
import net.badlion.a.C05646_nS;

public enum C05638_nK {
    REFORGES(C05272_gP.wd, C01883_LC.cW("Reforges"), new C05639_nL()),
    ENCHANTS(C05272_gP.wc, C01883_LC.cW("Enchants"), new C05640_nM()),
    COSMETICS(C05272_gP.yk, C01883_LC.cW("Cosmetics"), new C05641_nN()),
    ACCESSORIES(C05272_gP.wa, C01883_LC.cW("Accessories"), new C05642_nO()),
    ARMOR(C05272_gP.vX, C01883_LC.cW("Armor"), new C05643_nP()),
    WEAPONS(C05272_gP.vW, C01883_LC.cW("Weapons"), new C05644_nQ()),
    PETS(C05272_gP.vV, C01883_LC.cW("Pets"), new C05645_nR()),
    MOBS(C05272_gP.wb, C01883_LC.cW("Mobs"), new C05646_nS());

    private final C05270_gN texture;
    private final String name;
    private final Predicate<C04364_aoI> predicate;

    private C05638_nK(C05270_gN c05270_gN, String string2, Predicate<C04364_aoI> predicate) {
        this.texture = c05270_gN;
        this.name = string2;
        this.predicate = predicate;
    }

    public C05270_gN getTexture() {
        return this.texture;
    }

    public String getName() {
        return C01883_LC.translate(this.name, new Object[0]);
    }

    public Predicate<C04364_aoI> getPredicate() {
        return this.predicate;
    }

    public C04366_aoK getCategory() {
        switch (this) {
            case REFORGES: {
                return C04366_aoK.REFORGE;
            }
            case COSMETICS: {
                return C04366_aoK.COSMETIC;
            }
            case ACCESSORIES: {
                return C04366_aoK.ACCESSORY;
            }
            case WEAPONS: {
                return C04366_aoK.WEAPON;
            }
            case PETS: {
                return C04366_aoK.PET;
            }
            case ARMOR: {
                return C04366_aoK.ARMOR;
            }
        }
        return null;
    }
}

