/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import com.google.gson.annotations.SerializedName;
import net.badlion.a.C02744_aBO;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C02744_aBO
public class C04970_azf {
    private final boolean muted;
    private final boolean deafen;
    @SerializedName(value="extra_data")
    private final String extraDataJsonString;
    private transient N06293_a parsedExtraDataObject;

    public C04970_azf(boolean bl, boolean bl2, String string) {
        this.muted = bl;
        this.deafen = bl2;
        this.extraDataJsonString = string;
        this.parsedExtraDataObject = null;
    }

    C04970_azf(N06293_a n06293_a) {
        this.muted = false;
        this.deafen = false;
        this.extraDataJsonString = null;
        this.parsedExtraDataObject = n06293_a;
    }

    public String getUsername() {
        return this.parsedExtraDataObject.username;
    }

    public String bnM() {
        return this.parsedExtraDataObject.playerHead;
    }

    boolean bnN() {
        return this.muted;
    }

    boolean bnO() {
        return this.deafen;
    }

    void a(@NotNull N06293_a n06293_a) {
        this.parsedExtraDataObject = n06293_a;
    }

    @Nullable
    String bnP() {
        return this.extraDataJsonString;
    }

    @C02744_aBO
    public static class N06293_a {
        private final String username;
        private final String playerHead;

        public N06293_a(String string, String string2) {
            this.username = string;
            this.playerHead = string2;
        }
    }
}

