/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.io.File;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04678_auE;
import net.badlion.a.C04717_aur;

public abstract class C04722_auw<T extends Enum<?>> {
    private final transient String apiName;
    protected transient String[] chS;
    protected transient String[] chT;
    protected transient C04717_aur chU;
    protected transient int acc;
    protected transient JsonObject chV;
    protected transient File chW;
    @C02746_aBQ
    protected T lastGameMode;
    @C02746_aBQ
    protected boolean autoGameMode = false;

    public C04722_auw(String string) {
        this.apiName = string;
        this.chS = this.bir();
        this.chT = this.bis();
    }

    public abstract String[] bir();

    public abstract String[] bis();

    public abstract void a(C04678_auE var1, boolean var2, C02797_aCO var3);

    public abstract void ahV();

    public abstract void b(C02587_YR var1);

    public abstract void c(C02587_YR var1);

    public abstract void kQ(String var1);

    public abstract String getPrefix();

    public String getSuffix() {
        return "";
    }

    public abstract String a(T var1);

    public abstract boolean hh(int var1);

    public String getApiName() {
        return this.apiName;
    }

    public String[] biC() {
        return this.chS;
    }

    public String[] biD() {
        return this.chT;
    }

    public JsonObject biE() {
        return this.chV;
    }

    public void o(JsonObject jsonObject) {
        this.chV = jsonObject;
    }

    public T biF() {
        return this.lastGameMode;
    }

    public void b(T t) {
        this.lastGameMode = t;
    }

    public void gE(boolean bl) {
        this.autoGameMode = bl;
    }

    public boolean biG() {
        return this.autoGameMode;
    }
}

