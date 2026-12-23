/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import net.badlion.a.C01940_MG;
import net.badlion.a.C02455_Vs;
import net.badlion.a.C02809_aCa;
import net.badlion.a.C05125_db;
import net.badlion.a.C05367_iE;
import net.badlion.a.C05401_im;
import net.badlion.a.C05455_jn;
import net.badlion.a.C05491_kW;
import net.badlion.a.C05517_kw;
import net.badlion.a.C05519_ky;
import net.badlion.a.C05543_lV;
import net.badlion.a.C05656_nc;
import net.badlion.a.C05743_pJ;
import net.badlion.a.C05745_pL;
import net.badlion.a.C06130_wZ;
import net.badlion.a.C06154_wx;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06227_yQ;
import net.badlion.a.C06239_yc;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class C02452_Vp
implements C02455_Vs {
    private static final Logger LOGGER = LogManager.getLogger(C02452_Vp.class);

    @Override
    public void abw() {
        this.t(C05517_kw.class);
    }

    @Override
    public void abx() {
        this.t(C05743_pJ.class);
    }

    @Override
    public void aby() {
        this.t(C06154_wx.rb());
    }

    @Override
    public void abz() {
        C05455_jn.N06824_a n06824_a = C05455_jn.N06824_a.YOUR_COSMETICS;
        if (C01940_MG.dh("cosmetics_landing_page_store")) {
            n06824_a = C05455_jn.N06824_a.STORE;
        }
        C06223_yM c06223_yM = C06227_yQ.a(C06227_yQ.Am(), n06824_a);
        C05125_db.minecraft.k(C05125_db.jd.abQ().acN());
        C05125_db.getInstance().fI().d(c06223_yM, true);
        C05125_db.getInstance().eY().hh(false);
        C06239_yc.a(n06824_a);
    }

    @Override
    public void abA() {
        C05125_db.minecraft.k(C05125_db.jd.abQ().acN());
        C06223_yM c06223_yM = C05125_db.getInstance().fI().l(C05543_lV.rb());
        c06223_yM.g(C06227_yQ.Am());
    }

    @Override
    public void abB() {
        this.t(C05656_nc.rb());
    }

    @Override
    public void abC() {
        this.t(C05401_im.class);
    }

    @Override
    public void abD() {
        this.t(C05745_pL.class);
    }

    @Override
    public void abE() {
        C05125_db.jF.b(C02809_aCa.BLC_DM);
        this.t(C05367_iE.class);
    }

    @Override
    public void abF() {
        this.t(C05491_kW.class);
    }

    @Override
    public void abG() {
        this.t(C06130_wZ.class);
    }

    @Override
    public void abH() {
        this.t(C05519_ky.class);
    }

    @Override
    public void abI() {
        this.cT();
    }

    private void t(Class<? extends C06223_yM> clazz) {
        C05125_db.minecraft.k(C05125_db.jd.abQ().acN());
        C06223_yM c06223_yM = C05125_db.getInstance().fI().l(clazz);
        if (c06223_yM != null) {
            c06223_yM.g(C06227_yQ.Am());
        } else {
            LOGGER.error("Attempted to open new menu from escape menu which is null. Class used: {}", clazz);
        }
    }
}

