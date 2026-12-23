/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03080_aHg;
import net.badlion.a.C03708_abp;
import net.badlion.a.C03886_afH;
import org.apache.commons.lang3.mutable.MutableBoolean;

public abstract class C03883_afE
implements C03080_aHg {
    @C02746_aBQ
    private MutableBoolean enabled = new MutableBoolean(true);
    @C02746_aBQ
    private C03886_afH pvpStatisticType;
    private transient boolean subMenuOpen;

    public C03883_afE(C03886_afH c03886_afH) {
        if (c03886_afH != null) {
            this.pvpStatisticType = c03886_afH;
        }
    }

    public MutableBoolean getEnabled() {
        return this.enabled;
    }

    public void reset() {
        this.enabled.setValue(true);
        this.axJ();
    }

    public abstract void l(int var1, float var2);

    protected abstract void axJ();

    public abstract float axK();

    public abstract String a(C03708_abp.N04798_b var1, boolean var2);

    public boolean axL() {
        return false;
    }

    public C03886_afH axM() {
        return this.pvpStatisticType;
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
        return this.pvpStatisticType.toString();
    }

    @Override
    public String aqJ() {
        return this.pvpStatisticType.toString();
    }

    @Override
    public String getName() {
        return this.pvpStatisticType.toString();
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

