/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.render;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02475_WL;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02587_YR;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02654_Zf;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02661_Zm;
import net.badlion.a.C02668_Zt;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04708_aui;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05521_l;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.mods.render.C06701_bZ;
import net.badlion.clientcommon.mods.render.C06755_ca;
import net.badlion.clientcommon.mods.render.C06756_cb;
import net.badlion.clientcommon.mods.render.C06757_cc;
import net.badlion.clientcommon.mods.render.C06758_cd;
import net.badlion.clientcommon.mods.render.C06759_ce;
import net.badlion.clientcommon.mods.render.C06760_cf;
import net.badlion.clientcommon.mods.render.C06761_cg;
import net.badlion.clientcommon.mods.render.C06762_ch;
import net.badlion.clientcommon.util.C06920_aF;
import net.badlion.clientcommon.util.C06930_aP;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C06939_aY;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06700_bY
extends C06681_bF {
    private static final int cdo = 15;
    private static final int cdp = 11;
    private static final int cdq = 20;
    private static final C02797_aCO bIr = new C02797_aCO(-1);
    private final transient C02474_WK WC = C05125_db.jd.dY("pack.png");
    private final transient C04708_aui aUG = new C04708_aui(this);
    private final transient Map<String, MutableInt> cdr = new HashMap<String, MutableInt>();
    private final transient MutableInt cds = new MutableInt(-1);
    private final transient MutableInt cdt = new MutableInt(-1);
    private final transient MutableInt cdu = new MutableInt(-1);
    private final transient C06939_aY<String> cdv;
    @C02746_aBQ
    private MutableDouble nameTextSize = new MutableDouble(15.0);
    @C02746_aBQ
    private final MutableBoolean showIcon = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean showFileType = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableBoolean showDescription = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableBoolean centerTitle = new MutableBoolean(true);
    @C02746_aBQ
    private N08228_b packDisplayOrder = N08228_b.TOP_PACK;
    @C02746_aBQ
    private N08227_a titleColorDisplayOption = N08227_a.WHITE_TEXT_ONLY;
    @C02746_aBQ
    private final C02797_aCO titleFullReplaceColor = new C02797_aCO();
    @C02746_aBQ
    private N08227_a descriptionColorDisplayOption = N08227_a.WHITE_TEXT_ONLY;
    @C02746_aBQ
    private final C02797_aCO descriptionFullReplaceColor = new C02797_aCO();
    @C02746_aBQ
    private final MutableBoolean useBadlionFont = new MutableBoolean(false);
    @C02746_aBQ
    private final MutableBoolean textShadow = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean bold = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean italic = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean underline = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean strikethrough = new MutableBoolean(true);
    @C02746_aBQ
    private final MutableBoolean obfuscated = new MutableBoolean(true);
    @C02746_aBQ
    private boolean migratedSize = false;

    public C06700_bY() {
        super(C01883_LC.cW("Pack Display"), C01883_LC.cW("Display your currently equipped resource pack"), false, new C02618_Yw[0]);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013917080-Pack-Display-Mod");
        this.iconDimension = new C06935_aU(80, 28);
        this.names.addAll(Arrays.asList("Resource pack display", "Texture pack display"));
        this.h(new C04991_b(C05521_l.TOP_LEFT, 0.0f, 0.34166667f, 350.0f, 80.0f, 1920, 1080));
        this.cdv = new C06701_bZ(this);
    }

    @Override
    public void init() {
        boolean bl;
        boolean bl2 = bl = C05125_db.getInstance().getWrapper().getActiveModProfile().getBoxForName(this.getBoxId()) == null;
        if (this.migratedSize || bl) {
            this.defaultBox.setSize(350.0f, this.defaultBox.getHeight());
        }
        super.init();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        C02587_YR c02587_YR = c02585_YP.a(C02580_YK.GENERAL);
        C02587_YR c02587_YR2 = c02585_YP.a(C02580_YK.COLOR);
        C02587_YR c02587_YR3 = c02585_YP.fg(C01883_LC.b("Effects", new Object[0]));
        c02587_YR.a(new C02657_Zi(C01883_LC.b("Pack Icon", new Object[0]), this.showIcon), new C02657_Zi(C01883_LC.b("Pack File Suffix", new Object[0]), C01883_LC.b("Whether or not to show the file type {0} at the end of the pack name.", "(.zip)"), this.showFileType), new C02657_Zi(C01883_LC.b("Pack Description", new Object[0]), this.showDescription, new C06755_ca(this)), C05125_db.eX() ? null : new C02657_Zi(C01883_LC.b("Badlion Font", new Object[0]), this.useBadlionFont), new C02657_Zi(C01883_LC.b("Text Shadow", new Object[0]), this.textShadow), new C02654_Zf<N08228_b>(C01883_LC.b("Pack Order", new Object[0]), this.packDisplayOrder, this.bfN(), new C06757_cc(this), new C06758_cd(this)), new C02654_Zf<N08227_a>(C01883_LC.b("Title Replacement", new Object[0]), this.titleColorDisplayOption, N08227_a.values(), new C06759_ce(this), new C06760_cf(this)), new C02654_Zf<N08227_a>(C01883_LC.b("Description Replacement", new Object[0]), this.descriptionColorDisplayOption, N08227_a.values(), new C06761_cg(this), new C06762_ch(this)), new C02661_Zm(C01883_LC.b("Pack Name Font Size", new Object[0]), this.nameTextSize, 10.0f, 20.0f, 1.0f), new C02661_Zm(C01883_LC.b("Border Width", new Object[0]), new C06756_cb(this), this.graphicModeSettings.jt(), 1.0f, 10.0f, 1.0f));
        c02587_YR2.a(new C02668_Zt(C01883_LC.b("Title Replacement", new Object[0]), this.titleFullReplaceColor), new C02668_Zt(C01883_LC.b("Description Replacement", new Object[0]), this.descriptionFullReplaceColor), new C02668_Zt(C01883_LC.b("Background", new Object[0]), this.graphicModeSettings.jg()).aoM(), new C02668_Zt(C01883_LC.b("Border", new Object[0]), this.graphicModeSettings.jh()).aoM());
        if (this.showDescription.isFalse()) {
            c02587_YR3.a(new C02584_YO[]{new C02657_Zi(C01883_LC.b("Move Title Down", new Object[0]), this.centerTitle)});
        }
        c02587_YR3.a(new C02657_Zi(C01883_LC.b("Bold Effect", new Object[0]), this.bold), new C02657_Zi(C01883_LC.b("Italic Effect", new Object[0]), this.italic), new C02657_Zi(C01883_LC.b("Underline Effect", new Object[0]), this.underline), new C02657_Zi(C01883_LC.b("Strikethrough Effect", new Object[0]), this.strikethrough), new C02657_Zi(C01883_LC.b("Obfuscated Effect", new Object[0]), this.obfuscated));
        return c02585_YP.r(this);
    }

    @Override
    public void bdr() {
        super.bdr();
        this.box.setSize(250.0f, 57.0f);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05206_fC) {
            this.getGraphicModeSettings().jg().awr();
            if (this.titleFullReplaceColor.isEnabled()) {
                this.titleFullReplaceColor.awr();
            }
            if (this.descriptionFullReplaceColor.isEnabled()) {
                this.descriptionFullReplaceColor.awr();
            }
        }
        super.onEvent(event);
    }

    @Override
    protected void eF(boolean bl) {
        float f2;
        if (!this.isEnabled()) {
            return;
        }
        if (this.packDisplayOrder == N08228_b.MIDDLE_PACK && C05125_db.minecraft.Va().acD().size() % 2 == 0) {
            this.packDisplayOrder = N08228_b.TOP_PACK;
        }
        C02475_WL c02475_WL = this.bfL();
        int n = (this.showIcon.isTrue() ? this.ayg() : 0) + this.f(c02475_WL);
        boolean bl2 = C05125_db.getInstance().fD().isOpen();
        if (bl2) {
            n = this.ayh();
        }
        this.bn(n, this.ayg());
        if (this.graphicModeSettings.jg().isEnabled()) {
            this.aUG.c(0.0f, 0.0f, n, this.ayg(), this.graphicModeSettings.jg());
        }
        C05125_db.iW.color(1.0f, 1.0f, 1.0f, 1.0f);
        if (this.showIcon.booleanValue()) {
            if (c02475_WL != null && !bl2) {
                c02475_WL.aiw();
                this.bfK();
            } else {
                String string = this.cdv.get();
                if (string != null) {
                    C05125_db.jl.lZ(string);
                    this.bfK();
                }
            }
        }
        String string = this.d(c02475_WL);
        if (bl2) {
            string = "Default";
        }
        float f3 = 0.0f;
        float f4 = f2 = this.graphicModeSettings.jh().isEnabled() ? (float)this.graphicModeSettings.jt() * 0.5f : 0.0f;
        if (this.showIcon.booleanValue()) {
            f3 += (float)this.ayg();
            f3 -= f2;
        } else {
            f3 += f2;
        }
        f3 += 6.0f;
        f2 += 2.0f;
        f3 *= 0.5f;
        f2 *= 0.5f;
        f2 = (float)this.ayg() / 4.0f - f2;
        f2 = (float)((double)f2 + ((double)((float)this.graphicModeSettings.jt() / 1.2f) - 0.5));
        boolean bl3 = this.bfO();
        if (this.showDescription.isFalse() && this.centerTitle.isTrue()) {
            f2 = (float)this.ayg() / 2.0f - (float)(bl3 ? 11 : 8);
        }
        boolean bl4 = this.textShadow.booleanValue();
        C06920_aF.glPushMatrix();
        float f5 = this.nameTextSize.floatValue() / 10.0f;
        C06920_aF.glTranslatef(f3 * 2.0f, f2, 0.0f);
        C06920_aF.glPushMatrix();
        C06920_aF.glScalef(f5, f5, 1.0f);
        C06920_aF.glTranslatef(0.0f, -(f5 * 10.0f - 10.0f) * 0.5f - (this.showDescription.isTrue() ? 2.0f * f5 : 0.0f), 0.0f);
        String string2 = string;
        if (this.titleColorDisplayOption == N08227_a.FULL_PACK_TEXT) {
            this.a(string2, 0.0f, bl3, bl4, true);
        } else {
            C02797_aCO c02797_aCO = this.titleFullReplaceColor.isEnabled() ? this.titleFullReplaceColor : bIr;
            string2 = C02489_WZ.getTextOnlyWithFormatting(this.kA(string));
            this.a(this.cds, 0.0f, 0.0f, string2, bl3, bl4, c02797_aCO);
        }
        C06920_aF.glPopMatrix();
        int n2 = (int)f2 / 2 + (bl3 ? 8 : 5);
        C06920_aF.glScalef(0.65f, 0.65f, 1.0f);
        if (!bl2) {
            if (this.showDescription.isTrue()) {
                int n3 = 0;
                Iterator<String> iterator = this.e(c02475_WL).iterator();
                while (iterator.hasNext()) {
                    String string3;
                    String string4 = string3 = iterator.next();
                    if (this.descriptionColorDisplayOption == N08227_a.FULL_PACK_TEXT) {
                        this.a(string4, (float)n2, bl3, bl4, false);
                    } else {
                        C02797_aCO c02797_aCO = this.descriptionFullReplaceColor.isEnabled() ? this.descriptionFullReplaceColor : bIr;
                        string4 = C02489_WZ.getTextOnlyWithFormatting(this.kA(string3));
                        this.a(n3 == 0 ? this.cdt : this.cdu, 0.0f, (float)n2, string4, bl3, bl4, c02797_aCO);
                    }
                    if (++n3 < 2) {
                        n2 += 10;
                        continue;
                    }
                    break;
                }
            }
        } else if (this.showDescription.isTrue()) {
            String string5 = this.bfM();
            this.a(this.cdt, 0.0f, (float)n2, string5, bl3, bl4, bIr);
        }
        C06920_aF.glPopMatrix();
        this.aEa();
    }

    private void bfK() {
        double d2 = this.graphicModeSettings.jh().isEnabled() ? (double)this.graphicModeSettings.jt() : 0.0;
        float f2 = (float)((double)this.ayg() - d2 - d2);
        C06930_aP.a(d2, d2, 0.0f, 0.0f, (double)f2, (double)f2, f2, f2);
    }

    private void a(String string, float f2, boolean bl, boolean bl2, boolean bl3) {
        String string2;
        Object indexOutOfBoundsException;
        ArrayList<Pair<Object, Boolean>> arrayList = new ArrayList<Pair<Object, Boolean>>();
        int n = 0;
        boolean bl4 = true;
        char[] cArray = string.toCharArray();
        int n2 = 0;
        for (char pair : cArray) {
            if (pair == '\u00a7') {
                try {
                    indexOutOfBoundsException = C02489_WZ.fromFormattingCode(string.charAt(n2 + 1));
                    if (indexOutOfBoundsException != null) {
                        if (indexOutOfBoundsException != C02489_WZ.WHITE && indexOutOfBoundsException != C02489_WZ.RESET && bl4) {
                            string2 = string.substring(n, n2);
                            arrayList.add(Pair.of(string2, true));
                            bl4 = false;
                            n = n2;
                        }
                        if (!(bl4 || indexOutOfBoundsException != C02489_WZ.WHITE && indexOutOfBoundsException != C02489_WZ.RESET)) {
                            string2 = string.substring(n, n2);
                            arrayList.add(Pair.of(string2, false));
                            bl4 = true;
                            n = n2;
                        }
                    }
                }
                catch (ArrayIndexOutOfBoundsException | StringIndexOutOfBoundsException indexOutOfBoundsException2) {
                    // empty catch block
                }
            }
            if (++n2 != string.length()) continue;
            indexOutOfBoundsException = string.substring(n, n2);
            if (((String)indexOutOfBoundsException).startsWith("\u00a7f") || ((String)indexOutOfBoundsException).startsWith("\u00a7r")) {
                arrayList.add(Pair.of(indexOutOfBoundsException, true));
                continue;
            }
            arrayList.add(Pair.of(indexOutOfBoundsException, false));
        }
        C02797_aCO c02797_aCO = bl3 ? this.titleFullReplaceColor : this.descriptionFullReplaceColor;
        int n3 = 0;
        for (Pair pair : arrayList) {
            indexOutOfBoundsException = (String)pair.getA();
            string2 = (String)indexOutOfBoundsException + "-" + bl3;
            MutableInt mutableInt = this.cdr.get(string2);
            if (mutableInt == null) {
                mutableInt = new MutableInt(-1);
                this.cdr.put(string2, mutableInt);
            }
            if (((Boolean)pair.getB()).booleanValue()) {
                indexOutOfBoundsException = C02489_WZ.getTextWithoutFormattingCodes((String)indexOutOfBoundsException);
                this.a(mutableInt, (float)n3, f2, (String)indexOutOfBoundsException, bl, bl2, c02797_aCO);
            } else {
                this.a(mutableInt, (float)n3, f2, (String)indexOutOfBoundsException, bl, bl2, bIr);
            }
            if (bl) {
                float f3 = C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 11.0f, (String)indexOutOfBoundsException);
                n3 = (int)((float)n3 + f3);
                continue;
            }
            n3 += C05125_db.minecraft.UP().cq((String)indexOutOfBoundsException);
        }
    }

    @Override
    public void reset() {
        this.nameTextSize = new MutableDouble(15.0);
        this.showIcon.setValue(true);
        this.showFileType.setValue(false);
        this.showDescription.setValue(false);
        this.centerTitle.setValue(true);
        this.packDisplayOrder = N08228_b.TOP_PACK;
        this.titleColorDisplayOption = N08227_a.WHITE_TEXT_ONLY;
        this.titleFullReplaceColor.setColor(-1);
        this.titleFullReplaceColor.d(C02797_aCO.N03726_a.STATIC);
        this.descriptionColorDisplayOption = N08227_a.WHITE_TEXT_ONLY;
        this.descriptionFullReplaceColor.setColor(-1);
        this.descriptionFullReplaceColor.d(C02797_aCO.N03726_a.STATIC);
        this.nameTextSize.setValue(15.0);
        this.textShadow.setValue(true);
        this.useBadlionFont.setValue(false);
        this.defaultBox.setSize(350.0f, 80.0f);
        this.bold.setValue(true);
        this.italic.setValue(true);
        this.underline.setValue(true);
        this.strikethrough.setValue(true);
        this.obfuscated.setValue(true);
        if (!this.migratedSize) {
            this.migratedSize = true;
        }
        super.reset();
    }

    private C02475_WL bfL() {
        List<C02475_WL> list = C05125_db.minecraft.Va().acD();
        if (!list.isEmpty()) {
            if (list.size() % 2 != 0 && this.packDisplayOrder == N08228_b.MIDDLE_PACK) {
                return list.get(list.size() / 2);
            }
            if (list.size() == 1) {
                return list.get(0);
            }
            if (this.packDisplayOrder == N08228_b.TOP_PACK) {
                return list.get(list.size() - 1);
            }
            return list.get(0);
        }
        return null;
    }

    private String bfM() {
        if (C05125_db.getInstance().fr().is1_14AndUp()) {
            return C01883_LC.b("The default look and feel of Minecraft", new Object[0]);
        }
        return C01883_LC.b("The default look of Minecraft", new Object[0]);
    }

    private String d(C02475_WL c02475_WL) {
        String string;
        String string2 = string = c02475_WL != null ? c02475_WL.aiy().replaceAll(" +", " ") : C01883_LC.b("Default", new Object[0]);
        if (this.showFileType.isFalse() && string.endsWith(".zip") || string.endsWith(".rar")) {
            string = string.substring(0, string.length() - 4);
        }
        return this.kA(string);
    }

    private List<String> e(C02475_WL c02475_WL) {
        String[] stringArray;
        ArrayList<String> arrayList = new ArrayList<String>();
        for (String string : stringArray = c02475_WL == null ? this.bfM().split("\n") : c02475_WL.aiA().split("\n")) {
            string = this.descriptionFullReplaceColor.isEnabled() && this.descriptionColorDisplayOption == N08227_a.FULL_PACK_TEXT ? C02489_WZ.getTextWithoutFormattingCodes(string) : this.kA(string);
            arrayList.add(string);
        }
        return arrayList;
    }

    private String kA(String string) {
        if (!string.startsWith("\u00a7")) {
            string = "\u00a7f" + string;
        }
        if (this.bold.isFalse() && string.contains("\u00a7l")) {
            string = string.replaceAll("\u00a7l", "");
        }
        if (this.italic.isFalse() && string.contains("\u00a7o")) {
            string = string.replaceAll("\u00a7o", "");
        }
        if (this.underline.isFalse() && string.contains("\u00a7n")) {
            string = string.replaceAll("\u00a7n", "");
        }
        if (this.strikethrough.isFalse() && string.contains("\u00a7m")) {
            string = string.replaceAll("\u00a7m", "");
        }
        if (this.obfuscated.isFalse() && string.contains("\u00a7k")) {
            string = string.replaceAll("\u00a7k", "");
        }
        return string;
    }

    private int f(C02475_WL c02475_WL) {
        String string = this.d(c02475_WL);
        int n = this.bfO() ? (int)C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, this.nameTextSize.floatValue(), string) + 33 : (int)(this.nameTextSize.doubleValue() / 10.0 * (double)C05125_db.minecraft.UP().cq(string)) + 10;
        n *= 2;
        if (this.showDescription.isTrue()) {
            List<String> list = this.e(c02475_WL);
            int n2 = 0;
            for (String string2 : list) {
                int n3 = this.bfO() ? (int)((double)((int)C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 11.0f, string2)) * 1.5) : (int)((double)C05125_db.minecraft.UP().cq(string2) * 1.5);
                if (n3 <= n2) continue;
                n2 = n3;
            }
            return Math.max(n, n2);
        }
        return n;
    }

    public N08228_b[] bfN() {
        if (C05125_db.minecraft.Va().acD().size() % 2 != 0) {
            return N08228_b.values();
        }
        return new N08228_b[]{N08228_b.TOP_PACK, N08228_b.BOTTOM_PACK};
    }

    private boolean bfO() {
        if (C05125_db.eX()) {
            return this.graphicModeSettings.iG().isTrue();
        }
        return this.useBadlionFont.isTrue();
    }

    static /* synthetic */ C02474_WK a(C06700_bY c06700_bY) {
        return c06700_bY.WC;
    }

    static /* synthetic */ N08228_b a(C06700_bY c06700_bY, N08228_b n08228_b) {
        c06700_bY.packDisplayOrder = n08228_b;
        return c06700_bY.packDisplayOrder;
    }

    static /* synthetic */ N08227_a a(C06700_bY c06700_bY, N08227_a n08227_a) {
        c06700_bY.titleColorDisplayOption = n08227_a;
        return c06700_bY.titleColorDisplayOption;
    }

    static /* synthetic */ N08227_a b(C06700_bY c06700_bY, N08227_a n08227_a) {
        c06700_bY.descriptionColorDisplayOption = n08227_a;
        return c06700_bY.descriptionColorDisplayOption;
    }

    public static enum N08228_b {
        TOP_PACK(C01883_LC.cW("First Pack")),
        MIDDLE_PACK(C01883_LC.cW("Middle Pack")),
        BOTTOM_PACK(C01883_LC.cW("Last Pack"));

        private final String display;

        private N08228_b(String string2) {
            this.display = string2;
        }

        public String getDisplay() {
            return C01883_LC.translate(this.display, new Object[0]);
        }
    }

    public static enum N08227_a {
        FULL_PACK_TEXT(C01883_LC.cW("Full Text")),
        WHITE_TEXT_ONLY(C01883_LC.cW("White Text Only"));

        private final String display;

        private N08227_a(String string2) {
            this.display = string2;
        }

        public String getDisplay() {
            return C01883_LC.translate(this.display, new Object[0]);
        }
    }
}

