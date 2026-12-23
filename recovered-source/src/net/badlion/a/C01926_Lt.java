/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import net.badlion.a.C01927_Lu;
import net.badlion.a.C01928_Lv;
import net.badlion.a.C02027_No;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C01926_Lt {
    private static final Logger LOGGER = LogManager.getLogger(C01926_Lt.class);

    public void a(C02027_No c02027_No, JsonObject jsonObject) {
        C05125_db.jp.l(new C01927_Lu(this, c02027_No, jsonObject));
    }

    public void b(String string, JsonObject jsonObject) {
        C05125_db.jp.l(new C01928_Lv(this, string, jsonObject));
    }

    static /* synthetic */ Logger access$000() {
        return LOGGER;
    }
}

