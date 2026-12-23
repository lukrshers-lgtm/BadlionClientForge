/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Collection;
import net.badlion.a.C02108_PP;
import net.badlion.a.C02172_Qa;
import net.badlion.a.C02175_Qd;
import net.badlion.a.C02277_SZ;
import net.badlion.a.C02343_Tm;
import net.badlion.a.C02344_Tn;
import net.badlion.a.C02345_To;
import net.badlion.a.C02391_Uh;
import net.badlion.a.C03331_aMS;
import net.badlion.a.C03333_aMU;
import net.badlion.a.C03406_aNo;
import net.badlion.a.C03410_aNs;
import net.badlion.a.C03411_aNt;

class C02342_Tl
implements C02277_SZ.N03132_a<C03411_aNt> {
    final /* synthetic */ Collection aJU;
    final /* synthetic */ C03406_aNo aJV;
    final /* synthetic */ C02391_Uh aHH;
    final /* synthetic */ C02277_SZ aJL;

    C02342_Tl(C02277_SZ c02277_SZ, Collection collection, C03406_aNo c03406_aNo, C02391_Uh c02391_Uh) {
        this.aJL = c02277_SZ;
        this.aJU = collection;
        this.aJV = c03406_aNo;
        this.aHH = c02391_Uh;
    }

    @Override
    public boolean a(C02172_Qa c02172_Qa, C02108_PP.N02956_a n02956_a, C03411_aNt c03411_aNt) {
        switch (c03411_aNt.cTd) {
            case OPTION: {
                C03331_aMS c03331_aMS = null;
                for (C03331_aMS c03331_aMS2 : this.aJU) {
                    if (!c03331_aMS2.fieldName.equals(c03411_aNt.name)) continue;
                    c03331_aMS = c03331_aMS2;
                    break;
                }
                if (c03331_aMS != null) {
                    C02277_SZ.a(this.aJL, c02172_Qa, n02956_a, c03331_aMS, this.aJV.cSY.contains(c03331_aMS.fieldName), this.aHH);
                }
                return true;
            }
            case SCREEN: {
                C03410_aNs c03410_aNs = this.aJV.cSX.get(c03411_aNt.name);
                String string = C02277_SZ.a(this.aJL, "screen." + c03411_aNt.name, c03411_aNt.name, this.aHH);
                String string2 = C02277_SZ.a(this.aJL, "screen." + c03411_aNt.name + ".comment", null, this.aHH);
                String[] stringArray = null;
                if (string2 != null) {
                    stringArray = string2.split("\\.\\s+");
                }
                C02277_SZ.a(this.aJL, c02172_Qa, n02956_a, string, stringArray, new C02343_Tm(this, c03410_aNs));
                if (c03410_aNs == null) {
                    C02277_SZ.b(this.aJL).Tq().setDisabled(true);
                }
                return true;
            }
            case PROFILE: {
                if (this.aJV.cSZ.isEmpty()) {
                    return false;
                }
                C03333_aMU c03333_aMU = new C03333_aMU(C02277_SZ.c(this.aJL));
                String[] stringArray = this.aJV.cSZ.keySet().toArray(new String[0]);
                String string = c03333_aMU.bGS();
                if (string == null) {
                    string = "Custom";
                    String[] stringArray2 = new String[this.aJV.cSZ.size() + 1];
                    System.arraycopy(stringArray, 0, stringArray2, 0, stringArray.length);
                    stringArray2[stringArray2.length - 1] = string;
                    stringArray = stringArray2;
                }
                C02277_SZ.b(this.aJL).b(c02172_Qa, n02956_a, stringArray, new C02344_Tn(this), new C02345_To(this, c03333_aMU));
                String string3 = C02277_SZ.a(this.aJL, "profile.comment", null, this.aHH);
                if (string3 != null) {
                    C02277_SZ.b(this.aJL).a(false, string3.split("\\.\\s+"));
                }
                ((C02175_Qd)C02277_SZ.b(this.aJL).Tq()).s(string);
                return true;
            }
            case EMPTY: {
                return true;
            }
        }
        return false;
    }
}

