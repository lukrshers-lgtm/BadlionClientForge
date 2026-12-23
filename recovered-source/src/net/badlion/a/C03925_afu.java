/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.RandomStringUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import net.badlion.a.C03919_afo;
import net.badlion.a.C03926_afv;
import net.badlion.a.C03928_afx;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07068_t;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

class C03925_afu {
    private static final String bbB = "https://assets.badlion.net/mods/nickhider-words.json";
    private static final Logger LOGGER = LogManager.getLogger(C03925_afu.class);
    private final AtomicReference<List<String>> bbC;
    private final String bbD = RandomStringUtils.random((int)6, (boolean)true, (boolean)true);
    private boolean initialized;

    C03925_afu() {
        this.bbC = new AtomicReference();
        this.bbC.set(new ArrayList());
        this.initialized = false;
    }

    void init() {
        if (this.initialized) {
            return;
        }
        this.initialized = true;
        C07068_t.c(bbB, new C03926_afv(this));
    }

    private void axv() {
        C05125_db.jp.l(new C03928_afx(this));
    }

    String a(C03919_afo c03919_afo, String string) {
        int n = string.hashCode() + this.bbD.hashCode();
        if (n < 0) {
            n = -n;
        }
        List<String> list = this.bbC.get();
        String string2 = "error";
        int n2 = list.size();
        if (n2 > 0) {
            string2 = list.get(n % n2);
        }
        return c03919_afo.prefix + string2 + c03919_afo.suffix + (c03919_afo.prefix.equalsIgnoreCase("Player-") ? "" : "*");
    }

    static /* synthetic */ AtomicReference a(C03925_afu c03925_afu) {
        return c03925_afu.bbC;
    }

    static /* synthetic */ Logger eR() {
        return LOGGER;
    }

    static /* synthetic */ void b(C03925_afu c03925_afu) {
        c03925_afu.axv();
    }
}

