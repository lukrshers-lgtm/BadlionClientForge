/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.awt.image.BufferedImage;
import java.io.File;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01326_Ac;
import net.badlion.a.C01699_He;
import net.badlion.a.C01704_Hj;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02027_No;
import net.badlion.a.C02031_Ns;
import net.badlion.a.C02474_WK;
import net.badlion.a.C03954_agW;
import net.badlion.a.C03955_agX;
import net.badlion.a.C04079_aip;
import net.badlion.a.C05125_db;
import net.badlion.a.C05823_qk;
import net.badlion.a.C05828_qp;
import net.badlion.a.C05926_sh;
import net.badlion.a.C05927_si;
import net.badlion.a.C05928_sj;
import net.badlion.a.C05929_sk;
import net.badlion.a.C05930_sl;
import net.badlion.a.C05931_sm;
import net.badlion.a.C05934_sp;
import net.badlion.a.C05935_sq;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06227_yQ;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class C05925_sg
extends C06223_yM {
    private static final Logger LOGGER = LogManager.getLogger(C05925_sg.class);
    private static final DateFormat Hf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
    private static final String MM = C01883_LC.b("Loading ...", new Object[0]);
    private static final C04079_aip MN = new C04079_aip();
    private final File MO = new File(C05125_db.minecraft.UF(), "replay_recordings/");
    private final ExecutorService executor = Executors.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("Replay Menu Thread").build());
    private final List<N07312_a> MP = new CopyOnWriteArrayList<N07312_a>();
    private N07312_a MQ;
    private boolean MR = false;
    private final C06310_zu<?> MS;

    public C05925_sg() {
        this.g(C06227_yQ.Aj());
        this.aN(true);
        this.aM(true);
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        c06310_zuArray[0] = new C01326_Ac(C01883_LC.b("Replay Viewer", new Object[0])).BV();
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        this.MS = ((C01325_Ab)new C01325_Ab().bT("replay-loading-menu-center-container")).l(this.aw(true));
        c06310_zuArray2[0] = this.MS;
        c06310_zuArray2[1] = ((C01325_Ab)new C01325_Ab().bT("replay-loading-menu-bottom-container")).d(new C06310_zu[]{((C01312_AO)new C01312_AO(C01883_LC.b("Load", new Object[0])).bT("replay-loading-menu-button")).f(new C05926_sh(this)), ((C01312_AO)new C01312_AO(C01883_LC.b("Rename", new Object[0])).bT("replay-loading-menu-button")).f(new C05927_si(this)), ((C01312_AO)new C01312_AO(C01883_LC.b("Delete", new Object[0])).bT("replay-loading-menu-button")).f(new C05928_sj(this))});
        c06310_zuArray[1] = ((C06309_zt)new C06309_zt().bT("replay-loading-menu-main-container")).d(c06310_zuArray2);
        C01325_Ab c01325_Ab = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("full-screen-menu-container")).d(c06310_zuArray);
        this.p(c01325_Ab);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
        this.aL(true);
        C01699_He.aiN = 200.0f;
    }

    public void wi() {
        N07312_a n07312_a = this.MQ;
        if (n07312_a != null && !n07312_a.Nf) {
            C04079_aip c04079_aip = n07312_a.Na;
            if (c04079_aip != null) {
                LOGGER.info("Loading replay on server {} {}", (Object)c04079_aip.getServerName(), (Object)c04079_aip.aCo());
            }
            C03954_agW.aAD().clear();
            C05125_db.getInstance().fI().zW();
            C05125_db.getInstance().fC().q(n07312_a.file);
            this.close();
        } else {
            C05125_db.getInstance().fI().a((C06223_yM)new C05823_qk(C01883_LC.b("Incompatible Replay", new Object[0]), C01883_LC.b("This replay file's version is not compatible with the current version of Minecraft and/or the mod.{0}", "\n" + (n07312_a != null ? n07312_a.Ng : C01883_LC.b("(unknown reason)", new Object[0]))), C01883_LC.b("Understood", new Object[0]), null, null), true);
        }
    }

    private void wj() {
        N07312_a n07312_a = this.MQ;
        if (n07312_a != null) {
            C05125_db.getInstance().fI().a((C06223_yM)new C05828_qp(n07312_a.name, C01883_LC.b("Renaming Replay", new Object[0]), C01883_LC.b("New Replay Name", new Object[0]), C01883_LC.b("Cancel", new Object[0]), C01883_LC.b("Rename", new Object[0]), null, new C05929_sk(this)), true);
        }
    }

    private void wk() {
        C05125_db.getInstance().fI().a((C06223_yM)new C05823_qk(C01883_LC.b("Delete Replay", new Object[0]), C01883_LC.b("Are you sure you want to delete the replay?", new Object[0]), C01883_LC.b("Yes", new Object[0]), C01883_LC.b("No", new Object[0]), new C05930_sl(this)), true);
    }

    private void wl() {
        this.MP.clear();
        this.executor.execute(new C05931_sm(this));
    }

    private void av(boolean bl) {
        this.MS.rE();
        this.MS.getChildren().clear();
        this.MS.l(this.aw(bl));
        this.MS.k(this);
        this.MS.Bl();
    }

    private Collection<C01704_Hj<?>> aw(boolean bl) {
        ArrayList arrayList = new ArrayList();
        if (bl) {
            this.wl();
        }
        Collections.sort(this.MP);
        for (N07312_a n07312_a : this.MP) {
            C01704_Hj c01704_Hj = (C01704_Hj)new C01704_Hj(n07312_a).f(new C05934_sp(this, n07312_a));
            c01704_Hj.j(new C05935_sq(this, c01704_Hj));
            arrayList.add(c01704_Hj);
        }
        return arrayList;
    }

    @Override
    protected void open() {
        super.open();
        C05125_db.getInstance().fn().a(C02027_No.CLIENT_OPEN_MENU, new C02031_Ns("Replay").Qr());
    }

    static /* synthetic */ N07312_a a(C05925_sg c05925_sg) {
        return c05925_sg.MQ;
    }

    static /* synthetic */ void b(C05925_sg c05925_sg) {
        c05925_sg.wj();
    }

    static /* synthetic */ void c(C05925_sg c05925_sg) {
        c05925_sg.wk();
    }

    static /* synthetic */ void a(C05925_sg c05925_sg, boolean bl) {
        c05925_sg.av(bl);
    }

    static /* synthetic */ Logger qI() {
        return LOGGER;
    }

    static /* synthetic */ List d(C05925_sg c05925_sg) {
        return c05925_sg.MP;
    }

    static /* synthetic */ File e(C05925_sg c05925_sg) {
        return c05925_sg.MO;
    }

    static /* synthetic */ DateFormat wm() {
        return Hf;
    }

    static /* synthetic */ boolean b(C05925_sg c05925_sg, boolean bl) {
        c05925_sg.MR = bl;
        return c05925_sg.MR;
    }

    static /* synthetic */ N07312_a a(C05925_sg c05925_sg, N07312_a n07312_a) {
        c05925_sg.MQ = n07312_a;
        return c05925_sg.MQ;
    }

    static {
        MN.ec(MM);
    }

    public static class N07312_a
    implements Comparable<N07312_a> {
        public File file;
        public final C03955_agX MX;
        public String name;
        public BufferedImage MY;
        public C02474_WK MZ;
        public final C04079_aip Na;
        public String Nb;
        public String Nc;
        public boolean Nd;
        public boolean Ne;
        public boolean Nf;
        public String Ng;

        public N07312_a(File file, C03955_agX c03955_agX, String string) {
            this.file = file;
            this.MX = c03955_agX;
            this.name = string;
            this.MY = null;
            this.MZ = null;
            if (this.MX == null) {
                this.Na = MN;
                this.Ne = true;
            } else {
                this.Na = c03955_agX.aAF().aAK();
                if (this.Na == null) {
                    this.Ne = true;
                }
            }
            this.Nb = MM;
            this.Nc = "";
            this.Nd = true;
        }

        public int a(@NotNull N07312_a n07312_a) {
            if (this.Na == null && n07312_a.Na == null) {
                return 0;
            }
            if (this.Na == null) {
                return -1;
            }
            if (n07312_a.Na == null) {
                return -1;
            }
            return Long.compare(n07312_a.Na.getDate(), this.Na.getDate());
        }

        @Override
        public /* synthetic */ int compareTo(@NotNull Object object) {
            return this.a((N07312_a)object);
        }
    }
}

