/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Locale;
import net.badlion.a.C02447_Vk;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03080_aHg;
import net.badlion.a.C05125_db;

public class C04830_awy
implements C03080_aHg {
    @C02746_aBQ
    private int effectId;
    @C02746_aBQ
    private boolean enabled = true;
    @C02746_aBQ
    private String displayName;
    @C02746_aBQ
    private String customName;
    @C02746_aBQ
    private final C02797_aCO nameColor = new C02797_aCO(-1, false);
    @C02746_aBQ
    private final C02797_aCO timerColor = new C02797_aCO(-5592321, false);
    @C02746_aBQ
    private int order = 99;
    private transient boolean subMenuOpen = false;

    public C04830_awy(C02447_Vk c02447_Vk) {
        this.effectId = c02447_Vk.getID();
        this.displayName = this.customName = C05125_db.minecraft.d(c02447_Vk.getName(), new Object[0]);
    }

    public void reset() {
        this.nameColor.setColor(-1);
        this.nameColor.setEnabled(false);
        this.timerColor.setColor(-5592321);
        this.timerColor.setEnabled(false);
        this.order = 99;
    }

    public int ZY() {
        return this.effectId;
    }

    public void fO(String string) {
        this.customName = string;
    }

    public String bkF() {
        return this.customName;
    }

    public C02797_aCO bkG() {
        if (!this.nameColor.isEnabled()) {
            return C05125_db.getInstance().getWrapper().getActiveModProfile().getPotionStatus().bfo();
        }
        return this.nameColor;
    }

    public C02797_aCO bkH() {
        return this.nameColor;
    }

    public C02797_aCO bkI() {
        if (!this.timerColor.isEnabled()) {
            return C05125_db.getInstance().getWrapper().getActiveModProfile().getPotionStatus().bfn();
        }
        return this.timerColor;
    }

    public C02797_aCO bkJ() {
        return this.timerColor;
    }

    public int getOrder() {
        return this.order;
    }

    public void hs(int n) {
        this.order = n;
    }

    @Override
    public boolean isEnabled() {
        return this.enabled;
    }

    @Override
    public void setEnabled(boolean bl) {
        this.enabled = bl;
    }

    @Override
    public String apw() {
        return this.displayName.toUpperCase(Locale.ROOT);
    }

    @Override
    public String aqJ() {
        return this.displayName.toUpperCase(Locale.ROOT);
    }

    @Override
    public String getName() {
        return this.displayName;
    }

    @Override
    public void setName(String string) {
        this.displayName = string;
    }

    @Override
    public boolean aqK() {
        return this.subMenuOpen;
    }

    @Override
    public void eH(boolean bl) {
        this.subMenuOpen = bl;
    }

    @Override
    public boolean aqL() {
        return false;
    }

    @Override
    public void eI(boolean bl) {
    }
}

