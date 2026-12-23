/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.util.concurrent.ThreadFactoryBuilder
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import net.badlion.a.C02413_VC;
import net.badlion.a.C02471_WH;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02777_aBv;
import net.badlion.a.C03561_aQk;
import net.badlion.a.C03563_aQm;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.SimpleTexture;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C03509_aPl
implements C02413_VC {
    private static final Logger logger = LogManager.getLogger();
    private final TextureManager cVb;
    private final Executor Qz = C02777_aBv.newFixedThreadPool(2, new ThreadFactoryBuilder().setNameFormat("Texture Manager Thread %d").build());
    private final Map<C02474_WK, N04562_a> cVc = new ConcurrentHashMap<C02474_WK, N04562_a>();

    public C03509_aPl(TextureManager textureManager) {
        this.cVb = textureManager;
    }

    @Override
    public void q(C02474_WK c02474_WK) {
        try {
            this.cVb.bindTexture(((C03563_aQm)c02474_WK).getResourceLocation());
        }
        catch (Exception exception) {
            LogManager.getLogger().warn("Something went wrong binding a texture: " + c02474_WK.ait(), (Throwable)exception);
        }
    }

    @Override
    public C02474_WK c(String string, BufferedImage bufferedImage) {
        try {
            return new C03563_aQm(this.bJn().getDynamicTextureLocation(string, new DynamicTexture(bufferedImage)));
        }
        catch (Exception exception) {
            LogManager.getLogger().warn("Error loading texture : " + exception.getMessage(), (Throwable)exception);
            exception.printStackTrace();
            return null;
        }
    }

    @Override
    public C02471_WH aS(int n, int n2) {
        try {
            return new C03561_aQk(new DynamicTexture(n, n2));
        }
        catch (Exception exception) {
            LogManager.getLogger().warn("Something went wrong creating a dynamic texture!", (Throwable)exception);
            return null;
        }
    }

    @Override
    public C02474_WK a(String string, C02471_WH c02471_WH) {
        return new C03563_aQm(this.cVb.getDynamicTextureLocation(string, ((C03561_aQk)c02471_WH).bJD()));
    }

    @Override
    public void r(C02474_WK c02474_WK) {
        this.cVb.deleteTexture(((C03563_aQm)c02474_WK).getResourceLocation());
    }

    public TextureManager bJn() {
        return this.cVb;
    }

    @Override
    public int b(C02474_WK c02474_WK, boolean bl) {
        ResourceLocation resourceLocation = ((C03563_aQm)c02474_WK).getResourceLocation();
        ITextureObject iTextureObject = this.cVb.getTexture(resourceLocation);
        if (iTextureObject == null && bl) {
            iTextureObject = new SimpleTexture(resourceLocation);
            this.cVb.loadTexture(resourceLocation, iTextureObject);
        }
        return iTextureObject == null ? -1 : iTextureObject.getGlTextureId();
    }

    @Override
    public Color acO() {
        return null;
    }

    private static class N04562_a {
        private final BufferedImage bufferedImage;
        private final boolean hH;
        private final boolean hI;

        private N04562_a(BufferedImage bufferedImage, boolean bl, boolean bl2) {
            this.bufferedImage = bufferedImage;
            this.hH = bl;
            this.hI = bl2;
        }
    }
}

