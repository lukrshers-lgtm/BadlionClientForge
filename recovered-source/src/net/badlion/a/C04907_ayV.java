/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02582_YM;
import net.badlion.a.C02612_Yq;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C04908_ayW;
import net.badlion.a.C05125_db;
import net.badlion.a.C05272_gP;
import net.badlion.a.C05656_nc;
import net.badlion.a.C06223_yM;
import net.badlion.clientcommon.cef.C06337_b;

public class C04907_ayV
extends C02615_Yt
implements C02582_YM,
C02612_Yq {
    public C04907_ayV() {
        super(C01883_LC.cW("Servers"), C01883_LC.cW("Create online servers to play with your community friends"), false, C02618_Yw.ALL);
    }

    @Override
    public void init() {
        this.iconTexture = C05125_db.jd.dY("blc/textures/gui/icon/plus.png");
        this.iconTextureKey = C05272_gP.vt.nz();
        super.init();
    }

    @Override
    public C06223_yM CU() {
        if (C06337_b.gE()) {
            return new C04908_ayW(C05656_nc.rb(), "https://badlion.pockethost.app/");
        }
        return null;
    }
}

