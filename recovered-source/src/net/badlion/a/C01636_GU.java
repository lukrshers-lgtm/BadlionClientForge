/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01637_GV;
import net.badlion.a.C01638_GW;
import net.badlion.a.C01639_GX;
import net.badlion.a.C01640_GY;
import net.badlion.a.C01641_GZ;
import net.badlion.a.C01696_Hb;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02572_YC;
import net.badlion.a.C02608_Ym;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05809_qW;
import net.badlion.a.C05823_qk;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06227_yQ;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C01636_GU
extends C01325_Ab<C01636_GU> {
    private static final Logger LOGGER = LogManager.getLogger(C01636_GU.class);
    private static final ExecutorService aiC = Executors.newSingleThreadExecutor(new C01637_GV());
    private static final DateFormat aiD = new SimpleDateFormat("MM/dd/yyyy");
    private final C06223_yM Hv;
    private final C02572_YC Mi;
    private final C01328_Ae<?> aiE;
    private final String abq;
    private boolean aiF = false;
    private boolean aiG = false;
    private final C01331_Ah<?> Dh;
    private boolean aiH = false;
    private Future<BufferedImage> aiI;

    public C01636_GU(C06223_yM c06223_yM, C02572_YC c02572_YC, boolean bl) {
        this.Mi = c02572_YC;
        this.abq = "mod-profile-" + this.Mi.randomUUID();
        this.Hv = c06223_yM;
        if (c02572_YC.kr() == null) {
            c02572_YC.fb(C05272_gP.wE.nz());
        }
        C06310_zu[] c06310_zuArray = new C06310_zu[4];
        this.aiE = (C01328_Ae)new C01328_Ae(c02572_YC.kr()).bT("profile-search-modal-profile-icon");
        c06310_zuArray[0] = this.aiE;
        c06310_zuArray[1] = ((C06309_zt)new C06309_zt().bT("profile-search-modal-profile-line")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("profile-search-modal-profile-subline")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Name: ", new Object[0])).bT("profile-search-modal-profile-text-info"), new C01331_Ah(c02572_YC.getName()).bT("profile-search-modal-profile-small-text")}), ((C06309_zt)new C06309_zt().bT("profile-search-modal-profile-subline")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Author: ", new Object[0])).bT("profile-search-modal-profile-text-info"), new C01331_Ah(this.cy(c02572_YC.amZ())).bT("profile-search-modal-profile-small-text")}), ((C06309_zt)new C06309_zt().bT("profile-search-modal-profile-subline")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Badlion Version:", new Object[0])).bT("profile-search-modal-profile-text-info"), new C01331_Ah(" " + this.cy(c02572_YC.anM())).bT("profile-search-modal-profile-small-text")})});
        c06310_zuArray[2] = ((C06309_zt)new C06309_zt().bT("profile-search-modal-profile-line")).d(new C06310_zu[]{((C06309_zt)new C06309_zt().bT("profile-search-modal-profile-subline")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Description: ", new Object[0])).bT("profile-search-modal-profile-text-info"), new C01331_Ah(this.cy(c02572_YC.getDescription())).bT("profile-search-modal-profile-text")}), ((C06309_zt)new C06309_zt().bT("profile-search-modal-profile-subline")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Client Version:", new Object[0])).bT("profile-search-modal-profile-text-info"), new C01331_Ah(" " + (c02572_YC.anL() == null ? "N/A" : c02572_YC.anL().toFormattedString())).bT("profile-search-modal-profile-text")}), ((C06309_zt)new C06309_zt().bT("profile-search-modal-profile-subline")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Upload Date:", new Object[0])).bT("profile-search-modal-profile-text-info"), new C01331_Ah(" " + (c02572_YC.anT() == null ? "N/A" : aiD.format(new Date(c02572_YC.anT())))).bT("profile-search-modal-profile-text")})});
        C06310_zu[] c06310_zuArray2 = new C06310_zu[3];
        c06310_zuArray2[0] = ((C06309_zt)new C06309_zt().bT("profile-search-modal-profile-subline")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Tags: ", new Object[0])).bT("profile-search-modal-profile-text-info"), new C01331_Ah(this.cy(c02572_YC.anH())).bT("profile-search-modal-profile-small-text")});
        C06310_zu[] c06310_zuArray3 = new C06310_zu[2];
        c06310_zuArray3[0] = new C01331_Ah(C01883_LC.b("Downloads: ", new Object[0])).bT("profile-search-modal-profile-text-info");
        this.Dh = (C01331_Ah)new C01331_Ah(String.valueOf(c02572_YC.anO())).bT("profile-search-modal-profile-small-text");
        c06310_zuArray3[1] = this.Dh;
        c06310_zuArray2[1] = ((C06309_zt)new C06309_zt().bT("profile-search-modal-profile-subline")).d(c06310_zuArray3);
        c06310_zuArray2[2] = ((C06309_zt)new C06309_zt().bT("profile-search-modal-profile-subline")).d(new C06310_zu[]{new C01331_Ah(C01883_LC.b("Gui Scale:", new Object[0])).bT("profile-search-modal-profile-text-info"), new C01331_Ah(" " + this.cy(c02572_YC.anU())).bT("profile-search-modal-profile-small-text")});
        c06310_zuArray[3] = ((C06309_zt)new C06309_zt().bT("profile-search-modal-profile-line")).d(c06310_zuArray2);
        ((C01636_GU)this.bT("profile-search-modal-profile")).d(c06310_zuArray);
        if (!bl) {
            this.y((C06310_zu<?>)((C06309_zt)new C06309_zt().bT("profile-search-modal-profile-button-line")).d(new C06310_zu[]{((C01312_AO)new C01312_AO(C01883_LC.b("Download", new Object[0])).f(new C01638_GW(this))).bT("profile-search-modal-profile-button")}));
        } else {
            this.y((C06310_zu<?>)((C06309_zt)new C06309_zt().bT("profile-search-modal-profile-button-line")).d(new C06310_zu[]{((C01312_AO)new C01312_AO(C01883_LC.b("Update", new Object[0])).f(new C01639_GX(this))).bT("profile-search-modal-profile-button"), ((C01312_AO)new C01312_AO(C01883_LC.b("Delete", new Object[0])).f(new C01640_GY(this))).bT("profile-search-modal-profile-button")}));
        }
        String string = c02572_YC.anS();
        if (string != null && !string.isEmpty() && !"test".equals(string)) {
            this.aiE.d(new C01641_GZ(this, string));
        }
    }

    @Override
    public void nQ() {
        super.nQ();
        if (!this.aiH && C05125_db.getInstance().getModProfileManager().wa().stream().noneMatch(c02572_YC -> c02572_YC.randomUUID().equals(this.Mi.randomUUID()))) {
            C05125_db.jl.mg(this.abq);
        }
    }

    private void update() {
        C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Mod Profile Upload", new Object[0])).lN(C01883_LC.b("Updating mod profile...", new Object[0])).a(C03056_aHI.N04018_a.INFO).byT());
        C05125_db.getInstance().fU().q(this.Mi);
    }

    private void delete() {
        C05823_qk c05823_qk = new C05823_qk(C01883_LC.b("Delete Mod Profile", new Object[0]), C01883_LC.b("Are you sure you want to delete {0}", this.Mi.getName()), C01883_LC.b("Delete", new Object[0]), C01883_LC.b("Cancel", new Object[0]), C05823_qk.N07207_a.DELETE, new C01696_Hb(this));
        C05125_db.getInstance().fI().a((C06223_yM)c05823_qk, true);
    }

    private void Fo() {
        if (this.aiG) {
            return;
        }
        C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Mod Profile", new Object[0])).lN(C01883_LC.b("Downloading mod profile...", new Object[0])).a(C03056_aHI.N04018_a.INFO).byT());
        this.aiG = true;
        C05125_db.getInstance().fU().a(this.Mi, this::g);
    }

    private void g(C02608_Ym c02608_Ym) {
        if (c02608_Ym == null) {
            this.aiG = false;
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Mod Profiles", new Object[0])).lN(C01883_LC.b("Failed to download mod profile", new Object[0])).a(C03056_aHI.N04018_a.ERROR).byT());
            return;
        }
        C05125_db.minecraft.q(() -> this.h(c02608_Ym));
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void h(C02608_Ym c02608_Ym) {
        try {
            C02572_YC c02572_YC = c02608_Ym.getModProfileInfo();
            c02572_YC.fb(this.Mi.kr());
            c02572_YC.fa(this.Mi.anS());
            this.aiH = true;
            C05125_db.getInstance().getWrapper().getModProfileManager().a(c02572_YC, c02608_Ym);
            this.Mi.anP();
            this.Dh.ca(String.valueOf(this.Mi.anO()));
            C06227_yQ c06227_yQ = C05125_db.getInstance().fI();
            C06223_yM c06223_yM = c06227_yQ.r(C05809_qW.rb());
            if (c06223_yM != null) {
                c06223_yM = c06227_yQ.j(C05809_qW.rb());
                c06227_yQ.a(c06223_yM, this.Hv);
            }
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Mod Profile", new Object[0])).lN(C01883_LC.b("Downloaded mod profile", new Object[0])).a(C03056_aHI.N04018_a.SUCCESS).byT());
        }
        catch (Exception exception) {
            LOGGER.catching((Throwable)exception);
            C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Mod Profiles", new Object[0])).lN(C01883_LC.b("Failed to download mod profile", new Object[0])).a(C03056_aHI.N04018_a.ERROR).byT());
        }
        finally {
            this.aiG = false;
            C05125_db.getInstance().fU().M(this.Mi.anI());
        }
    }

    private String cy(String string) {
        if (string == null) {
            return "N/A";
        }
        String string2 = string.trim().toLowerCase(Locale.ROOT);
        if (string2.isEmpty() || "unknown".equals(string2)) {
            return "N/A";
        }
        return string;
    }

    static /* synthetic */ void a(C01636_GU c01636_GU) {
        c01636_GU.Fo();
    }

    static /* synthetic */ void b(C01636_GU c01636_GU) {
        c01636_GU.update();
    }

    static /* synthetic */ void c(C01636_GU c01636_GU) {
        c01636_GU.delete();
    }

    static /* synthetic */ String d(C01636_GU c01636_GU) {
        return c01636_GU.abq;
    }

    static /* synthetic */ C02572_YC e(C01636_GU c01636_GU) {
        return c01636_GU.Mi;
    }

    static /* synthetic */ C01328_Ae f(C01636_GU c01636_GU) {
        return c01636_GU.aiE;
    }

    static /* synthetic */ Future a(C01636_GU c01636_GU, Future future) {
        c01636_GU.aiI = future;
        return c01636_GU.aiI;
    }

    static /* synthetic */ boolean g(C01636_GU c01636_GU) {
        return c01636_GU.aiF;
    }

    static /* synthetic */ boolean a(C01636_GU c01636_GU, boolean bl) {
        c01636_GU.aiF = bl;
        return c01636_GU.aiF;
    }

    static /* synthetic */ Logger Fp() {
        return LOGGER;
    }

    static /* synthetic */ ExecutorService Fq() {
        return aiC;
    }
}

