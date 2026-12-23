/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL12
 *  org.lwjgl.opengl.GL30
 */
package net.badlion.a;

import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C02806_aCX;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C03202_aJw;
import net.badlion.a.C03373_aNH;
import net.badlion.a.C03379_aNN;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07058_j;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;
import org.lwjgl.opengl.GL30;

public class C02036_Nx {
    private static final Logger LOGGER = LogManager.getLogger(C02036_Nx.class);
    private int aAT;
    private int ayf = 0;
    boolean initialized = false;
    private final Map<C02806_aCX, C07058_j.N08650_a> aAU = new HashMap<C02806_aCX, C07058_j.N08650_a>();
    private final Map<C02806_aCX, Integer> aAV = new HashMap<C02806_aCX, Integer>();
    private int aAW;
    private int aAX;

    public void copy(int n, int n2, int n3) {
        int n4 = GL11.glGetInteger((int)36006);
        int n5 = GL11.glGetInteger((int)36010);
        GL30.glBindFramebuffer((int)36008, (int)this.aAW);
        GL30.glBindFramebuffer((int)36009, (int)this.aAX);
        for (int i = 0; i < 6; ++i) {
            GL30.glFramebufferTextureLayer((int)36009, (int)36064, (int)this.aAT, (int)i, (int)this.ayf);
            GL30.glFramebufferTexture2D((int)36008, (int)36064, (int)3553, (int)n, (int)i);
            GL30.glBlitFramebuffer((int)0, (int)0, (int)n2, (int)n3, (int)0, (int)0, (int)n2, (int)n3, (int)16384, (int)9728);
            if ((n2 /= 2) == 0 || (n3 /= 2) == 0) break;
        }
        GL30.glBindFramebuffer((int)36008, (int)n5);
        GL30.glBindFramebuffer((int)36009, (int)n4);
    }

    public void initialize() {
        C02807_aCY c02807_aCY = C05125_db.getInstance().eY();
        Map<C02806_aCX, C03379_aNN> map = c02807_aCY.bsE();
        for (Map.Entry<C02806_aCX, C03379_aNN> entry : map.entrySet()) {
            if (entry.getKey().brw().getCategory() != C03373_aNH.NAMETAG_ICONS) continue;
            C03379_aNN c03379_aNN = entry.getValue();
            String string = c02807_aCY.a(c03379_aNN);
            C07058_j.N08650_a n08650_a = C05125_db.jl.mh(string);
            this.aAU.put(entry.getKey(), n08650_a);
        }
        int n = this.aAU.size();
        this.aAT = GL11.glGenTextures();
        GL11.glBindTexture((int)35866, (int)this.aAT);
        GL11.glTexParameteri((int)35866, (int)10241, (int)9984);
        GL11.glTexParameteri((int)35866, (int)10240, (int)9728);
        GL11.glTexParameteri((int)35866, (int)33085, (int)5);
        int n2 = 256;
        for (int i = 0; i < 6; ++i) {
            GL12.glTexImage3D((int)35866, (int)i, (int)32856, (int)n2, (int)n2, (int)n, (int)0, (int)6408, (int)5121, (ByteBuffer)C03202_aJw.e(0L, n2 * n2 * n * 4));
            n2 /= 2;
        }
        GL11.glBindTexture((int)35866, (int)0);
        this.aAW = GL30.glGenFramebuffers();
        this.aAX = GL30.glGenFramebuffers();
    }

    public int I(C02804_aCV c02804_aCV) {
        C02806_aCX c02806_aCX;
        Integer n;
        if (!this.initialized) {
            this.initialize();
            this.initialized = true;
        }
        if ((n = this.aAV.get(c02806_aCX = c02804_aCV.brL())) == null) {
            if (!C05125_db.getInstance().eY().Q(c02804_aCV)) {
                LOGGER.debug("Texture index = -1 because bindCosmetic = false");
                return -1;
            }
            C02807_aCY c02807_aCY = C05125_db.getInstance().eY();
            C03379_aNN c03379_aNN = c02807_aCY.a(c02806_aCX);
            String string = c02807_aCY.a(c03379_aNN);
            LOGGER.debug("Caching texture id for {}", (Object)string);
            int n2 = C05125_db.jl.mc(string);
            C07058_j.N08650_a n08650_a = this.aAU.get(c02806_aCX);
            if (n08650_a == null) {
                n08650_a = C05125_db.jl.mh(string);
                if (n08650_a != null) {
                    this.aAU.put(c02806_aCX, n08650_a);
                } else {
                    LOGGER.debug("Texture index = -1 because imageSize = null");
                    return -1;
                }
            }
            if (n2 == -1) {
                LOGGER.error("getTextureId returned -1 for {}, but got {}/{} dimensions", (Object)string, (Object)n08650_a.getWidth(), (Object)n08650_a.getHeight());
                return -1;
            }
            LOGGER.debug("Caching texture {}/{} {}/{}", (Object)string, (Object)n2, (Object)n08650_a.getWidth(), (Object)n08650_a.getHeight());
            this.copy(n2, n08650_a.getWidth(), n08650_a.getHeight());
            int n3 = this.ayf++;
            this.aAV.put(c02806_aCX, n3);
            return n3;
        }
        return n;
    }

    public int Qs() {
        return this.aAT;
    }

    public C07058_j.N08650_a J(C02804_aCV c02804_aCV) {
        return this.aAU.get(c02804_aCV.brL());
    }
}

