/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C01310_AM;
import net.badlion.a.C01328_Ae;
import net.badlion.a.C01348_Ay;
import net.badlion.a.C01664_Gw;
import net.badlion.a.C05125_db;
import net.badlion.a.C05611_mk;
import net.badlion.a.C05612_ml;
import net.badlion.a.C06239_yc;
import net.badlion.a.C06241_ye;
import net.badlion.a.C06247_yk;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.main.Launch;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C05613_mm
extends C05611_mk {
    private static final Logger LOGGER = LogManager.getLogger(C05611_mk.class);
    private static int Fq = 0;
    private final C01664_Gw<?> Fr;
    private final C06309_zt Fs;
    private final List<String> Ft = new ArrayList<String>();
    private boolean loaded = false;

    public C05613_mm(String string, C05612_ml c05612_ml) {
        super(string, true, null, false, c05612_ml);
        this.EY.bT("quicklaunch-loading-menu-main");
        C06310_zu[] c06310_zuArray = new C06310_zu[1];
        C06310_zu[] c06310_zuArray2 = new C06310_zu[2];
        this.Fr = ((C01664_Gw)((C01664_Gw)new C01664_Gw().bT("quicklaunch-loading-advert-image-container")).cp(true)).j(() -> {
            try {
                int n = this.Fr.getIndex();
                String string = this.Ft.get(n);
                if (string != null && !string.isEmpty()) {
                    C05125_db.minecraft.dI(string);
                }
            }
            catch (Exception exception) {
                LOGGER.catching((Throwable)exception);
            }
        });
        c06310_zuArray2[0] = this.Fr;
        this.Fs = (C06309_zt)new C06309_zt().bT("quicklaunch-loading-advert-image-list-container");
        c06310_zuArray2[1] = this.Fs;
        c06310_zuArray[0] = ((C06309_zt)new C06309_zt().bT("quicklaunch-loading-advert-container")).d(c06310_zuArray2);
        this.EY.a(1, (C06310_zu<?>)((C06309_zt)new C06309_zt().bT("quicklaunch-loading-advert-container-container")).d(c06310_zuArray));
        this.rD();
        this.Fr.setIndex(Fq);
        this.init();
        super.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    @Override
    public void tick() {
        super.tick();
        this.rD();
    }

    private C06310_zu<?>[] rC() {
        ArrayList arrayList = new ArrayList();
        int n = 0;
        for (C06241_ye c06241_ye : C06247_yk.imagePanels.mainImagePanels) {
            if (c06241_ye.yR()) continue;
            int n2 = n++;
            arrayList.add(((C06309_zt)new C06309_zt().bT("quicklaunch-loading-advert-image-list-container-elm-wrapper")).d(new C06310_zu[]{((C01310_AM)((C01348_Ay)((C01310_AM)new C01310_AM("lite-advertisement-popup").bT("quicklaunch-loading-advert-image-list-container-elm")).j(() -> n2 == this.Fr.getIndex())).f(() -> {
                this.Fr.setIndex(n2);
                Fq = n2;
            })).d(new C06310_zu[]{new C01328_Ae(c06241_ye.getTextureKey().nz()).bT("lite-advertisement-popup-image-sub-image-icon")})}));
        }
        while (n < 4) {
            arrayList.add(new C06309_zt().bT("quicklaunch-loading-advert-image-list-container-elm-wrapper"));
            ++n;
        }
        return arrayList.toArray(new C06310_zu[0]);
    }

    private void rD() {
        if (this.loaded || C06247_yk.imagePanels == null) {
            return;
        }
        this.loaded = true;
        C06239_yc.ym();
        try {
            int n = 0;
            for (C06241_ye c06241_ye : C06247_yk.imagePanels.mainImagePanels) {
                if (c06241_ye.yR() || n++ >= 4) continue;
                c06241_ye.aB(false);
                if (c06241_ye.getTextureKey() == null) continue;
                this.Fr.cx(c06241_ye.getTextureKey().nz());
                this.Ft.add(c06241_ye.bC("quicklaunchloadingmenu"));
            }
        }
        catch (Exception exception) {
            LOGGER.warn((Object)exception);
        }
        this.Fs.d(this.rC());
        this.EY.Bl();
    }

    @Override
    public void finish() {
        super.finish();
        if (this.Fp == C05612_ml.MULTIPLAYER_JOIN || this.Fp == C05612_ml.SINGLEPLAYER_JOIN) {
            Launch.showQuicklaunchLoadingScreen = false;
            C06247_yk c06247_yk = C06247_yk.imagePanels;
            if (c06247_yk == null) {
                return;
            }
            for (C06241_ye c06241_ye : c06247_yk.mainImagePanels) {
                if (c06241_ye.yR()) continue;
                c06241_ye.yN();
            }
        }
    }
}

