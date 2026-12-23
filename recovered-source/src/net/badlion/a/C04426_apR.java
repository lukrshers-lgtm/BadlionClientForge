/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.io.InputStream;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02382_UY;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C02464_WA;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C02513_Wx;
import net.badlion.a.C02514_Wy;
import net.badlion.a.C02515_Wz;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04084_aiu;
import net.badlion.a.C04087_aix;
import net.badlion.a.C04427_apS;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05165_eO;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05244_fo;
import net.badlion.a.C05405_iq;
import net.badlion.a.C05521_l;
import net.badlion.a.C06223_yM;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C06930_aP;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C04426_apR
extends C04084_aiu {
    private static final Logger LOGGER = LogManager.getLogger(C04426_apR.class);
    private static final AtomicReference<C04087_aix> bMG = new AtomicReference<Object>(null);
    private static final AtomicReference<C04087_aix> bMH = new AtomicReference<Object>(null);
    public static final C02444_Vh bMI = C05125_db.minecraft.UX().b(C02449_Vm.PAPER);
    public static final C02444_Vh bMJ = C05125_db.minecraft.UX().b(C02382_UY.IRON_BLOCK);
    public static final C02444_Vh bMK = C05125_db.minecraft.UX().b(C02382_UY.EMERALD_BLOCK);
    public static final C02444_Vh bML = C05125_db.getInstance().fr().is1_14AndUp() ? C05125_db.minecraft.UX().b(C02449_Vm.LIME_DYE) : C05125_db.minecraft.UX().a(C02449_Vm.DYE, 1, 10);
    private static final C02797_aCO afV = new C02797_aCO(-1);
    private static int axv = 0;
    private static long bxF = 0L;
    private static volatile boolean Nd = false;
    private static volatile Boolean bMM = null;
    private transient boolean bMN = false;

    public C04426_apR() {
        super("BingoMod", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
        this.h(new C04991_b(C05521_l.TOP_LEFT, 0.0f, 0.0f, 191.0f, 191.0f, 1920, 1080));
    }

    @Override
    public void init() {
        super.init();
        this.setDynamicallyEnabled();
        this.registerEvent(C06391_a.TICK_EVENT);
        this.registerEvent(C06391_a.CHAT_RECEIVED);
        this.registerEvent(C06391_a.WORLD_SWITCH);
    }

    @Override
    public void onEvent(Event event) {
        Object object;
        C04087_aix c04087_aix;
        C05244_fo c05244_fo;
        if (event instanceof C05223_fT && this.isEnabled()) {
            long l;
            if (!Nd && bMG.get() == null && (l = System.currentTimeMillis()) - bxF > 30000L) {
                bxF = l;
                C04426_apR.aVz();
            }
            if ((axv = (axv + 1) % 20) == 0) {
                this.aVB();
            }
        }
        if (event instanceof C05244_fo && (c05244_fo = (C05244_fo)event).kw().lb() && this.bMN) {
            this.bMN = false;
            C04426_apR.aVz();
        }
        if (event instanceof C05165_eO && (c04087_aix = this.fT(false)) != null) {
            String string = ((C05165_eO)event).kE().ajq();
            object = null;
            if (string.startsWith("BINGO GOAL COMPLETE! ")) {
                object = string.substring("BINGO GOAL COMPLETE! ".length());
            }
            if (string.startsWith("COMMUNITY GOAL COMPLETE! ")) {
                object = string.substring("COMMUNITY GOAL COMPLETE! ".length());
            }
            if (object != null) {
                for (C04087_aix.N05222_c n05222_c : c04087_aix.data.goals) {
                    if (!((String)object).equals(n05222_c.name)) continue;
                    n05222_c.unlocked = true;
                    n05222_c.cached.lore = null;
                    n05222_c.cached.width = 0.0f;
                }
                this.bMN = true;
            }
        }
        if (event instanceof C05206_fC && this.isEnabled()) {
            if (bMM == null) {
                this.aVB();
            }
            C04083_ait c04083_ait = this.getActiveModProfile().getSkyblockAddons();
            if (!c04083_ait.bingoHelperShowOnlyInBingo.isTrue() || bMM != null && bMM.booleanValue()) {
                boolean bl;
                if (this.box.getHeight() != this.box.getWidth()) {
                    this.bfA();
                }
                if ((object = this.fT(bl = C05125_db.getInstance().fD().isOpen())) != null && ((C04087_aix)object).data.isBingoActive && ((C04087_aix)object).data.goals.size() == 25) {
                    Object object2;
                    Object object3;
                    int n;
                    int n2 = 128;
                    float f2 = 0.5f;
                    int n3 = (int)(128.0f * f2);
                    int n4 = 3;
                    this.aDZ();
                    C05125_db.iW.r(n4, n4, 1.0f);
                    C06930_aP.c(0.0, 0.0, n3, n3, 0x55000000);
                    C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
                    C05125_db.iY.b(0, 0, n3, n3, afV);
                    C05125_db.iW.y((double)f2 * 1.2, (double)f2 * 1.2, 1.0);
                    C05125_db.iW.s(0.0f, 0.0f, 5.0f);
                    int n5 = 0;
                    for (n = 0; n < 5; ++n) {
                        for (int i = 0; i < 5; ++i) {
                            object3 = ((C04087_aix)object).data.goals.get(n5);
                            object2 = ((C04087_aix.N05222_c)object3).tiers != null && !((C04087_aix.N05222_c)object3).tiers.isEmpty() ? (((C04087_aix.N05222_c)object3).unlocked ? bMK : bMJ) : (((C04087_aix.N05222_c)object3).unlocked ? bML : bMI);
                            this.a((C02444_Vh)object2, i * 20 + 5, n * 20 + 5);
                            ++n5;
                        }
                    }
                    n = 0;
                    C02508_Ws c02508_Ws = C05125_db.minecraft.UT();
                    if (c02508_Ws != null) {
                        if (c02508_Ws.afV()) {
                            n = 1;
                        } else {
                            C06223_yM c06223_yM;
                            object3 = C05125_db.getInstance().fI().zZ();
                            object2 = object3.iterator();
                            while (object2.hasNext() && (c06223_yM = (C06223_yM)object2.next()) instanceof C05405_iq) {
                            }
                        }
                    }
                    if (n != 0) {
                        int n6;
                        int n7;
                        int n8 = C05125_db.minecraft.kY();
                        int n9 = C05125_db.minecraft.UJ() - C05125_db.minecraft.kZ();
                        int n10 = (int)this.du((int)Math.round((double)this.ayh() * this.getScaleX()));
                        int n11 = (int)this.dv((int)Math.round((double)this.ayg() * this.getScaleY()));
                        int n12 = n8 - n10;
                        int n13 = n9 - n11;
                        n12 = (int)((double)n12 / this.getScaleX());
                        n13 = (int)((double)n13 / this.getScaleY());
                        if (n12 >= 0 && n12 <= 191 && n13 >= 0 && n13 <= 191 && (n5 = (n7 = n13 / 38) * 5 + (n6 = n12 / 38)) < ((C04087_aix)object).data.goals.size()) {
                            C04087_aix.N05222_c n05222_c = ((C04087_aix)object).data.goals.get(n5);
                            if (n05222_c.cached.lore == null) {
                                List<String> list = C04426_apR.a(n05222_c);
                                n05222_c.cached.lore = C06942_ab.aP(list);
                            }
                            float f3 = n8 + 10;
                            float f4 = n9 + 20;
                            int n14 = Math.max(50, (int)(n05222_c.cached.width + 8.0f));
                            int n15 = n05222_c.cached.lore.size() * 9 + 2;
                            int n16 = (int)((double)n14 * this.getScaleX() * (double)1.8f);
                            int n17 = (int)((double)n15 * this.getScaleY() * (double)1.8f);
                            int n18 = C05125_db.minecraft.UI();
                            int n19 = C05125_db.minecraft.UJ();
                            if (f3 + (float)n16 > (float)n18) {
                                f3 = n18 - n16;
                            }
                            if (f4 + (float)n17 > (float)n19) {
                                f4 = n19 - n17;
                            }
                            if (f3 < 0.0f) {
                                f3 = 0.0f;
                            }
                            if (f4 < 0.0f) {
                                f4 = 0.0f;
                            }
                            f3 -= (float)n10;
                            f4 -= (float)n11;
                            f3 = (float)((double)f3 / this.getScaleX());
                            f4 = (float)((double)f4 / this.getScaleY());
                            this.a((int)(f3 /= 1.8f), (int)(f4 /= 1.8f), n14, n15, n05222_c.cached.lore);
                        }
                    }
                    this.aEa();
                }
            }
        }
        super.onEvent(event);
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.bingoHelper.isTrue() && C04617_asx.isOnSkyblock();
    }

    @Override
    public void setDisabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        c04083_ait.bingoHelper.setValue(false);
        super.setDisabled();
    }

    @Override
    public String aDQ() {
        return C01883_LC.b("Bingo Helper", new Object[0]);
    }

    @Override
    public int ayg() {
        return (int)this.defaultBox.getHeight();
    }

    @Override
    public int ayh() {
        return (int)this.defaultBox.getWidth();
    }

    public static List<String> a(C04087_aix.N05222_c n05222_c) {
        ArrayList<String> arrayList = new ArrayList<String>();
        boolean bl = n05222_c.tiers != null && !n05222_c.tiers.isEmpty();
        arrayList.add((Object)((Object)(bl && !n05222_c.unlocked ? C02489_WZ.YELLOW : C02489_WZ.GREEN)) + n05222_c.name);
        if (bl) {
            arrayList.add((Object)((Object)C02489_WZ.DARK_GRAY) + "Community Goal");
        } else {
            arrayList.add((Object)((Object)C02489_WZ.DARK_GRAY) + "Personal Goal");
        }
        if (n05222_c.lore != null && !n05222_c.lore.isEmpty()) {
            arrayList.add("");
            String string = n05222_c.lore;
            if (bl) {
                double d2 = 0.0;
                for (double d3 : n05222_c.tiers) {
                    d2 = n05222_c.progress;
                    if (!(n05222_c.progress < d3)) continue;
                    break;
                }
                string = string.replace("%count%", C04426_apR.am(d2));
            }
            arrayList.addAll(C04426_apR.ja(string));
        }
        if (bl) {
            int n = 0;
            int n2 = 100;
            for (double d4 : n05222_c.tiers) {
                if (n05222_c.progress >= d4) {
                    ++n;
                    continue;
                }
                n2 = (int)(n05222_c.progress / Math.max(1.0, d4) * 100.0);
                break;
            }
            if (n != 0) {
                arrayList.set(0, (String)arrayList.get(0) + " " + C04426_apR.gB(n));
            }
            arrayList.add("");
            arrayList.add((Object)((Object)C02489_WZ.GRAY) + "Progress: " + (Object)((Object)C02489_WZ.YELLOW) + n2 + (Object)((Object)C02489_WZ.GOLD) + "%");
        }
        arrayList.add("");
        if (n05222_c.unlocked) {
            arrayList.add((Object)((Object)C02489_WZ.GREEN) + "GOAL REACHED");
        } else {
            arrayList.add((Object)((Object)C02489_WZ.RED) + "You have not reached this");
            arrayList.add((Object)((Object)C02489_WZ.RED) + "goal!");
        }
        for (String string : arrayList) {
            if (string.isEmpty()) continue;
            n05222_c.cached.width = Math.max(n05222_c.cached.width, C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 8.0f, string));
        }
        return arrayList;
    }

    private static String am(double d2) {
        long l = (long)d2;
        if (l < 5000L) {
            return String.valueOf(d2);
        }
        if (l < 1000000L) {
            return l / 1000L + "k";
        }
        if (l < 1000000000L) {
            return l / 1000000L + "M";
        }
        return l / 1000000000L + "B";
    }

    private C04087_aix fT(boolean bl) {
        if (bl) {
            C04087_aix c04087_aix = bMH.get();
            if (c04087_aix == null) {
                try (InputStream inputStream = C07072_x.getResourceAsStream("blc/skyblock/default-bingo-data.json");){
                    if (inputStream == null) {
                        throw new IllegalStateException("Default bingo file not found");
                    }
                    c04087_aix = (C04087_aix)C05125_db.iR.fromJson((Reader)C07072_x.j(inputStream), C04087_aix.class);
                }
                catch (Exception exception) {
                    LOGGER.warn("Failed to load default bingo file: " + exception.getMessage());
                    c04087_aix = new C04087_aix();
                }
                bMH.set(c04087_aix);
            }
            return c04087_aix;
        }
        return bMG.get();
    }

    private void a(int n, int n2, int n3, int n4, List<C02555_Xm> list) {
        C05125_db.iW.s(0.0f, 0.0f, 10.0f);
        C05125_db.iY.f(n, n2, n + n3, n2 + n4 + 1, C06910_W.S(255, 50, 0, 50));
        C05125_db.iY.f(n + 1, n2 + 1, n + n3 - 1, n2 + n4, C06910_W.S(255, 0, 0, 0));
        C05125_db.iW.s(n + 3, n2 - 6, 0.0f);
        C05125_db.iW.y(0.5, 0.5, 1.0);
        for (C02555_Xm c02555_Xm : list) {
            C05125_db.iW.s(0.0f, 17.0f, 0.0f);
            C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 0.0f, 0.0f, 16.0f, c02555_Xm);
        }
    }

    private static List<String> ja(String string) {
        ArrayList<String> arrayList = new ArrayList<String>();
        String[] stringArray = string.split(" ");
        StringBuilder stringBuilder = new StringBuilder();
        for (String string2 : stringArray) {
            if (stringBuilder.length() == 0) {
                stringBuilder.append(string2);
                continue;
            }
            int n = stringBuilder.length();
            stringBuilder.append(" ").append(string2);
            if (!(C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 8.0f, stringBuilder.toString()) > 106.111115f)) continue;
            String string3 = stringBuilder.substring(0, n);
            arrayList.add(string3);
            String string4 = C02489_WZ.getLastColors(string3);
            stringBuilder = new StringBuilder(string4 + string2);
        }
        if (stringBuilder.length() != 0) {
            arrayList.add(stringBuilder.toString());
        }
        return arrayList;
    }

    private static void aVz() {
        Nd = true;
        C05125_db.jp.l(new C04427_apS());
    }

    private static String gB(int n) {
        switch (n) {
            case 1: {
                return "I";
            }
            case 2: {
                return "II";
            }
            case 3: {
                return "III";
            }
            case 4: {
                return "IV";
            }
            case 5: {
                return "V";
            }
        }
        return String.valueOf(n);
    }

    public void aVA() {
        bMM = null;
    }

    private void aVB() {
        C02515_Wz c02515_Wz;
        C02514_Wy c02514_Wy;
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ != null && (c02514_Wy = (c02515_Wz = c02374_UQ.Zc()).dr(1)) != null) {
            boolean bl = C05125_db.getInstance().fr().ordinal() >= C02749_aBT.v1_14.ordinal();
            List<C02513_Wx> list = c02515_Wz.a(c02514_Wy);
            for (C02513_Wx c02513_Wx : list) {
                C02464_WA c02464_WA;
                String string;
                String string2 = c02513_Wx.getPlayerName();
                if (string2 == null || string2.startsWith("#") || !(string = C02489_WZ.getTextWithoutFormattingCodes((c02464_WA = c02515_Wz.eq(string2)) == null ? string2 : c02464_WA.bd(bl ? "" : c02513_Wx.agi()))).contains("\u24b7 Bingo")) continue;
                bMM = true;
                return;
            }
            bMM = false;
        }
    }

    static /* synthetic */ Logger access$000() {
        return LOGGER;
    }

    static /* synthetic */ AtomicReference aVC() {
        return bMG;
    }

    static /* synthetic */ boolean fU(boolean bl) {
        Nd = bl;
        return Nd;
    }
}

