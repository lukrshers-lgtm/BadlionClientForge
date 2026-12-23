/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.mods.render;

import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01953_MT;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02383_UZ;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02447_Vk;
import net.badlion.a.C02568_Xz;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02584_YO;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02657_Zi;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02754_aBY;
import net.badlion.a.C04706_aug;
import net.badlion.a.C04708_aui;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05284_gb;
import net.badlion.a.C05521_l;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.C06391_a;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06681_bF;
import net.badlion.clientcommon.mods.render.C06737_cI;
import net.badlion.clientcommon.util.C06935_aU;
import net.badlion.clientcommon.util.C07042_cq;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

public class C06736_cH
extends C06681_bF {
    @C02746_aBQ
    @C02754_aBY(bpX="4.4")
    private MutableBoolean alwaysShow = new MutableBoolean(false);
    protected final transient Map<C02383_UZ, String> cem = new HashMap<C02383_UZ, String>();
    private final transient C04708_aui aUG = new C04708_aui(this);
    private final transient MutableInt renderStringId = new MutableInt(-1);
    private transient int cen = -1;
    private transient int ceo = 0;

    public C06736_cH() {
        super(C01883_LC.cW("Item Info"), C01883_LC.cW("Display enchants briefly when picking up an item"), false, new C02618_Yw[0]);
        this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931220-Item-Info-Mod");
        this.iconDimension = new C06935_aU(78, 78);
        this.setShowInModslist(true);
        this.a(C05284_gb.GRAPHICS);
        this.h(new C04991_b(C05521_l.BOTTOM_RIGHT, 1.0f, 0.42777777f, 300.0f, 28.0f, 1920, 1080));
        this.ccX = true;
    }

    @Override
    public void init() {
        this.cem.put(C02383_UZ.PROTECTION, "P");
        this.cem.put(C02383_UZ.FIRE_PROTECTION, "FP");
        this.cem.put(C02383_UZ.FEATHER_FALLING, "FF");
        this.cem.put(C02383_UZ.BLAST_PROTECTION, "BP");
        this.cem.put(C02383_UZ.PROJECTILE_PROTECTION, "PP");
        this.cem.put(C02383_UZ.RESPIRATION, "R");
        this.cem.put(C02383_UZ.AQUA_AFFINITY, "AA");
        this.cem.put(C02383_UZ.THORNS, "T");
        this.cem.put(C02383_UZ.DEPTH_STRIDER, "DS");
        this.cem.put(C02383_UZ.FROST_WALKER, "FW");
        this.cem.put(C02383_UZ.BINDING_CURSE, "CoB");
        this.cem.put(C02383_UZ.SOUL_SPEED, "SS");
        this.cem.put(C02383_UZ.SWIFT_SNEAK, "SwS");
        this.cem.put(C02383_UZ.SHARPNESS, "SH");
        this.cem.put(C02383_UZ.SMITE, "SM");
        this.cem.put(C02383_UZ.BANE_OF_ARTHROPODS, "BoA");
        this.cem.put(C02383_UZ.KNOCKBACK, "KB");
        this.cem.put(C02383_UZ.FIRE_ASPECT, "FA");
        this.cem.put(C02383_UZ.LOOTING, "L");
        this.cem.put(C02383_UZ.SWEEPING, "SW");
        this.cem.put(C02383_UZ.SWEEPING_EDGE, "SW");
        this.cem.put(C02383_UZ.EFFICIENCY, "EFF");
        this.cem.put(C02383_UZ.SILK_TOUCH, "ST");
        this.cem.put(C02383_UZ.UNBREAKING, "UNB");
        this.cem.put(C02383_UZ.FORTUNE, "F");
        this.cem.put(C02383_UZ.POWER, "POW");
        this.cem.put(C02383_UZ.PUNCH, "PUN");
        this.cem.put(C02383_UZ.FLAME, "FLA");
        this.cem.put(C02383_UZ.INFINITY, "INF");
        this.cem.put(C02383_UZ.LUCK_OF_THE_SEA, "LoS");
        this.cem.put(C02383_UZ.LURE, "LU");
        this.cem.put(C02383_UZ.LOYALTY, "LOY");
        this.cem.put(C02383_UZ.IMPALING, "IMP");
        this.cem.put(C02383_UZ.RIPTIDE, "RT");
        this.cem.put(C02383_UZ.CHANNELING, "CH");
        this.cem.put(C02383_UZ.MULTISHOT, "MS");
        this.cem.put(C02383_UZ.QUICK_CHARGE, "QC");
        this.cem.put(C02383_UZ.PIERCING, "PC");
        this.cem.put(C02383_UZ.MENDING, "MEN");
        this.cem.put(C02383_UZ.VANISHING_CURSE, "CoV");
        this.cem.put(C02383_UZ.BREACH, "Br");
        this.cem.put(C02383_UZ.WIND_BURST, "WB");
        this.cem.put(C02383_UZ.DENSITY, "DEN");
        this.customModText.b(this);
        C04706_aug.registerCallback(this, C04706_aug.ENCHANT_LIST, new C06737_cI(this));
        this.registerEvent(C06391_a.TICK_EVENT);
        super.init();
        this.customModText.bhN().a(C04706_aug.ENCHANT_LIST, this.graphicModeSettings.ji().bBf());
    }

    @Override
    public void reset() {
        this.getGraphicModeSettings().ji().bBg();
        this.getGraphicModeSettings().jg().bBg();
        this.customModText.bhV();
        this.defaultBox.setSize(300.0f, 28.0f);
        this.alwaysShow.setFalse();
        super.reset();
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        this.a(c02585_YP, f2, new C06681_bF[0]);
        this.a(c02585_YP);
        super.a(c02585_YP, f2, true);
        c02585_YP.a(C02580_YK.GENERAL).a((C02584_YO<?, ?>)new C02657_Zi(C01883_LC.b("Always show HUD", new Object[0]), this.alwaysShow).ff("alwaysShow"));
        return c02585_YP.r(this);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05223_fT) {
            C02374_UQ c02374_UQ;
            if (this.alwaysShow.isFalse() && this.ceo > 0) {
                --this.ceo;
            }
            if ((c02374_UQ = C05125_db.minecraft.UQ()) == null) {
                return;
            }
            if (this.alwaysShow.isTrue()) {
                this.ceo = 0;
            } else {
                int n = c02374_UQ.YN().abo();
                if (this.cen != n) {
                    this.ceo = 40;
                    this.cen = n;
                }
            }
        }
        if (event instanceof C05206_fC) {
            this.getGraphicModeSettings().ji().awr();
            this.getGraphicModeSettings().jg().awr();
            if (!this.getText().isEmpty()) {
                this.customModText.bhR();
            }
        }
        super.onEvent(event);
    }

    private String getText() {
        if (this.customModText.bib() && !this.customModText.bif()) {
            return "KB 1 BoA 2 FA 1";
        }
        if (C05125_db.getInstance().fD().isOpen()) {
            return "KB 1 BoA 2 FA 1";
        }
        if (C05125_db.minecraft.UQ() == null || C05125_db.minecraft.UQ().YL().isEmpty()) {
            return "";
        }
        if (C05125_db.minecraft.UQ().YL().kC().aac()) {
            return this.bgh();
        }
        return this.bgi();
    }

    private String bgh() {
        StringBuilder stringBuilder = new StringBuilder();
        List<C02568_Xz> list = C05125_db.minecraft.UQ().YL().kC().f(C05125_db.minecraft.UQ().YL());
        if (list != null) {
            for (C02568_Xz c02568_Xz : list) {
                if (c02568_Xz == null) continue;
                C02447_Vk c02447_Vk = C05125_db.minecraft.Vf().cV(c02568_Xz.ajZ());
                String string = C05125_db.minecraft.d(c02447_Vk.getName(), new Object[0]);
                string = string + " " + (c02568_Xz.aka() + 1);
                stringBuilder.append(string).append(" ");
                if (c02568_Xz.ke() / 20 <= 0) continue;
                stringBuilder.append("(").append(c02568_Xz.ke() / 20 / 60).append(":").append(String.format(Locale.ROOT, "%02d", c02568_Xz.ke() / 20 % 60)).append(")").append(" ");
            }
        }
        return stringBuilder.toString().trim();
    }

    public String bgi() {
        StringBuilder stringBuilder = new StringBuilder();
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        C02444_Vh c02444_Vh = c02374_UQ.YL();
        int n = C05125_db.getInstance().fr().ordinal();
        int n2 = 0;
        for (C02383_UZ c02383_UZ : C02383_UZ.values()) {
            String string;
            int n3;
            if (c02383_UZ.version.ordinal() > n || (n3 = c02444_Vh.b(c02383_UZ)) == 0 || (string = this.cem.get((Object)c02383_UZ)) == null) continue;
            if (n2++ != 0) {
                stringBuilder.append(" ");
            }
            stringBuilder.append(string).append(" ").append(n3);
        }
        return stringBuilder.toString();
    }

    @Override
    protected void eF(boolean bl) {
        String string;
        if (!this.isEnabled()) {
            return;
        }
        if ((this.alwaysShow.isTrue() || this.ceo > 0) && !(string = this.getText()).isEmpty()) {
            boolean bl2;
            boolean bl3 = bl2 = this.graphicModeSettings.iG().getValue() != false || !C05125_db.jn.Mm() || bl;
            if (bl2) {
                float f2 = this.alwaysShow.isTrue() ? 255.0f : (float)this.ceo / 255.0f;
                C05125_db.iW.color(1.0f, 1.0f, 1.0f, f2);
            }
            if (this.customModText.bib()) {
                this.customModText.bhS();
                this.c(this.customModText.bhU(), this.customModText.bhT(), bl2);
                this.customModText.a(this.aUG, bl);
                this.fe(bl2);
            } else {
                int n;
                if (!this.getGraphicModeSettings().iG().booleanValue()) {
                    n = C05125_db.minecraft.UP().cq(string);
                } else {
                    float f3 = 2.0f * (float)this.getScaleY();
                    n = (int)(C05125_db.customFontManager.a(C01953_MT.OPEN_SANS_SEMIBOLD, 11.0f * f3, string) / f3);
                }
                int n2 = Math.max(this.ayh(), (n += 10) * 2);
                this.c((int)((double)n2 * (this.getScaleY() / this.getScaleX())), this.ayg(), bl2);
                this.aUG.c(0.0f, 0.0f, n2, this.ayg(), this.graphicModeSettings.jg());
                this.a(0, 0, (int)((double)n2 * this.getScaleX()), this.getHeight(), new C07042_cq(this.renderStringId, string));
                this.fe(bl2);
            }
        }
    }

    static /* synthetic */ String a(C06736_cH c06736_cH) {
        return c06736_cH.getText();
    }
}

