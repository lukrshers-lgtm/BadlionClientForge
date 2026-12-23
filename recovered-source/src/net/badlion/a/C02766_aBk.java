/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  com.google.common.collect.Collections2
 *  com.google.common.collect.Lists
 */
package net.badlion.a;

import com.google.common.base.Predicate;
import com.google.common.collect.Collections2;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import net.badlion.a.C02765_aBj;
import net.badlion.a.C02765_aBj$N03681_a;
import net.badlion.a.C02767_aBl;
import net.badlion.a.C06247_yk;
import net.badlion.clientcommon.util.C06916_aB;

class C02766_aBk
implements C06916_aB<C06247_yk> {
    final /* synthetic */ C02765_aBj crt;

    C02766_aBk(C02765_aBj c02765_aBj) {
        this.crt = c02765_aBj;
    }

    @Override
    public void a(C06247_yk c06247_yk, Throwable throwable) {
        if (throwable != null) {
            C02765_aBj.access$000().error("Failed to load image panels", throwable);
        } else if (c06247_yk == null) {
            C02765_aBj.access$000().error("Not setting panorama because image panels failed to load");
        } else {
            ArrayList arrayList = Lists.newArrayList((Iterable)Collections2.filter(c06247_yk.mainImagePanels, (Predicate)new C02767_aBl(this)));
            if (arrayList.size() != 6) {
                C02765_aBj.access$000().error("Not setting panorama because the image count is incorrect: {}", (Object)arrayList.size());
                return;
            }
            C02765_aBj.a(this.crt, new C02765_aBj$N03681_a(arrayList));
        }
    }
}

