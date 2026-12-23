/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.util.Arrays;
import java.util.Objects;
import org.jetbrains.annotations.Nullable;

public class C03331_aMS {
    public static final String cRI = "\\.\\s+";
    public static final String TRUE = "ON";
    public static final String FALSE = "OFF";
    public final String fieldName;
    public final String defaultValue;
    @Nullable
    public final String[] cRJ;
    @Nullable
    public final String[] cRK;
    private String cRL;
    private boolean cRM = false;

    public C03331_aMS(String string, String string2, String string3, String[] stringArray) {
        this.fieldName = string;
        this.defaultValue = string2;
        this.cRJ = string3 == null ? null : string3.split(cRI);
        this.cRK = stringArray;
        this.cRL = string2;
    }

    public void setValue(String string) {
        this.cRL = string;
    }

    public String bGP() {
        return this.cRL;
    }

    public boolean bGQ() {
        return this.cRJ != null && this.cRJ.length != 0;
    }

    public boolean bGR() {
        return this.cRM;
    }

    public void hI(boolean bl) {
        this.cRM = bl;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        C03331_aMS c03331_aMS = (C03331_aMS)object;
        return this.fieldName.equals(c03331_aMS.fieldName) && this.defaultValue.equals(c03331_aMS.defaultValue);
    }

    public int hashCode() {
        return Objects.hash(this.fieldName, this.defaultValue);
    }

    public String toString() {
        return "OFShaderOption{fieldName='" + this.fieldName + '\'' + ", defaultValue='" + this.defaultValue + '\'' + ", tooltipLines[" + (this.cRJ == null ? 0 : this.cRJ.length) + "]=" + Arrays.toString(this.cRJ) + ", possibleValues=" + Arrays.toString(this.cRK) + '}';
    }
}

