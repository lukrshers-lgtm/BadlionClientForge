/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.client.renderer;

import java.awt.image.BufferedImage;
import java.io.File;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import net.badlion.a.C01931_Ly;
import net.badlion.a.C03772_ad;
import net.badlion.a.C05093_cw;
import net.badlion.a.C05125_db;
import net.badlion.a.ModelBatchRenderer;
import net.minecraft.client.renderer.IImageBuffer;
import net.minecraft.client.renderer.texture.SimpleTexture;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ThreadDownloadImageData
extends SimpleTexture {
    private static final Logger logger = LogManager.getLogger();
    private static final AtomicInteger threadDownloadCounter = new AtomicInteger(0);
    public final File cacheFile;
    public final String imageUrl;
    public final IImageBuffer imageBuffer;
    public BufferedImage bufferedImage;
    private Future future;
    private Thread imageThread;
    private boolean textureUploaded;

    public ThreadDownloadImageData(File file, String string, ResourceLocation resourceLocation, IImageBuffer iImageBuffer) {
        super(resourceLocation);
        this.cacheFile = file;
        this.imageUrl = string;
        this.imageBuffer = iImageBuffer;
    }

    private void checkTextureUploaded() {
        if (!this.textureUploaded && this.bufferedImage != null) {
            if (this.textureLocation != null) {
                this.deleteGlTexture();
            }
            TextureUtil.uploadTextureImage(super.getGlTextureId(), this.bufferedImage);
            this.textureUploaded = true;
            if (C05125_db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getAdvancedFpsBoost().getValue().booleanValue()) {
                ModelBatchRenderer.Ok().bP(this.getGlTextureId());
            }
        }
    }

    @Override
    public int getGlTextureId() {
        this.checkTextureUploaded();
        return super.getGlTextureId();
    }

    public void setBufferedImage(BufferedImage bufferedImage) {
        this.bufferedImage = bufferedImage;
        C03772_ad.a(this.imageBuffer);
    }

    @Override
    public void loadTexture(IResourceManager iResourceManager) {
        if (this.bufferedImage == null && this.textureLocation != null) {
            super.loadTexture(iResourceManager);
        }
        if (this.imageThread == null) {
            if (this.cacheFile != null && this.cacheFile.isFile() && this.future == null) {
                this.future = C05125_db.jp.l(new C05093_cw(this, C01931_Ly.N02740_b.SKIN_CACHE));
            } else {
                this.loadTextureFromServer();
            }
        }
    }

    public void loadTextureFromServer() {
        this.imageThread = C01931_Ly.arM;
        C05125_db.jp.l(new C05093_cw(this, C01931_Ly.N02740_b.SKIN_IMAGE));
    }
}

