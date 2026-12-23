/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01322_AY;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01343_At;
import net.badlion.a.C01346_Aw;
import net.badlion.a.C01518_EI;
import net.badlion.a.C01523_EN;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01765_Ir;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02027_No;
import net.badlion.a.C02031_Ns;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02752_aBW;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C03078_aHe;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C04083_ait;
import net.badlion.a.C05125_db;
import net.badlion.a.C05270_gN;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05602_mb;
import net.badlion.a.C05607_mg;
import net.badlion.a.C05657_nd;
import net.badlion.a.C05667_nn;
import net.badlion.a.C05668_no;
import net.badlion.a.C05699_oS;
import net.badlion.a.C05700_oT;
import net.badlion.a.C05794_qH;
import net.badlion.a.C05797_qK;
import net.badlion.a.C06121_wQ;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06285_zV;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.type.cosmetics.response.C06869_a;
import net.badlion.clientcommon.type.cosmetics.response.C06874_f;
import net.badlion.clientcommon.util.C07040_co;
import net.badlion.clientcommon.util.C07049_cx;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableBoolean;

public abstract class C05543_lV
extends C06223_yM {
    @C02752_aBW
    public static final String En = C01883_LC.b("Chat Name Color", new Object[0]);
    @C02752_aBW
    public static final String Eo = C01883_LC.b("Nametag Icon Color", new Object[0]);
    @C02752_aBW
    public static final String Ep = C01883_LC.b("Show Nametag Icon", new Object[0]);
    @C02752_aBW
    public static final String Eq = C01883_LC.b("Show Nametag Message", new Object[0]);
    @C02752_aBW
    public static final String Er = C01883_LC.b("Nametag Message", new Object[0]);
    @C02752_aBW
    public static final String Es = C01883_LC.b("Open HD Skins GUI", new Object[0]);
    @C02752_aBW
    public static final String Et = C01883_LC.b("Show Nametag Border", new Object[0]);
    @C02752_aBW
    public static final String Eu = C01883_LC.b("Open Nametag Border Menu", new Object[0]);
    @C02752_aBW
    public static final String Ev = C01883_LC.b("Remaining Subscription Time", new Object[0]);
    protected C01523_EN<?> BI;
    protected C06285_zV Ew;
    protected List<C06285_zV.N07683_a> Ex;
    private final boolean insider;
    private long Ey = 0L;
    private C01518_EI<?> Ez;
    private C01331_Ah<?> EA;
    private C01331_Ah<?> EB;
    private String EC;
    private final String ED;
    private final C07040_co<Boolean> EE;
    private final C05794_qH EF;

    protected C05543_lV(String string) {
        this.aM(true);
        this.EF = new C05797_qK();
        this.Ex = new ArrayList<C06285_zV.N07683_a>();
        this.ED = string;
        this.EE = () -> {
            if (!this.insider) {
                C05125_db.getInstance().fI().c(this.EF, true);
                return false;
            }
            return true;
        };
        C05125_db.getInstance().fi().refresh();
        List<String> list = C05125_db.getInstance().getWrapper().getPermissions();
        this.insider = list.contains("premiumplus") || list.contains("insider");
        this.qX();
        String string2 = C05125_db.getInstance().fi().bxU();
        this.aL(string2);
        this.Ez.ck(string2);
    }

    protected List<C06285_zV.N07683_a> qW() {
        return this.Ex;
    }

    private void qX() {
        C03078_aHe c03078_aHe = C05125_db.getInstance().fi();
        String string = this.ra();
        C05270_gN c05270_gN = C05125_db.getInstance().getWrapper().getPermissions().contains("premiumplus") ? C05272_gP.zL : C05272_gP.zJ;
        this.Ex.add(new C06285_zV.N07683_a(Ev, (C06310_zu<?>)((C01325_Ab)new C01325_Ab().bT(this.ED + "-remaining-time-container")).d(new C06310_zu[]{new C01328_Ae(c05270_gN).bT(this.ED + "-insider-icon"), ((C01331_Ah)((C01331_Ah)new C01331_Ah(string).bT(this.ED + "-remaining-time-text")).y((C06310_zu<?>)((C01730_II)new C01730_II(string, new String[0]).a(this.qZ())).cF(true))).BX()})));
        Pair<C06285_zV.N07683_a, C01346_Aw> pair = this.a(Eq, c03078_aHe.bxY(), (MutableBoolean mutableBoolean) -> {
            if (!this.insider) {
                C05125_db.getInstance().fI().c(this.EF, true);
                mutableBoolean.setValue(mutableBoolean.getValue() == false);
                return;
            }
            c03078_aHe.bxV();
        });
        this.Ex.add(pair.getA());
        Pair<C06285_zV.N07683_a, C01346_Aw> pair2 = this.a(Et, c03078_aHe.bxX(), (MutableBoolean mutableBoolean) -> {
            if (!this.insider) {
                C05125_db.getInstance().fI().c(this.EF, true);
                mutableBoolean.setValue(mutableBoolean.getValue() == false);
                return;
            }
            c03078_aHe.bxW();
        });
        this.Ex.add(pair2.getA());
        this.Ex.add(this.a(Eu, C01883_LC.b("Open", new Object[0]), () -> {
            if (!this.insider) {
                C05125_db.getInstance().fI().c(this.EF, true);
                return;
            }
            C02804_aCV c02804_aCV = c03078_aHe.bxZ();
            if (c02804_aCV != null) {
                C05125_db.getInstance().fI().zW();
                C05125_db.getInstance().fI().e(new C05602_mb(c02804_aCV)).b(this);
            }
        }));
        this.Ex.add(this.a(Es, C01883_LC.b("Open", new Object[0]), () -> {
            if (!this.insider) {
                C05125_db.getInstance().fI().c(this.EF, true);
                return;
            }
            C05125_db.getInstance().fI().zW();
            C05125_db.getInstance().fI().k(C06121_wQ.class);
        }));
        this.Ex.add(this.a(Er, "", c03078_aHe.bxU(), 32, true, true, this::aL, c01518_EI -> {
            this.Ez = c01518_EI;
            this.Ez.Eg().bT(this.ED + "-insider-setting-input-field-input");
        }));
        this.Ex.add(this.a("", (C01331_Ah<?> c01331_Ah) -> {
            this.EB = c01331_Ah;
        }));
        this.Ex.add(this.a("", C01883_LC.b("Save Nametag", new Object[0]), this::qY));
        if (C05125_db.getInstance().getWrapper().getPermissions().contains("premiumplus")) {
            this.Ex.add(this.a(C01883_LC.b("AFK Emote", new Object[0]), C05125_db.getInstance().fu().ic(), null).getA());
            this.Ex.add(this.a(C01883_LC.b("AFK Timeout Minutes", new Object[0]), ((C01765_Ir)new C01765_Ir(C05125_db.getInstance().fu().ie()).D(5.0f, 20.0f)).aR(0.5f).aQ(C05125_db.getInstance().fu().ie().floatValue())));
        }
        this.Ex.add(this.a("", (C01331_Ah<?> c01331_Ah) -> {
            this.EA = c01331_Ah;
        }));
        if (this.Ew != null) {
            this.Ew.n((Collection<C06285_zV.N07683_a>)this.Ex);
            this.Ew.Bl();
        }
    }

    private void qY() {
        if (!this.insider) {
            C05125_db.getInstance().fI().c(this.EF, true);
            return;
        }
        String string = this.Ez.Eg().DU();
        if (string.length() > 255) {
            this.aM("UNFORMATTED_LENGTH_ERROR");
            return;
        }
        if (string.contains(String.valueOf('\u00a7'))) {
            this.aM("AMPERSAND_ERROR");
            return;
        }
        if (C02489_WZ.getTextWithoutFormattingCodes(C02489_WZ.getTextWithFormattingCodesFromAmpersand(string)).length() > 32) {
            this.aM("LENGTH_ERROR");
            return;
        }
        this.aM("CLEAR_NON_PERSISTABLE");
        C03078_aHe c03078_aHe = C05125_db.getInstance().fi();
        long l = System.currentTimeMillis();
        if (l - 1000L > this.Ey) {
            this.Ey = l;
            c03078_aHe.a(string, (C06874_f c06874_f) -> {
                if (!c06874_f.isSuccess()) {
                    this.aM(c06874_f.getError());
                    this.Ez.Eg().cf(c03078_aHe.bxU());
                } else {
                    this.aM("");
                    C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Premium", new Object[0])).lN(C01883_LC.b("Premium Nametag Message Updated", new Object[0])).a(C03056_aHI.N04018_a.SUCCESS).byT());
                }
            });
        }
    }

    protected Pair<C06285_zV.N07683_a, C01346_Aw> a(String string, MutableBoolean mutableBoolean, C07049_cx<MutableBoolean> c07049_cx) {
        C01346_Aw c01346_Aw = new C01346_Aw(mutableBoolean, c07049_cx);
        Object t = ((C06309_zt)new C06309_zt().c("mod-option-parent", this.ED + "-insider-setting")).d(new C06310_zu[]{c01346_Aw.bT("lite-blcs-menu-mod-option-toggle"), new C01331_Ah(string).bT(this.ED + "-insider-setting-label")});
        return Pair.of(new C06285_zV.N07683_a(string, (C06310_zu<?>)t), c01346_Aw);
    }

    protected C06285_zV.N07683_a a(String string, String string2, C01343_At.N02094_a n02094_a) {
        Object t = ((C06309_zt)new C06309_zt().c("mod-option-parent", this.ED + "-insider-setting")).d(new C06310_zu[]{new C01331_Ah(string).bT(this.ED + "-insider-setting-label"), new C01312_AO(this.ED + "-insider-setting-button", string2).f(n02094_a)});
        return new C06285_zV.N07683_a(string, (C06310_zu<?>)t);
    }

    protected C06285_zV.N07683_a a(String string, C02797_aCO c02797_aCO) {
        Object t = ((C06309_zt)new C06309_zt().c("mod-option-parent", this.ED + "-insider-setting")).d(new C06310_zu[]{new C01331_Ah(string).bT(this.ED + "-insider-setting-label"), ((C01322_AY)new C01322_AY(c02797_aCO).bT(this.ED + "-insider-setting-color-picker")).k(this.EE)});
        return new C06285_zV.N07683_a(string, (C06310_zu<?>)t);
    }

    protected C06285_zV.N07683_a a(String string, C01765_Ir c01765_Ir) {
        Object t = ((C06309_zt)new C06309_zt().c("mod-option-parent", this.ED + "-insider-setting")).d(new C06310_zu[]{new C01331_Ah(string).bT(this.ED + "-insider-setting-label"), c01765_Ir.bT("mod-option-lite-slider")});
        return new C06285_zV.N07683_a(string, (C06310_zu<?>)t);
    }

    protected C06285_zV.N07683_a a(String string, String string2, String string3, int n, boolean bl, boolean bl2, C07049_cx<String> c07049_cx, C07049_cx<C01518_EI<?>> c07049_cx2) {
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        c06310_zuArray[0] = new C01331_Ah(string).bT(this.ED + "-insider-setting-label");
        Object t = ((C01518_EI)((C01518_EI)new C01518_EI(string2, c07049_cx).bT("mod-option-input-container")).bT("input-container")).n(this.EE);
        c06310_zuArray[1] = t;
        Object t2 = ((C06309_zt)new C06309_zt().c("mod-option-parent", this.ED + "-insider-setting")).d(c06310_zuArray);
        c07049_cx2.update((C01518_EI<?>)t);
        ((C01518_EI)t).Eg().cd(bl2);
        ((C01518_EI)t).Eg().cf(string3);
        ((C01518_EI)t).Eg().bf(n);
        ((C01518_EI)t).Eg().cf(bl);
        return new C06285_zV.N07683_a(string, (C06310_zu<?>)t2);
    }

    protected C06285_zV.N07683_a a(String string, C07049_cx<C01331_Ah<?>> c07049_cx) {
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        c06310_zuArray[0] = new C01331_Ah(string).bT(this.ED + "-insider-setting-label");
        C01331_Ah c01331_Ah = (C01331_Ah)new C01331_Ah("").bT(this.ED + "-insider-setting-text-info");
        c06310_zuArray[1] = c01331_Ah;
        Object t = ((C06309_zt)new C06309_zt().c("mod-option-parent", this.ED + "-insider-setting")).d(c06310_zuArray);
        c07049_cx.update(c01331_Ah);
        return new C06285_zV.N07683_a(string, (C06310_zu<?>)t);
    }

    protected C01731_IJ.N02504_a qZ() {
        return C01731_IJ.N02504_a.DOWN;
    }

    private String ra() {
        C06869_a c06869_a = C05125_db.getInstance().eY().bsd();
        if (c06869_a == null) {
            return C01883_LC.b("No data available", new Object[0]);
        }
        List<C02804_aCV> list = c06869_a.i(C03374_aNI.INSIDER_NAMETAG_ICON);
        boolean bl = false;
        for (C02804_aCV c02804_aCV : list) {
            if (!(c02804_aCV.brw() == C03374_aNI.INSIDER_NAMETAG_ICON && c02804_aCV.brv() == 1 || c02804_aCV.brw() == C03374_aNI.INSIDER_NAMETAG_ICON && c02804_aCV.brv() == 38) && (c02804_aCV.brw() != C03374_aNI.INSIDER_NAMETAG_ICON || c02804_aCV.brv() != 39)) continue;
            bl = true;
            JsonObject jsonObject = c02804_aCV.brx();
            if (jsonObject == null) break;
            if (jsonObject.has("insiderRemaining")) {
                long l = jsonObject.get("insiderRemaining").getAsLong() / 86400000L;
                return l < 1L ? C01883_LC.b("Less than a day left", new Object[0]) : (l == 1L ? C01883_LC.b("{0} day left", (Object)((Object)C02489_WZ.BOLD) + "1" + (Object)((Object)C02489_WZ.RESET)) : C01883_LC.b("{0} days left", C02489_WZ.BOLD.toString() + l + (Object)((Object)C02489_WZ.RESET)));
            }
            if (jsonObject.has("staff") && jsonObject.get("staff").getAsBoolean()) {
                return C01883_LC.b("You have Premium while you are a staff member at Badlion, thank you for your service.", new Object[0]);
            }
            if (!jsonObject.has("retired") || !jsonObject.get("retired").getAsBoolean()) break;
            return C01883_LC.b("You have Premium as a retired staff member at Badlion, thank you for your service.", new Object[0]);
        }
        if (bl) {
            return C01883_LC.b("Unknown Time Remaining", new Object[0]);
        }
        return C01883_LC.b("You are not currently Premium!", new Object[0]);
    }

    private void aL(String string) {
        if (this.EB != null) {
            String string2 = C02489_WZ.getTextWithFormattingCodesFromAmpersand(string);
            this.EB.ca(string2);
        }
    }

    private void aM(String string) {
        if (this.EA != null) {
            switch (string) {
                default: {
                    this.EA.ca("");
                    break;
                }
                case "CLEAR_NON_PERSISTABLE": {
                    if (this.EC != null && (this.EC.equals("UNKNOWN_ERROR") || this.EC.equals("VULGAR_ERROR"))) break;
                    this.EA.ca("");
                    break;
                }
                case "INSIDER_ERROR": {
                    this.EA.ca(C01883_LC.b("You must be Premium rank to do this!", new Object[0]));
                    break;
                }
                case "AMPERSAND_ERROR": {
                    this.EA.ca(C01883_LC.b("Please prefix formatting codes with ampersands. (&)", new Object[0]));
                    break;
                }
                case "LENGTH_ERROR": {
                    this.EA.ca(C01883_LC.b("Message must be 32 characters or less!", new Object[0]));
                    break;
                }
                case "UNFORMATTED_LENGTH_ERROR": {
                    this.EA.ca(C01883_LC.b("Message must be less than 256 characters including formatting characters!", new Object[0]));
                    break;
                }
                case "VULGAR_ERROR": {
                    this.EA.ca(C01883_LC.b("Message must not contain foul language.", new Object[0]));
                    break;
                }
                case "UNKNOWN_ERROR": {
                    this.EA.ca(C01883_LC.b("Unknown error occurred.", new Object[0]));
                    break;
                }
                case "BLACKLISTED_WORD": {
                    this.EA.ca(C01883_LC.b("Some of the text has been detected as forbidden.", new Object[0]));
                }
            }
            this.EC = string;
        }
    }

    public static Class<? extends C06223_yM> rb() {
        C05657_nd c05657_nd = C05125_db.getInstance().fu().hl();
        if (!C05125_db.getInstance().getWrapper().getPermissions().contains("insider")) {
            if (C04083_ait.aDA()) {
                return C05700_oT.class;
            }
            return C05668_no.class;
        }
        if (C04083_ait.aDA()) {
            return C05699_oS.class;
        }
        if (c05657_nd != null) {
            return c05657_nd == C05657_nd.CENTER ? C05667_nn.class : C05607_mg.class;
        }
        return C05667_nn.class;
    }

    @Override
    protected void open() {
        super.open();
        C05125_db.getInstance().fn().a(C02027_No.CLIENT_OPEN_MENU, new C02031_Ns("Premium").Qr());
    }
}

