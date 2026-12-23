/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.io.FileUtils
 *  org.apache.commons.lang3.SystemUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL30
 */
package net.badlion.a;

import java.io.File;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.WritableByteChannel;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import net.badlion.a.C02016_Nd;
import net.badlion.a.C02470_WG;
import net.badlion.a.C03251_aKs;
import net.badlion.a.C04067_aid;
import net.badlion.a.C05125_db;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.SystemUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;

public class C04068_aie {
    private static final Logger LOGGER = LogManager.getLogger(C04068_aie.class);
    public static final String bgx = "C:\\ffmpeg\\bin\\ffmpeg.exe";
    private String bgy;
    private Process bgz;
    private WritableByteChannel bgA;
    private ByteBuffer buffer;
    private boolean bgB;
    private int width;
    private int height;
    private int alz;
    private int alA;
    private C02016_Nd lC;
    private int bgC = -1;
    private boolean bgD;
    private C03251_aKs bgE;
    private boolean bgF;
    private boolean bgG = true;

    public boolean isRecording() {
        return this.bgB;
    }

    public int aBX() {
        return this.alz;
    }

    public int aBY() {
        return this.alA;
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }

    public String aBZ() {
        if (this.bgy != null) {
            return this.bgy;
        }
        this.bgy = this.aCa();
        return this.bgy;
    }

    public String aCa() {
        String[] stringArray;
        Object object;
        String string;
        String string2 = C05125_db.getInstance().getWrapper().getBadlionPath();
        String string3 = string = SystemUtils.IS_OS_WINDOWS ? "ffmpeg.exe" : "ffmpeg";
        if (string2 != null && ((File)(object = new File(string2, string))).exists()) {
            LOGGER.info("Found ffmpeg in --badlionPath!");
            return ((File)object).getAbsolutePath();
        }
        object = System.getProperty("java.library.path");
        for (String string4 : stringArray = ((String)object).split(";")) {
            File file = new File(string4).getParentFile();
            if (file == null || !(file = new File(file, string)).exists()) continue;
            LOGGER.info("Found ffmpeg in one of the library path directories!");
            return file.getAbsolutePath();
        }
        LOGGER.info("ffmpeg was not found!");
        return null;
    }

    public File aCb() {
        return new File(C05125_db.getInstance().getWrapper().getActiveModProfile().getReplay().azH());
    }

    public String gm(String string) {
        Files.createDirectories(this.aCb().toPath(), new FileAttribute[0]);
        Collection collection = FileUtils.listFiles((File)this.aCb(), (String[])new String[]{"mp4", "mkv", "mov"}, (boolean)false);
        int n = 0;
        boolean bl = false;
        for (File file : collection) {
            String[] stringArray = file.getName().split("\\.");
            String string2 = stringArray[stringArray.length - 1];
            String string3 = string + "." + string2;
            if (!file.getName().equals(string3)) continue;
            bl = true;
            while (file.exists()) {
                file = new File(this.aCb(), string + "_" + ++n + "." + string2);
            }
            break block0;
        }
        if (!bl) {
            return string;
        }
        return string + "_" + n;
    }

    public void b(C04067_aid c04067_aid) {
        if (this.bgB) {
            return;
        }
        this.bgF = C02470_WG.aid();
        if (this.bgF && C05125_db.iV.isPresent()) {
            C05125_db.iV.get().Wa();
        }
        this.bgD = !C05125_db.minecraft.Vw().isEnabled() || C02470_WG.aif();
        this.bgE = new C03251_aKs();
        try {
            this.width = c04067_aid.width;
            this.height = c04067_aid.height;
            this.alz = C05125_db.minecraft.UI();
            this.alA = C05125_db.minecraft.UJ();
            C05125_db.getInstance().fC().ayo();
            LOGGER.info("Started recording " + c04067_aid.bgw + "!");
            ArrayList<String> arrayList = new ArrayList<String>();
            String[] stringArray = c04067_aid.getArgs();
            arrayList.add(this.aBZ());
            if (c04067_aid.customCommand.length() == 0) {
                arrayList.addAll(Arrays.asList(stringArray));
            } else {
                arrayList.addAll(Arrays.asList(c04067_aid.customCommand.split(" ")));
            }
            ProcessBuilder processBuilder = new ProcessBuilder(arrayList);
            File file = this.aCb();
            file.mkdirs();
            processBuilder.directory(file);
            processBuilder.redirectErrorStream(true);
            processBuilder.redirectOutput(new File(file, c04067_aid.bgw + ".log"));
            StringBuilder stringBuilder = new StringBuilder();
            for (String string : arrayList) {
                stringBuilder.append(string).append(" ");
            }
            LOGGER.info("Video recording command line: " + stringBuilder);
            this.bgz = processBuilder.start();
            this.bgA = Channels.newChannel(this.bgz.getOutputStream());
            this.buffer = BufferUtils.createByteBuffer((int)(this.width * this.height * 3));
            this.bgB = true;
            if (this.width != this.alz || this.height != this.alA) {
                C05125_db.minecraft.frameResize(this.width, this.height);
            }
        }
        catch (Exception exception) {
            LOGGER.catching((Throwable)exception);
        }
    }

    public void stopRecording() {
        if (!this.bgB) {
            return;
        }
        try {
            if (this.bgA.isOpen()) {
                this.bgA.close();
            }
        }
        catch (Exception exception) {
            LOGGER.catching((Throwable)exception);
        }
        try {
            this.bgz.waitFor();
            this.bgz.destroy();
            this.bgz = null;
        }
        catch (Exception exception) {
            LOGGER.catching((Throwable)exception);
        }
        this.bgE = null;
        this.buffer = null;
        this.bgB = false;
        C05125_db.jm.c(this.lC);
        if (this.bgC != -1) {
            C05125_db.iW.df(this.bgC);
        }
        this.lC = null;
        this.bgC = -1;
        C05125_db.minecraft.frameReset();
        if (this.bgF && C05125_db.iV.isPresent()) {
            C05125_db.iV.get().Wa();
        }
    }

    public boolean aCc() {
        if (!this.bgB) {
            return false;
        }
        this.bgE.X(0, 0, 0, 1);
        this.bgE.iN(1);
        if (this.bgD) {
            return this.aCd();
        }
        C05125_db.iW.cw(C05125_db.minecraft.Vw().adP());
        GL11.glGetTexImage((int)3553, (int)0, (int)32992, (int)5121, (ByteBuffer)this.buffer);
        this.buffer.rewind();
        C05125_db.iW.cw(0);
        if (this.bgG) {
            if (this.lC == null) {
                this.lC = C05125_db.jm.aw(this.width, this.height);
            }
            if (this.lC == null) {
                return false;
            }
            GL30.glBindFramebuffer((int)36008, (int)C05125_db.minecraft.Vw().getId());
            GL30.glBindFramebuffer((int)36009, (int)this.lC.getId());
            GL30.glBlitFramebuffer((int)0, (int)0, (int)this.width, (int)this.height, (int)0, (int)0, (int)this.width, (int)this.height, (int)16384, (int)9728);
            GL30.glBindFramebuffer((int)36160, (int)C05125_db.minecraft.VZ());
            this.bgC = this.lC.cd(0).getId();
        }
        this.bgE.bDW();
        this.bgE.bDX();
        try {
            this.bgA.write(this.buffer);
            this.buffer.clear();
        }
        catch (Exception exception) {
            LOGGER.catching((Throwable)exception);
        }
        return true;
    }

    private boolean aCd() {
        GL11.glReadPixels((int)0, (int)0, (int)this.width, (int)this.height, (int)32992, (int)5121, (ByteBuffer)this.buffer);
        if (this.bgG) {
            this.bgC = GL11.glGenTextures();
            C05125_db.iW.cw(this.bgC);
            GL11.glTexParameteri((int)3553, (int)10241, (int)9728);
            GL11.glTexParameteri((int)3553, (int)10240, (int)9728);
            GL11.glTexParameteri((int)3553, (int)10242, (int)10496);
            GL11.glTexParameteri((int)3553, (int)10243, (int)10496);
            GL11.glTexImage2D((int)3553, (int)0, (int)32849, (int)this.width, (int)this.height, (int)0, (int)32992, (int)5121, (ByteBuffer)this.buffer);
            C05125_db.iW.cw(0);
        }
        this.bgE.bDW();
        this.bgE.bDX();
        try {
            this.bgA.write(this.buffer);
            this.buffer.clear();
        }
        catch (Exception exception) {
            LOGGER.catching((Throwable)exception);
        }
        return true;
    }

    public int aCe() {
        return this.bgC;
    }

    public void clean() {
        if (this.bgD && this.bgC != -1) {
            GL11.glDeleteTextures((int)this.bgC);
            this.bgC = -1;
        }
    }

    public void fb(boolean bl) {
        this.bgG = bl;
    }
}

