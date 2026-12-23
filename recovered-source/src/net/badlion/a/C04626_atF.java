/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import net.badlion.a.C01565_FC;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02613_Yr;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02654_Zf;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04627_atG;
import net.badlion.a.C04628_atH;
import net.badlion.a.C04629_atI;
import net.badlion.a.C04630_atJ;
import net.badlion.a.C04631_atK;
import net.badlion.a.C04632_atL;
import net.badlion.a.C04633_atM;
import net.badlion.a.C04634_atN;
import net.badlion.a.C04635_atO;
import net.badlion.a.C04636_atP;
import net.badlion.a.C04709_auj;
import net.badlion.a.C04710_auk;
import net.badlion.a.C04991_b;
import net.badlion.a.C05112_dO;
import net.badlion.a.C05125_db;
import net.badlion.a.C05203_f;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05307_gy;
import net.badlion.a.C05309_h;
import net.badlion.a.C05362_i;
import net.badlion.a.C05521_l;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06637_aO;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C06966_az;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C04626_atF
extends C06637_aO<C04636_atP> {
    @C02746_aBQ
    private N05880_a armorMode = N05880_a.BOTH;
    @C02746_aBQ
    private C04709_auj armorOrientation = C04709_auj.VERTICAL;
    @C02746_aBQ
    private C04710_auk durabilityTextPosition = C04710_auk.RIGHT;
    @C02746_aBQ
    private C02797_aCO colorItemName = new C02797_aCO(-1);
    @C02746_aBQ
    private C02797_aCO colorSixtyPercent = new C02797_aCO(-1);
    @C02746_aBQ
    private C02797_aCO colorFortyPercent = new C02797_aCO(-256);
    @C02746_aBQ
    private C02797_aCO colorTenPercent = new C02797_aCO(-52480);
    @C02746_aBQ
    private C02797_aCO colorZeroPercent = new C02797_aCO(-65536);
    @C02746_aBQ
    @C02754_aBY(bpX="3.8")
    private C02797_aCO vanillaBgColor = new C02797_aCO(-16777216);
    @C02746_aBQ
    private final C06966_az fancyFont = new C06966_az(false);
    @C02746_aBQ
    private final C06966_az hideDurabilityForUnbreakables = new C06966_az(false);
    @C02746_aBQ
    private final C06966_az showMaxDurability = new C06966_az(false);
    @C02746_aBQ
    private final C06966_az showPercentage = new C06966_az(false);
    @C02746_aBQ
    private final C06966_az handPiece = new C06966_az(false);
    @C02746_aBQ
    private final C06966_az bootPiece = new C06966_az(false);
    @C02746_aBQ
    private final C06966_az leggingPiece = new C06966_az(false);
    @C02746_aBQ
    private final C06966_az chestPiece = new C06966_az(false);
    @C02746_aBQ
    private final C06966_az helmetPiece = new C06966_az(false);
    @C02746_aBQ
    private final C06966_az offHandPiece = new C06966_az(false);
    @C02754_aBY(bpX="3.6")
    @C02746_aBQ
    private final C06966_az vanillaBackground = new C06966_az(false);
    @C02746_aBQ
    private final MutableBoolean showItemName = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableBoolean showTotalInInv = new MutableBoolean(false);
    @C02746_aBQ
    private C05112_dO graphicModeSettings = new C05112_dO().B(false);
    private final transient C06637_aO.N08160_a<C04636_atP> cfo = new C04627_atG(this);

    public C04626_atF() {
        super(C01883_LC.cW("Armor Status"), C01883_LC.cW("Display your armor durability"), false, C02618_Yw.POPULAR, C02618_Yw.PVP);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991339-Armor-Status-Mod");
        this.iconDimension = new C06935_aU(104, 88);
        this.names.addAll(Arrays.asList("Armour Status", "Equipment"));
        this.forceAddMod = true;
    }

    @Override
    public LinkedList<C04636_atP> getDefaultChildren() {
        LinkedList<C04636_atP> linkedList = new LinkedList<C04636_atP>();
        linkedList.add(new C04636_atP(N05881_b.HAND));
        linkedList.add(new C04636_atP(N05881_b.FEET));
        linkedList.add(new C04636_atP(N05881_b.LEGGINGS));
        linkedList.add(new C04636_atP(N05881_b.CHEST));
        linkedList.add(new C04636_atP(N05881_b.HELMET));
        linkedList.add(new C04636_atP(N05881_b.OFFHAND));
        return linkedList;
    }

    @Override
    public void init() {
        this.registerEvent(C06391_a.RENDER_GAME);
        if (this.childMods.size() != 6) {
            C02608_Ym c02608_Ym = C05125_db.getInstance().getWrapper().getActiveModProfile();
            List<C02613_Yr> list = c02608_Ym.getAllMods();
            if (this.locked.booleanValue()) {
                c02608_Ym.unregisterBox(this.box);
            }
            for (C06681_bF c06681_bF : this.childMods) {
                c02608_Ym.unregisterBox(c06681_bF.mz());
                list.remove(c06681_bF);
            }
            this.registeredChildren = false;
            this.childMods = null;
            this.registerChildren();
            C05125_db.jZ = C05125_db.jZ + "AM: C<6, C=" + this.childMods.size();
        }
        if (this.handPiece == null) {
            C05125_db.jZ = C05125_db.jZ + "AM: HP = NULL";
        }
        if (this.bootPiece == null) {
            C05125_db.jZ = C05125_db.jZ + "AM: BP = NULL";
        }
        if (this.leggingPiece == null) {
            C05125_db.jZ = C05125_db.jZ + "AM: LP = NULL";
        }
        if (this.chestPiece == null) {
            C05125_db.jZ = C05125_db.jZ + "AM: CP = NULL";
        }
        if (this.helmetPiece == null) {
            C05125_db.jZ = C05125_db.jZ + "AM: HLP = NULL";
        }
        if (this.offHandPiece == null) {
            C05125_db.jZ = C05125_db.jZ + "AM: OFH = NULL";
        }
        if (!C05125_db.getInstance().fr().is1_12AndUp()) {
            ((C04636_atP)this.childMods.get(5)).gu(false);
            this.offHandPiece.Z(false);
        } else {
            ((C04636_atP)this.childMods.get(5)).gu(true);
        }
        ((C04636_atP)this.childMods.get(0)).a(this.handPiece);
        ((C04636_atP)this.childMods.get(1)).a(this.bootPiece);
        ((C04636_atP)this.childMods.get(2)).a(this.leggingPiece);
        ((C04636_atP)this.childMods.get(3)).a(this.chestPiece);
        ((C04636_atP)this.childMods.get(4)).a(this.helmetPiece);
        ((C04636_atP)this.childMods.get(5)).a(this.offHandPiece);
        ((C04636_atP)this.childMods.get(0)).a(N05881_b.HAND);
        ((C04636_atP)this.childMods.get(1)).a(N05881_b.FEET);
        ((C04636_atP)this.childMods.get(2)).a(N05881_b.LEGGINGS);
        ((C04636_atP)this.childMods.get(3)).a(N05881_b.CHEST);
        ((C04636_atP)this.childMods.get(4)).a(N05881_b.HELMET);
        ((C04636_atP)this.childMods.get(5)).a(N05881_b.OFFHAND);
        super.init();
        if (this.firstLoaded) {
            this.firstLoaded = false;
            this.reset();
        }
    }

    @Override
    public void reset() {
        this.graphicModeSettings = C05125_db.getInstance().getWrapper().getActiveModProfile().getGraphicModeSettings().ju();
        this.graphicModeSettings.jg().setEnabled(false);
        this.vanillaBackground.setValue(false);
        this.armorMode = N05880_a.BOTH;
        this.armorOrientation = C04709_auj.VERTICAL;
        this.durabilityTextPosition = C04710_auk.RIGHT;
        this.fancyFont.setValue(false);
        this.hideDurabilityForUnbreakables.setValue(false);
        this.showMaxDurability.setValue(false);
        this.showPercentage.setValue(false);
        this.handPiece.setFalse();
        this.bootPiece.setFalse();
        this.leggingPiece.setFalse();
        this.chestPiece.setFalse();
        this.helmetPiece.setFalse();
        this.offHandPiece.setFalse();
        if (this.isEnabled()) {
            for (C04636_atP c04636_atP : this.childMods) {
                c04636_atP.setEnabled(true);
            }
        }
        this.colorItemName = new C02797_aCO(-1);
        this.colorSixtyPercent = new C02797_aCO(-1);
        this.colorFortyPercent = new C02797_aCO(-256);
        this.colorTenPercent = new C02797_aCO(-52480);
        this.colorZeroPercent = new C02797_aCO(-65536);
        this.vanillaBgColor = new C02797_aCO(-16777216);
        this.showItemName.setFalse();
        this.showTotalInInv.setFalse();
        super.reset();
        if (!C05125_db.getInstance().fr().is1_12AndUp()) {
            ((C04636_atP)this.childMods.get(5)).setEnabled(false);
            this.offHandPiece.Z(false);
        } else {
            ((C04636_atP)this.childMods.get(5)).gu(true);
        }
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        C04628_atH c04628_atH = new C04628_atH(this);
        c02585_YP.a(C02580_YK.GENERAL).a(new C02654_Zf<N05880_a>(C01883_LC.b("Display Mode", new Object[0]), this.armorMode, N05880_a.values(), new C04632_atL(this)), new C02654_Zf<C04709_auj>(C01883_LC.b("Display Orientation", new Object[0]), this.armorOrientation, C04709_auj.values(), new C04633_atM(this)), new C02654_Zf<C04710_auk>(C01883_LC.b("Durability Position", new Object[0]), this.durabilityTextPosition, C04710_auk.values(), new C04634_atN(this)), new C02657_Zi(C01883_LC.b("Locked Mode", new Object[0]), this.locked, new C04629_atI(this)), new C02657_Zi(C01883_LC.b("Max Durability", new Object[0]), this.showMaxDurability, c04628_atH), new C02657_Zi(C01883_LC.b("Percentage", new Object[0]), this.showPercentage, new C04630_atJ(this)), new C02657_Zi(C01883_LC.b("Item Names", new Object[0]), this.showItemName, new C04631_atK(this)), new C02657_Zi(C01883_LC.b("Rounded Corners", new Object[0]), this.graphicModeSettings.jo(), mutableBoolean -> {
            for (C04636_atP c04636_atP : this.childMods) {
                c04636_atP.getGraphicModeSettings().jo().setValue(mutableBoolean.booleanValue());
            }
        }));
        c02585_YP.a(C02580_YK.COLOR).a(new C02659_Zk(C01883_LC.b("Background", new Object[0]), this.graphicModeSettings.jg()).eA(true).aoM(), new C02659_Zk(C01883_LC.b("Item Name", new Object[0]), this.colorItemName).eA(true), new C02659_Zk(C01883_LC.b("Durability", new Object[0]), this.colorSixtyPercent).eA(true), new C02659_Zk(C01883_LC.b("40% Damage", new Object[0]), this.colorFortyPercent).eA(true), new C02659_Zk(C01883_LC.b("10% Damage", new Object[0]), this.colorTenPercent).eA(true), new C02659_Zk(C01883_LC.b("0% Damage", new Object[0]), this.colorZeroPercent).eA(true), new C02659_Zk(C01883_LC.b("Vanilla Background Color", new Object[0]), this.vanillaBgColor).eA(true).aoM());
        C01565_FC c01565_FC = new C01565_FC(this, f2, this.childMods, null, null);
        c01565_FC.E(new C04635_atO(this));
        c02585_YP.fg(C01883_LC.b("Items", new Object[0])).b(C01883_LC.b("Customization Options", new Object[0]), c01565_FC);
        c02585_YP.a(C02580_YK.ADVANCED).a(new C02657_Zi(C01883_LC.b("Show Total Inventory Item Count", new Object[0]), this.showTotalInInv), new C02657_Zi(C01883_LC.b("Hide durability for unbreakable item", new Object[0]), this.hideDurabilityForUnbreakables, c04628_atH), new C02657_Zi(C01883_LC.b("Vanilla Background", new Object[0]), this.vanillaBackground), C05125_db.eX() ? null : new C02657_Zi(C01883_LC.b("Badlion Font", new Object[0]), this.getGraphicModeSettings().iG()));
        return c02585_YP.r(this);
    }

    public void bgB() {
        boolean bl = this.isLocked() && this.box != null && this.box instanceof C05309_h;
        float f2 = 0.0f;
        float f3 = 0.0f;
        if (bl) {
            f2 = this.box.getX();
            f3 = this.box.getY();
            this.unlock();
        }
        for (C04636_atP c04636_atP : this.childMods) {
            if (!c04636_atP.isEnabled()) continue;
            C05203_f c05203_f = c04636_atP.aDT();
            C05203_f c05203_f2 = c04636_atP.mz();
            if (c05203_f == null || c05203_f2 == null) continue;
            double d2 = (double)c05203_f2.getWidth() / (double)c05203_f.getWidth();
            double d3 = (double)c05203_f2.getHeight() / (double)c05203_f.getHeight();
            c04636_atP.bal();
            if (c05203_f2 instanceof C05362_i) {
                C05307_gy.a((C05362_i)c05203_f2);
                c05203_f2 = c04636_atP.mz();
            }
            c05203_f2.setSize((int)Math.round((double)c05203_f.getWidth() * d2), (int)Math.round((double)c05203_f.getHeight() * d3));
        }
        if (bl) {
            this.locked.setValue(true);
            this.bgC();
            this.lock(this.cfo);
            if (this.box != null) {
                C05125_db.getInstance().fD().mV().a(this.box, f2, f3);
            }
        }
    }

    public void bgC() {
        if (this.locked.booleanValue()) {
            C02608_Ym c02608_Ym = C05125_db.getInstance().getWrapper().getActiveModProfile();
            if (this.box != null) {
                c02608_Ym.unregisterBox(this.box);
                c02608_Ym.removeBox(this.box);
            } else {
                for (C06681_bF c06681_bF : this.childMods) {
                    if (!c06681_bF.isEnabled()) continue;
                    if (c06681_bF.mz() instanceof C05362_i) {
                        C05307_gy.a((C05362_i)c06681_bF.mz());
                    }
                    c02608_Ym.unregisterBox(c06681_bF.mz());
                    c02608_Ym.removeBox(c06681_bF.mz());
                    c06681_bF.g(null);
                }
            }
            C05309_h c05309_h = this.createDefaultBox();
            if (c05309_h != null) {
                this.box = c05309_h;
                c02608_Ym.registerBox(this.box);
            }
        } else if (this.box != null) {
            C02608_Ym c02608_Ym = C05125_db.getInstance().getWrapper().getActiveModProfile();
            c02608_Ym.unregisterBox(this.box);
            c02608_Ym.removeBox(this.box);
            for (C06681_bF c06681_bF : this.childMods) {
                C05203_f c05203_f = c06681_bF.mz();
                C05521_l c05521_l = C05521_l.fromDisplay(c05203_f.getX(), c05203_f.getY());
                C04991_b c04991_b = new C04991_b(c05521_l, c05521_l.getRelativeX(c05203_f.getX(), c05203_f.getWidth()), c05521_l.getRelativeY(c05203_f.getY(), c05203_f.getHeight()), c05203_f.getWidth(), c05203_f.getHeight(), C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
                c04991_b.setIdentifier(c06681_bF.getBoxId());
                c06681_bF.g(c04991_b);
                c02608_Ym.registerBox(c04991_b);
            }
            this.box = null;
        }
    }

    @Override
    public C05309_h createDefaultBox() {
        if (this.isEnabled()) {
            Object object;
            float f2 = 0.0f;
            float f3 = 0.0f;
            ArrayList<C06681_bF> arrayList = new ArrayList<C06681_bF>();
            for (C06681_bF c06681_bF : this.childMods) {
                if (!c06681_bF.isEnabled()) continue;
                arrayList.add(c06681_bF);
                f2 = c06681_bF.aDT().getWidth() * 3.0f;
                f3 = c06681_bF.aDT().getHeight() * 3.0f;
            }
            ArrayList arrayList2 = new ArrayList();
            float f4 = 1.0f / (float)arrayList.size();
            float f5 = 0.0f;
            boolean bl = this.armorOrientation == C04709_auj.VERTICAL;
            ListIterator listIterator = arrayList.listIterator(arrayList.size());
            while (listIterator.hasPrevious()) {
                object = (C06681_bF)listIterator.previous();
                C05362_i c05362_i = new C05362_i(bl ? 0.0f : f5, bl ? f5 : 0.0f, bl ? 1.0f : f4, bl ? f4 : 1.0f);
                c05362_i.setIdentifier(((C06681_bF)object).getBoxId());
                arrayList2.add(c05362_i);
                ((C06681_bF)object).g(c05362_i);
                f5 += f4;
            }
            object = new C05309_h(arrayList2, C05521_l.MIDDLE_LEFT, 0.0f, 0.6333333f, bl ? f2 : f2 * (float)arrayList.size(), bl ? f3 * (float)arrayList.size() : f3, 1920, 1080);
            ((C04991_b)object).setIdentifier(this.getBoxId());
            ((C05309_h)object).setEditable(false);
            return object;
        }
        return null;
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05206_fC) {
            this.colorItemName.awr();
            this.graphicModeSettings.jg().awr();
            this.colorSixtyPercent.awr();
            this.colorFortyPercent.awr();
            this.colorTenPercent.awr();
            this.colorZeroPercent.awr();
            if (this.showItemName.isTrue() && this.graphicModeSettings.jg().isEnabled()) {
                this.graphicModeSettings.jg().setEnabled(false);
            }
        }
        super.onEvent(event);
    }

    public C02797_aCO Ic() {
        return this.graphicModeSettings.jg();
    }

    public C06966_az bgD() {
        return this.hideDurabilityForUnbreakables;
    }

    public MutableBoolean bgE() {
        return this.showItemName;
    }

    public MutableBoolean bgF() {
        return this.showTotalInInv;
    }

    public N05880_a bgG() {
        return this.armorMode;
    }

    public C04709_auj bgH() {
        return this.armorOrientation;
    }

    public C04710_auk bgI() {
        return this.durabilityTextPosition;
    }

    public MutableBoolean bgJ() {
        return this.showMaxDurability;
    }

    public MutableBoolean bgK() {
        return this.showPercentage;
    }

    public C02797_aCO bgL() {
        return this.colorZeroPercent;
    }

    public C02797_aCO bgM() {
        return this.colorTenPercent;
    }

    public C02797_aCO bgN() {
        return this.colorFortyPercent;
    }

    public C02797_aCO bgO() {
        return this.colorSixtyPercent;
    }

    public C02797_aCO bgP() {
        return this.colorItemName;
    }

    public C05112_dO getGraphicModeSettings() {
        return this.graphicModeSettings;
    }

    public C06966_az bgQ() {
        return this.vanillaBackground;
    }

    public C02797_aCO bgR() {
        return this.vanillaBgColor;
    }

    public boolean bgS() {
        return (this.durabilityTextPosition == C04710_auk.LEFT || this.durabilityTextPosition == C04710_auk.RIGHT) && this.armorMode != N05880_a.BAR;
    }

    static /* synthetic */ LinkedList a(C04626_atF c04626_atF) {
        return c04626_atF.childMods;
    }

    static /* synthetic */ N05880_a a(C04626_atF c04626_atF, N05880_a n05880_a) {
        c04626_atF.armorMode = n05880_a;
        return c04626_atF.armorMode;
    }

    static /* synthetic */ C04709_auj a(C04626_atF c04626_atF, C04709_auj c04709_auj) {
        c04626_atF.armorOrientation = c04709_auj;
        return c04626_atF.armorOrientation;
    }

    static /* synthetic */ C04710_auk a(C04626_atF c04626_atF, C04710_auk c04710_auk) {
        c04626_atF.durabilityTextPosition = c04710_auk;
        return c04626_atF.durabilityTextPosition;
    }

    static /* synthetic */ C05112_dO b(C04626_atF c04626_atF) {
        return c04626_atF.graphicModeSettings;
    }

    public static enum N05881_b {
        HAND("Main Hand"),
        FEET("Boots"),
        LEGGINGS("Leggings"),
        CHEST("Chestplate"),
        HELMET("Helmet"),
        OFFHAND("Offhand");

        private final String fancyName;

        private N05881_b(String string2) {
            this.fancyName = string2;
        }

        public String getFancyName() {
            return this.fancyName;
        }
    }

    public static enum N05880_a {
        DURABILITY(C01883_LC.cW("Durability")),
        BAR(C01883_LC.cW("Bar")),
        BOTH(C01883_LC.cW("Both"));

        private final String niceName;

        private N05880_a(String string2) {
            this.niceName = string2;
        }

        public String toString() {
            return C01883_LC.translate(this.niceName, new Object[0]);
        }
    }
}

