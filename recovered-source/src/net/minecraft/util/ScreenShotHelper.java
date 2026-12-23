/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 */
package net.minecraft.util;

import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.IntBuffer;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.imageio.ImageIO;
import net.badlion.clientcommon.main.Launch;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.event.ClickEvent;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.IChatComponent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public class ScreenShotHelper {
    private static Class<?> configClass;
    private static final Logger logger;
    private static final DateFormat dateFormat;
    private static IntBuffer pixelBuffer;
    private static int[] pixelValues;

    public static IChatComponent saveScreenshot(File file, int n, int n2, Framebuffer framebuffer) {
        return ScreenShotHelper.saveScreenshot(file, null, n, n2, framebuffer);
    }

    public static IChatComponent saveScreenshot(File file, String string, int n, int n2, Framebuffer framebuffer) {
        return ScreenShotHelper.saveScreenshot(file, string, n, n2, framebuffer, true);
    }

    public static IChatComponent saveScreenshot(File file, String string, int n, int n2, Framebuffer framebuffer, boolean bl) {
        try {
            boolean bl2;
            int n3;
            int n4;
            File file2 = new File(file, "screenshots");
            file2.mkdir();
            Minecraft minecraft = Minecraft.getMinecraft();
            ScaledResolution scaledResolution = new ScaledResolution(minecraft);
            int n5 = scaledResolution.getScaleFactor();
            if (Launch.OPTIFINE_LOADED && (Launch.OPTIFINE_VERSION.equals("L5") || Launch.OPTIFINE_VERSION.equals("M5"))) {
                Method method = configClass.getDeclaredMethod("getScreenshotSize", new Class[0]);
                n4 = (Integer)method.invoke(null, new Object[0]);
                n3 = ScreenShotHelper.getOptifineGuiScale();
            } else {
                n4 = 1;
                n3 = n5;
            }
            boolean bl3 = bl2 = OpenGlHelper.isFramebufferEnabled() && n4 > 1;
            if (bl2) {
                ScreenShotHelper.setOptifineGuiScale(n5 * n4);
                minecraft.frameResize(n * n4, n2 * n4);
                GlStateManager.pushMatrix();
                GlStateManager.clear(16640);
                minecraft.getFramebuffer().bindFramebuffer(true);
                Field field = configClass.getDeclaredField("renderPartialTicks");
                float f2 = ((Float)field.get(null)).floatValue();
                minecraft.entityRenderer.updateCameraAndRender(f2, System.nanoTime());
            }
            if (OpenGlHelper.isFramebufferEnabled()) {
                n = framebuffer.framebufferTextureWidth;
                n2 = framebuffer.framebufferTextureHeight;
            }
            int n6 = n * n2;
            if (pixelBuffer == null || pixelBuffer.capacity() < n6) {
                pixelBuffer = BufferUtils.createIntBuffer((int)n6);
                pixelValues = new int[n6];
            }
            GL11.glPixelStorei((int)3333, (int)1);
            GL11.glPixelStorei((int)3317, (int)1);
            pixelBuffer.clear();
            if (OpenGlHelper.isFramebufferEnabled()) {
                GlStateManager.bindTexture(framebuffer.framebufferTexture);
                GL11.glGetTexImage((int)3553, (int)0, (int)32993, (int)33639, (IntBuffer)pixelBuffer);
            } else {
                GL11.glReadPixels((int)0, (int)0, (int)n, (int)n2, (int)32993, (int)33639, (IntBuffer)pixelBuffer);
            }
            pixelBuffer.get(pixelValues);
            TextureUtil.processPixelValues(pixelValues, n, n2);
            BufferedImage bufferedImage = null;
            if (OpenGlHelper.isFramebufferEnabled()) {
                int n7;
                bufferedImage = new BufferedImage(framebuffer.framebufferWidth, framebuffer.framebufferHeight, 1);
                for (int i = n7 = framebuffer.framebufferTextureHeight - framebuffer.framebufferHeight; i < framebuffer.framebufferTextureHeight; ++i) {
                    for (int j = 0; j < framebuffer.framebufferWidth; ++j) {
                        bufferedImage.setRGB(j, i - n7, pixelValues[i * framebuffer.framebufferTextureWidth + j]);
                    }
                }
            } else {
                bufferedImage = new BufferedImage(n, n2, 1);
                bufferedImage.setRGB(0, 0, n, n2, pixelValues, 0, n);
            }
            if (bl2) {
                minecraft.getFramebuffer().unbindFramebuffer();
                GlStateManager.popMatrix();
                ScreenShotHelper.setOptifineGuiScale(n3);
                minecraft.frameReset();
            }
            File file3 = string == null ? ScreenShotHelper.getTimestampedPNGFileForDirectory(file2) : new File(file2, string);
            ImageIO.write((RenderedImage)bufferedImage, "png", file3);
            ChatComponentText chatComponentText = new ChatComponentText(file3.getName());
            chatComponentText.getChatStyle().setChatClickEvent(new ClickEvent(ClickEvent.Action.OPEN_FILE, file3.getAbsolutePath()));
            chatComponentText.getChatStyle().setUnderlined(true);
            return new ChatComponentTranslation("screenshot.success", chatComponentText);
        }
        catch (Exception exception) {
            logger.warn("Couldn't save screenshot", (Throwable)exception);
            return new ChatComponentTranslation("screenshot.failure", exception.getMessage());
        }
    }

    public static String getHexString(byte[] byArray) {
        String string = "";
        for (int i = 0; i < byArray.length; ++i) {
            string = string + Integer.toString((byArray[i] & 0xFF) + 256, 16).substring(1);
        }
        return string;
    }

    private static File getTimestampedPNGFileForDirectory(File file) {
        String string = dateFormat.format(new Date()).toString();
        int n = 1;
        File file2;
        while ((file2 = new File(file, string + (n == 1 ? "" : "_" + n) + ".png")).exists()) {
            ++n;
        }
        return file2;
    }

    private static int getOptifineGuiScale() {
        Method method = configClass.getDeclaredMethod("getGameSettings", new Class[0]);
        Object object = method.invoke(null, new Object[0]);
        return (Integer)object.getClass().getDeclaredField("aL").get(object);
    }

    private static void setOptifineGuiScale(int n) {
        Method method = configClass.getDeclaredMethod("getGameSettings", new Class[0]);
        Object object = method.invoke(null, new Object[0]);
        Field field = object.getClass().getDeclaredField("aL");
        field.set(object, n);
    }

    static {
        if (Launch.OPTIFINE_LOADED) {
            try {
                configClass = Class.forName("Config");
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        logger = LogManager.getLogger();
        dateFormat = new SimpleDateFormat("yyyy-MM-dd_HH.mm.ss");
    }
}

