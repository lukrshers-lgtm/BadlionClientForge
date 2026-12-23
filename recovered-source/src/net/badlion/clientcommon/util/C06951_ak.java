/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.clientcommon.util;

import net.badlion.a.C02746_aBQ;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C06951_ak
extends MutableBoolean {
    private transient MutableBoolean cEQ = null;
    @C02746_aBQ
    private boolean set = false;

    public C06951_ak() {
    }

    public C06951_ak(boolean bl) {
        super(bl);
    }

    public void ao(MutableBoolean mutableBoolean) {
        this.cEQ = mutableBoolean;
    }

    public void setValue(Boolean bl) {
        super.setValue(bl);
        this.set = true;
    }

    public void setValue(boolean bl) {
        super.setValue(bl);
        this.set = true;
    }

    public boolean isTrue() {
        return !this.set && this.cEQ != null ? this.cEQ.isTrue() : super.isTrue();
    }

    public boolean isFalse() {
        return !this.set && this.cEQ != null ? this.cEQ.isFalse() : super.isFalse();
    }

    public Boolean getValue() {
        return !this.set && this.cEQ != null ? this.cEQ.getValue() : super.getValue();
    }

    public boolean booleanValue() {
        return !this.set && this.cEQ != null ? this.cEQ.booleanValue() : super.booleanValue();
    }

    public Boolean toBoolean() {
        return !this.set && this.cEQ != null ? this.cEQ.toBoolean() : super.toBoolean();
    }

    public boolean equals(Object object) {
        if (object instanceof MutableBoolean) {
            return this.booleanValue() == ((MutableBoolean)object).booleanValue();
        }
        return false;
    }

    public int hashCode() {
        return this.booleanValue() ? Boolean.TRUE.hashCode() : Boolean.FALSE.hashCode();
    }

    public int compareTo(MutableBoolean mutableBoolean) {
        boolean bl = mutableBoolean.booleanValue();
        boolean bl2 = this.booleanValue();
        return bl2 == bl ? 0 : (bl2 ? 1 : -1);
    }

    public String toString() {
        return String.valueOf(!this.set && this.cEQ != null ? this.cEQ : Boolean.valueOf(this.booleanValue()));
    }

    public boolean isSet() {
        return this.set;
    }

    public void hA(boolean bl) {
        this.setValue(bl);
        this.cEQ = null;
        this.set = false;
    }
}

