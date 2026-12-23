/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.io.InputStream;
import java.nio.ByteBuffer;
import net.badlion.clientcommon.util.C06970_bC;
import net.badlion.clientcommon.util.C07058_j;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.data.TextureMetadataSection;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C05092_cv {
    private static final Logger logger = LogManager.getLogger();
    private final ResourceLocation hF;
    protected int hG = -1;
    protected boolean hH;
    private boolean hI;
    boolean hJ = false;
    boolean hK = false;
    private ByteBuffer buffer;
    private int width;
    private int height;
    private C07058_j.N08650_a hL = null;

    public C05092_cv(ResourceLocation resourceLocation) {
        this.hF = resourceLocation;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void c(IResourceManager iResourceManager) {
        try (InputStream inputStream = null;){
            IResource iResource = iResourceManager.getResource(this.hF);
            inputStream = iResource.getInputStream();
            C06970_bC c06970_bC = new C06970_bC(inputStream);
            this.width = c06970_bC.getWidth();
            this.height = c06970_bC.getHeight();
            this.hL = new C07058_j.N08650_a(this.width, this.height);
            this.buffer = ByteBuffer.allocateDirect(4 * this.width * this.height);
            C06970_bC.N08548_a n08548_a = c06970_bC.a(C06970_bC.cHR);
            c06970_bC.a(this.buffer, this.width * 4, n08548_a);
            this.buffer.flip();
            this.hH = false;
            this.hI = false;
            if (iResource.hasMetadata()) {
                try {
                    TextureMetadataSection textureMetadataSection = (TextureMetadataSection)iResource.getMetadata("texture");
                    if (textureMetadataSection != null) {
                        this.hH = textureMetadataSection.getTextureBlur();
                        this.hI = textureMetadataSection.getTextureClamp();
                    }
                }
                catch (RuntimeException runtimeException) {
                    logger.warn("Failed reading metadata of: " + this.hF, (Throwable)runtimeException);
                }
            }
            this.hJ = true;
        }
    }

    public void M(int n) {
        this.hG = n;
    }

    public int eD() {
        this.hG = TextureUtil.glGenTextures();
        return this.hG;
    }

    public int eE() {
        if (this.hG == -1) {
            this.hG = TextureUtil.glGenTextures();
        }
        return this.hG;
    }

    public void eF() {
        if (this.hG != -1) {
            TextureUtil.deleteTexture(this.hG);
            this.hG = -1;
            this.cleanup();
        }
    }

    public void cleanup() {
        if (this.hJ) {
            this.buffer = null;
        }
    }

    public boolean eG() {
        return this.hJ;
    }

    public boolean eH() {
        return this.hK;
    }

    public void o(boolean bl) {
        this.hK = bl;
        if (bl) {
            this.cleanup();
        }
    }

    public ByteBuffer getBuffer() {
        return this.buffer;
    }

    public boolean eI() {
        return this.hH;
    }

    public boolean eJ() {
        return this.hI;
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }

    public C07058_j.N08650_a eK() {
        return this.hL;
    }
}

