/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.Reader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02382_UY;
import net.badlion.a.C02460_Vx;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02601_Yf;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.C06569_q;
import net.badlion.clientcommon.util.C06982_bO;
import net.badlion.clientcommon.util.C07022_cB;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C06568_p
extends C02615_Yt {
    private static final Logger LOGGER = LogManager.getLogger(C06568_p.class);
    private static final int bRP = 300000;
    private static final int bRQ = 3;
    private static final String bRR = "blc/skyblock/gemstones.json";
    private static final C02382_UY bRS = C02382_UY.RED_STAINED_GLASS;
    private static final C02382_UY bRT = C02382_UY.RED_STAINED_GLASS_PANE;
    private static boolean initialized = false;
    private final transient N08071_a[] bRU = new N08071_a[23];
    private transient C04083_ait skyblockAddons;
    private transient int adj = 0;

    public C06568_p() {
        super("Gemstone Waypoints", "", true, new C02618_Yw[0]);
        this.setShowInModslist(false);
    }

    public void aYi() {
        InputStream inputStream = C07072_x.getResourceAsStream(bRR);
        if (inputStream != null) {
            try (BufferedReader bufferedReader = C07072_x.j(inputStream);){
                List list = (List)C05125_db.iQ.fromJson((Reader)bufferedReader, (Type)C06982_bO.a(List.class, new Type[]{N08071_a.class}));
                for (int i = 0; i < list.size(); ++i) {
                    this.bRU[i] = (N08071_a)list.get(i);
                }
                initialized = true;
            }
            catch (Exception exception) {
                LOGGER.debug("An error occurred while trying to load the gemstones file!", (Throwable)exception);
            }
        } else {
            LOGGER.debug("Unable to load the gemstones file!");
        }
    }

    private void aYj() {
        Object object;
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        if (c02374_UQ == null) {
            return;
        }
        C02599_Yd c02599_Yd = c02374_UQ.kA();
        if (c02599_Yd == null) {
            return;
        }
        C02601_Yf c02601_Yf = C05125_db.minecraft.Vs();
        C02554_Xl c02554_Xl = c02601_Yf.T((int)c02374_UQ.lO() - 3, (int)c02374_UQ.lP() - 3, (int)c02374_UQ.lQ() - 3);
        C02554_Xl c02554_Xl2 = c02601_Yf.T((int)c02374_UQ.lO() + 3, (int)c02374_UQ.lP() + 3, (int)c02374_UQ.lQ() + 3);
        List<C02554_Xl> list = c02601_Yf.c(c02554_Xl, c02554_Xl2);
        int n = 0;
        for (C02554_Xl object2 : list) {
            object = c02599_Yd.k(object2).a(c02599_Yd, object2).alX().e(object2);
            object = ((String)object).toUpperCase(Locale.ROOT).replace(" ", "_");
            if (!bRS.name().equals(object) && !bRT.name().equals(object)) continue;
            ++n;
        }
        for (int i = 0; i < this.bRU.length; ++i) {
            N08071_a n08071_a = this.bRU[i];
            if (n08071_a == null || !(c02374_UQ.b((C02554_Xl)(object = c02601_Yf.T(n08071_a.x, n08071_a.y, n08071_a.z))) < 10.0)) continue;
            if (n08071_a.aYk() != 0 && n08071_a.aYk() > n || n == 0) {
                n08071_a.ai(System.currentTimeMillis());
            }
            this.bRU[i].gG(n);
        }
    }

    public void KO() {
        if (this.adj++ > 20) {
            this.aYj();
            this.adj = 0;
            for (N08071_a n08071_a : this.bRU) {
                long l = System.currentTimeMillis();
                if (n08071_a.aYl() == 0L || n08071_a.aYl() + 300000L >= l) continue;
                n08071_a.ai(0L);
                n08071_a.gG(0);
            }
        }
    }

    public void render() {
        if (!this.isEnabled() || !initialized) {
            return;
        }
        C02460_Vx c02460_Vx = C05125_db.minecraft.getRenderManager();
        C02797_aCO c02797_aCO = this.skyblockAddons.gemstonesWaypointText;
        C02797_aCO c02797_aCO2 = this.skyblockAddons.gemstonesWaypointBackground;
        for (int i = 0; i < this.bRU.length; ++i) {
            long l = System.currentTimeMillis();
            N08071_a n08071_a = this.bRU[i];
            ArrayList<C07022_cB.N08611_a> arrayList = new ArrayList<C07022_cB.N08611_a>();
            ArrayList<C07022_cB.N08611_a> arrayList2 = new ArrayList<C07022_cB.N08611_a>();
            if (n08071_a.aYl() != 0L && n08071_a.aYl() + 300000L > l) continue;
            String string = "Gemstone " + i;
            arrayList.add(new C07022_cB.N08611_a(string, c02797_aCO));
            string = "READY";
            arrayList2.add(new C07022_cB.N08611_a(string, C02489_WZ.GREEN.getModColor()));
            double d2 = (double)n08071_a.x - c02460_Vx.act();
            double d3 = (double)n08071_a.y - c02460_Vx.acu();
            double d4 = (double)n08071_a.z - c02460_Vx.acv();
            double d5 = Math.sqrt(d2 * d2 + d3 * d3 + d4 * d4);
            double d6 = (double)C05125_db.minecraft.getGameSettings().agr() * 12.0;
            if (d5 > d6) {
                d2 = d2 / d5 * d6;
                d3 = d3 / d5 * d6;
                d4 = d4 / d5 * d6;
                d5 = d6;
            }
            float f2 = ((float)d5 * 0.1f + 1.0f) * 0.0166f;
            C07022_cB.a(arrayList, this.skyblockAddons.dwarvenMinesWaypointsBadlionFont.booleanValue(), this.skyblockAddons.dwarvenMinesWaypointsTextShadow.booleanValue(), d2, d3 + 1.5, d4, f2, c02797_aCO2);
            C07022_cB.a(arrayList2, this.skyblockAddons.dwarvenMinesWaypointsBadlionFont.booleanValue(), this.skyblockAddons.dwarvenMinesWaypointsTextShadow.booleanValue(), d2, d3 + 2.0, d4, f2 / 2.0f, c02797_aCO2);
        }
    }

    @Override
    public void init() {
        this.skyblockAddons = this.getActiveModProfile().getSkyblockAddons();
        initialized = false;
        C05125_db.jp.l(new C06569_q(this));
    }

    @Override
    public boolean isEnabled() {
        C04617_asx c04617_asx = C04617_asx.getCurrentLocation();
        return this.skyblockAddons.isEnabled() && this.skyblockAddons.enableGemstoneWaypoints.isTrue() && c04617_asx != null && c04617_asx.isCrystalHollows();
    }

    @C02744_aBO
    public static class N08071_a {
        private final int x;
        private final int y;
        private final int z;
        private int veinSize = 0;
        private long depletedTime = 0L;

        public N08071_a(int n, int n2, int n3) {
            this.x = n;
            this.y = n2;
            this.z = n3;
        }

        public void gG(int n) {
            this.veinSize = n;
        }

        public int aYk() {
            return this.veinSize;
        }

        public void ai(long l) {
            this.depletedTime = l;
        }

        public long aYl() {
            return this.depletedTime;
        }

        public int getX() {
            return this.x;
        }

        public int getY() {
            return this.y;
        }

        public int getZ() {
            return this.z;
        }
    }
}

