/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 *  org.apache.logging.log4j.LogManager
 */
package net.minecraft.client.resources;

import com.google.common.collect.ImmutableSet;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.Map;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import net.badlion.a.C05083_cm;
import net.badlion.a.C05084_cn;
import net.badlion.clientcommon.util.C06934_aT;
import net.badlion.clientcommon.util.C07072_x;
import net.minecraft.client.renderer.block.model.ModelBlock;
import net.minecraft.client.renderer.block.model.ModelBlockDefinition;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.AbstractResourcePack;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.resources.data.IMetadataSection;
import net.minecraft.client.resources.data.IMetadataSerializer;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;

public class DefaultResourcePack
implements IResourcePack {
    public static final Set<String> defaultResourceDomains = ImmutableSet.of((Object)"minecraft", (Object)"realms", (Object)"skyblockaddons");
    private final Map<String, File> mapAssets;
    private final ZipFile assetsRoot;
    private final C05083_cm componentCache;

    public DefaultResourcePack(Map<String, File> map, ZipFile zipFile) {
        this.mapAssets = map;
        this.assetsRoot = zipFile;
        this.componentCache = new C05083_cm(new C05084_cn(this));
    }

    @Override
    public InputStream getInputStreamIfExists(ResourceLocation resourceLocation) {
        InputStream inputStream = this.getResourceStream(resourceLocation);
        if (inputStream != null) {
            return inputStream;
        }
        return this.getInputStreamAssets(resourceLocation);
    }

    @Override
    public ModelBlockDefinition getBlockDefinitionIfExists(ResourceLocation resourceLocation) {
        return (ModelBlockDefinition)this.componentCache.b(resourceLocation);
    }

    @Override
    public ModelBlock getModelBlockIfExists(ResourceLocation resourceLocation) {
        return (ModelBlock)this.componentCache.c(resourceLocation);
    }

    @Override
    public C06934_aT getImageDataIfExists(ResourceLocation resourceLocation) {
        return this.componentCache.d(resourceLocation);
    }

    @Override
    public InputStream getInputStream(ResourceLocation resourceLocation) {
        InputStream inputStream = this.getInputStreamIfExists(resourceLocation);
        if (inputStream == null) {
            throw new FileNotFoundException(resourceLocation.getResourcePath());
        }
        return inputStream;
    }

    public InputStream getInputStreamAssets(ResourceLocation resourceLocation) {
        File file = this.mapAssets.get(resourceLocation.toString());
        return file != null && file.isFile() ? new FileInputStream(file) : null;
    }

    private InputStream getResourceStream(ResourceLocation resourceLocation) {
        ZipEntry zipEntry;
        String string = DefaultResourcePack.resourceLocationToPath(resourceLocation);
        ZipFile zipFile = this.assetsRoot;
        if (zipFile != null && (zipEntry = zipFile.getEntry(string)) != null) {
            try {
                return zipFile.getInputStream(zipEntry);
            }
            catch (IOException iOException) {
                LogManager.getLogger().error("Could not read resource from zip file: {}", (Object)string, (Object)iOException);
            }
        }
        return C07072_x.getResourceAsStream(string);
    }

    @Override
    public boolean resourceExists(ResourceLocation resourceLocation) {
        String string = DefaultResourcePack.resourceLocationToPath(resourceLocation);
        ZipFile zipFile = this.assetsRoot;
        if (zipFile != null && zipFile.getEntry(string) != null) {
            return true;
        }
        URL uRL = C07072_x.getResource(string);
        if (uRL != null) {
            return true;
        }
        return this.mapAssets.containsKey(resourceLocation.toString());
    }

    @Override
    public Set<String> getResourceDomains() {
        return defaultResourceDomains;
    }

    @Override
    public <T extends IMetadataSection> T getPackMetadata(IMetadataSerializer iMetadataSerializer, String string) {
        try {
            FileInputStream fileInputStream = new FileInputStream(this.mapAssets.get("pack.mcmeta"));
            return AbstractResourcePack.readMetadata(iMetadataSerializer, fileInputStream, string);
        }
        catch (RuntimeException runtimeException) {
            return (T)((IMetadataSection)null);
        }
        catch (FileNotFoundException fileNotFoundException) {
            return (T)((IMetadataSection)null);
        }
    }

    @Override
    public BufferedImage getPackImage() {
        return TextureUtil.readBufferedImage(DefaultResourcePack.class.getResourceAsStream("/" + new ResourceLocation("pack.png").getResourcePath()));
    }

    @Override
    public String getPackName() {
        return "Default";
    }

    private static String resourceLocationToPath(ResourceLocation resourceLocation) {
        return "assets/" + resourceLocation.getResourceDomain() + '/' + resourceLocation.getResourcePath();
    }
}

