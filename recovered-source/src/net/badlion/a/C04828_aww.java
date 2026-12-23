/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableFloat
 */
package net.badlion.a;

import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03080_aHg;
import net.badlion.a.C04829_awx;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableFloat;

public class C04828_aww
implements C03080_aHg {
    @C02746_aBQ
    private MutableBoolean enabled = new MutableBoolean(false);
    @C02746_aBQ
    private MutableFloat particleScale = new MutableFloat(0.1f);
    @C02746_aBQ
    private C02797_aCO particleColor = new C02797_aCO(-1);
    @C02746_aBQ
    private C04829_awx particleType;
    private transient boolean subMenuOpen;

    public C04828_aww(C04829_awx c04829_awx) {
        this.particleType = c04829_awx;
    }

    public MutableBoolean getEnabled() {
        return this.enabled;
    }

    public MutableFloat bkC() {
        return this.particleScale;
    }

    public C02797_aCO bkD() {
        return this.particleColor;
    }

    public C04829_awx bkE() {
        return this.particleType;
    }

    public void reset() {
        this.enabled.setValue(false);
        this.particleScale.setValue(0.1f);
        this.particleColor.setColor(-1);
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
        return this.particleType.getDisplayName();
    }

    @Override
    public String aqJ() {
        return this.particleType.getDisplayName();
    }

    @Override
    public String getName() {
        return this.particleType.getDisplayName();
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

