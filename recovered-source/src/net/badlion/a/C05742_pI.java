/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.reflect.Type;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import net.badlion.a.C01654_Gm;
import net.badlion.a.C02421_VK;
import net.badlion.a.C05125_db;
import net.badlion.a.C05741_pH;
import net.badlion.a.C05743_pJ;
import net.badlion.a.C06285_zV;
import net.badlion.clientcommon.util.C06982_bO;

public class C05742_pI {
    private static final String Ku = "https://badlion.pockethost.app/public-server-list.json";
    private static List<C05741_pH> Kv = null;
    private static final int Kw = 5;
    private static long Kx = 0L;

    public void a(C05743_pJ c05743_pJ) {
        if (this.vh()) {
            this.a(Kv, c05743_pJ);
            return;
        }
        C05125_db.jp.l(() -> this.b(c05743_pJ));
    }

    private boolean vh() {
        return System.currentTimeMillis() < Kx && Kv != null;
    }

    private void a(List<C05741_pH> list, C05743_pJ c05743_pJ) {
        list.sort((c05741_pH, c05741_pH2) -> {
            boolean bl;
            boolean bl2 = c05743_pJ.fu().I(c05741_pH.getName());
            if (bl2 != (bl = c05743_pJ.fu().I(c05741_pH2.getName()))) {
                return Boolean.compare(bl, bl2);
            }
            return c05741_pH2.vg() - c05741_pH.vg();
        });
        for (C05741_pH c05741_pH3 : list) {
            C02421_VK c02421_VK = this.a(c05741_pH3);
            C01654_Gm c01654_Gm = new C01654_Gm(c05743_pJ, c05741_pH3, c02421_VK);
            c01654_Gm.a(c05743_pJ);
            c05743_pJ.a(c02421_VK, c01654_Gm, new C06285_zV.N07683_a(c05741_pH3.getName(), c01654_Gm));
        }
    }

    private C02421_VK a(C05741_pH c05741_pH) {
        C02421_VK c02421_VK = C05125_db.jf.o(c05741_pH.getName(), c05741_pH.vf());
        c02421_VK.o(-3L);
        c02421_VK.ef(c05741_pH.getVersion());
        return c02421_VK;
    }

    private void b(C05743_pJ c05743_pJ) {
        List<C05741_pH> list = this.vi();
        if (list == null) {
            return;
        }
        Kv = list;
        Kx = System.currentTimeMillis() + 300000L;
        C05125_db.minecraft.q(() -> this.a(list, c05743_pJ));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private List<C05741_pH> vi() {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection)new URL(Ku).openConnection();
            httpURLConnection.setDoOutput(true);
            try (InputStream inputStream = httpURLConnection.getInputStream();){
                List list = (List)C05125_db.iR.fromJson((Reader)new InputStreamReader(inputStream), (Type)C06982_bO.a(List.class, new Type[]{C05741_pH.class}));
                return list;
            }
        }
        catch (IOException iOException) {
            return null;
        }
    }
}

