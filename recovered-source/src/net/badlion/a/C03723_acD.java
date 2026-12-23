/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.badlion.a;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C02454_Vr;
import net.badlion.a.C03628_aaO;

public abstract class C03723_acD
implements C02454_Vr.N03326_a {
    @Override
    public void i(String[] stringArray) {
        C03628_aaO.aTB.atM().execute(() -> this.k(stringArray));
    }

    public abstract void k(String[] var1);

    private boolean w(String string, String string2) {
        return string2.regionMatches(true, 0, string, 0, string.length());
    }

    public List<String> a(String[] stringArray, String ... stringArray2) {
        String string = stringArray[stringArray.length - 1];
        ArrayList arrayList = Lists.newArrayList();
        for (String string2 : stringArray2) {
            if (!this.w(string, string2)) continue;
            arrayList.add(string2);
        }
        return arrayList;
    }
}

