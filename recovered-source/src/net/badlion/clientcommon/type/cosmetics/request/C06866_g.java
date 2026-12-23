/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.clientcommon.type.cosmetics.request;

import com.google.gson.JsonObject;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C03374_aNI;

@C02744_aBO
public class C06866_g {
    private int cosmetic;
    private C03374_aNI type;
    private boolean delete;
    private JsonObject extra_data;

    public C06866_g(C02804_aCV c02804_aCV) {
        this.cosmetic = c02804_aCV.brv();
        this.type = c02804_aCV.brw();
        this.delete = false;
        this.extra_data = c02804_aCV.brx();
    }

    public C06866_g(C02804_aCV c02804_aCV, boolean bl) {
        this.cosmetic = c02804_aCV.brv();
        this.type = c02804_aCV.brw();
        this.delete = bl;
        this.extra_data = c02804_aCV.brx();
    }
}

