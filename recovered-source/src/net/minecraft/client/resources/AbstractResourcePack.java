/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Charsets
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 *  com.google.gson.JsonParser
 *  org.apache.commons.io.IOUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.client.resources;

import com.google.common.base.Charsets;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import net.badlion.clientcommon.hooks.C06405_m;
import net.badlion.clientcommon.hooks.C06407_o;
import net.badlion.clientcommon.util.C06934_aT;
import net.badlion.clientcommon.util.C07072_x;
import net.minecraft.client.renderer.block.model.ModelBlock;
import net.minecraft.client.renderer.block.model.ModelBlockDefinition;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.resources.data.IMetadataSection;
import net.minecraft.client.resources.data.IMetadataSerializer;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class AbstractResourcePack
implements IResourcePack {
    private static final Logger resourceLog = LogManager.getLogger();
    public final File resourcePackFile;

    public AbstractResourcePack(File file) {
        this.resourcePackFile = file;
    }

    private static String locationToName(ResourceLocation resourceLocation) {
        return "assets/" + resourceLocation.getResourceDomain() + '/' + resourceLocation.getResourcePath();
    }

    protected static String getRelativeName(File file, File file2) {
        return file.toURI().relativize(file2.toURI()).getPath();
    }

    @Override
    public InputStream getInputStreamIfExists(ResourceLocation resourceLocation) {
        return this.getInputStreamByNameIfExists(AbstractResourcePack.locationToName(resourceLocation));
    }

    /*
     * Loose catch block
     */
    @Override
    public ModelBlockDefinition getBlockDefinitionIfExists(ResourceLocation resourceLocation) {
        InputStream inputStream = this.getInputStreamIfExists(resourceLocation);
        if (inputStream != null) {
            try {
                try (BufferedReader bufferedReader = C07072_x.j(inputStream);){
                    ModelBlockDefinition modelBlockDefinition = ModelBlockDefinition.parseFromReader(bufferedReader);
                    return modelBlockDefinition;
                }
                {
                    catch (Throwable throwable) {
                        throw throwable;
                    }
                }
            }
            finally {
                inputStream.close();
            }
        }
        return null;
    }

    /*
     * Loose catch block
     */
    @Override
    public ModelBlock getModelBlockIfExists(ResourceLocation resourceLocation) {
        InputStream inputStream = this.getInputStreamIfExists(resourceLocation);
        if (inputStream != null) {
            try {
                try (BufferedReader bufferedReader = C07072_x.j(inputStream);){
                    ModelBlock modelBlock = ModelBlock.deserialize(bufferedReader);
                    return modelBlock;
                }
                {
                    catch (Throwable throwable) {
                        throw throwable;
                    }
                }
            }
            finally {
                inputStream.close();
            }
        }
        return null;
    }

    @Override
    public C06934_aT getImageDataIfExists(ResourceLocation resourceLocation) {
        BufferedImage bufferedImage;
        InputStream inputStream = this.getInputStreamIfExists(resourceLocation);
        if (inputStream != null && (bufferedImage = C06407_o.readBufferedImage(inputStream)) != null) {
            return new C06934_aT(bufferedImage);
        }
        return null;
    }

    @Override
    public InputStream getInputStream(ResourceLocation resourceLocation) {
        InputStream inputStream = this.getInputStreamIfExists(resourceLocation);
        if (inputStream == null) {
            throw new FileNotFoundException(resourceLocation.toString());
        }
        return inputStream;
    }

    @Override
    public boolean resourceExists(ResourceLocation resourceLocation) {
        return this.hasResourceName(AbstractResourcePack.locationToName(resourceLocation));
    }

    protected abstract InputStream getInputStreamByNameIfExists(String var1);

    protected abstract InputStream getInputStreamByName(String var1);

    protected abstract boolean hasResourceName(String var1);

    protected void logNameNotLowercase(String string) {
        resourceLog.warn("ResourcePack: ignored non-lowercase namespace: %s in %s", new Object[]{string, this.resourcePackFile});
    }

    @Override
    public <T extends IMetadataSection> T getPackMetadata(IMetadataSerializer iMetadataSerializer, String string) {
        return AbstractResourcePack.readMetadata(iMetadataSerializer, this.getInputStreamByName("pack.mcmeta"), string);
    }

    static <T extends IMetadataSection> T readMetadata(IMetadataSerializer iMetadataSerializer, InputStream inputStream, String string) {
        JsonObject jsonObject = null;
        BufferedReader bufferedReader = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Charsets.UTF_8));
            jsonObject = new JsonParser().parse((Reader)bufferedReader).getAsJsonObject();
        }
        catch (RuntimeException runtimeException) {
            try {
                throw new JsonParseException((Throwable)runtimeException);
            }
            catch (Throwable throwable) {
                IOUtils.closeQuietly(bufferedReader);
                throw throwable;
            }
        }
        IOUtils.closeQuietly((Reader)bufferedReader);
        return iMetadataSerializer.parseMetadataSection(string, jsonObject);
    }

    @Override
    public BufferedImage getPackImage() {
        try (InputStream inputStream = this.getInputStreamByName("pack.png");){
            BufferedImage bufferedImage = C06405_m.g(TextureUtil.readBufferedImage(inputStream));
            return bufferedImage;
        }
    }

    @Override
    public String getPackName() {
        return this.resourcePackFile.getName();
    }
}

