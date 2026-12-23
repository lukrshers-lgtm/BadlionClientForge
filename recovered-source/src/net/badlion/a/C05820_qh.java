/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.badlion.a.C01324_Aa;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01660_Gs;
import net.badlion.a.C01883_LC;
import net.badlion.a.C05125_db;
import net.badlion.a.C05270_gN;
import net.badlion.a.C05821_qi;
import net.badlion.a.C05822_qj;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06227_yQ;
import net.badlion.a.C06241_ye;
import net.badlion.a.C06247_yk;
import net.badlion.a.C06310_zu;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C05820_qh
extends C06223_yM {
    private static final Logger LOGGER = LogManager.getLogger(C05820_qh.class);
    private final C01660_Gs Lh;
    private final List<String> Li = new ArrayList<String>();
    private boolean loaded = false;
    private boolean Lj = false;
    private int Lk;
    private int step;

    public C05820_qh() {
        this.g(C06227_yQ.Aj());
        this.aM(true);
        this.aN(true);
        C06310_zu[] c06310_zuArray = new C06310_zu[2];
        c06310_zuArray[0] = new C01324_Aa(C01883_LC.b("Latest News", new Object[0]), new C06310_zu[0]).BU();
        this.Lh = ((C01660_Gs)new C01660_Gs(80.0f).bT("advertisement-popup-image-carousel")).F(new C05821_qi(this));
        c06310_zuArray[1] = this.Lh;
        C01325_Ab c01325_Ab = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("advertisement-popup-container")).d(c06310_zuArray);
        this.p(c01325_Ab);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    @Override
    public void tick() {
        String string;
        super.tick();
        int n = 140;
        if (this.Lh.Fe().size() > this.step && C05125_db.jl.md(string = this.Lh.Fe().get(this.step))) {
            String string2 = this.Li.get(this.step);
            C05125_db.getInstance().fu().hs().add(string2);
            ++this.Lk;
        }
        if (this.Lk >= n) {
            this.vH();
            this.Lk = 0;
        }
        this.vG();
    }

    private void vG() {
        if (C06247_yk.imagePanels != null && !this.loaded) {
            ArrayList<C06241_ye> arrayList = new ArrayList<C06241_ye>(C06247_yk.imagePanels.mainImagePanels);
            ArrayList<Object> arrayList2 = new ArrayList<Object>();
            Iterator iterator = arrayList.iterator();
            while (iterator.hasNext()) {
                C06241_ye c06241_ye = (C06241_ye)iterator.next();
                if (c06241_ye.yR() || C05125_db.getInstance().fu().hs().contains(c06241_ye.yQ())) continue;
                arrayList2.add(c06241_ye);
                iterator.remove();
            }
            arrayList2.addAll(arrayList);
            for (C06241_ye c06241_ye : arrayList2) {
                C05270_gN c05270_gN = c06241_ye.getTextureKey();
                if (c05270_gN == null) continue;
                this.Lh.a(c05270_gN.nz(), (Runnable)new C05822_qj(this, c06241_ye));
                this.Li.add(c06241_ye.yQ());
            }
            this.loaded = true;
        }
    }

    private void vH() {
        if (this.Lj) {
            return;
        }
        ++this.step;
        if (this.step > this.Lh.Fe().size() - 1) {
            this.step = 0;
        }
        this.Lh.aI(this.step);
    }

    @Override
    public void close(boolean bl) {
        super.close(bl);
        C06247_yk c06247_yk = C06247_yk.imagePanels;
        if (c06247_yk == null) {
            return;
        }
        for (C06241_ye c06241_ye : c06247_yk.mainImagePanels) {
            if (c06241_ye.yR()) continue;
            C05125_db.jl.mg(c06241_ye.getTextureKey().nz());
        }
    }

    static /* synthetic */ boolean a(C05820_qh c05820_qh, boolean bl) {
        c05820_qh.Lj = bl;
        return c05820_qh.Lj;
    }

    static /* synthetic */ Logger eR() {
        return LOGGER;
    }
}

