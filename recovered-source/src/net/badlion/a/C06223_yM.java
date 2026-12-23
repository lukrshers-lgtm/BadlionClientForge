/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.SystemUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import net.badlion.a.BetterFramesConfig;
import net.badlion.a.C01429_CZ;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01778_JD;
import net.badlion.a.C01797_JW;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01857_Kd;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02470_WG;
import net.badlion.a.C02509_Wt;
import net.badlion.a.C02565_Xw;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03786_adN;
import net.badlion.a.C05125_db;
import net.badlion.a.C05263_gG;
import net.badlion.a.C05265_gI;
import net.badlion.a.C05269_gM;
import net.badlion.a.C06224_yN;
import net.badlion.a.C06225_yO;
import net.badlion.a.C06227_yQ;
import net.badlion.a.C06232_yV;
import net.badlion.a.C06268_zE;
import net.badlion.a.C06296_zg;
import net.badlion.a.C06297_zh;
import net.badlion.a.C06299_zj;
import net.badlion.a.C06300_zk;
import net.badlion.a.C06301_zl;
import net.badlion.a.C06310_zu;
import net.badlion.a.C06312_zw;
import net.badlion.clientcommon.util.C06920_aF;
import org.apache.commons.lang3.SystemUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;

public abstract class C06223_yM {
    private static final Logger LOGGER = LogManager.getLogger(C06223_yM.class);
    public static int TF = 0;
    private final List<C06225_yO> TG = new CopyOnWriteArrayList<C06225_yO>();
    private final List<C06310_zu<?>> elements = new ArrayList();
    private final C01429_CZ TH;
    private int lastDisplayWidth;
    private int lastDisplayHeight;
    private Class<? extends C06223_yM> TI;
    private C06223_yM TJ;
    private boolean sz;
    private boolean TK = true;
    private boolean TL = true;
    private boolean TM = true;
    private boolean TN = true;
    private boolean TO = true;
    private boolean TP = false;
    private boolean panorama = false;
    private boolean TQ = true;
    private boolean Ru = false;
    private boolean TR = false;
    private boolean TS = false;
    private final C06296_zg TT = new C06296_zg();
    private C06299_zj TU = new C06300_zk();
    private final Map<Integer, C06299_zj> TV = new HashMap<Integer, C06299_zj>();
    protected C01739_IR TW;
    private C03786_adN<C06223_yM> TX;
    private C06310_zu<?> TY = null;
    private String Ei = null;
    private final Map<Integer, C01797_JW> TZ = new HashMap<Integer, C01797_JW>();
    private int Ua = 1;
    private int Ub = 1;
    private C06268_zE Uc;
    private boolean Ud;
    private boolean Ue;
    private boolean Uf = false;
    private boolean Ug = false;
    private C06232_yV Uh;
    private C06232_yV Ui;
    private boolean Uj = false;
    private boolean Uk = false;
    private boolean Ul = false;
    private int Um;
    private boolean Un;

    public C06223_yM() {
        this(C05125_db.getInstance().fI().zX().HX());
    }

    public C06223_yM(C01739_IR c01739_IR) {
        this.TW = c01739_IR;
        this.TH = new C01429_CZ(this, 2);
    }

    public void init() {
        for (C06310_zu<?> c06310_zu : this.elements) {
            this.o(c06310_zu);
        }
    }

    public void o(C06310_zu<?> c06310_zu) {
        c06310_zu.k(this);
        for (C06310_zu<?> c06310_zu2 : c06310_zu.getChildren()) {
            this.o(c06310_zu2);
        }
    }

    public void zo() {
        if (this.Ud || !this.Uf) {
            return;
        }
        ListIterator<C06225_yO> listIterator = this.TG.listIterator(this.TG.size());
        boolean bl = false;
        while (listIterator.hasPrevious()) {
            C06225_yO c06225_yO = listIterator.previous();
            bl = c06225_yO.aZ(bl);
        }
    }

    public void render() {
        if (this.Ud) {
            return;
        }
        if (this.Ue) {
            this.Ue = false;
            return;
        }
        if (!this.TQ) {
            C05265_gI.te.JO().cS(false);
            C05265_gI.te.JN().cS(false);
        }
        if (this.panorama) {
            C05125_db.iW.aet();
            C05125_db.iY.afp().bM(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
            C05125_db.iY.afp().h(C05125_db.minecraft.kY(), C05125_db.minecraft.kZ(), C05125_db.minecraft.US().akf());
            C05125_db.iW.aeu();
        }
        this.aE(false);
        this.qr();
        int n = 0;
        if (this.sz) {
            for (C06225_yO c06225_yO : this.TG) {
                if (n == this.TH.Dm()) {
                    this.TH.update();
                }
                int n2 = 10;
                C06920_aF.glTranslatef(0.0f, 0.0f, n2);
                C05265_gI.tc += (float)n2;
                C06299_zj c06299_zj = this.TV.get(n);
                if (c06299_zj != null) {
                    C05125_db.getInstance().fI().a(this, c06299_zj);
                }
                c06225_yO.c(this);
                boolean bl = C05125_db.getInstance().fr().is1_17AndUp();
                if (!bl) {
                    C05125_db.iW.aet();
                    GL11.glLoadIdentity();
                }
                if (this.sz) {
                    C05265_gI.ny();
                    C05125_db.customFontManager.a(C05125_db.customFontManager.a(this, n));
                }
                if (!bl) {
                    C05125_db.iW.aeu();
                }
                ++n;
            }
        }
        if (!this.TQ) {
            C05265_gI.te.JO().cS(true);
            C05265_gI.te.JN().cS(true);
        }
    }

    public boolean zp() {
        if (this.TY == null) {
            return false;
        }
        C05265_gI.c(this.TY.x, this.TY.y, this.TY.width, this.TY.height, 1.0f, new C02797_aCO(-65536));
        int n = 400;
        int n2 = C05125_db.minecraft.UJ();
        int n3 = C05125_db.minecraft.UI() - n;
        int n4 = 0;
        if (C05125_db.minecraft.UI() - n < C05125_db.getInstance().fI().Ae().getX()) {
            n3 = 0;
        }
        C05265_gI.a((float)n3, (float)n4, (float)n, (float)n2, new C02797_aCO(-16777216));
        C05265_gI.ny();
        int n5 = 10;
        C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_BOLD, (float)(n3 + 10), (float)(n4 + n5), 12.0f, "Element: " + this.TY.getClass().getSimpleName(), 255, 255, 255, 255);
        C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_BOLD, (float)(n3 + 10), (float)(n4 + (n5 += 15)), 12.0f, "Layer: " + this.TY.getLayer(), 255, 255, 255, 255);
        C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_BOLD, (float)(n3 + 10), (float)(n4 + (n5 += 15)), 12.0f, "Computed: ", 255, 255, 255, 255);
        C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_BOLD, (float)(n3 + 40), (float)(n4 + (n5 += 15)), 12.0f, "Real X: " + this.TY.x, 114, 168, 129, 255);
        C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_BOLD, (float)(n3 + 40), (float)(n4 + (n5 += 15)), 12.0f, "Real Y: " + this.TY.y, 114, 168, 129, 255);
        C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_BOLD, (float)(n3 + 40), (float)(n4 + (n5 += 15)), 12.0f, "Fixed X: " + this.TY.nt(), 114, 168, 129, 255);
        C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_BOLD, (float)(n3 + 40), (float)(n4 + (n5 += 15)), 12.0f, "Fixed Y: " + this.TY.nu(), 114, 168, 129, 255);
        C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_BOLD, (float)(n3 + 40), (float)(n4 + (n5 += 15)), 12.0f, "X: " + this.TY.ni().KA(), 114, 168, 129, 255);
        C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_BOLD, (float)(n3 + 40), (float)(n4 + (n5 += 15)), 12.0f, "Y: " + this.TY.nj().KA(), 114, 168, 129, 255);
        C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_BOLD, (float)(n3 + 40), (float)(n4 + (n5 += 15)), 12.0f, "Real Width: " + this.TY.width, 114, 168, 129, 255);
        C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_BOLD, (float)(n3 + 40), (float)(n4 + (n5 += 15)), 12.0f, "Real Height: " + this.TY.height, 114, 168, 129, 255);
        C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_BOLD, (float)(n3 + 40), (float)(n4 + (n5 += 15)), 12.0f, "Hidden: " + this.TY.isHidden(), 114, 168, 129, 255);
        C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_BOLD, (float)(n3 + 40), (float)(n4 + (n5 += 15)), 12.0f, "Fully Scissored: " + this.TY.AX(), 114, 168, 129, 255);
        C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_BOLD, (float)(n3 + 40), (float)(n4 + (n5 += 15)), 12.0f, "Parent Element: " + this.TY.Bd(), 114, 168, 129, 255);
        C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_BOLD, (float)(n3 + 40), (float)(n4 + (n5 += 15)), 12.0f, "Registered To Menu: " + this.TY.isRegistered(), 114, 168, 129, 255);
        C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_BOLD, (float)(n3 + 40), (float)(n4 + (n5 += 15)), 12.0f, "Layer: " + this.TY.getLayer(), 114, 168, 129, 255);
        n5 += 15;
        for (String iterator : this.TY.nv().oG()) {
            C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_BOLD, (float)(n3 + 40), (float)(n4 + n5), 12.0f, iterator, 114, 168, 129, 255);
            n5 += 15;
        }
        List<String> list = this.TY.getClasses();
        if (list.size() > 0) {
            C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_BOLD, (float)(n3 + 10), (float)(n4 + n5), 12.0f, "Classes: ", 255, 255, 255, 255);
            n5 += 15;
            ListIterator listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                String string = (String)listIterator.previous();
                C05269_gM<?> c05269_gM = this.TW.cB(string);
                if (c05269_gM == null) continue;
                C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_BOLD, (float)(n3 + 10), (float)(n4 + n5), 12.0f, " - " + string, 255, 255, 255, 255);
                n5 += 15;
                for (String string2 : c05269_gM.oG()) {
                    C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_BOLD, (float)(n3 + 40), (float)(n4 + n5), 12.0f, string2, 163, 155, 132, 255);
                    n5 += 15;
                }
            }
        } else {
            C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_BOLD, (float)(n3 + 10), (float)(n4 + n5), 12.0f, "No classes linked", 255, 255, 255, 255);
            n5 += 15;
        }
        C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_BOLD, (float)(n3 + 10), (float)(n4 + n5), 12.0f, "Children:", 255, 255, 255, 255);
        n5 += 15;
        for (C06310_zu<?> c06310_zu : this.TY.getChildren()) {
            C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_BOLD, (float)(n3 + 10), (float)(n4 + n5), 12.0f, " - " + c06310_zu.getClass().getSimpleName(), 255, 255, 255, 255);
            n5 += 15;
        }
        return true;
    }

    public void aE(boolean bl) {
        boolean bl2;
        BetterFramesConfig betterFramesConfig = C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
        boolean bl3 = bl2 = betterFramesConfig.getBackgroundBlur().booleanValue() || this.TT.AC();
        if (this.TT.isEnabled()) {
            C06297_zh c06297_zh = C05125_db.getInstance().fI().zY();
            C06227_yQ c06227_yQ = C05125_db.getInstance().fI();
            if (this.TT.isOverlay() == bl) {
                if (bl2 && c06297_zh != null) {
                    boolean bl4;
                    int n = C05125_db.minecraft.UI();
                    int n2 = C05125_db.minecraft.UJ();
                    int n3 = 0;
                    int n4 = 0;
                    int n5 = n;
                    int n6 = n2;
                    float f2 = 2.0f;
                    if (this.TT.AB()) {
                        n3 = this.TT.getX();
                        n4 = this.TT.getY();
                        n5 = this.TT.getWidth();
                        n6 = this.TT.getHeight();
                        f2 = this.TT.getRadius();
                    }
                    boolean bl5 = bl4 = C05125_db.minecraft.Vw().getId() == -1 || C05125_db.minecraft.Vw().getId() == 0 || C02470_WG.aid() || C02470_WG.aif();
                    if (c06297_zh.AD() && !bl4) {
                        c06297_zh.b(C05125_db.minecraft.Vw().getId(), 0, 0, n, n2);
                        c06297_zh.an(f2);
                        c06297_zh.c(C05125_db.minecraft.Vw().getId(), n3, n4, n5, n6);
                    } else {
                        c06297_zh.a(f2, n3, n4, n5, n6);
                    }
                } else if (!bl2) {
                    c06227_yQ.a(this, this.TU);
                } else {
                    c06227_yQ.f(-1L);
                }
            }
        }
    }

    protected void qr() {
        if (this.TN && this.TW.HI().isTrue()) {
            C05265_gI.a(0.0f, 0.0f, (float)C05125_db.minecraft.UI(), (float)C05125_db.minecraft.UJ(), this.TW.HJ());
        }
    }

    private void J(boolean bl) {
        for (C06225_yO c06225_yO : this.TG) {
            c06225_yO.J(bl);
        }
    }

    public void tick() {
        this.Uf = true;
        ++this.Um;
        if (this.panorama) {
            C05125_db.iY.afp().bpO();
        }
        for (C06225_yO c06225_yO : this.TG) {
            c06225_yO.tick();
        }
        this.TW.om().getTextColor().awr();
        if (this.Uj && !this.zE()) {
            this.close();
        }
    }

    public void I(int n, int n2) {
        boolean bl = this.lastDisplayWidth != 0 && this.lastDisplayWidth != n || this.lastDisplayHeight != 0 && this.lastDisplayHeight != n2;
        this.lastDisplayWidth = n;
        this.lastDisplayHeight = n2;
        for (C06310_zu<?> c06310_zu : this.elements) {
            if (bl) {
                for (C06225_yO object : this.TG) {
                    object.no();
                }
                c06310_zu.invalidateSizes();
            }
            c06310_zu.init();
            int n3 = 0;
            while (!c06310_zu.AQ()) {
                c06310_zu.no();
                if (++n3 != 20) continue;
                HashSet hashSet = new HashSet();
                c06310_zu.d(hashSet);
                C05125_db.jp.b(new C06224_yN(this, hashSet), 100L);
                return;
            }
            c06310_zu.setPositions();
        }
    }

    public boolean p(int n, int n2, int n3) {
        if (this.Ud || !this.Uf) {
            return false;
        }
        ListIterator<C06225_yO> listIterator = this.TG.listIterator(this.TG.size());
        while (listIterator.hasPrevious()) {
            C06225_yO c06225_yO = listIterator.previous();
            if (c06225_yO.a(n, n2, n3, C01857_Kd.N02652_a.PRESS)) {
                return true;
            }
            if (this.Uc == null) continue;
            return false;
        }
        return false;
    }

    public boolean e(int n, int n2, boolean bl) {
        ListIterator<C06225_yO> listIterator = this.TG.listIterator(this.TG.size());
        while (listIterator.hasPrevious()) {
            C06225_yO c06225_yO = listIterator.previous();
            if (c06225_yO.e(n, n2, bl)) {
                bl = true;
            }
            if (this.Uc == null) continue;
            return bl;
        }
        if (C06227_yQ.UC) {
            this.zK();
        }
        return bl;
    }

    public boolean aj(int n) {
        if (this.Ud || !this.Uf) {
            return false;
        }
        ListIterator<C06225_yO> listIterator = this.TG.listIterator(this.TG.size());
        while (listIterator.hasPrevious()) {
            C06225_yO c06225_yO = listIterator.previous();
            if (c06225_yO.aj(n)) {
                return true;
            }
            if (this.Uc == null) continue;
            return false;
        }
        return false;
    }

    public boolean a(char c2, int n, boolean bl, boolean bl2) {
        Object object;
        Object object2;
        if (this.Ud || !this.Uf) {
            return false;
        }
        if (C06227_yQ.UC && this.TY != null) {
            object2 = C05125_db.jG.dL(n);
            if (C05125_db.jG.l((C02565_Xw.N03455_a)((Object)object2)) && bl && this.TY.Bd() != null) {
                this.TY = this.TY.Bd();
                if (this.TY instanceof C06312_zw) {
                    this.TY = this.TY.Bd();
                }
            }
            if (SystemUtils.IS_OS_MAC_OSX && object2 == C02565_Xw.N03455_a.KEY_LWIN && bl && this.TY.Bd() != null) {
                this.TY = this.TY.Bd();
                if (this.TY instanceof C06312_zw) {
                    this.TY = this.TY.Bd();
                }
            }
            if (C05125_db.jG.m((C02565_Xw.N03455_a)((Object)object2)) && this.TY.getChildren().size() > 0) {
                this.TY = this.TY.getChildren().get(0);
            }
            if (C05125_db.jG.n((C02565_Xw.N03455_a)((Object)object2)) && bl && this.TY.Bd() != null && (object = this.TY.Bd().getChildren()).size() > 0) {
                int n2 = object.indexOf(this.TY) + 1;
                if (n2 >= object.size()) {
                    n2 = 0;
                }
                this.TY = (C06310_zu)object.get(n2);
            }
        }
        object2 = this.TG.listIterator(this.TG.size());
        while (object2.hasPrevious()) {
            object = (C06225_yO)object2.previous();
            if (((C06225_yO)object).a(c2, n, bl, bl2)) {
                return true;
            }
            if (this.Uc == null) continue;
            return false;
        }
        return false;
    }

    public boolean H(int n, int n2) {
        for (C06310_zu<?> c06310_zu : this.elements) {
            if (!c06310_zu.H(n, n2)) continue;
            return true;
        }
        return false;
    }

    public C05263_gG.N06624_a B(int n, int n2) {
        if (this.Ud || !this.Uf) {
            return null;
        }
        if (this.TH.isDragging()) {
            boolean bl = this.TH.Dl().Dt() != null;
            return bl ? C05263_gG.N06624_a.MOVE_DROP : C05263_gG.N06624_a.INVALID;
        }
        ListIterator<C06225_yO> listIterator = this.TG.listIterator(this.TG.size());
        while (listIterator.hasPrevious()) {
            C06225_yO c06225_yO = listIterator.previous();
            C05263_gG.N06624_a n06624_a = c06225_yO.B(n, n2);
            if (n06624_a != null) {
                return n06624_a;
            }
            if (this.Uc == null) continue;
            return null;
        }
        return null;
    }

    protected void open() {
        ++TF;
        this.oZ();
        C05125_db.getInstance().fI().h(this);
        this.sz = true;
        this.Uf = false;
        this.zr();
        this.J(true);
        if (this.Uh != null) {
            for (C06310_zu<?> c06310_zu : this.elements) {
                c06310_zu.c(this.Uh);
            }
            this.Uh.start();
        }
    }

    protected void oT() {
    }

    public void oZ() {
        if (this.TK && C05125_db.minecraft.UT() == null) {
            boolean bl = C06227_yQ.Ai();
            C05125_db.minecraft.k(C05125_db.jd.abQ().acN());
            C06227_yQ.bc(bl);
        }
        if (C05125_db.minecraft.UT() instanceof C02509_Wt) {
            ((C02509_Wt)C05125_db.minecraft.UT()).aG(this.TL);
        }
    }

    public void Y(boolean bl) {
    }

    public final void close() {
        this.close(false);
    }

    public void close(boolean bl) {
        C05125_db.getInstance().fI().i(this);
        C05125_db.customFontManager.l(this);
        this.sz = false;
        if (bl) {
            if (this.TI != null) {
                C05125_db.getInstance().fI().k(this.TI);
            } else if (this.TJ != null) {
                C05125_db.getInstance().fI().f(this.TJ);
            }
        }
        this.J(false);
        if (this.TX != null) {
            this.TX.accept(this);
        }
        for (C06310_zu<?> c06310_zu : this.elements) {
            c06310_zu.nQ();
        }
        if (this.Ub != this.Ua) {
            C05125_db.getInstance().fB();
        }
    }

    public final void zq() {
        this.aF(false);
    }

    public void aF(boolean bl) {
        if (C05125_db.getInstance().fu().hK().isFalse()) {
            this.close(false);
            return;
        }
        if (this.Ui != null) {
            for (C06310_zu<?> c06310_zu : this.elements) {
                c06310_zu.c(this.Ui);
            }
            this.Ui.start();
        }
        this.Uj = true;
        if (bl) {
            if (this.TI != null) {
                C05125_db.getInstance().fI().k(this.TI);
            } else if (this.TJ != null) {
                C05125_db.getInstance().fI().f(this.TJ);
            }
        }
    }

    public boolean isClosed() {
        return !this.sz;
    }

    public void p(C06310_zu<?> c06310_zu) {
        this.elements.add(c06310_zu);
    }

    public void c(C06310_zu<?> ... c06310_zuArray) {
        for (C06310_zu<?> c06310_zu : c06310_zuArray) {
            this.p(c06310_zu);
        }
    }

    public void a(int n, C01856_Kc c01856_Kc, C01857_Kd c01857_Kd) {
        this.aA(n).a(c01856_Kc, c01857_Kd);
    }

    public void b(int n, C01856_Kc c01856_Kc, C01857_Kd c01857_Kd) {
        this.aA(n).b(c01856_Kc, c01857_Kd);
    }

    public List<C06310_zu<?>> getElements() {
        return this.elements;
    }

    private C06225_yO aA(int n) {
        if (this.TG.size() <= n) {
            for (int i = this.TG.size(); i <= n; ++i) {
                this.TG.add(new C06225_yO());
            }
        }
        return this.TG.get(n);
    }

    public void zr() {
        if (this.TZ.size() > 0) {
            Map<String, Integer> map = C05125_db.getInstance().fu().hB();
            Integer n = map.get(this.Ei);
            if (n == null) {
                n = 0;
            }
            this.Ua = n;
            this.Ub = this.Ua + 1;
            this.zL();
        }
    }

    public C01739_IR zs() {
        return this.TW;
    }

    public void g(Class<? extends C06223_yM> clazz) {
        this.TI = clazz;
    }

    public void b(C06223_yM c06223_yM) {
        this.TJ = c06223_yM;
    }

    public boolean zt() {
        return this.TM;
    }

    public void aG(boolean bl) {
        this.TL = bl;
    }

    public boolean zu() {
        return this.TL;
    }

    public void aH(boolean bl) {
        this.TK = bl;
    }

    public boolean zv() {
        return this.TK;
    }

    public void aI(boolean bl) {
        this.TM = bl;
    }

    public void aJ(boolean bl) {
        this.TN = bl;
    }

    public void aK(boolean bl) {
        this.TO = bl;
    }

    public boolean zw() {
        return this.TO;
    }

    public void aL(boolean bl) {
        this.TP = bl;
    }

    public boolean zx() {
        return this.TP;
    }

    public void aM(boolean bl) {
        this.TT.be(bl);
    }

    public C06296_zg zy() {
        return this.TT;
    }

    public void a(C06299_zj c06299_zj) {
        this.TU = c06299_zj;
    }

    public C06299_zj zz() {
        return this.TU;
    }

    public boolean yR() {
        return this.panorama;
    }

    public void aN(boolean bl) {
        this.panorama = bl;
    }

    public void aO(boolean bl) {
        this.TQ = bl;
    }

    public boolean zA() {
        return this.TQ;
    }

    public void aP(boolean bl) {
        this.Ru = bl;
    }

    public boolean zB() {
        return this.Ru;
    }

    public void a(C06232_yV c06232_yV) {
        this.Uh = c06232_yV;
    }

    public void b(C06232_yV c06232_yV) {
        this.Ui = c06232_yV;
    }

    public void aQ(boolean bl) {
        this.Uk = bl;
    }

    public boolean zC() {
        return this.Uk;
    }

    public void aR(boolean bl) {
        this.Ul = bl;
    }

    public boolean zD() {
        return this.Ul;
    }

    private boolean zE() {
        boolean bl = false;
        for (C06310_zu<?> c06310_zu : this.elements) {
            if (!c06310_zu.Bk()) continue;
            bl = true;
            break;
        }
        return bl;
    }

    public void focus() {
        C05125_db.getInstance().fI().j(this);
    }

    public void zF() {
        C06227_yQ c06227_yQ = C05125_db.getInstance().fI();
        if (c06227_yQ.Ab() == this) {
            c06227_yQ.j((C06223_yM)null);
        }
    }

    public C01429_CZ zG() {
        return this.TH;
    }

    public C06223_yM zH() {
        return this.TJ;
    }

    public Class<? extends C06223_yM> zI() {
        return this.TI;
    }

    public void b(C03786_adN<C06223_yM> c03786_adN) {
        this.TX = c03786_adN;
    }

    public void zJ() {
        this.TW = C05125_db.getInstance().fI().zX().HX();
        for (C06310_zu<?> c06310_zu : this.elements) {
            c06310_zu.zJ();
        }
    }

    private void zK() {
        this.TY = null;
        C01778_JD c01778_JD = C05125_db.getInstance().fI().Ae();
        for (C06225_yO c06225_yO : this.TG) {
            C06310_zu<?> c06310_zu = c06225_yO.O(c01778_JD.getX(), c01778_JD.getY());
            if (c06310_zu == null) continue;
            if (c06310_zu instanceof C06312_zw) {
                c06310_zu = c06310_zu.Bd();
            }
            this.TY = c06310_zu;
        }
    }

    public void bQ(String string) {
        this.Ei = string;
    }

    public void a(int n, C01797_JW c01797_JW) {
        if (this.Ei == null) {
            throw new RuntimeException("Register Menu Name first!");
        }
        if (c01797_JW.BP() == null) {
            LOGGER.info("Registered info popup on null element!");
            return;
        }
        this.TZ.put(n, c01797_JW);
    }

    private void zL() {
        C01797_JW c01797_JW = this.TZ.get(this.Ub);
        if (c01797_JW != null) {
            this.Uc = new C06268_zE(c01797_JW, this.Ub - this.Ua, this.TZ.size() - this.Ua);
            this.Uc.g(this.TG.size(), true);
            this.p(this.Uc);
            this.Uc.k(this);
            this.Uc.bm(true);
            C06300_zk c06300_zk = new C06300_zk();
            c06300_zk.bi(true);
            c06300_zk.a(new C06301_zl(this.Uc), false);
            c06300_zk.a(new C06301_zl(c01797_JW.BP(), 10.0f, 5.0f), false);
            this.TV.put(this.Uc.getLayer(), c06300_zk);
        }
    }

    public void aB(int n) {
        Map<String, Integer> map = C05125_db.getInstance().fu().hB();
        Integer n2 = map.get(this.Ei);
        if (n2 == null) {
            n2 = 0;
        }
        if (this.Ub > n2) {
            map.put(this.Ei, this.Ub);
        }
        this.getElements().remove(this.Uc);
        this.Uc.rE();
        this.TV.remove(this.Uc.getLayer());
        this.Uc = null;
        this.Ub += n;
        this.zL();
    }

    public boolean zM() {
        return this.Ud;
    }

    public void aS(boolean bl) {
        this.Ud = bl;
    }

    public void aT(boolean bl) {
        this.Ug = bl;
    }

    public boolean zN() {
        return this.Ug;
    }

    public void aU(boolean bl) {
        this.Ue = bl;
    }

    public boolean tj() {
        return true;
    }

    public boolean tk() {
        return true;
    }

    public boolean rB() {
        return true;
    }

    public int zO() {
        return this.Um;
    }

    public void aV(boolean bl) {
        this.Un = bl;
    }

    public boolean zP() {
        return this.Un;
    }

    public void aW(boolean bl) {
        this.TR = bl;
    }

    public boolean zQ() {
        return this.TR;
    }

    public void aX(boolean bl) {
        this.TS = bl;
    }

    public boolean zR() {
        return this.TS;
    }

    public C06223_yM aY(boolean bl) {
        for (C06310_zu<?> c06310_zu : this.elements) {
            c06310_zu.bk(bl);
        }
        return this;
    }

    public boolean isOpen() {
        return this.sz;
    }

    static /* synthetic */ Logger access$000() {
        return LOGGER;
    }

    public static enum N07616_a {
        SCALING,
        FIXED_1080;

    }
}

