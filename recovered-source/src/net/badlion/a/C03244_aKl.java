/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL15
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.imageio.ImageIO;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02380_UW;
import net.badlion.a.C02381_UX;
import net.badlion.a.C02433_VW;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.hooks.C06398_f;
import net.badlion.clientcommon.util.C06943_ac;
import net.badlion.clientcommon.util.C06947_ag;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;

public class C03244_aKl {
    private static final Logger LOGGER = LogManager.getLogger(C03244_aKl.class);
    private static final DateFormat Hf = new SimpleDateFormat("yyyy-MM-dd_HH.mm.ss");

    public static void bDR() {
        LOGGER.info("Taking async screenshot");
        C03244_aKl.g(bufferedImage -> C03244_aKl.u(bufferedImage).f(file -> C05125_db.minecraft.q(() -> {
            LOGGER.info("Sending chat message for screenshot");
            C05125_db.minecraft.UU().afu().j(C03244_aKl.A(file));
        })));
    }

    private static File z(File file) {
        String string = Hf.format(new Date());
        int n = 1;
        File file2;
        while ((file2 = new File(file, string + (n == 1 ? "" : "_" + n) + ".png")).exists()) {
            ++n;
        }
        return file2;
    }

    private static C06947_ag<File> u(BufferedImage bufferedImage) {
        return C05125_db.jp.b(() -> {
            try {
                LOGGER.info("Writing screenshot to file.");
                File file = new File(C05125_db.minecraft.UF(), "screenshots");
                file.mkdir();
                File file2 = C03244_aKl.z(file);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                ImageIO.write((RenderedImage)bufferedImage, "png", byteArrayOutputStream);
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                byte[] byArray = byteArrayOutputStream.toByteArray();
                messageDigest.update(byArray);
                byte[] byArray2 = messageDigest.digest();
                try {
                    C05125_db.getInstance().getWrapper().submitHash(file2.toString(), C03244_aKl.getHexString(byArray2));
                }
                catch (UnsatisfiedLinkError unsatisfiedLinkError) {
                    LOGGER.error("Failed to submit hash", (Throwable)unsatisfiedLinkError);
                }
                try (FileOutputStream fileOutputStream = new FileOutputStream(file2);){
                    fileOutputStream.write(byArray);
                }
                return file2;
            }
            catch (Throwable throwable) {
                LOGGER.warn("Couldn't save screenshot", throwable);
                C05125_db.minecraft.q(() -> C05125_db.minecraft.UU().afu().j(C05125_db.jd.e("screenshot.failure", throwable.getMessage())));
                return null;
            }
        });
    }

    private static C02555_Xm A(File file) {
        C02555_Xm c02555_Xm = C05125_db.jd.dU(C01883_LC.b("[OPEN]", new Object[0]));
        c02555_Xm.b(C02380_UW.N03246_a.OPEN_FILE, file.getAbsolutePath());
        c02555_Xm.b(C02381_UX.N03248_a.SHOW_TEXT, C05125_db.jd.dU((Object)((Object)C02489_WZ.YELLOW) + C01883_LC.b("Open your screenshot.", new Object[0])));
        c02555_Xm.c(c02555_Xm.ajx().dK(C02489_WZ.YELLOW.getColor()).et(true));
        C02555_Xm c02555_Xm2 = C05125_db.jd.dU(C01883_LC.b("[DELETE]", new Object[0]));
        c02555_Xm2.b(C02380_UW.N03246_a.RUN_COMMAND, "/deletescreenshot " + file.getName());
        c02555_Xm2.b(C02381_UX.N03248_a.SHOW_TEXT, C05125_db.jd.dU((Object)((Object)C02489_WZ.RED) + C01883_LC.b("Delete your image, permanently.", new Object[0])));
        c02555_Xm2.c(c02555_Xm2.ajx().dK(C02489_WZ.RED.getColor()).et(true));
        C02555_Xm c02555_Xm3 = C05125_db.jd.dU(C01883_LC.b("[UPLOAD]", new Object[0]));
        c02555_Xm3.b(C02380_UW.N03246_a.RUN_COMMAND, "/uploadscreenshot " + file.getName());
        c02555_Xm3.b(C02381_UX.N03248_a.SHOW_TEXT, C05125_db.jd.dU((Object)((Object)C02489_WZ.GREEN) + C01883_LC.b("Upload your screenshot online.", new Object[0])));
        c02555_Xm3.c(c02555_Xm3.ajx().dK(C02489_WZ.GREEN.getColor()).et(true));
        C02555_Xm c02555_Xm4 = C05125_db.jd.dU(C01883_LC.b("[TWEET]", new Object[0]));
        c02555_Xm4.b(C02380_UW.N03246_a.RUN_COMMAND, "/tweetscreenshot " + file.getName());
        c02555_Xm4.b(C02381_UX.N03248_a.SHOW_TEXT, C05125_db.jd.dU((Object)((Object)C02489_WZ.AQUA) + C01883_LC.b("Tweet your screenshot via Twitter.", new Object[0])));
        c02555_Xm4.c(c02555_Xm4.ajx().dK(C02489_WZ.AQUA.getColor()).et(true));
        C02555_Xm c02555_Xm5 = C05125_db.jd.dU(C01883_LC.b("[COPY]", new Object[0]));
        c02555_Xm5.b(C02380_UW.N03246_a.RUN_COMMAND, "/copyscreenshot " + file.getName());
        c02555_Xm5.b(C02381_UX.N03248_a.SHOW_TEXT, C05125_db.jd.dU((Object)((Object)C02489_WZ.GOLD) + C01883_LC.b("Copy to your screenshot to your clipboard.", new Object[0])));
        c02555_Xm5.c(c02555_Xm5.ajx().dK(C02489_WZ.GOLD.getColor()).et(true));
        return C05125_db.jd.dU(C01883_LC.b("BLC Screenshot", new Object[0])).eG(" ").s(c02555_Xm).eG(" ").s(c02555_Xm5).eG(" ").s(c02555_Xm3).eG(" ").s(c02555_Xm4).eG(" ").s(c02555_Xm2);
    }

    private static String getHexString(byte[] byArray) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < byArray.length; ++i) {
            stringBuilder.append(Integer.toString((byArray[i] & 0xFF) + 256, 16).substring(1));
        }
        return stringBuilder.toString();
    }

    private static void g(C06943_ac<BufferedImage> c06943_ac) {
        int n;
        int n2 = C05125_db.minecraft.UI();
        int n3 = C05125_db.minecraft.UJ();
        long l = (long)(n2 * n3) * 4L;
        int n4 = GL15.glGenBuffers();
        GL15.glBindBuffer((int)35051, (int)n4);
        GL15.glBufferData((int)35051, (long)l, (int)35041);
        C02433_VW c02433_VW = C05125_db.minecraft.Vw();
        if (c02433_VW.getId() == -1 || c02433_VW.getId() == 0) {
            GL11.glReadPixels((int)0, (int)0, (int)n2, (int)n3, (int)32993, (int)33639, (long)0L);
        } else {
            n = c02433_VW.adP();
            C05125_db.iW.cw(n);
            GL11.glGetTexImage((int)3553, (int)0, (int)32993, (int)33639, (long)0L);
        }
        GL15.glBindBuffer((int)35051, (int)0);
        n = C06398_f.Se;
        N04273_a n04273_a = new N04273_a(n, n4, c06943_ac, n2, n3);
        C05125_db.jp.b(C03244_aKl.a(n04273_a), 0L);
    }

    private static Runnable a(N04273_a n04273_a) {
        return () -> {
            if (C06398_f.Se - n04273_a.cKs < 3) {
                C05125_db.jp.b(C03244_aKl.a(n04273_a), 0L);
                return;
            }
            long l = (long)(n04273_a.width * n04273_a.height) * 4L;
            GL15.glBindBuffer((int)35051, (int)n04273_a.awp);
            ByteBuffer byteBuffer = GL15.glMapBuffer((int)35051, (int)35000, (long)l, null);
            GL15.glBindBuffer((int)35051, (int)0);
            C05125_db.jp.l(() -> {
                int[] nArray = new int[byteBuffer.capacity() / 4];
                byteBuffer.asIntBuffer().get(nArray);
                int[] nArray2 = new int[nArray.length];
                int n = n04273_a.height;
                int n2 = n04273_a.width;
                for (int i = 0; i < n; ++i) {
                    int n3 = n - i - 1;
                    System.arraycopy(nArray, n3 * n2, nArray2, i * n2, n2);
                }
                C05125_db.minecraft.q(() -> {
                    GL15.glBindBuffer((int)35051, (int)n04273_a.awp);
                    GL15.glUnmapBuffer((int)35051);
                    GL15.glBindBuffer((int)35051, (int)0);
                    GL15.glDeleteBuffers((int)n04273_a.awp);
                });
                BufferedImage bufferedImage = new BufferedImage(n04273_a.width, n04273_a.height, 1);
                bufferedImage.setRGB(0, 0, n04273_a.width, n04273_a.height, nArray2, 0, n04273_a.width);
                n04273_a.cKt.accept(bufferedImage);
            });
        };
    }

    private static class N04273_a {
        int cKs;
        int awp;
        C06943_ac<BufferedImage> cKt;
        int width;
        int height;

        public N04273_a(int n, int n2, C06943_ac<BufferedImage> c06943_ac, int n3, int n4) {
            this.cKs = n;
            this.awp = n2;
            this.cKt = c06943_ac;
            this.width = n3;
            this.height = n4;
        }
    }
}

