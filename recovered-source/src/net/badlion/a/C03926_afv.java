/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonSyntaxException
 */
package net.badlion.a;

import com.google.gson.JsonSyntaxException;
import java.util.List;
import net.badlion.a.C03925_afu;
import net.badlion.a.C03927_afw;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07049_cx;
import net.badlion.clientcommon.util.C07068_t;

class C03926_afv
implements C07049_cx<C07068_t.N08665_a> {
    final /* synthetic */ C03925_afu bbE;

    C03926_afv(C03925_afu c03925_afu) {
        this.bbE = c03925_afu;
    }

    public void a(C07068_t.N08665_a n08665_a) {
        if (n08665_a.isSuccess()) {
            try {
                C03925_afu.a(this.bbE).set(C05125_db.iR.fromJson(n08665_a.getContent(), new C03927_afw(this).getType()));
                C03925_afu.eR().info("Loaded {} words", (Object)((List)C03925_afu.a(this.bbE).get()).size());
                return;
            }
            catch (JsonSyntaxException jsonSyntaxException) {
                C03925_afu.eR().error("Failed to load nick hider words", (Throwable)jsonSyntaxException);
            }
        }
        C03925_afu.b(this.bbE);
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.a((C07068_t.N08665_a)object);
    }
}

