/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03080_aHg;
import net.badlion.a.C04485_aqX;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C04484_aqW
implements C03080_aHg {
    @C02746_aBQ
    private MutableBoolean enabled = new MutableBoolean(true);
    @C02746_aBQ
    private final C04485_aqX blessingType;
    private transient boolean subMenuOpen;

    public C04484_aqW(C04485_aqX c04485_aqX) {
        this.blessingType = c04485_aqX;
    }

    public MutableBoolean getEnabled() {
        return this.enabled;
    }

    public void reset() {
        this.enabled.setValue(true);
    }

    @Override
    public boolean isEnabled() {
        return this.enabled.booleanValue();
    }

    @Override
    public void setEnabled(boolean bl) {
        this.enabled.setValue(bl);
    }

    @Override
    public String apw() {
        return this.blessingType.getDisplayName();
    }

    @Override
    public String aqJ() {
        return this.blessingType.getDisplayName();
    }

    @Override
    public String getName() {
        return this.blessingType.getDisplayName();
    }

    @Override
    public void setName(String string) {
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

