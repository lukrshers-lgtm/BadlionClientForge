/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import net.badlion.a.C03373_aNH;
import net.badlion.a.C03375_aNJ;
import net.badlion.a.C03376_aNK;

@C03376_aNK
public enum C03374_aNI {
    CAPE(C03373_aNH.CLOAKS, "cloak"),
    WINGS(C03373_aNH.WINGS, "wing"),
    SHIELD(C03373_aNH.SHIELDS, "shield"),
    INSIDER_NAMETAG_ICON(C03373_aNH.NAMETAG_ICONS, "insider_nametag"),
    INSIDER_NAMETAG_MESSAGE(C03373_aNH.OTHER),
    HAT(C03373_aNH.ACCESSORY, "hat"),
    EARS(C03373_aNH.ACCESSORY, "ears"),
    NOSE(C03373_aNH.ACCESSORY, "nose"),
    MOUTH(C03373_aNH.ACCESSORY, "mouth"),
    EYES(C03373_aNH.ACCESSORY, "eyes"),
    NECK(C03373_aNH.ACCESSORY, "neck"),
    TAIL(C03373_aNH.ACCESSORY, "tail"),
    MASK(C03373_aNH.ACCESSORY, "mask"),
    BELT(C03373_aNH.ACCESSORY, "belt"),
    BOW(C03373_aNH.WEAPONS, "bow"),
    SWORD(C03373_aNH.WEAPONS, "sword"),
    PROJECTILE(C03373_aNH.WEAPONS, "projectile"),
    BANDANA(C03373_aNH.BANDANAS, "bandana"),
    EMOTE(C03373_aNH.OTHER),
    SPRAY(C03373_aNH.SPRAYS, "spray"),
    HD_SKIN(C03373_aNH.OTHER),
    BLC_NAMETAG_ICON(C03373_aNH.NAMETAG_ICONS),
    INSIDER_NAMETAG_BORDER(C03373_aNH.OTHER),
    SUPPORTER_PASS_ICON(C03373_aNH.NAMETAG_ICONS),
    ARM_BAND(C03373_aNH.ACCESSORY, "armband"),
    BACK(C03373_aNH.ACCESSORY, "back"),
    PET(C03373_aNH.PETS, "pet"),
    PLAYER_PET(C03373_aNH.PETS, "player_pet"),
    AURA(C03373_aNH.AURA, "aura"),
    BOOTS(C03373_aNH.BOOTS, "boots");

    private final C03373_aNH category;
    private final String dirName;

    private C03374_aNI(C03373_aNH c03373_aNH) {
        this(c03373_aNH, null);
    }

    private C03374_aNI(C03373_aNH c03373_aNH, String string2) {
        this.category = c03373_aNH;
        this.dirName = string2;
    }

    public boolean isHatType() {
        return this.equals((Object)HAT) || this.equals((Object)EARS) || this.equals((Object)NOSE) || this.equals((Object)MOUTH) || this.equals((Object)EYES) || this.equals((Object)NECK) || this.equals((Object)BANDANA) || this.equals((Object)TAIL) || this.equals((Object)MASK) || this.equals((Object)BELT);
    }

    public boolean isItemType() {
        return this.equals((Object)SWORD) || this.equals((Object)BOW) || this.equals((Object)SHIELD);
    }

    public static C03374_aNI byDirName(String string) {
        ArrayList<C03374_aNI> arrayList = new ArrayList<C03374_aNI>(Arrays.asList(C03374_aNI.values()));
        Collections.sort(arrayList, new C03375_aNJ());
        for (C03374_aNI c03374_aNI : arrayList) {
            if (c03374_aNI.getDirName() == null || !string.startsWith(c03374_aNI.getDirName())) continue;
            return c03374_aNI;
        }
        return CAPE;
    }

    public C03373_aNH getCategory() {
        return this.category;
    }

    public String getDirName() {
        return this.dirName;
    }
}

