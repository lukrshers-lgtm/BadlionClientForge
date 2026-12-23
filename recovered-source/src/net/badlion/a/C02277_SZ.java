/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.io.IOException;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import net.badlion.a.C02107_PO;
import net.badlion.a.C02108_PP;
import net.badlion.a.C02172_Qa;
import net.badlion.a.C02175_Qd;
import net.badlion.a.C02178_Qg;
import net.badlion.a.C02331_Ta;
import net.badlion.a.C02332_Tb;
import net.badlion.a.C02333_Tc;
import net.badlion.a.C02334_Td;
import net.badlion.a.C02336_Tf;
import net.badlion.a.C02337_Tg;
import net.badlion.a.C02338_Th;
import net.badlion.a.C02339_Ti;
import net.badlion.a.C02340_Tj;
import net.badlion.a.C02342_Tl;
import net.badlion.a.C02346_Tp;
import net.badlion.a.C02347_Tq;
import net.badlion.a.C02391_Uh;
import net.badlion.a.C02392_Ui;
import net.badlion.a.C02396_Um;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C03330_aMR;
import net.badlion.a.C03331_aMS;
import net.badlion.a.C03406_aNo;
import net.badlion.a.C03410_aNs;
import net.badlion.a.C03411_aNt;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;

public class C02277_SZ {
    private static final Logger LOGGER = LogManager.getLogger(C02277_SZ.class);
    private final C03330_aMR aJH;
    private final AtomicReference<C02508_Ws> aJI = new AtomicReference();
    private final C02108_PP aJJ;
    private final int maxY;

    public C02277_SZ(C03330_aMR c03330_aMR, C02508_Ws c02508_Ws) {
        this(c03330_aMR, c02508_Ws, null, null);
    }

    public C02277_SZ(C03330_aMR c03330_aMR, C02508_Ws c02508_Ws, @Nullable C03410_aNs c03410_aNs, @Nullable Integer n) {
        C02108_PP.N02956_a n02956_a;
        Object object;
        this.aJH = c03330_aMR;
        C02331_Ta c02331_Ta = new C02331_Ta(this, Collections.singletonList("shaders/lang/"), c03330_aMR);
        String string = C02108_PP.aGB.translate("of.options.shaderOptionsTitle", new Object[0]);
        if (c03410_aNs != null && c03410_aNs.name != null) {
            object = this.a("screen." + c03410_aNs.name, c03410_aNs.name, c02331_Ta);
            string = string + " (" + (String)object + ")";
        }
        this.aJJ = C05125_db.jd.abT().To();
        this.aJJ.cx(1000);
        this.aJJ.a(string, -1, new C02172_Qa(0, 15).TD().TC());
        object = c03330_aMR.bGK();
        if (object != null && !object.isEmpty()) {
            n02956_a = c03330_aMR.bGL() == null ? null : c03330_aMR.bGL().cSI.get();
            int n2 = n02956_a == null ? this.a((Collection<C03331_aMS>)object, c02331_Ta, null) : this.a(c03410_aNs, (Collection<C03331_aMS>)object, c02331_Ta, (C03406_aNo)((Object)n02956_a));
            n = n == null ? Integer.valueOf(n2) : Integer.valueOf(Math.max(n2, n));
        }
        if (n == null) {
            n = 100;
        }
        this.maxY = n;
        n02956_a = C02108_PP.N02956_a.aGK;
        this.aJJ.a(C02108_PP.aGB.translate("controls.reset", new Object[0]), new C02172_Qa(-n02956_a.width / 2 - 10, n + 5).TD().TA(), n02956_a, new C02336_Tf(this, c03330_aMR, c02508_Ws, c03410_aNs));
        this.aJJ.a(C02108_PP.aGB.translate("gui.done", new Object[0]), new C02172_Qa(n02956_a.width / 2 + 10, n + 5).TD().TA(), n02956_a, new C02337_Tg(this, c02508_Ws));
        try {
            c03330_aMR.close();
        }
        catch (IOException iOException) {
            LOGGER.throwing((Throwable)iOException);
        }
        this.aJJ.b(new C02338_Th(this, c03330_aMR, c02508_Ws, c03410_aNs));
        this.aJJ.b(new C02339_Ti(this, c03410_aNs, c03330_aMR));
        C02107_PO c02107_PO = this.aJJ.Tr();
        c02107_PO.setId("shaderOptions");
        this.aJI.set(c02107_PO.dd());
        C05125_db.minecraft.k(c02107_PO.dd());
    }

    private int a(@Nullable C03410_aNs object, Collection<C03331_aMS> collection, C02391_Uh c02391_Uh, C03406_aNo c03406_aNo) {
        Object object2;
        if (object == null) {
            object2 = c03406_aNo.cSW;
            if (((C03410_aNs)object2).Ga().isEmpty() && c03406_aNo.cSX.isEmpty()) {
                return this.a(collection, c02391_Uh, c03406_aNo.cSY);
            }
            if (((C03410_aNs)object2).Ga().isEmpty()) {
                return this.a(C02108_PP.N02956_a.aGJ, c03406_aNo.cSX.entrySet(), ((C03410_aNs)object2).getColumns(), new C02340_Tj(this, c02391_Uh));
            }
            object = object2;
        }
        object2 = new LinkedHashSet<C03411_aNt>(((C03410_aNs)object).Ga());
        if (((C03410_aNs)object).bGY()) {
            HashSet<C03411_aNt> hashSet = new HashSet<C03411_aNt>(c03406_aNo.cSW.Ga());
            for (C03410_aNs iterator : c03406_aNo.cSX.values()) {
                hashSet.addAll(iterator.Ga());
            }
            HashSet hashSet2 = new HashSet();
            for (C03411_aNt c03411_aNt : hashSet) {
                if (c03411_aNt.cTd != C03411_aNt.N04461_a.OPTION) continue;
                hashSet2.add(c03411_aNt.name);
            }
            for (C03331_aMS c03331_aMS : collection) {
                if (hashSet2.contains(c03331_aMS.fieldName)) continue;
                object2.add(new C03411_aNt(c03331_aMS.fieldName, C03411_aNt.N04461_a.OPTION));
            }
        }
        return this.a(C02108_PP.N02956_a.aGJ, (Collection)object2, ((C03410_aNs)object).getColumns(), new C02342_Tl(this, collection, c03406_aNo, c02391_Uh));
    }

    private int a(Collection<C03331_aMS> collection, C02391_Uh c02391_Uh, @Nullable Set<String> set) {
        return this.a(C02108_PP.N02956_a.aGJ, collection, 2, new C02346_Tp(this, set, c02391_Uh));
    }

    private void a(C02172_Qa c02172_Qa, C02108_PP.N02956_a n02956_a, C03331_aMS c03331_aMS, boolean bl, C02391_Uh c02391_Uh) {
        Object object;
        String string = this.a("option." + c03331_aMS.fieldName + ".comment", null, c02391_Uh);
        String[] stringArray = string == null ? c03331_aMS.cRJ : string.split("\\.\\s+");
        String string2 = "\u00a7e'" + this.a(c03331_aMS.fieldName, null, c02391_Uh, n02956_a, false) + "'";
        if (c03331_aMS.bGR()) {
            string2 = string2 + " \u00a77(ambiguous)";
        }
        if (stringArray == null || stringArray.length == 0) {
            stringArray = new String[]{string2};
        } else {
            object = new String[stringArray.length + 1];
            object[0] = string2;
            System.arraycopy(stringArray, 0, object, 1, stringArray.length);
            stringArray = object;
        }
        object = new C02347_Tq(this, c03331_aMS, c02391_Uh, n02956_a);
        if (bl) {
            AtomicReference<C02178_Qg> atomicReference = new AtomicReference<C02178_Qg>();
            C02332_Tb c02332_Tb = new C02332_Tb(this, c03331_aMS, atomicReference);
            if (c03331_aMS.cRK == null || c03331_aMS.cRK.length == 0) {
                this.a(c02172_Qa, n02956_a, stringArray, (V[])new String[]{""}, (C02396_Um)object, c02332_Tb);
                this.aJJ.Tq().setDisabled(true);
            } else {
                this.a(c02172_Qa, n02956_a, stringArray, (V[])c03331_aMS.cRK, (C02396_Um)object, c02332_Tb);
            }
            C02178_Qg c02178_Qg = (C02178_Qg)this.aJJ.Tq();
            atomicReference.set(c02178_Qg);
            c02178_Qg.u(c03331_aMS.bGP());
        } else {
            AtomicReference<C02175_Qd> atomicReference = new AtomicReference<C02175_Qd>();
            C02333_Tc c02333_Tc = new C02333_Tc(this, c03331_aMS, atomicReference);
            if (c03331_aMS.cRK == null) {
                this.b(c02172_Qa, n02956_a, stringArray, (V[])new String[]{"ON", "OFF"}, (C02396_Um)object, c02333_Tc);
            } else if (c03331_aMS.cRK.length == 0) {
                this.b(c02172_Qa, n02956_a, stringArray, (V[])new String[]{""}, (C02396_Um)object, c02333_Tc);
                this.aJJ.Tq().setDisabled(true);
            } else {
                this.b(c02172_Qa, n02956_a, stringArray, (V[])c03331_aMS.cRK, (C02396_Um)object, c02333_Tc);
            }
            C02175_Qd c02175_Qd = (C02175_Qd)this.aJJ.Tq();
            atomicReference.set(c02175_Qd);
            c02175_Qd.s(c03331_aMS.bGP());
            c02175_Qd.c(new C02334_Td(this, c02175_Qd, c02333_Tc));
        }
        if (c03331_aMS.bGR()) {
            this.aJJ.Tq().setDisabled(true);
        }
    }

    private <O> int a(C02108_PP.N02956_a n02956_a, Collection<O> collection, int n, N03132_a<O> n03132_a) {
        int n2;
        int n3 = 12;
        int n4 = 43;
        int n5 = 30;
        int n6 = collection.size();
        int n7 = (C05125_db.minecraft.UK() - 12) / (n02956_a.width + 1);
        int n8 = (C05125_db.minecraft.UL() - 73) / (n02956_a.height + 1);
        int n9 = Math.max(n, Math.min((int)Math.round((double)n6 / (double)n8), n7));
        int n10 = n2 = -((n02956_a.width + 1) / 2) * (n9 - 1);
        int n11 = 30;
        int n12 = 0;
        int n13 = 0;
        for (O o : collection) {
            if (!n03132_a.a(new C02172_Qa(n10, n11).TA().TD(), n02956_a, o)) continue;
            n10 += n02956_a.width + 1;
            n13 = Math.max(n13, n11);
            if (++n12 != n9) continue;
            n12 = 0;
            n10 = n2;
            n11 += n02956_a.height + 1;
        }
        return n13 + n02956_a.height;
    }

    private <V> void a(C02172_Qa c02172_Qa, C02108_PP.N02956_a n02956_a, @Nullable String[] stringArray, V[] VArray, C02396_Um<V> c02396_Um, C02392_Ui<V> c02392_Ui) {
        this.aJJ.a(c02172_Qa, n02956_a, VArray, c02396_Um, c02392_Ui);
        if (stringArray != null && stringArray.length != 0) {
            this.aJJ.a(false, stringArray);
        }
    }

    private <V> void b(C02172_Qa c02172_Qa, C02108_PP.N02956_a n02956_a, @Nullable String[] stringArray, V[] VArray, C02396_Um<V> c02396_Um, C02392_Ui<V> c02392_Ui) {
        this.aJJ.b(c02172_Qa, n02956_a, VArray, c02396_Um, c02392_Ui);
        if (stringArray != null && stringArray.length != 0) {
            this.aJJ.a(false, stringArray);
        }
    }

    private void a(C02172_Qa c02172_Qa, C02108_PP.N02956_a n02956_a, String string, @Nullable String[] stringArray, C02392_Ui<String> c02392_Ui) {
        this.aJJ.a(string, c02172_Qa, n02956_a, c02392_Ui);
        if (stringArray != null && stringArray.length != 0) {
            this.aJJ.a(false, stringArray);
        }
    }

    private String a(String string, @Nullable String string2, C02391_Uh c02391_Uh, C02108_PP.N02956_a n02956_a, boolean bl) {
        String string3;
        String string4 = this.a("option." + string, string, c02391_Uh);
        String string5 = this.a("prefix." + string, "", c02391_Uh);
        String string6 = this.a("suffix." + string, "", c02391_Uh);
        String string7 = string3 = string2 == null ? "" : this.a("value." + string + "." + string2, null, c02391_Uh);
        if (string3 == null) {
            string3 = this.a("value." + string + "." + string2 + "f", string2, c02391_Uh);
        }
        if (!string3.trim().isEmpty()) {
            string3 = ": " + string5 + string3 + string6;
        }
        String string8 = string4 + string3;
        if (!bl) {
            return string8;
        }
        return this.i(string8, n02956_a.width - 3);
    }

    private String i(String string, int n) {
        List<String> list;
        boolean bl;
        boolean bl2 = true;
        int n2 = string.lastIndexOf(":");
        if (n2 == -1) {
            n2 = string.length() - 1;
        }
        StringBuilder stringBuilder = new StringBuilder(string);
        while (n2 > 0 & (bl = C05125_db.minecraft.UP().cq(stringBuilder.toString()) >= n)) {
            char c2;
            if (bl2) {
                bl2 = false;
                stringBuilder.setLength(0);
                stringBuilder.append(string.replace(": ", ":").replaceAll("\\.+", "").replaceAll("\\s+", " "));
                n2 = stringBuilder.toString().lastIndexOf(":");
                if (n2 != -1) continue;
                n2 = stringBuilder.length() - 1;
                continue;
            }
            int n3 = n2--;
            char c3 = stringBuilder.charAt(n3);
            char c4 = stringBuilder.charAt(n2);
            if (Character.isWhitespace(c4) || (c2 = Character.toLowerCase(c3)) != 'a' && c2 != 'e' && c2 != 'i' && c2 != 'o' && c2 != 'u') continue;
            stringBuilder.deleteCharAt(n3);
        }
        if (bl && (list = C05125_db.minecraft.UP().l(string, n - 8)).size() > 1) {
            stringBuilder.setLength(0);
            stringBuilder.append(list.get(0)).append("...");
        }
        return stringBuilder.toString();
    }

    private String a(String string, String string2, C02391_Uh c02391_Uh) {
        String string3 = c02391_Uh.translate(string, new Object[0]);
        if (string.equals(string3) || string3 == null) {
            return string2;
        }
        return string3;
    }

    static /* synthetic */ int a(C02277_SZ c02277_SZ) {
        return c02277_SZ.maxY;
    }

    static /* synthetic */ C02108_PP b(C02277_SZ c02277_SZ) {
        return c02277_SZ.aJJ;
    }

    static /* synthetic */ Logger LC() {
        return LOGGER;
    }

    static /* synthetic */ String a(C02277_SZ c02277_SZ, String string, String string2, C02391_Uh c02391_Uh) {
        return c02277_SZ.a(string, string2, c02391_Uh);
    }

    static /* synthetic */ C03330_aMR c(C02277_SZ c02277_SZ) {
        return c02277_SZ.aJH;
    }

    static /* synthetic */ AtomicReference d(C02277_SZ c02277_SZ) {
        return c02277_SZ.aJI;
    }

    static /* synthetic */ void a(C02277_SZ c02277_SZ, C02172_Qa c02172_Qa, C02108_PP.N02956_a n02956_a, C03331_aMS c03331_aMS, boolean bl, C02391_Uh c02391_Uh) {
        c02277_SZ.a(c02172_Qa, n02956_a, c03331_aMS, bl, c02391_Uh);
    }

    static /* synthetic */ void a(C02277_SZ c02277_SZ, C02172_Qa c02172_Qa, C02108_PP.N02956_a n02956_a, String string, String[] stringArray, C02392_Ui c02392_Ui) {
        c02277_SZ.a(c02172_Qa, n02956_a, string, stringArray, c02392_Ui);
    }

    static /* synthetic */ String a(C02277_SZ c02277_SZ, String string, String string2, C02391_Uh c02391_Uh, C02108_PP.N02956_a n02956_a, boolean bl) {
        return c02277_SZ.a(string, string2, c02391_Uh, n02956_a, bl);
    }

    private static interface N03132_a<O> {
        public boolean a(C02172_Qa var1, C02108_PP.N02956_a var2, O var3);
    }
}

