/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01739_IR;
import net.badlion.a.C05125_db;

public abstract class C01819_Js {
    private transient C01739_IR fallback;

    public C01739_IR JI() {
        if (this.fallback == null) {
            this.fallback = C05125_db.getInstance().fI().zX().HX();
        }
        return this.fallback;
    }
}

