/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03080_aHg;

public abstract class C03079_aHf
implements C03080_aHg {
    @C02746_aBQ
    private boolean objectEnabled;
    @C02746_aBQ
    private String objectName;
    private transient boolean subMenuOpen = false;
    private transient boolean confirmingDeletion = false;

    public C03079_aHf(String string, boolean bl) {
        this.objectName = string;
        this.objectEnabled = bl;
    }

    protected C03079_aHf() {
    }

    @Override
    public boolean isEnabled() {
        return this.objectEnabled;
    }

    @Override
    public void setEnabled(boolean bl) {
        this.objectEnabled = bl;
    }

    @Override
    public String aqJ() {
        return this.apw();
    }

    @Override
    public String getName() {
        return this.objectName;
    }

    @Override
    public void setName(String string) {
        this.objectName = string;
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
        return this.confirmingDeletion;
    }

    @Override
    public void eI(boolean bl) {
        this.confirmingDeletion = bl;
    }
}

