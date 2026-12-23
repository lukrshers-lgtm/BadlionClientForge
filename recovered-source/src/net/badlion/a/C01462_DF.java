/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.File;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01345_Av;
import net.badlion.a.C01463_DG;
import net.badlion.a.C01464_DH;
import net.badlion.a.C01465_DI;
import net.badlion.a.C01678_HJ;
import net.badlion.a.C01856_Kc;
import net.badlion.a.C01874_Ku;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;

public class C01462_DF
extends C01325_Ab<C01462_DF> {
    private final File file;
    private final C07049_cx<File> acQ;
    private C01345_Av acR;
    private C01678_HJ Dw;

    public C01462_DF(File file, boolean bl, C07049_cx<File> c07049_cx) {
        File[] fileArray;
        boolean bl2;
        this.file = file;
        this.acQ = c07049_cx;
        this.a(C01856_Kc.RENDER, C01856_Kc.MOUSE_CLICK, C01856_Kc.LOSE_FOCUS);
        this.bT("file-navigation-folder-entry-container");
        this.y((C06310_zu<?>)new C01331_Ah(this.file.getName()).bT((C05125_db.eX() ? "lite-" : "") + "file-navigation-folder-entry-name"));
        boolean bl3 = bl2 = !bl;
        if (bl && (fileArray = this.file.listFiles()) != null) {
            for (File file2 : fileArray) {
                if (!file2.isDirectory()) continue;
                bl2 = true;
                break;
            }
        }
        if (bl2) {
            this.acR = (C01345_Av)new C01345_Av(90.0f, true, new C01463_DG(this)).bT("file-navigation-folder-entry-right-arrow");
            this.y(this.acR);
        }
    }

    @Override
    public boolean m(int n, int n2, int n3) {
        if (this.acR != null && this.acR.H(n, n2)) {
            this.DC();
            return true;
        }
        if (this.H(n, n2)) {
            if (this.acQ != null) {
                this.acQ.update(this.file);
            }
            return true;
        }
        return super.m(n, n2, n3);
    }

    private void DC() {
        if (this.Dw != null) {
            this.Dw.rE();
            this.Hv.getElements().remove(this.Dw);
            this.Dw = null;
        }
        if (this.acR.BY()) {
            this.Dw = (C01678_HJ)((C01678_HJ)((C01678_HJ)new C01678_HJ(100, 32, 500, 500, new C01464_DH(this)).a(new C01874_Ku(this.acR.getX()), new C01874_Ku(this.acR.getY() + 30.0f))).bT("file-navigation-folder-right-click-container")).bT("right-click-right-margin");
            this.Dw.J(this.acR);
            File[] fileArray = this.file.listFiles();
            if (fileArray != null) {
                for (File file : fileArray) {
                    if (!file.isDirectory()) continue;
                    this.Dw.a(new C01465_DI(this, file), new C06310_zu[]{new C01328_Ae(C05272_gP.vd).bT("file-navigation-folder-right-click-icon"), new C01331_Ah(file.getName()).bT("file-navigation-folder-right-click-text")});
                }
            }
            this.Hv.p(this.Dw);
            this.Dw.k(this.Hv);
            this.Dw.Bl();
        }
    }

    static /* synthetic */ void a(C01462_DF c01462_DF) {
        c01462_DF.DC();
    }

    static /* synthetic */ C01345_Av b(C01462_DF c01462_DF) {
        return c01462_DF.acR;
    }

    static /* synthetic */ C07049_cx c(C01462_DF c01462_DF) {
        return c01462_DF.acQ;
    }
}

