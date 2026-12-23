/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.util.Calendar;
import java.util.TimeZone;
import net.badlion.a.C02027_No;
import net.badlion.a.C02744_aBO;

@C02744_aBO
public class C02026_Nn {
    private static final TimeZone UTC = TimeZone.getTimeZone("UTC");
    private final C02027_No type;
    private final JsonObject data;
    private final long timeStampMillis;

    public C02026_Nn(C02027_No c02027_No, JsonObject jsonObject) {
        this.type = c02027_No;
        this.data = jsonObject;
        this.timeStampMillis = Calendar.getInstance(UTC).getTime().getTime();
    }
}

