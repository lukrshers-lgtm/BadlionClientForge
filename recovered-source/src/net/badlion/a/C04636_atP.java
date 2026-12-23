/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C02450_Vn;
import net.badlion.a.C02477_WN;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03080_aHg;
import net.badlion.a.C04617_asx;
import net.badlion.a.C04626_atF;
import net.badlion.a.C04708_aui;
import net.badlion.a.C04709_auj;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05203_f;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05362_i;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C06966_az;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableInt;
import org.jetbrains.annotations.NotNull;

public class C04636_atP
extends C06681_bF
implements C03080_aHg {
    private static final C02797_aCO DEFAULT_COLOR = new C02797_aCO(0);
    private static final C02444_Vh[] cfq = new C02444_Vh[]{C05125_db.minecraft.UX().b(C02449_Vm.DIAMOND_SWORD), C05125_db.minecraft.UX().b(C02449_Vm.DIAMOND_BOOTS), C05125_db.minecraft.UX().b(C02449_Vm.DIAMOND_LEGGINGS), C05125_db.minecraft.UX().b(C02449_Vm.DIAMOND_CHESTPLATE), C05125_db.minecraft.UX().b(C02449_Vm.DIAMOND_HELMET), C05125_db.minecraft.UX().b(C02449_Vm.SHIELD)};
    @C02746_aBQ
    private int armorIndex;
    private final transient C04708_aui aUG = new C04708_aui(this);
    private final transient MutableInt cfr = new MutableInt(-1);
    private final transient MutableInt cfs = new MutableInt(-1);
    private final transient MutableInt cft = new MutableInt(-1);
    private transient C06966_az cfu;
    private transient C04626_atF.N05881_b cfv;
    private transient boolean subMenuOpen = false;
    private transient boolean cfw = true;
    private transient C05203_f cfx = new C04991_b(C05521_l.MIDDLE_LEFT, 0.0f, 0.5f, 108.0f, 48.0f, 1920, 1080);
    private transient Pair<String, Integer> cfy = null;
    private transient Pair<String, Integer> cfz = null;

    public C04636_atP() {
        this(null);
    }

    public C04636_atP(C04626_atF.N05881_b n05881_b) {
        super(C01883_LC.cW("ArmorStatusPiece") + (Object)((Object)n05881_b), "", false, new C02618_Yw[0]);
        if (n05881_b != null) {
            this.armorIndex = n05881_b.ordinal();
            this.cfv = n05881_b;
        }
        this.iconDimension = new C06935_aU(104, 88);
        this.setShowInModslist(false);
    }

    @Override
    public void init() {
        this.name = "ArmorStatusPiece" + (Object)((Object)this.cfv);
        this.bal();
        super.init();
    }

    @Override
    public void reset() {
        super.reset();
        this.bal();
    }

    public void bal() {
        C04626_atF c04626_atF = C05125_db.getInstance().getWrapper().getActiveModProfile().getArmorStatus();
        int n = this.bgU() ? (this.bgW() ? 20 : (this.bgV() ? 26 : 20)) : 16;
        n += c04626_atF.bgS() ? 16 : 0;
        int n2 = 16 + (this.bgU() && !c04626_atF.bgS() ? 8 : 0);
        this.cfx.setSize(n += 6, n2);
    }

    @Override
    public C05203_f aDT() {
        return this.cfx;
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05206_fC && this.isEnabled()) {
            int n;
            int n2;
            int n3;
            String string;
            boolean bl;
            C02444_Vh c02444_Vh = C02450_Vn.aLm;
            C04626_atF c04626_atF = C05125_db.getInstance().getWrapper().getActiveModProfile().getArmorStatus();
            if (C05125_db.getInstance().fD().isOpen()) {
                c02444_Vh = cfq[this.armorIndex];
            } else {
                switch (this.bgY()) {
                    case OFFHAND: {
                        c02444_Vh = C05125_db.minecraft.UQ().YN().abm();
                        break;
                    }
                    case HAND: {
                        c02444_Vh = C05125_db.minecraft.UQ().YL();
                        break;
                    }
                    case FEET: 
                    case LEGGINGS: 
                    case CHEST: 
                    case HELMET: {
                        c02444_Vh = C05125_db.minecraft.UX().cM(this.cfv.ordinal());
                    }
                }
            }
            if ((c02444_Vh.isEmpty() || c02444_Vh.kC().getItem() == null || c02444_Vh.isEmpty()) && c04626_atF.bgQ().getValue().booleanValue()) {
                this.c(c04626_atF);
            }
            if (c02444_Vh.isEmpty() || c02444_Vh.kC().getItem() == null || !c04626_atF.isEnabled() || c02444_Vh.isEmpty()) {
                return;
            }
            if (this.mz() == null) {
                return;
            }
            this.aDZ();
            boolean bl2 = false;
            int n4 = this.ayh();
            int n5 = 0;
            int n6 = this.ayg();
            this.aUG.c((float)bl2, n5, this.bfy(), this.bfz(), c04626_atF.Ic());
            int n7 = n4 / 2 - 8;
            int n8 = n5;
            boolean bl3 = c04626_atF.getGraphicModeSettings().iG().isTrue();
            C04626_atF.N05880_a n05880_a = c04626_atF.bgG();
            boolean bl4 = bl = c04626_atF.bgH() == C04709_auj.HORIZONTAL;
            if (!(!c04626_atF.bgE().isTrue() || bl && c04626_atF.isLocked())) {
                string = c02444_Vh.getDisplayName();
                if (this.cfy == null || !this.cfy.getA().equals(string)) {
                    this.cfy = new Pair<String, Integer>(string, this.cq(string));
                }
                n3 = this.cfy.getB();
                n2 = 29;
                n = c02444_Vh.aaI() <= 0 || n05880_a == C04626_atF.N05880_a.BAR ? 3 : 5;
                n += c04626_atF.bgS() ? 0 : 5;
                switch (c04626_atF.bgI()) {
                    case TOP: {
                        n = n6 / 2 + 8;
                        break;
                    }
                    case LEFT: {
                        n2 = n7 - n3 + (n05880_a != C04626_atF.N05880_a.BAR ? 20 : 0);
                        if (!bl3) break;
                        n2 += 4;
                        break;
                    }
                }
                if (bl3) {
                    n2 -= 8;
                    n -= 3;
                }
                if (bl) {
                    n2 += 6;
                }
                this.a(n2, n, string, c04626_atF.bgP(), this.cfs);
            }
            string = this.an(c02444_Vh);
            n3 = 0;
            if (!string.isEmpty()) {
                if (this.cfz == null || !this.cfz.getA().equals(string)) {
                    this.cfz = new Pair<String, Integer>(string, this.cq(string));
                }
                n3 = this.cfz.getB();
            }
            n2 = this.ayh() / 2 - n3 / 2 + (c04626_atF.getGraphicModeSettings().iG().isFalse() ? 7 : 4);
            if (this.bgW()) {
                ++n2;
            }
            if (this.bgV()) {
                n2 += 2;
            }
            n = 25;
            switch (c04626_atF.bgI()) {
                case TOP: {
                    n8 = n6 - 17;
                    n = 3;
                    break;
                }
                case LEFT: {
                    n7 = this.ayh() - 18;
                    n2 = n7 - n3 + 10;
                    n = n6 / 2 - (c04626_atF.bgE().isTrue() ? -6 : 0);
                    break;
                }
                case RIGHT: {
                    n7 = 2;
                    n = n6 / 2 - (c04626_atF.bgE().isTrue() ? -6 : 0);
                    n2 = 29;
                }
            }
            if (c02444_Vh.aaI() > 0 && (n05880_a == C04626_atF.N05880_a.BOTH || n05880_a == C04626_atF.N05880_a.DURABILITY)) {
                if (bl3) {
                    switch (c04626_atF.bgI()) {
                        case TOP: {
                            n2 -= 3;
                            n -= 2;
                            break;
                        }
                        case BOTTOM: {
                            n2 -= 3;
                            n -= 7;
                            break;
                        }
                        default: {
                            n2 -= 8;
                            n -= 4;
                        }
                    }
                }
                if (c02444_Vh.aaU() && !C04617_asx.isOnSkyblock() || c04626_atF.bgD().isFalse()) {
                    this.a(n2, n, string, this.au(1.0 - (double)c02444_Vh.aaJ() / (double)c02444_Vh.aaI()), this.cfr);
                }
            }
            this.f(c02444_Vh, n7, n8);
            this.aEa();
        }
    }

    public void c(C04626_atF c04626_atF) {
        C02477_WN c02477_WN;
        this.aDZ();
        String string = null;
        switch (this.cfv) {
            case FEET: {
                string = "empty_armor_slot_boots";
                break;
            }
            case LEGGINGS: {
                string = "empty_armor_slot_leggings";
                break;
            }
            case CHEST: {
                string = "empty_armor_slot_chestplate";
                break;
            }
            case HELMET: {
                string = "empty_armor_slot_helmet";
                break;
            }
            case OFFHAND: {
                if (!C05125_db.getInstance().fr().is1_12AndUp()) break;
                string = "empty_armor_slot_shield";
            }
        }
        String string2 = "minecraft:" + (C05125_db.getInstance().fr().is1_14AndUp() ? "item" : "items") + "/";
        C02477_WN c02477_WN2 = c02477_WN = string == null ? null : C05125_db.minecraft.dG(string2 + string);
        if (c02477_WN != null) {
            int n = this.ayh() / 2 - 8;
            int n2 = 0;
            int n3 = this.ayg();
            switch (c04626_atF.bgI()) {
                case TOP: {
                    n2 = n3 - 17;
                    break;
                }
                case LEFT: {
                    n = this.ayh() - 18;
                    break;
                }
                case RIGHT: {
                    n = 2;
                }
            }
            C02797_aCO c02797_aCO = c04626_atF.bgR();
            float f2 = c02797_aCO.bra();
            float f3 = c02797_aCO.brb();
            float f4 = c02797_aCO.brc();
            float f5 = c02797_aCO.getAlpha();
            C05125_db.iW.aen();
            C05125_db.iW.aea();
            C05125_db.iW.aW(770, 771);
            C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
            C05125_db.minecraft.UN().q(C05125_db.jd.dY("minecraft:blc/textures/armorstatus/" + string + ".png"));
            C06920_aF.glTranslated(n, n2, 0.0);
            C05125_db.ja.a(7, C02496_Wg.N03373_a.POSITION_TEX_COLOR);
            C05125_db.ja.A(0.0, 0.0, 0.0).b(0.0, 0.0).B(f2, f3, f4, f5).endVertex();
            C05125_db.ja.A(0.0, 16.0, 0.0).b(0.0, 1.0).B(f2, f3, f4, f5).endVertex();
            C05125_db.ja.A(16.0, 16.0, 0.0).b(1.0, 1.0).B(f2, f3, f4, f5).endVertex();
            C05125_db.ja.A(16.0, 0.0, 0.0).b(1.0, 0.0).B(f2, f3, f4, f5).endVertex();
            C05125_db.ja.RI();
            C06920_aF.glTranslated(-n, -n2, 0.0);
        }
        this.aEa();
    }

    public boolean abv() {
        C02444_Vh c02444_Vh = C02450_Vn.aLm;
        switch (this.bgY()) {
            case OFFHAND: {
                c02444_Vh = C05125_db.minecraft.UQ().YN().abm();
                break;
            }
            case HAND: {
                c02444_Vh = C05125_db.minecraft.UQ().YL();
                break;
            }
            case FEET: 
            case LEGGINGS: 
            case CHEST: 
            case HELMET: {
                c02444_Vh = C05125_db.minecraft.UX().cM(this.armorIndex);
            }
        }
        return !c02444_Vh.isEmpty();
    }

    @Override
    public void setEnabled(boolean bl) {
        if (!this.cfw) {
            return;
        }
        this.cfu.setValue(bl);
        if (bl && !this.cfu.booleanValue()) {
            super.setEnabled(false);
        } else {
            super.setEnabled(bl);
        }
    }

    @Override
    public boolean apI() {
        return !(this.box instanceof C05362_i);
    }

    public boolean bgT() {
        return this.cfw;
    }

    public void gu(boolean bl) {
        this.cfw = bl;
    }

    private String an(C02444_Vh c02444_Vh) {
        String string;
        String string2 = this.bgU() ? (this.bgV() ? c02444_Vh.aaI() - c02444_Vh.aaJ() + "/" + c02444_Vh.aaI() : String.valueOf(c02444_Vh.aaI() - c02444_Vh.aaJ())) : (string = "");
        if (this.bgW()) {
            string = (int)((1.0 - (double)c02444_Vh.aaJ() / (double)c02444_Vh.aaI()) * 100.0) + "%";
        }
        return string;
    }

    private int cq(String string) {
        if (C05125_db.getInstance().getWrapper().getActiveModProfile().getArmorStatus().getGraphicModeSettings().iG().isFalse()) {
            return C05125_db.minecraft.UP().cq(string);
        }
        return (int)C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 8.8f, string);
    }

    private void f(C02444_Vh c02444_Vh, int n, int n2) {
        float f2 = (float)c02444_Vh.aaK() - C05125_db.minecraft.US().akf();
        if (f2 > 0.0f) {
            C05125_db.iW.aet();
            float f3 = 1.0f + f2 / 5.0f;
            C05125_db.iW.s(n + 8, n2 + 12, 0.0f);
            C05125_db.iW.r(1.0f / f3, (f3 + 1.0f) / 2.0f, 1.0f);
            C05125_db.iW.s(-(n + 8), -(n2 + 12), 0.0f);
        }
        this.a(c02444_Vh, n, n2);
        if (f2 > 0.0f) {
            C05125_db.iW.aeu();
        }
        C06920_aF.glTranslatef(0.0f, 0.0f, 50.0f);
        this.g(c02444_Vh, n, n2);
        C06920_aF.glTranslatef(0.0f, 0.0f, -50.0f);
    }

    private void g(@NotNull C02444_Vh c02444_Vh, int n, int n2) {
        int n3;
        C04626_atF c04626_atF = this.getActiveModProfile().getArmorStatus();
        if (c02444_Vh.isEmpty()) {
            return;
        }
        boolean bl = C05125_db.getInstance().getWrapper().getActiveModProfile().getArmorStatus().bgF().booleanValue();
        int n4 = n3 = bl ? 0 : c02444_Vh.getStackSize();
        if (bl) {
            for (C02444_Vh c02444_Vh2 : C05125_db.minecraft.UQ().YN().getContents()) {
                if (c02444_Vh2.isEmpty() || !c02444_Vh.l(c02444_Vh2)) continue;
                n3 += c02444_Vh2.getStackSize();
            }
        }
        if (n3 > 1) {
            Object object = String.valueOf(n3);
            if (c02444_Vh.getStackSize() < 1) {
                object = (Object)((Object)C02489_WZ.RED) + String.valueOf(c02444_Vh.getStackSize());
            }
            C06920_aF.glScalef(0.5f, 0.5f, 0.0f);
            this.a(this.cft, (float)(n + 19 - 2 - this.cq((String)object)), (float)(n2 + 6 + 3), (String)object, c04626_atF.getGraphicModeSettings().iG().booleanValue(), c04626_atF.getGraphicModeSettings().jp().booleanValue(), new C02797_aCO(-1));
            C06920_aF.glScalef(-0.5f, -0.5f, 0.0f);
        }
        if (c04626_atF.bgG() != C04626_atF.N05880_a.DURABILITY && (c02444_Vh.aaU() && !C04617_asx.isOnSkyblock() || c04626_atF.bgD().isFalse()) && c02444_Vh.aaI() != 0) {
            int n5 = (int)Math.round(13.0 - (double)c02444_Vh.aaJ() * 13.0 / (double)c02444_Vh.aaI());
            int n6 = (int)Math.round(255.0 - (double)c02444_Vh.aaJ() * 255.0 / (double)c02444_Vh.aaI());
            C05125_db.iW.adT();
            C05125_db.iW.aea();
            C05125_db.iW.aeo();
            C05125_db.iW.n(770, 771, 1, 0);
            C02496_Wg c02496_Wg = C05125_db.ja;
            c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_COLOR);
            this.a(c02496_Wg, n + 2, n2 + 13, 13, 2, 0, 0);
            this.a(c02496_Wg, n + 2, n2 + 13, 12, 1, (255 - n6) / 4, 64);
            this.a(c02496_Wg, n + 2, n2 + 13, n5, 1, 255 - n6, n6);
            c02496_Wg.RI();
            C05125_db.iW.adU();
            C05125_db.iW.aen();
        }
    }

    private void a(C02496_Wg c02496_Wg, int n, int n2, int n3, int n4, int n5, int n6) {
        c02496_Wg.A(n, n2 + n4, 0.0).p(n5, n6, 0, 255).endVertex();
        c02496_Wg.A(n + n3, n2 + n4, 0.0).p(n5, n6, 0, 255).endVertex();
        c02496_Wg.A(n + n3, n2, 0.0).p(n5, n6, 0, 255).endVertex();
        c02496_Wg.A(n, n2, 0.0).p(n5, n6, 0, 255).endVertex();
    }

    private C02797_aCO au(double d2) {
        C04626_atF c04626_atF = C05125_db.getInstance().getWrapper().getActiveModProfile().getArmorStatus();
        if (d2 >= 0.6) {
            return c04626_atF.bgO();
        }
        if (d2 >= 0.4) {
            return c04626_atF.bgN();
        }
        if (d2 >= 0.1) {
            return c04626_atF.bgM();
        }
        if (d2 > 0.0) {
            return c04626_atF.bgL();
        }
        return DEFAULT_COLOR;
    }

    private void a(int n, int n2, String string, C02797_aCO c02797_aCO, MutableInt mutableInt) {
        C04626_atF c04626_atF = C05125_db.getInstance().getWrapper().getActiveModProfile().getArmorStatus();
        boolean bl = c04626_atF.getGraphicModeSettings().iG().isTrue();
        float f2 = 0.64f * (bl ? 0.45f : 0.5f);
        C06920_aF.glPushMatrix();
        if (bl) {
            C06920_aF.glTranslatef((float)n * f2 + 2.0f, (float)n2 * f2, 0.0f);
        }
        C06920_aF.glScalef(f2, f2, 1.0f);
        this.a(mutableInt, (float)n, (float)n2, string, bl, (boolean)c04626_atF.getGraphicModeSettings().jp().getValue(), c02797_aCO);
        C06920_aF.glPopMatrix();
    }

    private boolean bgU() {
        return C05125_db.getInstance().getWrapper().getActiveModProfile().getArmorStatus().bgG() != C04626_atF.N05880_a.BAR;
    }

    private boolean bgV() {
        return C05125_db.getInstance().getWrapper().getActiveModProfile().getArmorStatus().bgJ().isTrue();
    }

    private boolean bgW() {
        return C05125_db.getInstance().getWrapper().getActiveModProfile().getArmorStatus().bgK().isTrue();
    }

    public void a(C06966_az c06966_az) {
        this.cfu = c06966_az;
    }

    public void a(C04626_atF.N05881_b n05881_b) {
        if (this.armorIndex < 0 || this.armorIndex >= C04626_atF.N05881_b.values().length) {
            this.armorIndex = n05881_b.ordinal();
            this.cfv = n05881_b;
        }
    }

    public C06966_az bgX() {
        return this.cfu;
    }

    @Override
    public boolean isEnabled() {
        C04626_atF c04626_atF = C05125_db.getInstance().getWrapper().getActiveModProfile().getArmorStatus();
        if (!c04626_atF.isEnabled()) {
            return false;
        }
        return this.cfu.booleanValue();
    }

    public C04626_atF.N05881_b bgY() {
        if (this.cfv == null) {
            this.cfv = C04626_atF.N05881_b.values()[this.armorIndex];
        }
        return this.cfv;
    }

    @Override
    public void setName(String string) {
    }

    @Override
    public String getName() {
        return this.bgY().getFancyName();
    }

    @Override
    public String apw() {
        return this.bgY().getFancyName();
    }

    @Override
    public String aqJ() {
        return this.bgY().getFancyName();
    }

    @Override
    public boolean aqK() {
        return this.subMenuOpen;
    }

    @Override
    public void eH(boolean bl) {
        this.subMenuOpen = bl;
    }

    @Override
    public boolean aqL() {
        return false;
    }

    @Override
    public void eI(boolean bl) {
    }

    void resetCache() {
        this.cfy = null;
        this.cfz = null;
    }

    @Override
    public C02615_Yt getParentMod() {
        return C05125_db.getInstance().getWrapper().getActiveModProfile().getArmorStatus();
    }
}

