/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02379_UV;
import net.badlion.a.C02419_VI;
import net.badlion.a.C02480_WQ;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02505_Wp;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C03673_abG;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04441_apg;
import net.badlion.a.C04442_aph;
import net.badlion.a.C04443_api;
import net.badlion.a.C04445_apk;
import net.badlion.a.C04446_apl;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C07004_bk;
import net.badlion.clientcommon.util.C07027_cb;
import org.apache.commons.lang3.mutable.MutableInt;

public class C04444_apj {
    public static final int bFl = 25;
    private static final int bFm = 9;
    private static final int bFn = 3;
    private static final int bFo = 6;
    private List<MutableInt> XI = new ArrayList<MutableInt>();
    private int bFp = 0;

    /*
     * WARNING - void declaration
     */
    public boolean apO() {
        void var5_10;
        int n;
        Object object;
        Iterator iterator;
        Iterable<C02555_Xm.N03441_a> iterable;
        if (!C04083_ait.bhB.isEnabled()) {
            return false;
        }
        List<C04441_apg> list = C04083_ait.bhB.aSC();
        if (list == null) {
            return false;
        }
        C03673_abG c03673_abG = C05125_db.getInstance().getWrapper().getActiveModProfile().getPlayerList();
        int n2 = 0;
        for (C04441_apg object3 : list) {
            n2 = Math.max(n2, object3.aSz().size());
        }
        int n22 = 0;
        for (C04441_apg c04441_apg : list) {
            n22 += c04441_apg.getMaxWidth() + 6;
        }
        n22 -= 6;
        int n3 = n2 * 9;
        C02505_Wp c02505_Wp = C05125_db.minecraft.UU().afw();
        ArrayList<String> arrayList = null;
        if (!c03673_abG.arM() && (iterable = c02505_Wp.afB()) != null) {
            arrayList = new ArrayList<String>(Arrays.asList(((C02555_Xm)iterable).ajr().split("\n")));
            iterator = arrayList.iterator();
            while (iterator.hasNext()) {
                object = (String)iterator.next();
                if (((String)object).contains("HYPIXEL.NET")) continue;
                iterator.remove();
            }
            n = n3 + (arrayList.size() * 9 + 3);
        }
        iterable = null;
        if (!c03673_abG.arN() && (iterator = c02505_Wp.afC()) != null) {
            iterable = new ArrayList<String>(Arrays.asList(((C02555_Xm)((Object)iterator)).ajr().split("\n")));
            object = iterable.iterator();
            while (object.hasNext()) {
                String string = (String)object.next();
                if (string.contains("HYPIXEL.NET")) continue;
                object.remove();
            }
            var5_10 = n + (iterable.size() * 9 + 3);
        }
        iterator = new C07027_cb();
        int n4 = ((C07027_cb)((Object)iterator)).bCP() / 2;
        if (c03673_abG.arJ() != C03673_abG.N04752_a.AUTO) {
            n4 = (int)((float)(C05125_db.minecraft.UI() / c03673_abG.arJ().getScaleFactor()) / 2.0f);
            float f2 = 1.0f / (float)C07027_cb.bCU() * (float)c03673_abG.arJ().getScaleFactor();
            C06920_aF.glPushMatrix();
            C06920_aF.glScalef(f2, f2, 1.0f);
        }
        this.bFp = 0;
        int n5 = n4 - n22 / 2;
        int n6 = 10;
        C05125_db.iY.f(n5 - 6, n6 - 3, n4 + n22 / 2 + 6, 10 + var5_10 + 3, c03673_abG.arC());
        int n7 = n6;
        if (arrayList != null) {
            for (String string : arrayList) {
                this.a(string, (float)n5 + (float)n22 / 2.0f - this.iC(string) / 2.0f, n7, c03673_abG.arW());
                n7 += 9;
            }
            n7 += 3;
        }
        Object object2 = null;
        if (c03673_abG.arI()) {
            block10: for (C04441_apg c04441_apg : list) {
                for (C04442_aph c04442_aph : c04441_apg.aSz()) {
                    C02419_VI c02419_VI;
                    C04443_api.N05640_a n05640_a;
                    if (c04442_aph.aSB() != C04446_apl.PLAYER || (n05640_a = C04443_api.iB(C02489_WZ.getTextWithoutFormattingCodes(c04442_aph.getText()))) == null || n05640_a.getPlayerName() == null || (c02419_VI = C05125_db.minecraft.UZ().eb(n05640_a.getPlayerName())) == null || !c02419_VI.getId().equals(C05125_db.minecraft.UQ().WM())) continue;
                    object2 = c04442_aph;
                    break block10;
                }
            }
        }
        int n8 = n5;
        for (C04441_apg c04441_apg : list) {
            void var15_28;
            List<C04442_aph> list2 = c04441_apg.aSz();
            if (object2 != null) {
                list2.remove(object2);
            }
            if (object2 != null && list.indexOf(c04441_apg) == 0) {
                int n9 = 0;
                int n10 = 0;
                for (C04442_aph c04442_aph : list2) {
                    if (c04442_aph.aSB() == C04446_apl.PLAYER) {
                        n10 = n9;
                        break;
                    }
                    ++n9;
                }
                list2.add(n10, (C04442_aph)object2);
            }
            int n11 = n7;
            int n12 = c04441_apg.getMaxWidth();
            C05125_db.iY.f((int)(var15_28 - 3 + true), n11 - 3 + 1, (int)(var15_28 + n12 + 3 - 2), n11 + c04441_apg.aSz().size() * 9 + 3 - 2, c03673_abG.arG());
            for (C04442_aph c04442_aph : list2) {
                Object object3;
                Object object4;
                Object object5;
                void var23_50 = var15_28;
                int n13 = 0;
                if (c04442_aph.aSB() == C04446_apl.PLAYER && (object5 = C04443_api.iB(C02489_WZ.getTextWithoutFormattingCodes(c04442_aph.getText()))) != null && ((C04443_api.N05640_a)object5).getPlayerName() != null) {
                    C02419_VI c02419_VI = C05125_db.minecraft.UZ().eb(((C04443_api.N05640_a)object5).getPlayerName());
                    Object object6 = object4 = c03673_abG.arS() ? c03673_abG.arT() : null;
                    if (object4 == C03673_abG.N04753_b.BEFORE_HEAD_COMPACT && c02419_VI == null) {
                        object4 = null;
                    }
                    if (object4 != null && object4 != C03673_abG.N04753_b.BEFORE_PING) {
                        n13 += c03673_abG.arO() ? 9 : 10;
                    }
                    if (c02419_VI != null) {
                        object3 = C05125_db.minecraft.kA().q(c02419_VI.getId());
                        if (c03673_abG.arZ() && c02419_VI.getId().equals(C05125_db.minecraft.UQ().WM())) {
                            C05125_db.iY.f((int)(var15_28 - 3 + true), n11, (int)(var15_28 + n12 + 3 - 2), n11 + 9 - 1, c03673_abG.asa());
                        }
                        if (object4 != null) {
                            void var29_57 = var15_28 + 8;
                            if (!c03673_abG.arO() && object4 != C03673_abG.N04753_b.BEFORE_PING) {
                                var29_57 += 2;
                            }
                            switch (C04445_apk.bFq[((Enum)object4).ordinal()]) {
                                case 1: {
                                    C05125_db.getInstance().eY().a(c02419_VI, (int)(var29_57 - n13), n11);
                                    break;
                                }
                                case 2: {
                                    if (C05125_db.getInstance().eY().a(c02419_VI, (int)(var29_57 - n13), n11)) break;
                                    n13 = 0;
                                    break;
                                }
                                case 3: {
                                    C05125_db.getInstance().eY().a(c02419_VI, (int)(var29_57 + n12 - 16), n11);
                                }
                            }
                        }
                        if (!c03673_abG.arO()) {
                            C05125_db.minecraft.UN().q(c02419_VI.ada());
                            C05125_db.iW.adU();
                            C05125_db.iW.aea();
                            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                            C05125_db.iY.b((int)(var15_28 + n13), n11, 8.0f, 8.0f, 8, 8, 8, 8, 64.0f, 64.0f);
                            if (object3 != null && object3.a(C02379_UV.HAT)) {
                                C05125_db.iY.b((int)(var15_28 + n13), n11, 40.0f, 8.0f, 8, 8, 8, 8, 64.0f, 64.0f);
                            }
                        }
                    }
                    if (!c03673_abG.arO()) {
                        var15_28 += 10;
                    }
                }
                if (c04442_aph.aSB() == C04446_apl.TITLE) {
                    this.a(c04442_aph.getText(), (int)((float)var15_28 + (float)n12 / 2.0f - (float)c04442_aph.getWidth() / 2.0f), n11, c03673_abG.arU());
                } else {
                    object5 = c04442_aph.getText();
                    boolean bl = ((String)object5).contains("|");
                    object4 = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
                    if (bl && ((C02615_Yt)object4).isEnabled() && ((C04083_ait)object4).compactTabList.booleanValue() && ((C04083_ait)object4).fancyFont.booleanValue()) {
                        object3 = ((String)object5).split(" ");
                        String string = "";
                        float f3 = (float)(var15_28 + n13 + 2);
                        for (String string2 : object3) {
                            boolean bl2 = string2.contains("|");
                            if (bl2) {
                                this.a(string2, f3, (float)n11 + 2.5f, c03673_abG.arU(), true);
                                f3 = (float)((double)f3 + (double)C05125_db.minecraft.UP().cq(string2) * 1.1);
                            } else {
                                this.a(string2, f3, n11, c03673_abG.arU());
                                f3 = (float)((double)f3 + (double)C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 32.0f, string) * 4.5);
                            }
                            string = string + string2 + " ";
                        }
                    } else {
                        this.a(c04442_aph.getText(), (float)(var15_28 + n13), n11, c03673_abG.arU());
                    }
                }
                n11 += 9;
                var15_28 = var23_50;
            }
            var15_28 += n12 + 6;
        }
        if (iterable != null) {
            int n14 = n6 + var5_10 - iterable.size() * 9;
            for (String string : iterable) {
                void var16_32;
                this.a(string, (float)n5 + (float)n22 / 2.0f - this.iC(string) / 2.0f, (float)var16_32, c03673_abG.arW());
                var16_32 += 9;
            }
        }
        if (c03673_abG.isEnabled() && c03673_abG.arE().isEnabled()) {
            C05125_db.iY.e(n5 - 6, n6 - 3, n4 + n22 / 2 + 6, 10 + var5_10 + 3, c03673_abG.arF().floatValue(), c03673_abG.arE());
        }
        if (c03673_abG.arJ() != C03673_abG.N04752_a.AUTO) {
            C06920_aF.glPopMatrix();
        }
        return true;
    }

    private void a(String string, float f2, float f3, boolean bl) {
        this.a(string, f2, f3, bl, false);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void a(String string, float f2, float f3, boolean bl, boolean bl2) {
        boolean bl3;
        C03673_abG c03673_abG = C05125_db.getInstance().getWrapper().getActiveModProfile().getPlayerList();
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        boolean bl4 = bl3 = !bl2 && (c03673_abG.arK() || c04083_ait.fancyFont.booleanValue() && c04083_ait.compactTabList.booleanValue());
        if (bl3) {
            C06920_aF.glPushMatrix();
            C06920_aF.glTranslatef(f2, f3, 0.0f);
            C06920_aF.glScalef(0.25f, 0.25f, 1.0f);
            C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 0.0f, 0.0f, 32.0f, string, 255, 255, 255, 255, bl);
            C06920_aF.glPopMatrix();
        } else {
            boolean bl5 = C05125_db.minecraft.UP().acf();
            boolean bl6 = c03673_abG.arL();
            C05125_db.minecraft.UP().dF(bl6);
            try {
                if (C05125_db.jn.Mm()) {
                    MutableInt mutableInt;
                    if (this.bFp >= this.XI.size()) {
                        mutableInt = new MutableInt(-1);
                        this.XI.add(mutableInt);
                    } else {
                        mutableInt = this.XI.get(this.bFp);
                    }
                    C05125_db.jn.a(bl6 ? C07004_bk.N08588_b.POST_HUD_VANILLA : C07004_bk.N08588_b.POST_HUD, mutableInt, string, (int)f2, (int)f3, -1, bl);
                } else {
                    C05125_db.minecraft.UP().c(string, f2, f3, -1, bl);
                }
            }
            finally {
                C05125_db.minecraft.UP().dF(bl5);
            }
        }
        ++this.bFp;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public float iC(String string) {
        if (C05125_db.getInstance().getWrapper().getActiveModProfile().getPlayerList().arK()) {
            return C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 32.0f, string) * 0.25f;
        }
        boolean bl = C05125_db.minecraft.UP().acf();
        boolean bl2 = C05125_db.getInstance().getWrapper().getActiveModProfile().getPlayerList().arL();
        C05125_db.minecraft.UP().dF(bl2);
        try {
            float f2 = C05125_db.minecraft.UP().cq(string);
            return f2;
        }
        finally {
            C05125_db.minecraft.UP().dF(bl);
        }
    }

    public static String iD(String string) {
        return C02480_WQ.ey(string).replaceAll("[^a-zA-Z\\d_]+", "");
    }
}

