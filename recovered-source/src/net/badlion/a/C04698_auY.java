/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02446_Vj;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04697_auX;
import net.badlion.a.C04699_auZ;
import net.badlion.a.C04753_ava;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05167_eQ;
import net.badlion.a.C05244_fo;
import net.badlion.a.C05246_fq;
import net.badlion.a.C05284_gb;
import net.badlion.a.C05521_l;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06942_ab;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableInt;

public class C04698_auY
extends C06681_bF {
    private static final Comparator<C04697_auX> cik;
    private static final List<C04697_auX> cil;
    private static final List<C04697_auX> cim;
    private static List<C04697_auX> cin;
    private static boolean cio;
    private final transient C02444_Vh cip;
    private final transient C02444_Vh ciq;
    private final transient MutableInt[] bEK;
    private transient int bEO;
    @C02746_aBQ
    private final MutableDouble logPersist = new MutableDouble(3.35);
    @C02746_aBQ
    private final C02797_aCO pickupColor = new C02797_aCO(-11141291);
    @C02746_aBQ
    private final C02797_aCO dropColor = new C02797_aCO(-43691);

    public C04698_auY() {
        super(C01883_LC.cW("Item Tracker"), C01883_LC.cW("Display items you've recently dropped or picked up"), false, new C02618_Yw[0]);
        this.a(C05284_gb.GRAPHICS);
        this.names.add("Item History");
        this.bEK = new MutableInt[10];
        for (int i = 0; i < this.bEK.length; ++i) {
            this.bEK[i] = new MutableInt(-1);
        }
        this.cip = C05125_db.minecraft.UX().b(C02449_Vm.BEEF);
        this.ciq = C05125_db.minecraft.UX().b(C02449_Vm.STONE_SWORD);
        this.h(new C04991_b(C05521_l.BOTTOM_RIGHT, 0.284375f, 1.0f, 175.0f, 175.0f, 1920, 1080));
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.WORLD_SWITCH);
        this.registerEvent(C06391_a.CHUNK_LOAD);
        super.init();
    }

    @Override
    public void reset() {
        this.logPersist.setValue(3.35);
        this.pickupColor.setColor(-11141291);
        this.dropColor.setColor(-43691);
        super.reset();
    }

    @Override
    public void bdr() {
        super.bdr();
        this.box.setSize(152.0f, 152.0f);
    }

    @Override
    public void onEvent(Event event) {
        if (cio && event instanceof C05246_fq) {
            List<C04697_auX> list = C04698_auY.biQ();
            if (cin != null) {
                List<C04697_auX> list2 = C04698_auY.a(cin, list);
                for (C04697_auX c04697_auX : list2) {
                    C04697_auX c04697_auX2 = C04698_auY.a(cil, c04697_auX);
                    c04697_auX2.ao(System.currentTimeMillis());
                }
            }
            cin = list;
            this.pickupColor.awr();
            this.dropColor.awr();
        } else if (event instanceof C05244_fo && ((C05244_fo)event).kw().lb()) {
            cin = null;
            cio = false;
        } else if (event instanceof C05167_eQ) {
            cio = true;
        }
        super.onEvent(event);
    }

    @Override
    public void setEnabled(boolean bl) {
        super.setEnabled(bl);
        cio = true;
    }

    @Override
    protected void eF(boolean bl) {
        if (C05125_db.getInstance().fD().isOpen()) {
            this.aDZ();
            this.bEO = 0;
            C06920_aF.glPushMatrix();
            this.a("+2 ", this.cip.aaR(), 0.0f, 0.0f, true, this.pickupColor);
            this.a("-1 ", this.ciq.aaR(), 0.0f, 10.0f, true, this.dropColor);
            C06920_aF.glPopMatrix();
            this.aEa();
            return;
        }
        cim.clear();
        long l = System.currentTimeMillis();
        Iterator<C04697_auX> iterator = cil.iterator();
        while (iterator.hasNext()) {
            C04697_auX c04697_auX = iterator.next();
            if (c04697_auX.getCount() == 0 || (double)(l - c04697_auX.getTimestamp()) > this.logPersist.getValue() * 1000.0) {
                iterator.remove();
                continue;
            }
            int n = Collections.binarySearch(cim, c04697_auX, cik);
            if (n < 0) {
                n = -n - 1;
            }
            cim.add(n, c04697_auX);
        }
        this.fd(true);
        this.bEO = 0;
        int n = 0;
        C06920_aF.glPushMatrix();
        for (C04697_auX c04697_auX : cim) {
            int n2 = c04697_auX.getCount();
            this.a((n2 < 0 ? "" : "+") + c04697_auX.getCount() + " ", c04697_auX.biP().aaR(), 0.0f, (float)(n * 10), false, n2 < 0 ? this.dropColor : this.pickupColor);
            if (++n < 10) continue;
            break;
        }
        C06920_aF.glPopMatrix();
        this.fe(true);
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        c02585_YP.a(C02580_YK.GENERAL).a(new C02661_Zm(C01883_LC.b("Time on Screen", new Object[0]), this.logPersist, 1.0f, 8.0f, 0.05f), new C02657_Zi(C01883_LC.b("Text Shadow", new Object[0]), this.getTextModeSettings().jp()), new C02657_Zi(C01883_LC.b("Badlion Font", new Object[0]), this.getTextModeSettings().iG()), new C02657_Zi(C01883_LC.b("Vanilla Font", new Object[0]), this.getTextModeSettings().jn(), new C04699_auZ(this)));
        c02585_YP.a(C02580_YK.COLOR).a(new C02659_Zk(C01883_LC.b("Pick-up", new Object[0]), this.pickupColor), new C02659_Zk(C01883_LC.b("Drop", new Object[0]), this.dropColor));
        return c02585_YP.r(this);
    }

    private void a(String string, C02555_Xm c02555_Xm, float f2, float f3, boolean bl, C02797_aCO c02797_aCO) {
        if (c02797_aCO == null) {
            c02797_aCO = this.getTextModeSettings().jK();
        }
        C02555_Xm c02555_Xm2 = C06942_ab.mp(string);
        c02555_Xm2.s(c02555_Xm);
        this.a(this.bEK[this.bEO++], f2, f3, c02555_Xm2, this.getTextModeSettings().iG().isTrue(), this.getTextModeSettings().jp().isTrue(), c02797_aCO);
    }

    private static List<C04697_auX> biQ() {
        C02444_Vh c02444_Vh;
        C02446_Vj c02446_Vj = C05125_db.minecraft.UQ().YN();
        ArrayList<C04697_auX> arrayList = new ArrayList<C04697_auX>();
        C02444_Vh c02444_Vh2 = c02446_Vj.abk();
        if (!c02444_Vh2.isEmpty()) {
            C04698_auY.a(arrayList, new C04697_auX(c02444_Vh2));
        }
        if (!(c02444_Vh = c02446_Vj.abm()).isEmpty()) {
            C04698_auY.a(arrayList, new C04697_auX(c02444_Vh));
        }
        for (C02444_Vh object2 : c02446_Vj.abl()) {
            if (object2.isEmpty()) continue;
            C04698_auY.a(arrayList, new C04697_auX(object2));
        }
        boolean bl = C04617_asx.isOnSkyblock();
        List<C02444_Vh> list = c02446_Vj.getContents();
        for (int i = 0; i < list.size(); ++i) {
            C02444_Vh c02444_Vh3;
            if (bl && i == 8 || (c02444_Vh3 = list.get(i)).isEmpty()) continue;
            C04698_auY.a(arrayList, new C04697_auX(c02444_Vh3));
        }
        return arrayList;
    }

    private static List<C04697_auX> a(List<C04697_auX> list, List<C04697_auX> list2) {
        C04697_auX c04697_auX;
        ArrayList<C04697_auX> arrayList = new ArrayList<C04697_auX>();
        int n = list.size() - 1;
        int n2 = list2.size() - 1;
        while (n != -1 && n2 != -1) {
            C04697_auX c04697_auX2;
            c04697_auX = list.get(n);
            int n3 = c04697_auX.a(c04697_auX2 = list2.get(n2));
            if (n3 > 0) {
                C04698_auY.a(arrayList, new C04697_auX(c04697_auX.biP(), -c04697_auX.getCount()));
                --n;
                continue;
            }
            if (n3 < 0) {
                C04698_auY.a(arrayList, new C04697_auX(c04697_auX2));
                --n2;
                continue;
            }
            int n4 = c04697_auX2.getCount() - c04697_auX.getCount();
            if (n4 != 0) {
                C04698_auY.a(arrayList, new C04697_auX(c04697_auX.biP(), n4));
            }
            --n;
            --n2;
        }
        while (n != -1) {
            c04697_auX = list.get(n);
            C04698_auY.a(arrayList, new C04697_auX(c04697_auX.biP(), -c04697_auX.getCount()));
            --n;
        }
        while (n2 != -1) {
            c04697_auX = list2.get(n2);
            C04698_auY.a(arrayList, new C04697_auX(c04697_auX));
            --n2;
        }
        return arrayList;
    }

    private static C04697_auX a(List<C04697_auX> list, C04697_auX c04697_auX) {
        int n = Collections.binarySearch(list, c04697_auX);
        if (n >= 0) {
            C04697_auX c04697_auX2 = list.get(n);
            c04697_auX2.hm(c04697_auX2.getCount() + c04697_auX.getCount());
            return c04697_auX2;
        }
        n = -n - 1;
        list.add(n, c04697_auX);
        return c04697_auX;
    }

    static {
        cil = new ArrayList<C04697_auX>();
        cim = new ArrayList<C04697_auX>();
        cik = new C04753_ava();
    }
}

