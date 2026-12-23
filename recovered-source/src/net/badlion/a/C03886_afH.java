/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C03883_afE;
import net.badlion.a.C03884_afF;
import net.badlion.a.C03885_afG;

public enum C03886_afH {
    ARROW(C01883_LC.cW("Arrow Accuracy"), C03884_afF.class),
    ROD(C01883_LC.cW("Rod Accuracy"), C03884_afF.class, C02749_aBT.v1_8),
    WTAP(C01883_LC.cW("W-Tap Accuracy"), C03884_afF.class, C02749_aBT.v1_8),
    POTION(C01883_LC.cW("Pot Accuracy"), C03884_afF.class, C02749_aBT.v1_8),
    HEALTH_REGEN(C01883_LC.cW("Health Regenerated"), C03885_afG.class);

    private final String niceName;
    private final Class<? extends C03883_afE> classType;
    private final C02749_aBT minVersion;
    private final C02749_aBT maxVersion;

    private C03886_afH(String string2, Class<? extends C03883_afE> clazz) {
        this(string2, clazz, null, null);
    }

    private C03886_afH(String string2, Class<? extends C03883_afE> clazz, C02749_aBT c02749_aBT) {
        this(string2, clazz, c02749_aBT, c02749_aBT);
    }

    private C03886_afH(String string2, Class<? extends C03883_afE> clazz, C02749_aBT c02749_aBT, C02749_aBT c02749_aBT2) {
        this.niceName = string2;
        this.classType = clazz;
        this.minVersion = c02749_aBT;
        this.maxVersion = c02749_aBT2;
    }

    public String toString() {
        return C01883_LC.translate(this.niceName, new Object[0]);
    }

    public boolean shouldShow(C02749_aBT c02749_aBT) {
        boolean bl = true;
        if (this.minVersion != null) {
            int n = c02749_aBT.ordinal();
            boolean bl2 = bl = this.minVersion.ordinal() >= n;
            if (this.maxVersion != null) {
                bl = bl && this.maxVersion.ordinal() <= n;
            }
        }
        return bl;
    }

    public C03883_afE createNew() {
        return this.classType.getConstructor(C03886_afH.class).newInstance(new Object[]{this});
    }

    public Class<? extends C03883_afE> getClassType() {
        return this.classType;
    }
}

