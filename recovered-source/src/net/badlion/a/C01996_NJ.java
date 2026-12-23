/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.Nullable
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import net.badlion.a.C02105_PM;
import net.badlion.a.C02106_PN;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C05125_db;
import net.badlion.a.C05131_dh;
import net.badlion.clientcommon.hooks.C06407_o;
import net.badlion.clientcommon.type.cosmetics.load.AVIFInfo;
import net.badlion.clientcommon.util.C07058_j;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;

public class C01996_NJ {
    private static final Logger LOGGER = LogManager.getLogger(C01996_NJ.class);
    private static final String aCB = "/assets/minecraft/blc/textures/cosmetics/particles/";
    public static final C02474_WK aCC = C05125_db.jd.dY("blc/textures/slideout/emotes/mc-particles.png");
    private static C01996_NJ aCD;
    public final C02106_PN aCE = new C02106_PN(11, 11, GL11.glGetInteger((int)3379));

    @Nullable
    public static C02105_PM dk(String string) {
        return C01996_NJ.QZ().dl(string);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive exception aggregation
     */
    @Nullable
    private C02105_PM dl(String string) {
        C02105_PM c02105_PM = this.aCE.dv(string);
        if (c02105_PM != null) {
            return c02105_PM;
        }
        try {
            Throwable throwable = null;
            try (InputStream inputStream = C01996_NJ.class.getResourceAsStream(aCB + string + C02807_aCY.getExtension());){
                C02105_PM c02105_PM2;
                if (inputStream == null) {
                    if (LOGGER.isDebugEnabled()) {
                        LOGGER.error("Missing particle texture {}", (Object)string);
                    }
                    C02105_PM c02105_PM3 = null;
                    return c02105_PM3;
                }
                if (!C02807_aCY.csC) {
                    C02105_PM c02105_PM4 = this.aCE.b(string, C06407_o.readBufferedImage(inputStream));
                    return c02105_PM4;
                }
                AVIFInfo aVIFInfo = new AVIFInfo();
                ByteBuffer byteBuffer = C07058_j.i(inputStream);
                C05131_dh c05131_dh = C05125_db.getInstance().getWrapper();
                ByteBuffer[] byteBufferArray = c05131_dh.loadResource(byteBuffer, aVIFInfo);
                try {
                    c02105_PM2 = this.aCE.a(string, byteBufferArray[0], aVIFInfo);
                }
                catch (Throwable throwable2) {
                    try {
                        for (ByteBuffer byteBuffer2 : byteBufferArray) {
                            c05131_dh.deleteResource(byteBuffer2);
                        }
                        throw throwable2;
                    }
                    catch (Throwable throwable3) {
                        throwable = throwable3;
                        throw throwable3;
                    }
                }
                for (ByteBuffer byteBuffer3 : byteBufferArray) {
                    c05131_dh.deleteResource(byteBuffer3);
                }
                return c02105_PM2;
            }
        }
        catch (IOException iOException) {
            LOGGER.error("Failed to load particle texture", (Throwable)iOException);
            return null;
        }
    }

    public C02106_PN QY() {
        return this.aCE;
    }

    public static C01996_NJ QZ() {
        if (aCD == null) {
            aCD = new C01996_NJ();
        }
        return aCD;
    }
}

