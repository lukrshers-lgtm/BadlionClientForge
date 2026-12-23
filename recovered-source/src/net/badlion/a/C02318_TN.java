/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02508_Ws;

public abstract class C02318_TN {
    public abstract String Uh();

    public abstract void dC(String var1);

    public abstract String Ui();

    public abstract N03174_a Uj();

    public abstract void a(N03174_a var1);

    public abstract N03175_b Uk();

    public abstract void a(N03175_b var1);

    public abstract boolean Ul();

    public abstract void dt(boolean var1);

    public abstract boolean Um();

    public abstract void du(boolean var1);

    public abstract boolean Un();

    public abstract void dv(boolean var1);

    public abstract String Uo();

    public abstract void dD(String var1);

    public abstract String Up();

    public abstract boolean Uq();

    public abstract boolean Ur();

    public abstract void dE(String var1);

    public abstract String[] Us();

    public abstract void e(C02508_Ws var1);

    public abstract void f(C02508_Ws var1);

    public abstract void g(C02508_Ws var1);

    public abstract void h(C02508_Ws var1);

    public abstract void finish();

    public abstract void Ut();

    public static enum N03174_a {
        PEACEFUL("options.difficulty.peaceful"),
        EASY("options.difficulty.easy"),
        NORMAL("options.difficulty.normal"),
        HARD("options.difficulty.hard");

        private final String translationKey;

        private N03174_a(String string2) {
            this.translationKey = string2;
        }

        public String getTranslationKey() {
            return this.translationKey;
        }
    }

    public static enum N03175_b {
        SURVIVAL("selectWorld.gameMode.survival"),
        HARDCORE("selectWorld.gameMode.hardcore"),
        CREATIVE("selectWorld.gameMode.creative");

        private final String translationKey;

        private N03175_b(String string2) {
            this.translationKey = string2;
        }

        public String getTranslationKey() {
            return this.translationKey;
        }
    }
}

