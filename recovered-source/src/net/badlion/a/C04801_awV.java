/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.io.File;
import java.util.List;
import net.badlion.a.C02367_UJ;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02378_UU;
import net.badlion.a.C02382_UY;
import net.badlion.a.C02525_XI;
import net.badlion.a.C02540_XX;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C04786_awG;
import net.badlion.a.C04788_awI;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C04801_awV {
    private static final Logger LOGGER = LogManager.getLogger(C04801_awV.class);
    public final C04786_awG gO;
    public final C02374_UQ ri;
    public final C02599_Yd qA;
    public final File file;
    public final String format;
    private final int minX;
    private final int maxX;
    private final int minY;
    private final int maxY;
    private final int minZ;
    private final int maxZ;
    private final int clj;
    private final int clk;
    private final int cll;
    private final int clm;
    private int cln;
    private int clo;
    public final int clp;
    private int clq;

    public C04801_awV(C04786_awG c04786_awG, C02374_UQ c02374_UQ, C02599_Yd c02599_Yd, File file, String string, int n, int n2, int n3, int n4, int n5, int n6) {
        this.gO = c04786_awG;
        this.ri = c02374_UQ;
        this.qA = c02599_Yd;
        this.file = file;
        this.format = string;
        this.minX = n;
        this.maxX = n2;
        this.minY = n3;
        this.maxY = n4;
        this.minZ = n5;
        this.maxZ = n6;
        this.clj = this.minX >> 4;
        this.clk = this.maxX >> 4;
        this.cll = this.minZ >> 4;
        this.clm = this.maxZ >> 4;
        this.cln = this.clj;
        this.clo = this.cll;
        this.clp = (this.clk - this.clj + 1) * (this.clm - this.cll + 1);
    }

    public void next() {
        if (!this.hasNext()) {
            return;
        }
        LOGGER.debug("Copying chunk at [{},{}] into {}", (Object)this.cln, (Object)this.clo, (Object)this.file.getName());
        this.a(this.gO, this.qA, this.cln, this.clo, this.minX, this.maxX, this.minY, this.maxY, this.minZ, this.maxZ);
        ++this.clq;
        ++this.cln;
        if (this.cln > this.clk) {
            this.cln = this.clj;
            ++this.clo;
        }
    }

    public boolean isFirst() {
        return this.cln == this.clj && this.clo == this.cll;
    }

    public boolean hasNext() {
        return this.cln <= this.clk && this.clo <= this.clm;
    }

    private void a(C04786_awG c04786_awG, C02599_Yd c02599_Yd, int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        int n9;
        int n10;
        int n11;
        int n12;
        C02525_XI c02525_XI = new C02525_XI();
        C02525_XI c02525_XI2 = new C02525_XI();
        int n13 = n3 < n << 4 ? 0 : n3 & 0xF;
        int n14 = n4 > (n << 4) + 15 ? 15 : n4 & 0xF;
        int n15 = n7 < n2 << 4 ? 0 : n7 & 0xF;
        int n16 = n8 > (n2 << 4) + 15 ? 15 : n8 & 0xF;
        for (n12 = n13; n12 <= n14; ++n12) {
            for (n11 = n15; n11 <= n16; ++n11) {
                for (n10 = n5; n10 <= n6; ++n10) {
                    n9 = n12 | n << 4;
                    int n17 = n11 | n2 << 4;
                    int n18 = n9 - n3;
                    int n19 = n10 - n5;
                    int n20 = n17 - n7;
                    c02525_XI.Q(n9, n10, n17);
                    c02525_XI2.Q(n18, n19, n20);
                    try {
                        C02378_UU c02378_UU;
                        C02541_XY c02541_XY = c02599_Yd.k(c02525_XI);
                        C02540_XX c02540_XX = c02541_XY.alX();
                        boolean bl = c04786_awG.a((C02554_Xl)c02525_XI2, c02541_XY);
                        if (!bl || !c02540_XX.b(c02541_XY) || (c02378_UU = c02599_Yd.l(c02525_XI)) == null) continue;
                        try {
                            C02378_UU c02378_UU2 = C04788_awI.a(c02378_UU, n3, n5, n7);
                            c04786_awG.a((C02554_Xl)c02525_XI2, c02378_UU2);
                        }
                        catch (Exception exception) {
                            LOGGER.error("Error while trying to save tile entity '{}'!", (Object)c02378_UU, (Object)exception);
                            c04786_awG.a((C02554_Xl)c02525_XI2, C05125_db.minecraft.UX().d(C02382_UY.BEDROCK));
                        }
                        continue;
                    }
                    catch (Exception exception) {
                        LOGGER.error("Something went wrong!", (Throwable)exception);
                    }
                }
            }
        }
        n12 = n13 | n << 4;
        n11 = n15 | n2 << 4;
        n10 = n14 | n << 4;
        n9 = n16 | n2 << 4;
        List<C02367_UJ> list = c02599_Yd.e(n12, n5, n11, n10 + 1, n6 + 1, n9 + 1);
        for (C02367_UJ c02367_UJ : list) {
            try {
                C02367_UJ c02367_UJ2 = C04788_awI.a(c02367_UJ, n3, n5, n7);
                c04786_awG.ag(c02367_UJ2);
            }
            catch (Exception exception) {
                LOGGER.error("Error while trying to save entity '{}'!", (Object)c02367_UJ, (Object)exception);
            }
        }
    }
}

