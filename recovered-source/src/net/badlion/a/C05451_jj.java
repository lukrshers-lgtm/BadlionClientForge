/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02882_aDu;
import net.badlion.a.C02883_aDv;
import net.badlion.a.C05125_db;
import net.badlion.a.C05446_je;
import net.badlion.a.C06223_yM;
import net.badlion.clientcommon.util.C07049_cx;

class C05451_jj
implements C07049_cx<String> {
    final /* synthetic */ C02883_aDv BF;
    final /* synthetic */ C02882_aDu BG;
    final /* synthetic */ C05446_je BD;

    C05451_jj(C05446_je c05446_je, C02883_aDv c02883_aDv, C02882_aDu c02882_aDu) {
        this.BD = c05446_je;
        this.BF = c02883_aDv;
        this.BG = c02882_aDu;
    }

    public void av(String string) {
        C06223_yM c06223_yM;
        if (!string.isEmpty()) {
            this.BF.b(new C02882_aDu(this.BG.getName()));
            this.BG.setName(this.BD.az(string));
            this.BF.a(this.BG);
        }
        if ((c06223_yM = C05125_db.getInstance().fI().j(this.BD.getClass())) != null) {
            c06223_yM.focus();
        }
    }

    @Override
    public /* synthetic */ void update(Object object) {
        this.av((String)object);
    }
}

