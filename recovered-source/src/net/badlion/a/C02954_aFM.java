/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C02950_aFI;
import net.badlion.a.C02952_aFK;
import net.badlion.a.C02953_aFL;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C03379_aNN;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.type.cosmetics.request.C06864_e;
import net.badlion.clientcommon.type.cosmetics.response.C06869_a;
import net.badlion.clientcommon.type.cosmetics.response.C06875_g;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C02954_aFM {
    private static final Logger LOGGER = LogManager.getLogger(C02954_aFM.class);
    private final Map<Integer, C02952_aFK> cyO = new HashMap<Integer, C02952_aFK>();
    private final Map<Integer, C02953_aFL> cyP = new ConcurrentHashMap<Integer, C02953_aFL>();
    private C02952_aFK cyQ = null;
    private boolean cyR = false;
    private C02950_aFI cyS;
    private long cyT = 0L;

    public void a(C02807_aCY c02807_aCY) {
        for (C03379_aNN c03379_aNN : c02807_aCY.bsE().values()) {
            if (c03379_aNN.buJ() != C03374_aNI.SPRAY) continue;
            this.a(c03379_aNN.brv(), c03379_aNN.getName(), 1.5, 1.5);
        }
    }

    public static boolean X(int n) {
        if (n == 40) {
            return true;
        }
        C06869_a c06869_a = C05125_db.getInstance().eY().bsd();
        if (c06869_a == null) {
            return false;
        }
        for (C02804_aCV c02804_aCV : c06869_a.buL()) {
            if (c02804_aCV.brw() != C03374_aNI.SPRAY || c02804_aCV.brv() != n) continue;
            return true;
        }
        return false;
    }

    private void a(int n, String string, double d2, double d3) {
        C02952_aFK c02952_aFK = new C02952_aFK(n, string, d2, d3);
        this.cyO.put(n, c02952_aFK);
    }

    public int bwA() {
        return C02953_aFL.bwo() - this.cyP.size();
    }

    public void bwB() {
        if (this.cyQ != null) {
            C02953_aFL c02953_aFL = this.cyS.cZ();
            if (C05125_db.getInstance().eY().bsF().bwG()) {
                if (c02953_aFL != null) {
                    C05125_db.getInstance().eY().bsF().a(c02953_aFL);
                    if (C05125_db.getInstance().fC().isRecording()) {
                        C06875_g c06875_g = new C06875_g(C05125_db.minecraft.UQ().WM(), C03374_aNI.SPRAY, c02953_aFL.bwy());
                        c06875_g.r((JsonObject)C05125_db.iR.toJsonTree((Object)c02953_aFL));
                        C05125_db.getInstance().fC().ayl().a(c06875_g);
                    }
                } else {
                    C05125_db.getInstance().eY().bsF().a((C02952_aFK)null);
                }
            }
        }
        if (C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getDisableSprays().isTrue() || this.cyP.isEmpty()) {
            return;
        }
        int n = this.bwA();
        for (C02953_aFL c02953_aFL : this.cyP.values()) {
            C02952_aFK c02952_aFK = this.cyO.get(c02953_aFL.bwy());
            if (c02952_aFK == null) continue;
            this.cyS.a(c02953_aFL, c02952_aFK, c02953_aFL.getIndex() - n);
        }
    }

    public void bwC() {
        if (this.cyQ == null) {
            return;
        }
        this.cyR = true;
    }

    protected void a(C02953_aFL c02953_aFL) {
        this.cyQ = null;
        this.cyR = false;
        if (C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getSpraySound().booleanValue()) {
            C05125_db.minecraft.n((float)c02953_aFL.bwr(), (float)c02953_aFL.bws(), (float)c02953_aFL.bwt());
        }
        c02953_aFL.az(200L);
        this.cyP.put(c02953_aFL.bwy(), c02953_aFL);
        LOGGER.info("Sending spray to server: " + c02953_aFL.bwy());
        C06864_e c06864_e = new C06864_e(C03374_aNI.SPRAY, c02953_aFL.bwy(), (JsonObject)C05125_db.iR.toJsonTree((Object)c02953_aFL));
        C05125_db.getInstance().eY().a(c06864_e);
        LOGGER.info("Sent spray to server: " + c02953_aFL.bwy());
    }

    public void b(C02953_aFL c02953_aFL) {
        if (C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getSpraySound().booleanValue()) {
            C05125_db.minecraft.q(() -> C05125_db.minecraft.n((float)c02953_aFL.bwr(), (float)c02953_aFL.bws(), (float)c02953_aFL.bwt()));
        }
        this.cyP.put(c02953_aFL.bwy(), c02953_aFL);
    }

    public void a(C02952_aFK c02952_aFK) {
        this.cyR = false;
        this.cyQ = c02952_aFK;
    }

    public boolean bwD() {
        if (this.cyQ != null) {
            this.cyT = System.currentTimeMillis();
            this.bwC();
            return true;
        }
        return false;
    }

    public boolean bwE() {
        long l = System.currentTimeMillis();
        if (l - this.cyT < 500L) {
            return true;
        }
        if (this.cyQ != null) {
            this.cyT = l;
            this.a((C02952_aFK)null);
            return true;
        }
        return false;
    }

    public void bwF() {
        Iterator<C02953_aFL> iterator = this.cyP.values().iterator();
        while (iterator.hasNext()) {
            C02953_aFL c02953_aFL = iterator.next();
            long l = c02953_aFL.bwz();
            if (l <= 0L) {
                iterator.remove();
            }
            c02953_aFL.az(l - 1L);
        }
    }

    public boolean aA(long l) {
        return System.currentTimeMillis() - this.cyT < l;
    }

    protected boolean bwG() {
        return this.cyQ != null && this.cyR;
    }

    public boolean bwH() {
        return this.cyQ != null && !this.cyR;
    }

    public C02952_aFK bwI() {
        return this.cyQ;
    }

    public C02950_aFI bwJ() {
        return this.cyS;
    }

    public void a(C02950_aFI c02950_aFI) {
        this.cyS = c02950_aFI;
    }

    public Map<Integer, C02952_aFK> bwK() {
        return this.cyO;
    }

    public Map<Integer, C02953_aFL> bwL() {
        return this.cyP;
    }
}

