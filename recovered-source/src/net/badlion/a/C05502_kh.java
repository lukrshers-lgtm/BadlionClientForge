/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 */
package net.badlion.a;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import net.badlion.a.C01299_AB;
import net.badlion.a.C01300_AC;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01346_Aw;
import net.badlion.a.C01508_Dz;
import net.badlion.a.C01518_EI;
import net.badlion.a.C01524_EO;
import net.badlion.a.C01593_Fe;
import net.badlion.a.C01730_II;
import net.badlion.a.C01764_Iq;
import net.badlion.a.C01765_Ir;
import net.badlion.a.C01770_Iw;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02875_aDn;
import net.badlion.a.C02876_aDo;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C03379_aNN;
import net.badlion.a.C03382_aNQ;
import net.badlion.a.C05117_dT;
import net.badlion.a.C05118_dU;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05794_qH;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;

public class C05502_kh
extends C05794_qH {
    private static final Pattern Ct = Pattern.compile("^[\\w| ]{1,16}");
    private static final Pattern Cu = Pattern.compile("^\\w{3,16}$");
    private static final String Cv = "\\W";
    private final C02804_aCV Cf;
    private final C02875_aDn petData;
    private final C01518_EI<?> Cw;
    private final C01518_EI<?> Cx;
    private final MutableDouble Cg;
    private C01331_Ah<?> Ch;
    private boolean Ci = false;
    private boolean Cj = false;

    public C05502_kh(C02804_aCV c02804_aCV) {
        C03382_aNQ c03382_aNQ;
        Object v4;
        Object object;
        boolean bl = c02804_aCV.brw() == C03374_aNI.PLAYER_PET;
        this.Cf = c02804_aCV;
        this.petData = c02804_aCV.brH();
        this.Cw = new C01518_EI(C01883_LC.b("No name", new Object[0]), C01524_EO.aff);
        this.Cx = !bl ? null : new C01518_EI(C01883_LC.b("Type Username", new Object[0]), C01524_EO.aff);
        this.Cg = new MutableDouble((double)c02804_aCV.Cv() * 100.0);
        boolean bl2 = false;
        if (bl) {
            object = C05125_db.getInstance().eY().bsd().i(C03374_aNI.PET);
            bl2 = object.stream().anyMatch(C02804_aCV::isActive);
        }
        object = new DecimalFormat("0.00");
        C01331_Ah c01331_Ah = (C01331_Ah)new C01331_Ah(((NumberFormat)object).format((float)this.petData.buw() / 1000.0f) + "  ").bT("popup-menu-label");
        C01331_Ah c01331_Ah2 = (C01331_Ah)new C01331_Ah(((NumberFormat)object).format(this.petData.buB()) + "  ").bT("popup-menu-label");
        C01331_Ah c01331_Ah3 = (C01331_Ah)new C01331_Ah(((NumberFormat)object).format(this.petData.bpp()) + "  ").bT("popup-menu-label");
        C01331_Ah c01331_Ah4 = (C01331_Ah)new C01331_Ah(((NumberFormat)object).format(this.petData.bpq()) + "  ").bT("popup-menu-label");
        C01331_Ah c01331_Ah5 = (C01331_Ah)new C01331_Ah(((NumberFormat)object).format(this.petData.bpr()) + "  ").bT("popup-menu-label");
        String string2 = C01883_LC.b("If the player whose skin your companion is using changes their username or their skin,{0}the changes will not automatically be reflected on your companion (the old skin is used),{0}a reload is required to stay up to date. You can also enable the 'Reload Skin Automatically'{0}option in order to do this automatically, every time you launch the game.{0}This option will ensure that the skin of your companion always matches the skin of the target player.", "\n");
        String string3 = C05125_db.eX() ? "lite" : "";
        C06309_zt c06309_zt = new C06309_zt();
        C01325_Ab c01325_Ab = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("popup-menu")).bT(string3 + "-popup-menu");
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        c06310_zuArray[0] = ((C01325_Ab)((C01325_Ab)new C01325_Ab().bT("popup-menu-header")).bT(string3 + "-popup-menu-header")).d(new C06310_zu[]{((C01331_Ah)new C01331_Ah(C01883_LC.b("Companion Settings", new Object[0])).bT("popup-menu-header-title")).bT(string3 + "-popup-menu-header-title"), new C01299_AB("popup-menu").f(() -> this.close(true))});
        C06309_zt c06309_zt2 = (C06309_zt)c06309_zt.bT("popup-menu-anchor");
        C06310_zu[] c06310_zuArray2 = new C06310_zu[13];
        c06310_zuArray2[0] = ((C06309_zt)new C06309_zt().bT("popup-menu-anchor-spaced")).d(new C06310_zu[]{((C01331_Ah)new C01331_Ah(C01883_LC.b("Companion Name", new Object[0])).bT("popup-menu-label")).bT(string3 + "-popup-menu-label"), ((C06309_zt)new C06309_zt().bT("popup-menu-anchor-spaced-sub")).d(new C06310_zu[]{((C06310_zu)((C01518_EI)((C01518_EI)((C01518_EI)this.Cw.z(string -> {
            Matcher matcher;
            if (string != null && !string.isEmpty() && !(matcher = Ct.matcher((CharSequence)string)).matches()) {
                if ((string = string.replaceAll("[^\\w ]", "")).length() > 16) {
                    string = string.substring(0, 16);
                }
                this.Cw.Eg().a((String)string, true, false);
                return;
            }
            this.petData.lA((String)string);
            this.qw();
            this.Cj = true;
        })).ck(this.petData.buz())).c(C01524_EO.aff)).bk(16)).bT("popup-menu-input-field")})});
        if (!c02804_aCV.brs()) {
            v4 = null;
        } else {
            C06310_zu[] c06310_zuArray3 = new C06310_zu[2];
            c06310_zuArray3[0] = ((C01331_Ah)new C01331_Ah(C01883_LC.b("Saturation", new Object[0])).bT("popup-menu-label")).bT("lite-popup-menu-label");
            this.Ch = (C01331_Ah)new C01331_Ah(String.format(Locale.ROOT, "%d", this.Cg.intValue()) + "%").bT("popup-menu-right-text");
            c06310_zuArray3[1] = this.Ch;
            v4 = ((C06309_zt)new C06309_zt().bT("popup-menu-anchor-spaced-start")).d(c06310_zuArray3);
        }
        c06310_zuArray2[1] = v4;
        C06310_zu c06310_zu = c06310_zuArray2[2] = !c02804_aCV.brs() ? null : (C06310_zu)((C06309_zt)new C06309_zt().bT("popup-menu-anchor-spaced-start")).d(new C06310_zu[]{((C01765_Ir)new C01765_Ir((c01764_Iq, f2) -> {
            this.Cg.setValue((double)f2);
            this.Ch.ca(String.format(Locale.ROOT, "%d", this.Cg.intValue()) + "%");
            this.Ci = true;
        }).D(0.0f, 120.0f)).aR(1.0f).aQ(this.Cg.getValue().floatValue()).bT("lite-popup-menu-slider")});
        c06310_zuArray2[3] = !bl ? null : ((C06309_zt)new C06309_zt().bT("popup-menu-anchor-spaced-start")).d(new C06310_zu[]{((C01331_Ah)new C01331_Ah(C01883_LC.b("Companion Skin", new Object[0])).bT("popup-menu-label")).bT(string3 + "-popup-menu-label"), ((C06309_zt)new C06309_zt().bT("pet-popup-menu-reload-anchor")).d(new C06310_zu[]{((C01300_AC)((C01300_AC)((C01300_AC)new C01300_AC(C05272_gP.yw).y(new C01730_II(string2, new String[0]))).f(this::qv)).bT("popup-menu-label")).bT(string3 + "-popup-menu-label")}), ((C06309_zt)new C06309_zt().bT("popup-menu-anchor-spaced-sub")).d(new C06310_zu[]{((C06310_zu)((C01518_EI)((C01518_EI)((C01518_EI)((C01518_EI)this.Cx.z(string -> {
            if (string == null || string.isEmpty()) {
                return;
            }
            string = string.trim().replaceAll(Cv, "");
            this.Cx.Eg().a((String)string, true, false);
            this.Cx.Eg().nv().om().p(new C02797_aCO(1.0f, 1.0f, 1.0f, 1.0f));
        })).A(string -> {
            if (string == null) {
                return;
            }
            if (string.isEmpty() || string.equalsIgnoreCase(C05125_db.minecraft.lT().getUsername())) {
                this.petData.a((C02876_aDo)null);
                this.qw();
                return;
            }
            if (Cu.matcher((CharSequence)string).matches()) {
                this.b(null, (String)string);
            }
        })).ck(this.petData.buA() == null ? "" : this.petData.buA().getName())).c(C01524_EO.aff)).bk(16)).bT("popup-menu-input-field")})});
        c06310_zuArray2[4] = !bl ? null : ((C06309_zt)new C06309_zt().bT("popup-menu-anchor-spaced")).d(new C06310_zu[]{((C01331_Ah)((C01331_Ah)new C01331_Ah(C01883_LC.b("Reload Skin Automatically", new Object[0])).y(new C01730_II(string2, new String[0]))).bT("popup-menu-label")).bT(string3 + "-popup-menu-label"), ((C06309_zt)new C06309_zt().bT("popup-menu-anchor-spaced-sub")).d(new C06310_zu[]{new C01346_Aw(C05125_db.getInstance().fu().iu(), mutableBoolean -> C05125_db.getInstance().fB()).bT("popup-menu-toggle")})});
        c06310_zuArray2[5] = ((C06309_zt)new C06309_zt().bT("popup-menu-anchor-spaced")).d(new C06310_zu[]{((C01331_Ah)new C01331_Ah(C01883_LC.b("Tag Scale", new Object[0])).bT("popup-menu-label")).bT(string3 + "-popup-menu-label"), ((C06309_zt)new C06309_zt().bT("popup-menu-anchor-spaced-sub")).d(new C06310_zu[]{((C01770_Iw)((C01770_Iw)((C01770_Iw)new C01770_Iw((arg_0, arg_1) -> this.e(c01331_Ah2, (DecimalFormat)object, arg_0, arg_1)).bT("popup-menu-slider")).D(0.5f, 1.5f)).aM(0.01f)).aN(this.petData.buB())}), c01331_Ah2});
        c06310_zuArray2[6] = ((C06309_zt)new C06309_zt().bT("popup-menu-anchor-spaced")).d(new C06310_zu[]{((C01331_Ah)new C01331_Ah(C01883_LC.b("Animation Enabled", new Object[0])).bT("popup-menu-label")).bT(string3 + "-popup-menu-label"), ((C06309_zt)new C06309_zt().bT("popup-menu-anchor-spaced-sub")).d(new C06310_zu[]{new C01346_Aw(new MutableBoolean(this.petData.buv()), mutableBoolean -> {
            this.petData.hk(mutableBoolean.getValue());
            this.qw();
        }).bT("popup-menu-toggle")})});
        c06310_zuArray2[7] = bl ? null : ((C06309_zt)new C06309_zt().bT("popup-menu-anchor-spaced")).d(new C06310_zu[]{((C01331_Ah)new C01331_Ah(C01883_LC.b("Animation Delay", new Object[0])).bT("popup-menu-label")).bT(string3 + "-popup-menu-label"), ((C06309_zt)new C06309_zt().bT("popup-menu-anchor-spaced-sub-small")).d(new C06310_zu[]{((C01770_Iw)((C01770_Iw)((C01770_Iw)new C01770_Iw((arg_0, arg_1) -> this.d(c01331_Ah, (DecimalFormat)object, arg_0, arg_1)).bT("popup-menu-slider")).D(0.0f, 5.0f)).aM(0.01f)).aN((float)this.petData.buw() / 1000.0f)}), c01331_Ah});
        c06310_zuArray2[8] = bl2 ? ((C06309_zt)new C06309_zt().bT("popup-menu-anchor-spaced")).d(new C06310_zu[]{((C01331_Ah)new C01331_Ah(C01883_LC.b("Mini Me will be opposite to your other companion!", new Object[0])).bT("popup-menu-label-long")).bT(string3 + "-popup-menu-label-long")}) : new C06309_zt().bT("popup-menu-anchor-spaced");
        c06310_zuArray2[9] = ((C06309_zt)new C06309_zt().bT("popup-menu-anchor-spaced")).d(new C06310_zu[]{((C01331_Ah)new C01331_Ah(C01883_LC.b("Pose", new Object[0])).bT("popup-menu-label")).bT(string3 + "-popup-menu-label"), ((C06309_zt)new C06309_zt().bT("popup-menu-anchor-spaced-sub")).d(new C06310_zu[]{new C01508_Dz<String>(this.ad(bl2), this.ae(bl2), string -> {
            String[] stringArray = string.split(" ");
            C02875_aDn.N03814_a n03814_a = C02875_aDn.N03814_a.fromDisplayName(stringArray[0], this.petData.buy());
            this.petData.a(n03814_a);
            if (stringArray.length > 1) {
                C02875_aDn.N03815_b n03815_b = C02875_aDn.N03815_b.fromDisplayName(stringArray[1], this.petData.bux());
                this.petData.a(n03815_b);
            }
            this.qw();
        }).bT("popup-menu-dropdown")})});
        c06310_zuArray2[10] = ((C06309_zt)new C06309_zt().bT("popup-menu-anchor-spaced")).d(new C06310_zu[]{((C01331_Ah)new C01331_Ah(C01883_LC.b("X Offset", new Object[0])).bT("popup-menu-label")).bT(string3 + "-popup-menu-label"), ((C06309_zt)new C06309_zt().bT("popup-menu-anchor-spaced-sub")).d(new C06310_zu[]{((C01770_Iw)((C01770_Iw)((C01770_Iw)new C01770_Iw((arg_0, arg_1) -> this.c(c01331_Ah3, (DecimalFormat)object, arg_0, arg_1)).bT("popup-menu-slider")).D(-0.3f, 0.3f)).aM(0.01f)).aN(this.petData.bpp())}), c01331_Ah3});
        c06310_zuArray2[11] = ((C06309_zt)new C06309_zt().bT("popup-menu-anchor-spaced")).d(new C06310_zu[]{((C01331_Ah)new C01331_Ah(C01883_LC.b("Y Offset", new Object[0])).bT("popup-menu-label")).bT(string3 + "-popup-menu-label"), ((C06309_zt)new C06309_zt().bT("popup-menu-anchor-spaced-sub")).d(new C06310_zu[]{((C01770_Iw)((C01770_Iw)((C01770_Iw)new C01770_Iw((arg_0, arg_1) -> this.b(c01331_Ah4, (DecimalFormat)object, arg_0, arg_1)).bT("popup-menu-slider")).D(-0.3f, 0.3f)).aM(0.01f)).aN(this.petData.bpq())}), c01331_Ah4});
        c06310_zuArray2[12] = ((C06309_zt)new C06309_zt().bT("popup-menu-anchor-spaced")).d(new C06310_zu[]{((C01331_Ah)new C01331_Ah(C01883_LC.b("Z Offset", new Object[0])).bT("popup-menu-label")).bT(string3 + "-popup-menu-label"), ((C06309_zt)new C06309_zt().bT("popup-menu-anchor-spaced-sub")).d(new C06310_zu[]{((C01770_Iw)((C01770_Iw)((C01770_Iw)new C01770_Iw((arg_0, arg_1) -> this.a(c01331_Ah5, (DecimalFormat)object, arg_0, arg_1)).bT("popup-menu-slider")).D(-0.3f, 0.3f)).aM(0.01f)).aN(this.petData.bpr())}), c01331_Ah5});
        c06310_zuArray[1] = c06309_zt2.d(c06310_zuArray2);
        Object t = c01325_Ab.d(c06310_zuArray);
        C02608_Ym c02608_Ym = C05125_db.getInstance().getModProfileManager().getActiveModProfile();
        C05118_dU c05118_dU = c02608_Ym.getPetEmoteSettings();
        C03379_aNN c03379_aNN = C05125_db.getInstance().eY().a(c02804_aCV.brv(), C03374_aNI.PET);
        List<Object> list = new ArrayList();
        if (c03379_aNN != null && (c03382_aNQ = c03379_aNN.bHC()) != null) {
            list = c03382_aNQ.bIe();
        }
        if (list != null && !list.isEmpty()) {
            c06309_zt.l(list.stream().map(c03385_aNT -> (C06309_zt)((C06309_zt)new C06309_zt().bT("popup-menu-anchor-spaced")).d(new C06310_zu[]{((C01331_Ah)new C01331_Ah(C01883_LC.b(c03385_aNT.getDisplayName(), new Object[0])).bT("popup-menu-label")).bT(string3 + "-popup-menu-label"), ((C06309_zt)new C06309_zt().bT("popup-menu-anchor-spaced-sub")).d(new C06310_zu[]{new C01593_Fe(c05118_dU.jy().get(new C05117_dT(this.Cf.brv(), c03385_aNT.getDisplayName())), C01883_LC.b("Pet Emote", new Object[0])).bT("popup-menu-slider")})})).collect(Collectors.toList()));
        }
        this.p((C06310_zu<?>)t);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    private String ad(boolean bl) {
        String string = this.petData.buy().displayName();
        if (this.petData.buy().isSideChangeable() && !bl) {
            string = string + " " + this.petData.bux().displayName();
        }
        return string;
    }

    private String[] ae(boolean bl) {
        ArrayList<String> arrayList = new ArrayList<String>();
        for (C02875_aDn.N03814_a n03814_a : C02875_aDn.N03814_a.values()) {
            if (n03814_a.isSideChangeable() && !bl) {
                for (C02875_aDn.N03815_b n03815_b : C02875_aDn.N03815_b.values()) {
                    arrayList.add(n03814_a.displayName() + " " + n03815_b.displayName());
                }
                continue;
            }
            arrayList.add(n03814_a.displayName());
        }
        return arrayList.toArray(new String[0]);
    }

    private void qv() {
        C02876_aDo c02876_aDo = this.petData.buA();
        if (c02876_aDo == null) {
            return;
        }
        this.b(c02876_aDo.aLy(), c02876_aDo.getName());
    }

    private void b(UUID uUID, String string) {
        if (this.petData.buu()) {
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Player Companion", new Object[0])).lN(C01883_LC.b("Your Player Companion's skin is already being loaded, please wait.", new Object[0])).a(C03056_aHI.N04018_a.INFO).byT());
            return;
        }
        this.petData.a(uUID, string, () -> {
            this.qw();
            C05125_db.getInstance().eY().P(this.Cf);
            C05502_kh c05502_kh = C05125_db.getInstance().fI().r(C05502_kh.class);
            if (c05502_kh != null && c05502_kh.Cx != null) {
                c05502_kh.Cx.Eg().a(this.petData.buA().getName(), true, false);
            }
        }, string2 -> {
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Warning", new Object[0])).lN(C01883_LC.b("An unknown error occurred while loading your Player Companion's skin (does the player '{0}' exist?), changes have not been saved.{1}Error: {2}", string, "\n", string2)).a(C03056_aHI.N04018_a.WARNING).byT());
            this.Cx.Eg().nv().om().p(new C02797_aCO(1.0f, 0.0f, 0.0f, 1.0f));
        });
    }

    @Override
    public void tick() {
        super.tick();
        if (this.Cf.brs()) {
            this.Cf.av(this.Cg.floatValue() / 100.0f);
        }
    }

    @Override
    public void close(boolean bl) {
        super.close(bl);
        if (this.Cj) {
            C05125_db.getInstance().eY().P(this.Cf);
        }
        if (this.Ci) {
            this.Cf.av(this.Cg.floatValue() / 100.0f);
            C05125_db.getInstance().eY().P(this.Cf);
        }
    }

    private void qw() {
        this.Cf.a(this.petData);
        this.Cj = true;
    }

    private /* synthetic */ void a(C01331_Ah c01331_Ah, DecimalFormat decimalFormat, C01764_Iq c01764_Iq, float f2) {
        this.petData.dP(f2);
        this.qw();
        c01331_Ah.ca(decimalFormat.format(this.petData.bpr()));
    }

    private /* synthetic */ void b(C01331_Ah c01331_Ah, DecimalFormat decimalFormat, C01764_Iq c01764_Iq, float f2) {
        this.petData.dO(f2);
        this.qw();
        c01331_Ah.ca(decimalFormat.format(this.petData.bpq()));
    }

    private /* synthetic */ void c(C01331_Ah c01331_Ah, DecimalFormat decimalFormat, C01764_Iq c01764_Iq, float f2) {
        this.petData.dN(f2);
        this.qw();
        c01331_Ah.ca(decimalFormat.format(this.petData.bpp()));
    }

    private /* synthetic */ void d(C01331_Ah c01331_Ah, DecimalFormat decimalFormat, C01764_Iq c01764_Iq, float f2) {
        this.petData.aw((long)(f2 * 1000.0f));
        this.qw();
        c01331_Ah.ca(decimalFormat.format(f2));
    }

    private /* synthetic */ void e(C01331_Ah c01331_Ah, DecimalFormat decimalFormat, C01764_Iq c01764_Iq, float f2) {
        this.petData.dM(f2);
        this.qw();
        c01331_Ah.ca(decimalFormat.format(this.petData.buB()));
    }
}

