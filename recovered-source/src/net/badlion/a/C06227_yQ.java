/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  com.google.common.base.Joiner
 *  com.google.common.collect.Lists
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.Nullable
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import com.google.common.base.Function;
import com.google.common.base.Joiner;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.CopyOnWriteArrayList;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01740_IS;
import net.badlion.a.C01778_JD;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02016_Nd;
import net.badlion.a.C02470_WG;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C02509_Wt;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C02614_Ys;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03250_aKr;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.a.C05263_gG;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05295_gm;
import net.badlion.a.C05296_gn;
import net.badlion.a.C05321_hL;
import net.badlion.a.C05328_hS;
import net.badlion.a.C05333_hX;
import net.badlion.a.C05348_hm;
import net.badlion.a.C05405_iq;
import net.badlion.a.C05425_jJ;
import net.badlion.a.C05439_jX;
import net.badlion.a.C05455_jn;
import net.badlion.a.C05491_kW;
import net.badlion.a.C05538_lQ;
import net.badlion.a.C05611_mk;
import net.badlion.a.C05651_nX;
import net.badlion.a.C05687_oG;
import net.badlion.a.C05820_qh;
import net.badlion.a.C05832_qt;
import net.badlion.a.C06000_uB;
import net.badlion.a.C06018_uT;
import net.badlion.a.C06054_vC;
import net.badlion.a.C06067_vP;
import net.badlion.a.C06076_vY;
import net.badlion.a.C06136_wf;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06228_yR;
import net.badlion.a.C06229_yS;
import net.badlion.a.C06230_yT;
import net.badlion.a.C06231_yU;
import net.badlion.a.C06239_yc;
import net.badlion.a.C06242_yf;
import net.badlion.a.C06247_yk;
import net.badlion.a.C06251_yo;
import net.badlion.a.C06295_zf;
import net.badlion.a.C06297_zh;
import net.badlion.a.C06298_zi;
import net.badlion.a.C06299_zj;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.cef.C06337_b;
import net.badlion.clientcommon.util.C06920_aF;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;

public class C06227_yQ {
    private static final C02797_aCO UB = new C02797_aCO(Integer.MIN_VALUE);
    private static final Logger LOGGER = LogManager.getLogger(C06227_yQ.class);
    public static boolean UC = false;
    private static boolean UD = false;
    private static boolean Sb = false;
    private final Map<Class<? extends C06223_yM>, Long> UE = new HashMap<Class<? extends C06223_yM>, Long>();
    private final C02797_aCO backdropColor = new C02797_aCO();
    private final C01778_JD UF = new C01778_JD();
    private final List<C06223_yM> UG = new CopyOnWriteArrayList<C06223_yM>();
    private final Deque<C06223_yM> UH = new ConcurrentLinkedDeque<C06223_yM>();
    private C05405_iq UJ;
    private final C01740_IS UK = new C01740_IS();
    private final C06295_zf UL = new C06295_zf();
    private C06297_zh js;
    private C02016_Nd UM;
    private C06310_zu<?> UN;
    private boolean UO = false;
    private long UQ = -1L;
    public boolean UR;
    private boolean US = false;

    public void init() {
        C06247_yk.yZ();
        this.UK.init();
        this.UJ = new C05405_iq();
        this.UJ.open();
        this.UJ.oT();
    }

    public void registerKeybinds(C02614_Ys c02614_Ys) {
        this.a(c02614_Ys, C05538_lQ.class, C01883_LC.b("Global Search", new Object[0]), C05125_db.getInstance().fu().ht());
        c02614_Ys.a(new C05296_gn(C01883_LC.b("BLC Menu's", new Object[0]), C01883_LC.b("BLC Chat", new Object[0]), C05125_db.getInstance().fu().hu(), new C06228_yR(this)));
        c02614_Ys.a(new C05296_gn(C01883_LC.b("BLC Menu's", new Object[0]), C01883_LC.b("Data Pack Editor", new Object[0]), C05125_db.getInstance().fu().iw(), (Function<Boolean, Boolean>)((Function)bl -> {
            if (bl.booleanValue() && C05125_db.getInstance().fr().is1_16AndUp() && C05125_db.minecraft.Vu()) {
                return this.h(C05491_kW.class);
            }
            return false;
        })));
    }

    public void zS() {
        for (C06223_yM c06223_yM : this.UG) {
            c06223_yM.zo();
        }
    }

    public void render() {
        boolean bl;
        block22: {
            if (C06337_b.enabled()) {
                C06337_b.gB().gC();
            }
            Sb = true;
            if (this.js == null) {
                if (C05125_db.iW.aeB() || C05125_db.iW.aeI()) {
                    this.UM = C05125_db.jm.ax(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
                    this.js = new C06297_zh(this.UM.getId());
                } else {
                    this.js = new C06297_zh(null);
                }
            }
            int n = Math.max(1, C05125_db.minecraft.UI());
            int n2 = Math.max(1, C05125_db.minecraft.UJ());
            boolean bl2 = C05125_db.getInstance().fr().is1_17AndUp();
            bl = C03250_aKr.bDT();
            this.zT();
            if (!bl2) {
                GL11.glViewport((int)0, (int)0, (int)n, (int)n2);
            }
            C06920_aF.matrixMode(5889);
            C06920_aF.glPushMatrix(false);
            C06920_aF.identity();
            C06920_aF.glOrtho(0.0f, n, n2, 0.0f, 1000.0f, 3500.0f);
            C06920_aF.matrixToBuffer(5889);
            C06920_aF.matrixMode(5888);
            C06920_aF.identity();
            C06920_aF.glPushMatrix();
            C06920_aF.identity(false);
            C06920_aF.glPushMatrix();
            C06920_aF.glTranslatef(0.0f, 0.0f, -1900.0f);
            if (bl) {
                C05265_gI.tb = true;
                C05265_gI.tc = -1900.0f;
            }
            C05611_mk c05611_mk = this.r(C05611_mk.class);
            try {
                C06223_yM c06223_yM2;
                C05125_db.iW.aea();
                C05125_db.iW.adU();
                C05125_db.iW.adZ();
                boolean bl3 = true;
                for (C06223_yM c06223_yM2 : this.UG) {
                    if (c05611_mk != null && !c05611_mk.rz() && !(c06223_yM2 instanceof C05611_mk) || c06223_yM2.equals(this.UJ) || this.UH.peek() == c06223_yM2) continue;
                    C06920_aF.glTranslatef(0.0f, 0.0f, 10.0f);
                    C05265_gI.tc += 10.0f;
                    c06223_yM2.render();
                    if (c06223_yM2.rB()) continue;
                    bl3 = false;
                }
                C06223_yM c06223_yM3 = this.UH.peek();
                if (c06223_yM3 != null) {
                    C06920_aF.glTranslatef(0.0f, 0.0f, 10.0f);
                    C05265_gI.tc += 10.0f;
                    c06223_yM3.render();
                    if (!c06223_yM3.rB()) {
                        bl3 = false;
                    }
                }
                if (bl3) {
                    C06920_aF.glTranslatef(0.0f, 0.0f, 10.0f);
                    C05265_gI.tc += 10.0f;
                    this.UJ.render();
                }
                if ((c06223_yM2 = this.UG.get(this.UG.size() - 1)) instanceof C05333_hX || c06223_yM2 instanceof C06239_yc) {
                    this.UL.render();
                } else {
                    this.UL.AA();
                }
                if (!UC) break block22;
                if (c06223_yM3 != null) {
                    c06223_yM3.zp();
                    break block22;
                }
                ListIterator<C06223_yM> listIterator = this.UG.listIterator(this.UG.size());
                while (listIterator.hasPrevious()) {
                    C06223_yM c06223_yM4 = listIterator.previous();
                    if (!c06223_yM4.zp()) continue;
                    break;
                }
            }
            catch (OutOfMemoryError outOfMemoryError) {
                throw outOfMemoryError;
            }
            catch (Throwable throwable) {
                LOGGER.error("Error rendering menus : " + throwable.getMessage(), throwable);
                ArrayList<String> arrayList = new ArrayList<String>();
                for (C06223_yM c06223_yM : this.zZ()) {
                    arrayList.add(c06223_yM.getClass().getName());
                }
                C05125_db.jZ = C05125_db.jZ + "\nmenus: " + Joiner.on((String)",").join(arrayList);
                throw throwable;
            }
            finally {
                C06920_aF.glPopMatrix();
                C05125_db.getInstance().eY().hg(false);
                Sb = false;
            }
        }
        if (bl) {
            C05265_gI.tb = false;
        }
        C05265_gI.ny();
        C05125_db.customFontManager.Ls();
        C06920_aF.glPopMatrix();
        C06920_aF.matrixMode(5889, false);
        C06920_aF.glPopMatrix(false);
        C06920_aF.matrixMode(5888, false);
    }

    private void zT() {
        boolean bl = !(!C02470_WG.aid() && !C02470_WG.aif() || !C05125_db.getInstance().fr().is1_8() && !C05125_db.getInstance().fr().is1_12());
        boolean bl2 = this.Ao();
        if (bl && bl2 && C05125_db.minecraft.Vw().adP() == -1) {
            C05125_db.minecraft.Vw().aU(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
        } else if (bl && !bl2 && C05125_db.minecraft.Vw().adP() != -1) {
            this.UR = true;
            C05125_db.minecraft.Vw().adQ();
            this.UR = false;
        }
    }

    public boolean p(int n, int n2, int n3) {
        boolean bl;
        n = C06227_yQ.aD(n);
        n2 = C06227_yQ.aE(n2);
        boolean bl2 = bl = !C05125_db.minecraft.Vj();
        if (this.UJ.p(n, n2, n3)) {
            return true;
        }
        C06223_yM c06223_yM = this.UH.peek();
        if (c06223_yM == null) {
            ListIterator<C06223_yM> listIterator = this.UG.listIterator(this.UG.size());
            while (listIterator.hasPrevious()) {
                C06223_yM c06223_yM2 = listIterator.previous();
                if (c06223_yM2.equals(this.UJ) || !bl && !c06223_yM2.zw()) continue;
                if (c06223_yM2.p(n, n2, n3)) {
                    return true;
                }
                if (!c06223_yM2.H(n, n2) || c06223_yM2.zR()) continue;
                return false;
            }
        } else {
            return c06223_yM.p(n, n2, n3);
        }
        return false;
    }

    public void G(int n, int n2) {
        C06223_yM c06223_yM;
        n = C06227_yQ.aD(n);
        n2 = C06227_yQ.aE(n2);
        this.UF.setPosition(n, n2);
        boolean bl = !C05125_db.minecraft.Vj();
        boolean bl2 = false;
        if (bl) {
            bl2 = this.UJ.e(n, n2, false);
        }
        if ((c06223_yM = this.UH.peek()) != null) {
            if (bl || c06223_yM.zw()) {
                c06223_yM.e(n, n2, false);
            }
            bl2 = true;
        }
        ListIterator<C06223_yM> listIterator = this.UG.listIterator(this.UG.size());
        while (listIterator.hasPrevious()) {
            C06223_yM c06223_yM2 = listIterator.previous();
            if (c06223_yM2.equals(c06223_yM) || c06223_yM2.equals(this.UJ)) continue;
            if ((bl || c06223_yM2.zw()) && c06223_yM2.e(n, n2, bl2)) {
                bl2 = true;
            }
            if (bl2 || !c06223_yM2.H(n, n2) || c06223_yM2.zR()) continue;
            bl2 = true;
        }
        this.P(n, n2);
    }

    public void P(int n, int n2) {
        if (C05125_db.minecraft.Vj()) {
            return;
        }
        C05263_gG.N06624_a n06624_a = this.UJ.B(n, n2);
        if (n06624_a == null) {
            ListIterator<C06223_yM> listIterator = this.UG.listIterator(this.UG.size());
            C06223_yM c06223_yM = this.UH.peek();
            if (c06223_yM == null) {
                while (listIterator.hasPrevious()) {
                    C06223_yM c06223_yM2 = listIterator.previous();
                    if (!c06223_yM2.H(n, n2) || c06223_yM2.zR()) continue;
                    n06624_a = c06223_yM2.B(n, n2);
                    break;
                }
            } else {
                n06624_a = c06223_yM.B(n, n2);
            }
        }
        if (!this.US || n06624_a != null) {
            C05125_db.getInstance().fE().b(n06624_a == null ? C05263_gG.N06624_a.NORMAL : n06624_a);
        }
    }

    public void aC(int n) {
        boolean bl = !C05125_db.minecraft.Vj();
        boolean bl2 = false;
        if (bl) {
            bl2 = this.UJ.aj(n);
        }
        if (!bl2) {
            C06223_yM c06223_yM = this.UH.peek();
            if (c06223_yM == null) {
                C06223_yM c06223_yM2;
                ListIterator<C06223_yM> object = this.UG.listIterator(this.UG.size());
                while (object.hasPrevious() && ((c06223_yM2 = object.previous()).equals(this.UJ) || !bl && !c06223_yM2.zw() || !c06223_yM2.aj(n))) {
                }
            } else {
                c06223_yM.aj(n);
            }
        }
        for (C06223_yM c06223_yM : this.UG) {
            if (c06223_yM.zG() == null) continue;
            c06223_yM.zG().Dn();
        }
    }

    public boolean a(int n, char c2, boolean bl) {
        return this.a(n, c2, bl, false);
    }

    public boolean a(int n, char c2, boolean bl, boolean bl2) {
        if (bl && n == C05125_db.jG.j(C02565_Xw.N03455_a.KEY_ESCAPE)) {
            boolean bl3 = true;
            if (this.p(C05651_nX.class)) {
                this.o(C05651_nX.class);
                return true;
            }
            if (this.UN != null && this.UN.AW().contains((Object)C01856_Kc.KEY_PRESS)) {
                boolean bl4 = bl3 = !this.UN.d(c2, n);
            }
            if (bl3) {
                this.d(true, true);
                return true;
            }
        }
        if (this.UJ.a(c2, n, bl, bl2)) {
            return true;
        }
        C06223_yM c06223_yM = this.UH.peek();
        if (c06223_yM == null) {
            ListIterator<C06223_yM> listIterator = this.UG.listIterator(this.UG.size());
            while (listIterator.hasPrevious()) {
                C06223_yM c06223_yM2 = listIterator.previous();
                if (c06223_yM2.equals(this.UJ) || !c06223_yM2.a(c2, n, bl, bl2)) continue;
                return true;
            }
        } else {
            return c06223_yM.a(c2, n, bl, bl2);
        }
        return false;
    }

    public boolean h(Class<? extends C06223_yM> clazz) {
        if (C05125_db.minecraft.kA() != null && !C06227_yQ.Ai()) {
            boolean bl;
            C02508_Ws c02508_Ws = C05125_db.minecraft.UT();
            boolean bl2 = bl = C05125_db.getInstance().fr().ordinal() <= C02749_aBT.v1_12.ordinal() && C05125_db.minecraft.isKeyDown(C05125_db.jG.j(C02565_Xw.N03455_a.KEY_F3));
            if (!bl && (c02508_Ws == null || c02508_Ws instanceof C02509_Wt)) {
                long l = System.currentTimeMillis();
                Long l2 = this.UE.get(clazz);
                if (l2 != null && l < l2 + 50L) {
                    return true;
                }
                if (!this.i(clazz)) {
                    return false;
                }
                this.n(clazz);
                this.UE.put(clazz, System.currentTimeMillis());
                return true;
            }
        }
        return false;
    }

    private boolean i(Class<? extends C06223_yM> clazz) {
        if (!C05125_db.getInstance().getWrapper().getActiveModProfile().getSchematica().isEnabled() && (clazz.equals(C06067_vP.class) || clazz.equals(C06054_vC.class) || clazz.equals(C06076_vY.class) || clazz.equals(C06136_wf.class))) {
            return false;
        }
        return C04617_asx.isOnSkyblock() || !clazz.equals(C05687_oG.class);
    }

    public boolean zU() {
        for (C06223_yM c06223_yM : this.UG) {
            if (c06223_yM.zG() == null || !c06223_yM.zG().isDragging()) continue;
            return true;
        }
        return false;
    }

    public void tick() {
        for (C06223_yM c06223_yM : this.UG) {
            if (c06223_yM.zD()) {
                c06223_yM.oZ();
            }
            c06223_yM.tick();
        }
        this.UL.tick();
        if (this.UO) {
            this.Ad();
            this.UO = false;
        }
    }

    public C06223_yM d(C06223_yM c06223_yM) {
        return this.a(c06223_yM, false);
    }

    public C06223_yM a(C06223_yM c06223_yM, boolean bl) {
        c06223_yM.open();
        if (bl) {
            c06223_yM.focus();
        }
        LOGGER.info("Opening menu: " + c06223_yM.getClass().toString());
        c06223_yM.oT();
        return c06223_yM;
    }

    public C06223_yM e(C06223_yM c06223_yM) {
        return this.b(c06223_yM, false);
    }

    public C06223_yM j(Class<? extends C06223_yM> clazz) {
        C06223_yM c06223_yM;
        C06223_yM c06223_yM2 = this.r(clazz);
        if (c06223_yM2 != null) {
            c06223_yM2.close(false);
        }
        if ((c06223_yM = this.k(clazz)) == null) {
            return null;
        }
        return c06223_yM.aY(true);
    }

    public C06223_yM b(C06223_yM c06223_yM, boolean bl) {
        Object obj = this.r(c06223_yM.getClass());
        if (obj != null) {
            ((C06223_yM)obj).close(false);
        }
        return this.a(c06223_yM, bl).aY(true);
    }

    public C06223_yM k(Class<? extends C06223_yM> clazz) {
        return this.a(clazz, false);
    }

    public C06223_yM a(Class<? extends C06223_yM> clazz, boolean bl) {
        return this.a(clazz, bl, true);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public C06223_yM a(Class<? extends C06223_yM> clazz, boolean bl, boolean bl2) {
        C06223_yM c06223_yM = this.r(clazz);
        try {
            if (c06223_yM == null) {
                c06223_yM = clazz.newInstance();
                c06223_yM.open();
            } else if (bl2) {
                this.UG.remove(c06223_yM);
                this.UG.add(c06223_yM);
            }
            if (bl) {
                c06223_yM.focus();
            }
            LOGGER.info("Opening menu: " + clazz.toString());
            C06223_yM c06223_yM2 = c06223_yM;
            return c06223_yM2;
        }
        catch (Exception exception) {
            LOGGER.error("Failed to open menu: " + clazz.toString(), (Throwable)exception);
            C05125_db.jZ = C05125_db.jZ + String.format("Failed to open menu:  %s %s\n", clazz, exception);
        }
        finally {
            if (c06223_yM != null) {
                c06223_yM.oT();
            }
        }
        return null;
    }

    public C06223_yM f(C06223_yM c06223_yM) {
        return this.c(c06223_yM, false);
    }

    public C06223_yM c(C06223_yM c06223_yM, boolean bl) {
        return this.a(c06223_yM, bl, true);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public C06223_yM a(C06223_yM c06223_yM, boolean bl, boolean bl2) {
        C06223_yM c06223_yM2 = null;
        try {
            for (C06223_yM c06223_yM3 : this.UG) {
                if (!c06223_yM3.equals(c06223_yM)) continue;
                c06223_yM2 = c06223_yM3;
            }
            if (c06223_yM2 == null) {
                c06223_yM.open();
                c06223_yM2 = c06223_yM;
            } else if (bl2) {
                this.UG.remove(c06223_yM2);
                this.UG.add(c06223_yM2);
            }
            if (bl) {
                c06223_yM2.focus();
            }
            LOGGER.info("Opening menu: " + c06223_yM.getClass().toString());
            C06223_yM c06223_yM4 = c06223_yM2;
            return c06223_yM4;
        }
        catch (Exception exception) {
            LOGGER.error("Failed to open menu: " + c06223_yM.getClass().toString(), (Throwable)exception);
        }
        finally {
            if (c06223_yM2 != null) {
                c06223_yM2.oT();
            }
        }
        return null;
    }

    public void g(C06223_yM c06223_yM) {
        for (C06223_yM c06223_yM2 : this.UG) {
            if (!c06223_yM2.getClass().equals(c06223_yM.getClass())) continue;
            return;
        }
        this.a(c06223_yM, true);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public C06223_yM l(Class<? extends C06223_yM> clazz) {
        C06223_yM c06223_yM = this.r(clazz);
        try {
            this.zW();
            if (c06223_yM == null) {
                c06223_yM = clazz.newInstance();
                c06223_yM.open();
                LOGGER.info("Opening menu: " + clazz.toString());
            }
            if (!c06223_yM.isClosed()) {
                c06223_yM.focus();
            }
            C06223_yM c06223_yM2 = c06223_yM;
            return c06223_yM2;
        }
        catch (Exception exception) {
            LOGGER.error("Failed to open menu: " + clazz.toString(), (Throwable)exception);
        }
        finally {
            if (c06223_yM != null) {
                c06223_yM.oT();
            }
        }
        return null;
    }

    public C06223_yM d(C06223_yM c06223_yM, boolean bl) {
        try {
            this.zW();
            return this.a(c06223_yM, bl);
        }
        catch (Exception exception) {
            LOGGER.error("Failed to open menu: " + c06223_yM.toString(), (Throwable)exception);
            return null;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public C06223_yM m(Class<? extends C06223_yM> clazz) {
        C06223_yM c06223_yM = this.r(clazz);
        if (c06223_yM == null) {
            return null;
        }
        C06223_yM c06223_yM2 = null;
        try {
            int n = this.UG.indexOf(c06223_yM);
            c06223_yM2 = clazz.newInstance();
            c06223_yM2.open();
            if (this.UH.contains(c06223_yM)) {
                c06223_yM2.focus();
            } else {
                this.UG.remove(c06223_yM2);
                this.UG.add(n, c06223_yM2);
            }
            c06223_yM.close();
        }
        catch (Exception exception) {
            LOGGER.error("Failed to re-open menu: " + clazz.toString(), (Throwable)exception);
        }
        finally {
            if (c06223_yM2 != null) {
                c06223_yM2.oT();
            }
        }
        return null;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public C06223_yM a(Class<? extends C06223_yM> clazz, Class<? extends C06223_yM> clazz2) {
        C06223_yM c06223_yM = null;
        try {
            C06223_yM c06223_yM2 = this.r(clazz2);
            c06223_yM = clazz.newInstance();
            c06223_yM.open();
            if (c06223_yM2 != null) {
                this.a(c06223_yM, c06223_yM2);
            }
            LOGGER.info("Opening menu: " + clazz.toString());
            C06223_yM c06223_yM3 = c06223_yM;
            return c06223_yM3;
        }
        catch (Exception exception) {
            LOGGER.error("Failed to open menu: " + clazz.toString(), (Throwable)exception);
        }
        finally {
            if (c06223_yM != null) {
                c06223_yM.oT();
            }
        }
        return null;
    }

    public void a(C06223_yM c06223_yM, C06223_yM c06223_yM2) {
        this.UG.remove(c06223_yM);
        this.UG.add(this.UG.indexOf(c06223_yM2), c06223_yM);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public C06223_yM n(Class<? extends C06223_yM> clazz) {
        C06223_yM c06223_yM = this.r(clazz);
        try {
            if (c06223_yM == null) {
                c06223_yM = clazz.newInstance();
                c06223_yM.open();
                C06223_yM c06223_yM2 = c06223_yM;
                return c06223_yM2;
            }
            c06223_yM.close(false);
            this.UO = true;
            LOGGER.info("Toggling menu: " + clazz.toString());
        }
        catch (Exception exception) {
            LOGGER.error("Failed to open menu: " + clazz.toString(), (Throwable)exception);
        }
        finally {
            if (c06223_yM != null) {
                c06223_yM.oT();
            }
        }
        return null;
    }

    public void j(int n, int n2) {
        if (this.UM != null && this.js != null) {
            this.UM.as(n, n2);
            this.js.f(this.UM.getId());
            this.js.j(n, n2);
        }
        try {
            for (C06223_yM c06223_yM : this.UG) {
                c06223_yM.I(n, n2);
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void zV() {
        for (C06223_yM c06223_yM : this.UG) {
            if (c06223_yM.getClass().equals(C05405_iq.class) || c06223_yM.zD()) continue;
            c06223_yM.close(false);
            this.UH.remove(c06223_yM);
        }
        C06227_yQ.bc(false);
        this.UO = true;
    }

    public void zW() {
        this.ba(false);
    }

    public void ba(boolean bl) {
        this.d(bl, false);
    }

    public void d(boolean bl, boolean bl2) {
        for (C06223_yM c06223_yM : Lists.reverse(this.UG)) {
            if (!c06223_yM.zt()) continue;
            if (bl2 && c06223_yM.zC()) {
                c06223_yM.aF(bl);
            } else {
                c06223_yM.close(bl);
            }
            this.UH.remove(c06223_yM);
            if (!bl2) continue;
            c06223_yM.Y(bl);
        }
        C06227_yQ.bc(false);
        this.UO = true;
    }

    public void o(Class<? extends C06223_yM> clazz) {
        for (C06223_yM c06223_yM : this.UG) {
            if (!c06223_yM.getClass().equals(clazz)) continue;
            c06223_yM.close(false);
            LOGGER.debug("Closed menu of " + clazz.getSimpleName());
            this.UH.remove(c06223_yM);
        }
    }

    public C01740_IS zX() {
        return this.UK;
    }

    public C06297_zh zY() {
        return this.js;
    }

    public Collection<C06223_yM> zZ() {
        return this.UG;
    }

    public boolean Aa() {
        for (C06223_yM c06223_yM : this.UG) {
            if (!c06223_yM.zy().isEnabled() || c06223_yM.zy().AB()) continue;
            return true;
        }
        return false;
    }

    public boolean p(Class<? extends C06223_yM> clazz) {
        for (C06223_yM c06223_yM : this.UG) {
            if (!c06223_yM.getClass().equals(clazz)) continue;
            return true;
        }
        return false;
    }

    public boolean q(Class<? extends C06223_yM> clazz) {
        for (C06223_yM c06223_yM : this.UG) {
            if (!clazz.isAssignableFrom(c06223_yM.getClass())) continue;
            return true;
        }
        return false;
    }

    public <T extends C06223_yM> T r(Class<T> clazz) {
        for (C06223_yM c06223_yM : this.UG) {
            if (!c06223_yM.getClass().equals(clazz)) continue;
            return (T)c06223_yM;
        }
        return null;
    }

    public void h(C06223_yM c06223_yM) {
        this.UG.add(c06223_yM);
    }

    public void i(C06223_yM c06223_yM) {
        this.UH.remove(c06223_yM);
        this.UG.remove(c06223_yM);
        this.UO = true;
    }

    public void j(C06223_yM c06223_yM) {
        this.UH.remove(c06223_yM);
        this.UH.addFirst(c06223_yM);
    }

    @Nullable
    public C06223_yM Ab() {
        return this.UH.peek();
    }

    public C06223_yM Ac() {
        C06223_yM c06223_yM = this.Ab();
        if (c06223_yM == null && !this.UG.isEmpty()) {
            c06223_yM = this.UG.get(this.UG.size() - 1);
        }
        return c06223_yM;
    }

    private void Ad() {
        boolean bl = false;
        boolean bl2 = false;
        for (C06223_yM c06223_yM : this.UG) {
            if (c06223_yM.zv()) {
                bl = true;
            }
            if (!c06223_yM.zu()) continue;
            bl2 = true;
        }
        this.e(bl2, bl);
    }

    public void bb(boolean bl) {
        this.e(bl, true);
    }

    private void e(boolean bl, boolean bl2) {
        if (C05125_db.minecraft.UT() instanceof C02509_Wt) {
            if (!bl2) {
                if (C05125_db.minecraft.kA() != null) {
                    C05125_db.minecraft.k((C02508_Ws)null);
                }
            } else {
                ((C02509_Wt)C05125_db.minecraft.UT()).aG(bl);
            }
        }
    }

    public void a(C02614_Ys c02614_Ys, Class<? extends C06223_yM> clazz, String string, C05295_gm c05295_gm) {
        c02614_Ys.a(new C05296_gn(C01883_LC.b("BLC Menu's", new Object[0]), string, c05295_gm, new C06229_yS(this, clazz)));
    }

    public void a(C02614_Ys c02614_Ys, String string, C05295_gm c05295_gm) {
        c02614_Ys.a(new C05296_gn(C01883_LC.b("BLC Menu's", new Object[0]), string, c05295_gm, new C06230_yT(this)));
    }

    public void b(C02614_Ys c02614_Ys, String string, C05295_gm c05295_gm) {
        c02614_Ys.a(new C05296_gn(C01883_LC.b("BLC Menu's", new Object[0]), string, c05295_gm, new C06231_yU(this)));
    }

    public C01778_JD Ae() {
        return this.UF;
    }

    public C06295_zf Af() {
        return this.UL;
    }

    public boolean Ag() {
        boolean bl = false;
        for (C06223_yM c06223_yM : this.UG) {
            if (c06223_yM.zB()) continue;
            bl = true;
            break;
        }
        return bl;
    }

    public void q(C06310_zu<?> c06310_zu) {
        this.UN = c06310_zu;
    }

    public boolean Ah() {
        return this.UN != null;
    }

    public static int aD(int n) {
        int n2 = C05125_db.minecraft.UG();
        if (n2 == 0) {
            return n;
        }
        int n3 = C05125_db.minecraft.UI();
        if (n3 < n2) {
            return n;
        }
        return n * (n3 / n2);
    }

    public static int aE(int n) {
        int n2 = C05125_db.minecraft.UH();
        if (n2 == 0) {
            return n;
        }
        int n3 = C05125_db.minecraft.UJ();
        if (n3 < n2) {
            return n;
        }
        return n * (n3 / n2);
    }

    public static boolean Ai() {
        return UD;
    }

    public static void bc(boolean bl) {
        UD = bl;
    }

    public static Class<? extends C06223_yM> Aj() {
        if (C06239_yc.Sv) {
            return C06251_yo.class;
        }
        if (C05125_db.eX()) {
            return C06242_yf.class;
        }
        return C06239_yc.class;
    }

    public static Class<? extends C06223_yM> Ak() {
        if (C05125_db.eX()) {
            return C06000_uB.class;
        }
        return C06018_uT.class;
    }

    public static Class<? extends C06223_yM> Al() {
        if (C05125_db.eX()) {
            return C05832_qt.class;
        }
        return C05820_qh.class;
    }

    public static Class<? extends C06223_yM> Am() {
        boolean bl = C05125_db.eX() && C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getLiteShowVanillaEscapeMenu().booleanValue();
        Class clazz = bl ? C05321_hL.class : C05348_hm.class;
        return C05125_db.getInstance().fC().wr().aBQ() ? C05328_hS.class : clazz;
    }

    public C05405_iq An() {
        return this.UJ;
    }

    public static C06223_yM a(Class<? extends C06223_yM> clazz, C05455_jn.N06824_a n06824_a) {
        return n06824_a == C05455_jn.N06824_a.YOUR_COSMETICS ? new C05439_jX(clazz) : new C05425_jJ(clazz);
    }

    public void s(Class<? extends C06223_yM> clazz) {
        C05125_db.getInstance().fI().k(clazz);
    }

    public void zJ() {
        this.UK.HW();
        this.UK.HZ();
        C01739_IR c01739_IR = this.UK.HX();
        if (c01739_IR.Hx() && C05125_db.eX() != c01739_IR.Hz()) {
            c01739_IR = this.UK.cD(C05125_db.eX() ? "Lite" : "Transparent");
        }
        this.UK.cE(c01739_IR.getName());
        for (C06223_yM c06223_yM : this.UG) {
            c06223_yM.zJ();
        }
        LOGGER.info("Menu style reloaded!");
    }

    public void a(C06223_yM c06223_yM, C06299_zj c06299_zj) {
        boolean bl;
        if (this.UQ == -1L) {
            this.UQ = System.currentTimeMillis();
        }
        C02797_aCO c02797_aCO = this.backdropColor;
        c02797_aCO.K(UB);
        if (!c06299_zj.AJ()) {
            long l = System.currentTimeMillis() - this.UQ;
            c02797_aCO.dL(c02797_aCO.getAlpha() * Math.min(1.0f, (float)l / 200.0f));
        }
        if (bl = c06223_yM.zA()) {
            C05265_gI.te.JO().cS(false);
            C05265_gI.te.JN().cS(false);
        }
        for (C06298_zi c06298_zi : c06299_zj.AI()) {
            if (c06298_zi.AG() == 0.0f) {
                C05265_gI.a(c06298_zi.getX(), c06298_zi.getY(), c06298_zi.getWidth(), c06298_zi.getHeight(), new C02797_aCO(0x1FFFFFF));
                continue;
            }
            C05265_gI.b(c06298_zi.getX(), c06298_zi.getY(), c06298_zi.getWidth(), c06298_zi.getHeight(), c06298_zi.AG(), new C02797_aCO(0x1FFFFFF));
        }
        C05125_db.iW.s(0.0f, 0.0f, -1.0f);
        C05265_gI.tc -= 1.0f;
        for (C06298_zi c06298_zi : c06299_zj.AH()) {
            if (c06298_zi.AG() == 0.0f) {
                C05265_gI.a(c06298_zi.getX(), c06298_zi.getY(), c06298_zi.getWidth(), c06298_zi.getHeight(), c02797_aCO);
                continue;
            }
            C05265_gI.b(c06298_zi.getX(), c06298_zi.getY(), c06298_zi.getWidth(), c06298_zi.getHeight(), c06298_zi.AG(), c02797_aCO);
        }
        C05125_db.iW.s(0.0f, 0.0f, 1.0f);
        C05265_gI.tc += 1.0f;
        if (bl) {
            C05265_gI.te.JO().cS(true);
            C05265_gI.te.JN().cS(true);
        }
    }

    public void f(long l) {
        this.UQ = l;
    }

    public static boolean ei() {
        return Sb;
    }

    public boolean Ao() {
        if (this.UR) {
            return true;
        }
        for (C06223_yM c06223_yM : this.UG) {
            if (!c06223_yM.zP()) continue;
            return true;
        }
        return false;
    }

    public void bd(boolean bl) {
        this.US = bl;
    }
}

