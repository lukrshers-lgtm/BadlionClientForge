/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C05125_db;
import net.badlion.a.C05266_gJ;
import net.badlion.a.C05267_gK;
import net.badlion.a.C05270_gN;

public final class C05271_gO {
    private String key;
    private String domain = "minecraft";
    private String tg;
    private boolean th = true;
    private boolean ti = true;
    private boolean tj = true;
    private boolean tk;
    private boolean tl;

    public C05271_gO oI() {
        this.key = null;
        this.domain = "minecraft";
        this.tg = null;
        this.th = true;
        this.ti = true;
        this.tj = true;
        this.tk = false;
        this.tl = false;
        return this;
    }

    public C05271_gO ap(String string) {
        this.key = string;
        return this;
    }

    public C05271_gO aq(String string) {
        this.domain = string;
        return this;
    }

    public C05271_gO ar(String string) {
        this.tg = string;
        return this;
    }

    public C05271_gO R(boolean bl) {
        this.th = bl;
        return this;
    }

    public C05271_gO S(boolean bl) {
        this.ti = bl;
        return this;
    }

    public C05271_gO T(boolean bl) {
        this.tj = bl;
        return this;
    }

    public C05271_gO U(boolean bl) {
        this.tk = bl;
        return this;
    }

    public C05271_gO V(boolean bl) {
        this.tl = bl;
        return this;
    }

    public C05271_gO oJ() {
        return this.U(true);
    }

    public C05271_gO oK() {
        return this.V(true);
    }

    public C05271_gO oL() {
        this.th = false;
        this.ti = false;
        this.tj = false;
        return this;
    }

    public C05270_gN oM() {
        return new C05267_gK(C05125_db.jl.a(this.oO(), this.domain, this.tg, this.th, this.ti, this.tj, this.tk, this.tl));
    }

    public C05270_gN oN() {
        return new C05266_gJ(this.oO(), this.domain, this.tg, this.th, this.ti, this.tj, this.tk, this.tl);
    }

    private String oO() {
        String string = this.key;
        if (string == null) {
            return C05125_db.jl.bAc();
        }
        return this.key;
    }

    public static C05271_gO oP() {
        return new C05271_gO();
    }

    public static C05271_gO as(String string) {
        return new C05271_gO().ar(string);
    }

    public static C05271_gO b(String string, String string2) {
        return new C05271_gO().ap(string).ar(string2);
    }

    public static C05271_gO c(String string, String string2, String string3) {
        return new C05271_gO().ap(string).aq(string2).ar(string3);
    }
}

