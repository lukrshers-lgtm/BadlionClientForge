/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.function.Function;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C05125_db;

public enum C04288_amm {
    CHEST(true, new C02797_aCO(-16711936), c04083_ait -> c04083_ait.secretRoutesDisableSecret.isFalse(), C01883_LC.cW("Open")),
    SKULL(true, new C02797_aCO(-16711936), c04083_ait -> c04083_ait.secretRoutesDisableSecret.isFalse(), C01883_LC.cW("Click")),
    LEVER(true, new C02797_aCO(-256), c04083_ait -> c04083_ait.secretRoutesDisableLever.isFalse(), C01883_LC.cW("Flick")),
    MUSHROOM(true, new C02797_aCO(-256), c04083_ait -> c04083_ait.secretRoutesDisableMisc.isFalse(), C01883_LC.cW("Click")),
    ITEM_DROP(true, new C02797_aCO(-16711936), c04083_ait -> c04083_ait.secretRoutesDisableSecret.isFalse(), C01883_LC.cW("Item Drop")),
    BAT(false, new C02797_aCO(-16711936), c04083_ait -> c04083_ait.secretRoutesDisableSecret.isFalse(), C01883_LC.cW("Bat")),
    TNT(false, new C02797_aCO(-65536), c04083_ait -> c04083_ait.secretRoutesDisableSuperboom.isFalse(), C01883_LC.cW("Tnt")),
    ETHERWARP(false, new C02797_aCO(-16776961), c04083_ait -> c04083_ait.secretRoutesDisableEtherwarp.isFalse(), C01883_LC.cW("Etherwarp")),
    BREAK_BLOCK(false, new C02797_aCO(-65281), c04083_ait -> c04083_ait.secretRoutesDisableBlock.isFalse(), C01883_LC.cW("Break")),
    PEARL(false, new C02797_aCO(-16755456), c04083_ait -> c04083_ait.secretRoutesDisablePearls.isFalse(), C01883_LC.cW("Pearl"));

    private final boolean seperatesSections;
    private final C02797_aCO color;
    private final C02797_aCO colorAlpha;
    private final Function<C04083_ait, Boolean> shouldRenderSetting;
    private final String text;

    private C04288_amm(boolean bl, C02797_aCO c02797_aCO, Function<C04083_ait, Boolean> function, String string2) {
        this.seperatesSections = bl;
        this.color = c02797_aCO;
        this.colorAlpha = c02797_aCO.brl().dL(0.39215687f);
        this.shouldRenderSetting = function;
        this.text = string2;
    }

    public boolean isSectionSeporator() {
        return this.seperatesSections;
    }

    public C02797_aCO getColor() {
        return this.color;
    }

    public C02797_aCO getColorAlpha() {
        return this.colorAlpha;
    }

    public boolean shouldRender() {
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        return this.shouldRenderSetting.apply(c04083_ait);
    }

    public String getText() {
        return C01883_LC.translate(this.text, new Object[0]);
    }
}

