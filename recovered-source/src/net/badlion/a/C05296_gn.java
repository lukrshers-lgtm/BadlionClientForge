/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.badlion.a;

import com.google.common.base.Function;
import net.badlion.a.C05295_gm;

public class C05296_gn {
    private final String category;
    private final String name;
    private final C05295_gm rU;
    private final Function<Boolean, Boolean> rV;
    private boolean rW;
    private boolean rX;
    private boolean rY = true;

    public C05296_gn(String string, String string2, C05295_gm c05295_gm, Function<Boolean, Boolean> function) {
        this(string, string2, c05295_gm, function, true, false);
    }

    public C05296_gn(String string, String string2, C05295_gm c05295_gm, Function<Boolean, Boolean> function, boolean bl) {
        this(string, string2, c05295_gm, function, bl, false);
    }

    public C05296_gn(String string, String string2, C05295_gm c05295_gm, Function<Boolean, Boolean> function, boolean bl, boolean bl2) {
        this.category = string;
        this.name = string2;
        this.rU = c05295_gm;
        this.rV = function;
        this.rW = bl;
        this.rX = bl2;
    }

    public String mq() {
        return this.category;
    }

    public String getName() {
        return this.name;
    }

    public C05295_gm mr() {
        return this.rU;
    }

    public Function<Boolean, Boolean> ms() {
        return this.rV;
    }

    public boolean mt() {
        return this.rW;
    }

    public boolean mu() {
        return this.rX;
    }

    public boolean mv() {
        return this.rY;
    }

    public void I(boolean bl) {
        this.rY = bl;
    }
}

