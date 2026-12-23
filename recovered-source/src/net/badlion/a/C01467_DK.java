/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01462_DF;
import net.badlion.a.C05272_gP;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.util.C07049_cx;

public class C01467_DK
extends C01325_Ab<C01467_DK> {
    private final C07049_cx<File> acV;
    private final File acW;
    private File file;

    public C01467_DK(File file, File file2, C07049_cx<File> c07049_cx) {
        this.acW = file;
        this.file = file2;
        this.acV = c07049_cx;
        this.bT("file-navigation-container");
        this.DE();
    }

    public void setFile(File file) {
        if (this.Hv != null) {
            for (C06310_zu<?> c06310_zu : this.getChildren()) {
                c06310_zu.rE();
            }
        }
        this.getChildren().clear();
        this.file = file;
        this.DE();
        if (this.Hv != null) {
            for (C06310_zu<?> c06310_zu : this.getChildren()) {
                c06310_zu.k(this.Hv);
            }
            this.Bl();
        }
    }

    private void DE() {
        ArrayList<C01462_DF> arrayList = new ArrayList<C01462_DF>();
        arrayList.add(new C01462_DF(this.file, true, this.acV));
        if (!this.file.equals(this.acW)) {
            for (File file = this.file.getParentFile(); file != null; file = file.getParentFile()) {
                arrayList.add(new C01462_DF(file, false, this.acV));
                if (file.equals(this.acW)) break;
            }
        }
        arrayList.add((C01462_DF)new C01328_Ae(C05272_gP.vd).bT("file-navigation-folder-icon"));
        Collections.reverse(arrayList);
        this.l(arrayList);
    }
}

