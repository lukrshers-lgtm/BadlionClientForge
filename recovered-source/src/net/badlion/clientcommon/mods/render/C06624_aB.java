/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.clientcommon.mods.render;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicReference;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01803_Jc;
import net.badlion.a.C01804_Jd;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02107_PO;
import net.badlion.a.C02108_PP;
import net.badlion.a.C02172_Qa;
import net.badlion.a.C02399_Up;
import net.badlion.a.C02454_Vr;
import net.badlion.a.C02580_YK;
import net.badlion.a.C02585_YP;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02644_ZV;
import net.badlion.a.C02645_ZW;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04708_aui;
import net.badlion.a.C04991_b;
import net.badlion.a.C05125_db;
import net.badlion.a.C05206_fC;
import net.badlion.a.C05246_fq;
import net.badlion.a.C05284_gb;
import net.badlion.a.C05521_l;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.C06625_aC;
import net.badlion.clientcommon.mods.render.C06626_aD;
import net.badlion.clientcommon.mods.render.C06627_aE;
import net.badlion.clientcommon.mods.render.C06628_aF;
import net.badlion.clientcommon.mods.render.C06629_aG;
import net.badlion.clientcommon.mods.render.C06630_aH;
import net.badlion.clientcommon.mods.render.C06631_aI;
import net.badlion.clientcommon.mods.render.C06632_aJ;
import net.badlion.clientcommon.mods.render.C06681_bF;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.jetbrains.annotations.NotNull;

public class C06624_aB
extends C06681_bF {
    private transient C04708_aui aUG = new C04708_aui(this);
    @C02746_aBQ
    private MutableBoolean tallerMod = new MutableBoolean(false);
    @C02746_aBQ
    @Deprecated
    private int color = -65536;
    @C02746_aBQ
    @C02644_ZV(apc=4, apd=C02645_ZW.COLOR_MODCOLOR, ape={"color"})
    private C02797_aCO modColor = new C02797_aCO(-1);
    private transient long cbx = 0L;
    private transient int cby = 50;

    public C06624_aB() {
        super("Example", "Example mod for testing gui editing", false, new C02618_Yw[0]);
        this.a(C05284_gb.GRAPHICS);
        this.h(new C04991_b(C05521_l.TOP_LEFT, 0.5f, 0.5f, 100.0f, 100.0f, 1920, 1080));
    }

    @Override
    public Map<String, Map<C06310_zu<?>, String>> getSettings(C01739_IR c01739_IR, float f2) {
        C02585_YP c02585_YP = new C02585_YP(this, f2);
        super.a(c02585_YP, f2);
        String string = C01883_LC.b("Show Test Menu", new Object[0]);
        c02585_YP.a(C02580_YK.GENERAL).b(string, (C06310_zu<?>)((C01312_AO)((C01312_AO)((C01312_AO)new C01312_AO(string).bT("mod-option-button")).bV("shouldStop")).a(new C01803_Jc().a(C01804_Jd.NEW_USER))).f(new C06625_aC(this)));
        String string2 = C01883_LC.b("Show McGuiBuilder example", new Object[0]);
        c02585_YP.a(C02580_YK.GENERAL).b(string2, (C06310_zu<?>)((C01312_AO)((C01312_AO)((C01312_AO)new C01312_AO(string2).bT("mod-option-button")).bV("shouldNeverStop")).a(new C01803_Jc())).f(new C06626_aD(this)));
        return c02585_YP.r(this);
    }

    @Override
    public void init() {
        this.getGraphicModeSettings().jg().d(C02797_aCO.N03726_a.CHROMA);
        C05125_db.minecraft.Vm().a(new N08146_a(null));
        super.init();
    }

    @Override
    public void reset() {
        this.tallerMod.setValue(false);
        super.reset();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof C05246_fq && this.isEnabled()) {
            long l = System.currentTimeMillis();
            if (l - this.cbx > 2000L) {
                this.cbx = l;
                this.cby = ThreadLocalRandom.current().nextInt(35, 100);
            }
        } else if (event instanceof C05206_fC) {
            this.eF(((C05206_fC)event).lw());
        }
    }

    @Override
    protected void eF(boolean bl) {
        if (!this.isEnabled()) {
            return;
        }
        boolean bl2 = !C05125_db.jn.Mm() || bl;
        this.c(this.cby, this.ayg(), bl2);
        this.aUG.c(0.0f, 0.0f, this.cby, this.ayg(), this.getGraphicModeSettings().jg());
        this.fe(bl2);
    }

    public void bet() {
        AtomicReference<C02107_PO> atomicReference = new AtomicReference<C02107_PO>();
        C02108_PP c02108_PP = C05125_db.jd.abT();
        C02107_PO c02107_PO = c02108_PP.dw("This is a title").To().a("This is a label", new C02172_Qa(10, 10)).a("\u0d9e", 0xCC0000, new C02172_Qa(0, -10).TF().TC()).a(true, "Sus!").a("This is a colored label", 0xFF0000, new C02172_Qa(10, 20)).a(C02399_Up.dF("Some long text here")).cx(3).a("Hover me!", new C02172_Qa(0, 25).TF().TC(), C02108_PP.N02956_a.aGM, null).a(false, "This is a tooltip.", "Line two", "Line three").b("Value: ", new C02172_Qa(0, 45).TF().TC(), C02108_PP.N02956_a.aGK, new String[]{"One", "Two", "Three"}, null).b(new C02172_Qa(0, 65).TF().TC(), C02108_PP.N02956_a.aGI, new Integer[]{0xFF0000, 65280, 255}, new C06632_aJ(this, atomicReference), null).a("Value: ", new C02172_Qa(10, 50), C02108_PP.N02956_a.aGK, 0.0f, 50.0f, false, null).a(false, "If truncateDecimals is false, the decimals get cut off to ", "two places").a("Truncated Value: ", new C02172_Qa(10, 75), C02108_PP.N02956_a.aGI, 0.0f, 50.0f, true, null).a("Selected value: ", new C02172_Qa(10, 100), C02108_PP.N02956_a.aGI, new String[]{"One", "Two", "Three", "Four", "Five"}, null).a("X", new C02172_Qa(-25, 5).TG(), C02108_PP.N02956_a.aGO, new C06631_aI(this, c02108_PP)).a("~~~~~~", new C02172_Qa(new C06630_aH(this))).a(new C06629_aG(this, true)).b(new C06628_aF(this)).b(new C06627_aE(this)).Tr();
        atomicReference.set(c02107_PO);
        C05125_db.minecraft.k(c02107_PO.dd());
    }

    private static class N08146_a
    implements C02454_Vr.N03326_a {
        private N08146_a() {
        }

        @Override
        public String getCommandName() {
            return "pet_emote";
        }

        @Override
        public int abL() {
            return 0;
        }

        @Override
        public String abM() {
            return "/" + this.getCommandName() + "katana,drone";
        }

        @Override
        public List<String> abN() {
            return new ArrayList<String>();
        }

        @Override
        public void i(String[] stringArray) {
            String string = stringArray[0];
            C05125_db.minecraft.UQ().WB().lx(string);
        }

        @Override
        @NotNull
        public List<String> j(String[] stringArray) {
            return new ArrayList<String>();
        }

        @Override
        public boolean isEnabled() {
            return true;
        }

        /* synthetic */ N08146_a(C06625_aC c06625_aC) {
            this();
        }
    }
}

