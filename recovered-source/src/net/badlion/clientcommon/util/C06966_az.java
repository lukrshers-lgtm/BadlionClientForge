/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.clientcommon.util;

import net.badlion.a.C02746_aBQ;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C06966_az
extends MutableBoolean {
    private transient Boolean cFk = null;
    private transient String forceReason;

    public C06966_az() {
    }

    public C06966_az(boolean bl) {
        super(bl);
    }

    public C06966_az(Boolean bl) {
        super(bl);
    }

    public Boolean getValue() {
        return this.cFk == null ? super.getValue() : this.cFk;
    }

    public boolean isFalse() {
        return (this.cFk == null ? super.getValue() : this.cFk) == false;
    }

    public boolean isTrue() {
        return this.cFk == null ? super.getValue() : this.cFk;
    }

    @C02746_aBQ
    public boolean booleanValue() {
        return this.cFk == null ? super.getValue() : this.cFk;
    }

    public boolean bBv() {
        return this.cFk != null;
    }

    public void Z(Boolean bl) {
        this.cFk = bl;
        this.forceReason = null;
    }

    public void a(Boolean bl, String string) {
        this.cFk = bl;
        this.forceReason = string;
    }

    public void setFalse() {
        super.setValue(false);
    }

    public void setTrue() {
        super.setValue(true);
    }

    public String getForceReason() {
        return this.forceReason;
    }

    public boolean bBw() {
        return super.booleanValue();
    }

    public String toString() {
        return "ForcableMutableBoolean(value=" + this.booleanValue() + ", force=" + this.cFk + ", forceReason=" + this.forceReason + ")";
    }
}

