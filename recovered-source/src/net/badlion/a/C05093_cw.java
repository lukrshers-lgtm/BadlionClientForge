/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.io.FileUtils
 *  org.apache.http.client.methods.CloseableHttpResponse
 *  org.apache.http.client.methods.HttpGet
 *  org.apache.http.client.methods.HttpUriRequest
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import javax.imageio.ImageIO;
import net.badlion.a.C01931_Ly;
import net.badlion.clientcommon.util.C07072_x;
import net.minecraft.client.renderer.ThreadDownloadImageData;
import net.minecraft.client.renderer.texture.TextureUtil;
import org.apache.commons.io.FileUtils;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C05093_cw
implements Runnable {
    private static final Logger LOGGER = LogManager.getLogger(C05093_cw.class);
    private final C01931_Ly.N02740_b hM;
    private final ThreadDownloadImageData hN;

    public C05093_cw(ThreadDownloadImageData threadDownloadImageData, C01931_Ly.N02740_b n02740_b) {
        this.hN = threadDownloadImageData;
        this.hM = n02740_b;
    }

    @Override
    public void run() {
        switch (this.hM) {
            case SKIN_IMAGE: {
                this.eL();
                break;
            }
            case SKIN_CACHE: {
                this.eM();
            }
        }
    }

    private void eL() {
        LOGGER.debug("Downloading http texture from {} to {}", new Object[]{this.hN.imageUrl, this.hN.cacheFile});
        try (CloseableHttpResponse closeableHttpResponse = C07072_x.bAt().execute((HttpUriRequest)new HttpGet(this.hN.imageUrl));){
            BufferedImage bufferedImage;
            if (this.hN.cacheFile != null) {
                FileUtils.copyInputStreamToFile((InputStream)closeableHttpResponse.getEntity().getContent(), (File)this.hN.cacheFile);
                bufferedImage = ImageIO.read(this.hN.cacheFile);
            } else {
                bufferedImage = TextureUtil.readBufferedImage(closeableHttpResponse.getEntity().getContent());
            }
            if (this.hN.imageBuffer != null) {
                bufferedImage = this.hN.imageBuffer.parseUserSkin(bufferedImage);
            }
            this.hN.setBufferedImage(bufferedImage);
        }
        catch (Exception exception) {
            LOGGER.error("Couldn't download http texture: " + exception.getClass().getName() + ": " + exception.getMessage());
        }
    }

    private void eM() {
        LOGGER.debug("Loading http texture from local cache ({})", (Object)this.hN.cacheFile);
        try {
            BufferedImage bufferedImage = ImageIO.read(this.hN.cacheFile);
            if (this.hN.imageBuffer != null) {
                bufferedImage = this.hN.imageBuffer.parseUserSkin(bufferedImage);
            }
            this.hN.setBufferedImage(bufferedImage);
        }
        catch (IOException iOException) {
            LOGGER.error("Couldn't load skin " + this.hN.cacheFile, (Throwable)iOException);
            this.eL();
        }
    }
}

