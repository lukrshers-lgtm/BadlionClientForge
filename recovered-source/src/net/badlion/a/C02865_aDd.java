/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.EnumMap;
import java.util.Map;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03373_aNH;

public class C02865_aDd {
    private static final Map<C03373_aNH, String> cuw = new EnumMap<C03373_aNH, String>(C03373_aNH.class);

    public static String i(C03373_aNH c03373_aNH) {
        return C01883_LC.translate(cuw.get((Object)c03373_aNH), new Object[0]);
    }

    static {
        cuw.put(C03373_aNH.PREMIUM, C01883_LC.cW("Premium"));
        cuw.put(C03373_aNH.OTHER, C01883_LC.cW("All Cosmetics"));
        cuw.put(C03373_aNH.CLOAKS, C01883_LC.cW("Cloaks"));
        cuw.put(C03373_aNH.ACCESSORY, C01883_LC.cW("Accessories"));
        cuw.put(C03373_aNH.BOOTS, C01883_LC.cW("Boots"));
        cuw.put(C03373_aNH.BANDANAS, C01883_LC.cW("Bandanas"));
        cuw.put(C03373_aNH.SHIELDS, C01883_LC.cW("Shields"));
        cuw.put(C03373_aNH.WINGS, C01883_LC.cW("Wings"));
        cuw.put(C03373_aNH.SPRAYS, C01883_LC.cW("Sprays"));
        cuw.put(C03373_aNH.WEAPONS, C01883_LC.cW("Weapons"));
        cuw.put(C03373_aNH.PETS, C01883_LC.cW("Companions"));
        cuw.put(C03373_aNH.AURA, C01883_LC.cW("Auras"));
        cuw.put(C03373_aNH.NAMETAG_ICONS, C01883_LC.cW("Icons"));
    }
}

