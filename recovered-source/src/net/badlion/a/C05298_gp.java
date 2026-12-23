/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import org.apache.commons.lang3.mutable.MutableInt;

public class C05298_gp {
    private String prefix;
    private boolean sa;
    private final MutableInt[] sb;
    private String value;

    public C05298_gp(String string) {
        this(string, false);
    }

    public C05298_gp(String string, boolean bl) {
        this.prefix = string;
        this.sa = bl;
        this.sb = new MutableInt[]{new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1)};
        this.value = "";
    }

    public String getPrefix() {
        if (this.sa) {
            return C01883_LC.translate(this.prefix, new Object[0]);
        }
        return this.prefix;
    }

    public void setPrefix(String string) {
        this.e(string, false);
    }

    public void e(String string, boolean bl) {
        this.prefix = string;
        this.sa = bl;
    }

    public MutableInt[] my() {
        return this.sb;
    }

    public String getValue() {
        return this.value;
    }

    public void setValue(String string) {
        this.value = string;
    }
}

