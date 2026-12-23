/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.Nullable
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.nio.Buffer;
import java.nio.IntBuffer;
import java.nio.file.FileSystems;
import java.nio.file.StandardWatchEventKinds;
import java.nio.file.WatchKey;
import java.nio.file.WatchService;
import java.util.HashMap;
import java.util.Map;
import javax.imageio.ImageIO;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02524_XH;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.render.C06665_aq;
import net.badlion.clientcommon.util.C06910_W;
import net.badlion.clientcommon.util.C07058_j;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public class C01449_Ct {
    private static final Logger LOGGER = LogManager.getLogger(C01449_Ct.class);
    private final File aaP = this.CW();
    private final Map<String, N02207_a> aaQ = new HashMap<String, N02207_a>();
    public static WatchKey aaR;
    private final C06665_aq crosshair;

    public C01449_Ct(C06665_aq c06665_aq) {
        this.crosshair = c06665_aq;
    }

    public void CV() {
        File[] fileArray;
        if (this.aaP == null) {
            return;
        }
        try {
            if (aaR == null) {
                fileArray = FileSystems.getDefault().newWatchService();
                aaR = this.aaP.toPath().register((WatchService)fileArray, StandardWatchEventKinds.ENTRY_CREATE, StandardWatchEventKinds.ENTRY_DELETE, StandardWatchEventKinds.ENTRY_MODIFY, StandardWatchEventKinds.OVERFLOW);
            }
        }
        catch (Throwable throwable) {
            LOGGER.error("Failed to setup crosshair folder watch", throwable);
        }
        fileArray = this.aaP.listFiles();
        if (fileArray == null) {
            return;
        }
        this.a(fileArray);
    }

    public void a(File[] fileArray) {
        IntBuffer intBuffer = BufferUtils.createIntBuffer((int)((int)Math.pow(64.0, 2.0)));
        for (File file : fileArray) {
            if (file.isDirectory() || !file.getName().endsWith(".png")) continue;
            try {
                BufferedImage bufferedImage = ImageIO.read(file);
                int n = bufferedImage.getWidth() * bufferedImage.getHeight();
                int n2 = (int)Math.pow(16.0, 2.0);
                int n3 = (int)Math.pow(64.0, 2.0);
                if (bufferedImage.getWidth() != bufferedImage.getHeight() || n < n2 || n > n3 || !C02524_XH.isPowerOfTwo(bufferedImage.getWidth())) continue;
                int[] nArray = new int[n];
                bufferedImage.getRGB(0, 0, bufferedImage.getWidth(), bufferedImage.getHeight(), nArray, 0, bufferedImage.getWidth());
                nArray = this.d(nArray);
                intBuffer.clear();
                intBuffer.put(nArray, 0, n);
                intBuffer.position(0);
                intBuffer.limit(n);
                GL11.glPixelStorei((int)3317, (int)4);
                GL11.glPixelStorei((int)3316, (int)0);
                GL11.glPixelStorei((int)3315, (int)0);
                GL11.glPixelStorei((int)3314, (int)0);
                int n4 = GL11.glGenTextures();
                C05125_db.iW.cw(n4);
                GL11.glTexParameteri((int)3553, (int)10241, (int)9728);
                GL11.glTexParameteri((int)3553, (int)10240, (int)9728);
                GL11.glTexImage2D((int)3553, (int)0, (int)32856, (int)bufferedImage.getWidth(), (int)bufferedImage.getHeight(), (int)0, (int)6408, (int)33639, (IntBuffer)intBuffer);
                C05125_db.iW.cw(0);
                N02207_a n02207_a = new N02207_a(n4, bufferedImage.getWidth(), bufferedImage.getHeight(), "crosshair-canvas-" + file.getName(), nArray, file);
                this.aaQ.put("crosshair-canvas-" + file.getName(), n02207_a);
                C05125_db.jl.a(n02207_a.key, n02207_a.aaT);
            }
            catch (Throwable throwable) {
                LOGGER.error("Failed to read file to bufferedimage", throwable);
            }
        }
        LOGGER.info("Loaded {} crosshairs", (Object)this.aaQ.size());
    }

    public void a(int[] nArray, int n, int n2, N02207_a n02207_a) {
        IntBuffer intBuffer = BufferUtils.createIntBuffer((int)(n * n2));
        intBuffer.put(nArray);
        intBuffer.position(0);
        C05125_db.iW.cw(n02207_a.Da());
        GL11.glPixelStorei((int)3317, (int)4);
        GL11.glPixelStorei((int)3316, (int)0);
        GL11.glPixelStorei((int)3315, (int)0);
        GL11.glPixelStorei((int)3314, (int)0);
        if (n02207_a.getWidth() == n && n02207_a.getHeight() == n2) {
            GL11.glTexSubImage2D((int)3553, (int)0, (int)0, (int)0, (int)n, (int)n2, (int)6408, (int)5121, (IntBuffer)intBuffer);
        } else {
            GL11.glTexImage2D((int)3553, (int)0, (int)32856, (int)n, (int)n2, (int)0, (int)6408, (int)5121, (IntBuffer)intBuffer);
        }
        C05125_db.iW.cw(0);
        BufferedImage bufferedImage = new BufferedImage(n, n2, 2);
        bufferedImage.setRGB(0, 0, n, n2, this.c(nArray), 0, n);
        try (FileOutputStream fileOutputStream = new FileOutputStream(n02207_a.getFile());){
            ImageIO.write((RenderedImage)bufferedImage, "png", fileOutputStream);
        }
        catch (Throwable throwable) {
            LOGGER.error("Failed to update crosshair.", throwable);
        }
        this.aaQ.remove(n02207_a.getKey());
        this.aaQ.put(n02207_a.getKey(), new N02207_a(n02207_a.Da(), n, n2, n02207_a.getKey(), nArray, n02207_a.getFile()));
    }

    public N02207_a c(int[] nArray, int n, int n2) {
        Object object;
        if (this.aaP == null) {
            throw new Throwable(C01883_LC.b("Cross hair folder not available.", new Object[0]));
        }
        File[] fileArray = this.aaP.listFiles();
        int n3 = 5 + (fileArray == null ? 0 : fileArray.length);
        File file = null;
        for (int i = 0; i < n3 && (file = new File(this.aaP, "crosshair" + i + ".png")).exists(); ++i) {
        }
        if (file == null) {
            throw new Throwable(C01883_LC.b("Could not find a file for saving.", new Object[0]));
        }
        BufferedImage bufferedImage = new BufferedImage(n, n2, 2);
        bufferedImage.setRGB(0, 0, n, n2, this.c(nArray), 0, n);
        try {
            object = new FileOutputStream(file);
            Throwable throwable = null;
            try {
                ImageIO.write((RenderedImage)bufferedImage, "png", (OutputStream)object);
            }
            catch (Throwable throwable2) {
                throwable = throwable2;
                throw throwable2;
            }
            finally {
                if (object != null) {
                    if (throwable != null) {
                        try {
                            ((FileOutputStream)object).close();
                        }
                        catch (Throwable throwable3) {
                            throwable.addSuppressed(throwable3);
                        }
                    } else {
                        ((FileOutputStream)object).close();
                    }
                }
            }
        }
        catch (Throwable throwable) {
            LOGGER.error("Failed to save crosshair.", throwable);
            throw new Throwable(C01883_LC.b("Failed to save crosshair.", new Object[0]));
        }
        object = BufferUtils.createIntBuffer((int)(n * n2));
        ((IntBuffer)object).put(nArray, 0, nArray.length);
        ((Buffer)object).position(0);
        GL11.glPixelStorei((int)3317, (int)4);
        GL11.glPixelStorei((int)3316, (int)0);
        GL11.glPixelStorei((int)3315, (int)0);
        GL11.glPixelStorei((int)3314, (int)0);
        int n4 = GL11.glGenTextures();
        C05125_db.iW.cw(n4);
        GL11.glTexParameteri((int)3553, (int)10241, (int)9728);
        GL11.glTexParameteri((int)3553, (int)10240, (int)9728);
        GL11.glTexImage2D((int)3553, (int)0, (int)32856, (int)n, (int)n2, (int)0, (int)6408, (int)5121, (IntBuffer)object);
        C05125_db.iW.cw(0);
        N02207_a n02207_a = new N02207_a(n4, bufferedImage.getWidth(), bufferedImage.getHeight(), "crosshair-canvas-" + file.getName(), nArray, file);
        this.aaQ.put("crosshair-canvas-" + file.getName(), n02207_a);
        C05125_db.jl.a(n02207_a.key, n02207_a.aaT);
        return n02207_a;
    }

    private File CW() {
        File file = C05125_db.getInstance().getModProfileManager().aop();
        if (!file.exists()) {
            LOGGER.info("Mod profile folder doesn't exist");
            return null;
        }
        File file2 = new File(file, "crosshairs");
        if (!file2.exists() && !file2.mkdirs()) {
            LOGGER.error("Failed to make crosshair directory");
            return null;
        }
        return file2;
    }

    public boolean CX() {
        if (aaR == null) {
            return false;
        }
        if (aaR.pollEvents().isEmpty()) {
            return false;
        }
        LOGGER.info("Crosshairs folder has changed");
        String string = this.crosshair.bel();
        this.crosshair.bed();
        for (N02207_a n02207_a : this.aaQ.values()) {
            C05125_db.jl.mg(n02207_a.getKey());
        }
        this.aaQ.clear();
        this.CV();
        N02207_a n02207_a = this.aaQ.get(string);
        if (n02207_a != null) {
            LOGGER.info("Old crosshair still exists");
            this.crosshair.d(n02207_a);
        }
        return true;
    }

    public void a(@Nullable N02207_a n02207_a) {
        if (n02207_a == null) {
            LOGGER.error("Crosshair Context is null!");
            return;
        }
        if (!n02207_a.getFile().delete()) {
            LOGGER.info("Failed to delete crosshair.");
        }
        C05125_db.jl.mg(n02207_a.getKey());
        this.aaQ.remove(n02207_a.getKey());
    }

    private int[] c(int[] nArray) {
        int[] nArray2 = new int[nArray.length];
        int n = nArray.length;
        for (int i = 0; i < n; ++i) {
            nArray2[i] = C06910_W.il(nArray[i]);
        }
        return nArray2;
    }

    private int[] d(int[] nArray) {
        int[] nArray2 = new int[nArray.length];
        int n = nArray.length;
        for (int i = 0; i < n; ++i) {
            nArray2[i] = C06910_W.ik(nArray[i]);
        }
        return nArray2;
    }

    public File CY() {
        return this.aaP;
    }

    public Map<String, N02207_a> CZ() {
        return this.aaQ;
    }

    public static class N02207_a {
        private final int aaS;
        private final C07058_j.N08653_d aaT;
        private final String key;
        private final int[] aaU;
        private final int width;
        private final int height;
        private final File file;

        public N02207_a(int n, int n2, int n3, String string, int[] nArray, File file) {
            this.aaS = n;
            this.aaT = new C07058_j.N08653_d(n, new C07058_j.N08650_a(n2, n3));
            this.key = string;
            this.aaU = nArray;
            this.width = n2;
            this.height = n3;
            this.file = file;
        }

        public int Da() {
            return this.aaS;
        }

        public String getKey() {
            return this.key;
        }

        public int[] Db() {
            return this.aaU;
        }

        public int getWidth() {
            return this.width;
        }

        public int getHeight() {
            return this.height;
        }

        public File getFile() {
            return this.file;
        }
    }
}

