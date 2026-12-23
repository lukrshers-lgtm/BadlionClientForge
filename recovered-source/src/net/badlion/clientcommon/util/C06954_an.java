/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

public class C06954_an {
    private static final Object UNSET = new Object();
    public Object cES;
    private Object cET = UNSET;
    private Object cEU = UNSET;

    public boolean a(Object object, Object object2, Object object3) {
        if (this.cES != object || this.cET != object2 || this.cEU != object3) {
            this.cES = object;
            this.cET = object2;
            this.cEU = object3;
            return true;
        }
        return false;
    }

    public void invalidate() {
        this.cET = UNSET;
    }
}

