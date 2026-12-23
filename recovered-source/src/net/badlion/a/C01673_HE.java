/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.io.FileUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.io.File;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01345_Av;
import net.badlion.a.C01512_EC;
import net.badlion.a.C01669_HA;
import net.badlion.a.C01674_HF;
import net.badlion.a.C01675_HG;
import net.badlion.a.C01676_HH;
import net.badlion.a.C01730_II;
import net.badlion.a.C01731_IJ;
import net.badlion.a.C01739_IR;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06018_uT;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C06965_ay;
import net.badlion.clientcommon.util.C07049_cx;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C01673_HE
extends C01669_HA {
    private static final Logger LOGGER = LogManager.getLogger(C01673_HE.class);
    private final String ajy = C01883_LC.b("Loading", new Object[0]);
    private final AtomicReference<String> ajz = new AtomicReference<String>(this.ajy);
    private final C07049_cx<File> PF;
    private final File ajA;
    protected final C01345_Av ajB;
    protected final C01730_II ahN;
    protected final C01331_Ah<?> CG;
    protected final C01512_EC Zq;
    private boolean Kh = false;
    protected final C01328_Ae<?> CF;
    private boolean sz = false;
    private boolean editable = true;
    private boolean ajC = false;

    public C01673_HE(C06018_uT c06018_uT, File file, C07049_cx<File> c07049_cx, String string) {
        super(c06018_uT);
        C05125_db.jp.l(new C01674_HF(this));
        this.ajA = file;
        this.PF = c07049_cx;
        this.bT("resource-pack-menu-column-folder-entry-container");
        C06310_zu[] c06310_zuArray = new C06310_zu[3];
        this.ajB = (C01345_Av)new C01345_Av(new C01675_HG(this)).bT("resource-pack-menu-column-folder-entry-toggle");
        c06310_zuArray[0] = this.ajB;
        this.CF = (C01328_Ae)new C01328_Ae(C05272_gP.vd).bT("resource-pack-menu-column-folder-entry-icon");
        c06310_zuArray[1] = this.CF;
        this.CG = (C01331_Ah)new C01331_Ah(string).bT((C05125_db.eX() ? "lite-" : "") + "resource-pack-menu-column-folder-entry-name");
        c06310_zuArray[2] = this.CG;
        this.d(c06310_zuArray);
        this.Zq = (C01512_EC)((C01512_EC)((C01512_EC)new C01512_EC.N02272_a().w(new C01676_HH(this)).DX().nY()).oa()).p(470.0f, 22.0f);
        this.Zq.cf(file.getName());
        C06310_zu[] c06310_zuArray2 = new C06310_zu[1];
        this.ahN = (C01730_II)new C01730_II(this.ajz.get(), new String[0]).a(C01731_IJ.N02504_a.MOUSE_RIGHT);
        c06310_zuArray2[0] = this.ahN;
        this.CF.d(c06310_zuArray2);
        this.a(new C01856_Kc[]{C01856_Kc.MOUSE_DOUBLE_CLICK});
    }

    private String FV() {
        File[] fileArray = this.ajA.listFiles();
        String string = C01883_LC.b("N/A", new Object[0]);
        int n = 0;
        if (fileArray != null) {
            n = fileArray.length;
            long l = FileUtils.sizeOfDirectory((File)this.ajA);
            String string2 = C06965_ay.aF(l);
            if (string2 != null) {
                string = string2;
            }
        }
        return C01883_LC.b("Packs: {0}", n) + "\n" + C01883_LC.b("Space: {0}", string);
    }

    @Override
    public void a(C01739_IR c01739_IR) {
        String string = this.ajz.get();
        if (!string.equals(this.ajy) && !string.equals(this.ahN.getText())) {
            this.ahN.cA(this.ajz.get());
            this.ahN.bm(true);
        }
        if (this.sz) {
            this.CF.a(C05272_gP.ve);
        } else {
            this.CF.a(C05272_gP.vd);
        }
        super.a(c01739_IR);
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        boolean bl = this.selected;
        boolean bl2 = super.m(n, n2, n3);
        if (!bl2 && bl && this.CG.H(n, n2)) {
            this.FW();
            bl2 = true;
        }
        return bl2;
    }

    @Override
    public boolean n(int n, int n2, int n3) {
        if (this.H(n, n2)) {
            if (this.PF != null) {
                this.PF.update(this.ajA);
            }
            return true;
        }
        return false;
    }

    @Override
    public void FS() {
        super.FS();
        if (this.Kh) {
            this.Kh = false;
            this.Zq.rE();
            this.x(this.Zq);
            this.y(this.CG);
            this.CG.k(this.Hv);
            this.CG.ca(this.Zq.DU());
            this.Bl();
        }
    }

    public void FW() {
        if (!this.editable) {
            return;
        }
        this.Kh = true;
        this.Zq.rE();
        this.x(this.Zq);
        this.CG.rE();
        this.x(this.CG);
        this.y(this.Zq);
        this.Zq.k(this.Hv);
        this.Zq.cb(true);
        this.Zq.selectAll();
        this.Bl();
    }

    public void bX(boolean bl) {
        this.sz = bl;
    }

    public File FX() {
        return this.ajA;
    }

    public C01673_HE cw(boolean bl) {
        this.editable = bl;
        this.ajB.bj(!this.editable);
        return this;
    }

    public boolean FY() {
        return this.ajC;
    }

    public boolean isEditable() {
        return this.editable;
    }

    @Override
    public boolean FR() {
        return this.sz || super.FR();
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof C01673_HE)) {
            return false;
        }
        C01673_HE c01673_HE = (C01673_HE)object;
        return Objects.equals(this.ajA, c01673_HE.ajA);
    }

    public int hashCode() {
        return Objects.hash(this.ajA);
    }

    static /* synthetic */ String a(C01673_HE c01673_HE) {
        return c01673_HE.FV();
    }

    static /* synthetic */ AtomicReference b(C01673_HE c01673_HE) {
        return c01673_HE.ajz;
    }

    static /* synthetic */ boolean a(C01673_HE c01673_HE, boolean bl) {
        c01673_HE.ajC = bl;
        return c01673_HE.ajC;
    }

    static /* synthetic */ boolean c(C01673_HE c01673_HE) {
        return c01673_HE.ajC;
    }

    static /* synthetic */ File d(C01673_HE c01673_HE) {
        return c01673_HE.ajA;
    }

    static /* synthetic */ Logger qI() {
        return LOGGER;
    }
}

