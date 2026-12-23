/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.io.InputStream;
import java.util.List;
import net.badlion.a.C02436_VZ;
import net.badlion.a.C02470_WG;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02475_WL;
import net.badlion.a.C02496_Wg;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C02766_aBk;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C05125_db;
import net.badlion.a.C06241_ye;
import net.badlion.a.C06247_yk;
import net.badlion.clientcommon.util.C06908_U;
import net.badlion.clientcommon.util.C06920_aF;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C02765_aBj {
    private static final C02797_aCO crp = C02797_aCO.afV;
    private static final C02797_aCO crq = new C02797_aCO(-7303024);
    private static final Logger LOGGER = LogManager.getLogger(C02765_aBj.class);
    private static final int crr = 6;
    private N03683_c crs;
    private int width = 1920;
    private int height = 1080;
    private int time;

    public void init() {
        C02749_aBT c02749_aBT = C05125_db.getInstance().fr();
        boolean bl = true;
        for (C02475_WL c02475_WL : C05125_db.minecraft.Va().acD()) {
            if (c02475_WL.aiB()) continue;
            String string = "textures/gui/title/background/panorama_0.png";
            try {
                InputStream inputStream = c02475_WL.s(C05125_db.jd.dY(string));
                Throwable throwable = null;
                try {
                    if (inputStream == null) continue;
                    bl = false;
                    break;
                }
                catch (Throwable throwable2) {
                    throwable = throwable2;
                    throw throwable2;
                }
                finally {
                    if (inputStream == null) continue;
                    if (throwable != null) {
                        try {
                            inputStream.close();
                        }
                        catch (Throwable throwable3) {
                            throwable.addSuppressed(throwable3);
                        }
                        continue;
                    }
                    inputStream.close();
                }
            }
            catch (Exception exception) {}
        }
        String string = bl ? "blc/textures/gui/title/background/" : (c02749_aBT.is1_18AndUp() ? "blc/textures/gui/title/background/1.18/" : (c02749_aBT.is1_17AndUp() ? "blc/textures/gui/title/background/1.17/" : (c02749_aBT.is1_16AndUp() ? "blc/textures/gui/title/background/1.16/" : (c02749_aBT.is1_15AndUp() ? "blc/textures/gui/title/background/1.15/" : "textures/gui/title/background/"))));
        C02474_WK[] c02474_WKArray = new C02474_WK[6];
        for (int i = 0; i < 6; ++i) {
            c02474_WKArray[i] = C05125_db.jd.dY(string + "panorama_" + i + ".png");
        }
        this.crs = new N03682_b(c02474_WKArray);
        if (C06247_yk.future != null) {
            C06247_yk.future.a(new C02766_aBk(this));
        }
    }

    public void bM(int n, int n2) {
        this.width = n;
        this.height = n2;
    }

    public void bpO() {
        ++this.time;
    }

    public void h(int n, int n2, float f2) {
        int n3 = this.width;
        int n4 = this.height;
        C02496_Wg c02496_Wg = C05125_db.ja;
        C02436_VZ c02436_VZ = C05125_db.iW;
        C06920_aF.matrixMode(5889);
        C06920_aF.glPushMatrix();
        C06920_aF.identity();
        C06920_aF.glPerspective(80.0f, (float)n3 / (float)n4, 0.05f, 10.0f);
        C06920_aF.updateProjectionMatrix();
        C06920_aF.matrixMode(5888);
        C06920_aF.glPushMatrix();
        C06920_aF.identity();
        C06920_aF.glRotatef(180.0f, 1.0f, 0.0f, 0.0f);
        c02436_VZ.aea();
        c02436_VZ.adT();
        c02436_VZ.aek();
        c02436_VZ.dM(false);
        c02436_VZ.n(770, 771, 1, 0);
        c02436_VZ.b(true, true, true, false);
        N03683_c n03683_c = this.crs;
        float f3 = this.time;
        C06920_aF.glRotatef((float)Math.sin((f3 + f2) / 400.0f) * 25.0f, 1.0f, 0.0f, 0.0f);
        C06920_aF.glRotatef(-(f3 + f2) * 0.1f, 0.0f, 1.0f, 0.0f);
        C02797_aCO c02797_aCO = C05125_db.eX() ? crq : crp;
        C06908_U c06908_U = c02797_aCO.Ay();
        for (int i = 0; i < 6; ++i) {
            if (i != 0) {
                C06920_aF.glPushMatrix();
            }
            n03683_c.hF(i);
            n03683_c.hG(i);
            c02496_Wg.a(7, C02496_Wg.N03373_a.POSITION_TEX_COLOR);
            c02496_Wg.A(-1.0, -1.0, 1.0).b(0.0, 0.0).p(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha()).endVertex();
            c02496_Wg.A(1.0, -1.0, 1.0).b(1.0, 0.0).p(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha()).endVertex();
            c02496_Wg.A(1.0, 1.0, 1.0).b(1.0, 1.0).p(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha()).endVertex();
            c02496_Wg.A(-1.0, 1.0, 1.0).b(0.0, 1.0).p(c06908_U.getRed(), c06908_U.getGreen(), c06908_U.getBlue(), c06908_U.getAlpha()).endVertex();
            c02496_Wg.RI();
            if (i == 0) continue;
            C06920_aF.glPopMatrix();
        }
        float f4 = n03683_c.hH(0);
        if (f4 > 0.0f) {
            if (C02470_WG.aif()) {
                C05125_db.js.a(f4, 0, 0, n3, n4);
            } else {
                C05125_db.js.an(f4);
            }
        }
        C06920_aF.glPopMatrix();
        C06920_aF.matrixMode(5889);
        C06920_aF.glPopMatrix();
        C05125_db.iW.aeR();
        C06920_aF.matrixMode(5888);
        c02436_VZ.dM(true);
        c02436_VZ.aej();
        c02436_VZ.adZ();
        c02436_VZ.b(true, true, true, true);
    }

    static /* synthetic */ Logger access$000() {
        return LOGGER;
    }

    static /* synthetic */ N03683_c a(C02765_aBj c02765_aBj, N03683_c n03683_c) {
        c02765_aBj.crs = n03683_c;
        return c02765_aBj.crs;
    }

    private static final class N03681_a
    implements N03683_c {
        private final List<C06241_ye> crv;

        N03681_a(List<C06241_ye> list) {
            this.crv = list;
        }

        @Override
        public void hF(int n) {
            switch (this.crv.get(n).kJ()) {
                case WEST: {
                    C06920_aF.glRotatef(90.0f, 0.0f, 1.0f, 0.0f);
                    break;
                }
                case NORTH: {
                    C06920_aF.glRotatef(180.0f, 0.0f, 1.0f, 0.0f);
                    break;
                }
                case EAST: {
                    C06920_aF.glRotatef(270.0f, 0.0f, 1.0f, 0.0f);
                    break;
                }
                case UP: {
                    C06920_aF.glRotatef(90.0f, 1.0f, 0.0f, 0.0f);
                    break;
                }
                case DOWN: {
                    C06920_aF.glRotatef(270.0f, 1.0f, 0.0f, 0.0f);
                }
            }
        }

        @Override
        public void hG(int n) {
            C06241_ye c06241_ye = this.crv.get(n);
            if (!c06241_ye.yO()) {
                c06241_ye.aC(true);
                c06241_ye.init();
            }
            C05125_db.jl.c(c06241_ye.getTextureKey());
        }

        @Override
        public float hH(int n) {
            return this.crv.get(0).yS();
        }
    }

    private static final class N03682_b
    implements N03683_c {
        private final C02474_WK[] crw;

        N03682_b(C02474_WK[] c02474_WKArray) {
            this.crw = c02474_WKArray;
        }

        @Override
        public void hF(int n) {
            switch (n) {
                case 1: {
                    C06920_aF.glRotatef(90.0f, 0.0f, 1.0f, 0.0f);
                    break;
                }
                case 2: {
                    C06920_aF.glRotatef(180.0f, 0.0f, 1.0f, 0.0f);
                    break;
                }
                case 3: {
                    C06920_aF.glRotatef(-90.0f, 0.0f, 1.0f, 0.0f);
                    break;
                }
                case 4: {
                    C06920_aF.glRotatef(90.0f, 1.0f, 0.0f, 0.0f);
                    break;
                }
                case 5: {
                    C06920_aF.glRotatef(-90.0f, 1.0f, 0.0f, 0.0f);
                }
            }
        }

        @Override
        public void hG(int n) {
            C05125_db.minecraft.UN().q(this.crw[n]);
        }

        @Override
        public float hH(int n) {
            return 3.0f;
        }
    }

    private static interface N03683_c {
        public void hF(int var1);

        public void hG(int var1);

        public float hH(int var1);
    }
}

