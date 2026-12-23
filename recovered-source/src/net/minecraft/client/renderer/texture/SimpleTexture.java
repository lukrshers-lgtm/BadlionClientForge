/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.client.renderer.texture;

import java.io.FileNotFoundException;
import java.io.StreamCorruptedException;
import net.badlion.clientcommon.util.C06934_aT;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.data.TextureMetadataSection;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class SimpleTexture
extends AbstractTexture {
    private static final Logger logger = LogManager.getLogger();
    protected final ResourceLocation textureLocation;

    public SimpleTexture(ResourceLocation resourceLocation) {
        this.textureLocation = resourceLocation;
    }

    @Override
    public void loadTexture(IResourceManager iResourceManager) {
        this.deleteGlTexture();
        IResource iResource = iResourceManager.getResourceImage(this.textureLocation);
        int[] nArray = null;
        int n = 0;
        int n2 = 0;
        try {
            C06934_aT c06934_aT = iResource.readImageData();
            n = c06934_aT.getWidth();
            n2 = c06934_aT.getHeight();
            nArray = c06934_aT.bBM();
        }
        catch (FileNotFoundException fileNotFoundException) {
            // empty catch block
        }
        if (nArray == null) {
            throw new StreamCorruptedException();
        }
        boolean bl = false;
        boolean bl2 = false;
        if (iResource.hasMetadata()) {
            try {
                TextureMetadataSection textureMetadataSection = (TextureMetadataSection)iResource.getMetadata("texture");
                if (textureMetadataSection != null) {
                    bl = textureMetadataSection.getTextureBlur();
                    bl2 = textureMetadataSection.getTextureClamp();
                }
            }
            catch (RuntimeException runtimeException) {
                logger.warn("Failed reading metadata of: " + this.textureLocation, (Throwable)runtimeException);
            }
        }
        TextureUtil.uploadTextureImageAllocate(this.getGlTextureId(), nArray, n, n2, bl, bl2);
    }
}

