/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 */
package net.badlion.a;

import com.google.common.collect.ImmutableSet;
import java.awt.image.BufferedImage;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.Set;
import net.badlion.clientcommon.util.C06934_aT;
import net.minecraft.client.renderer.block.model.ModelBlock;
import net.minecraft.client.renderer.block.model.ModelBlockDefinition;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.resources.data.IMetadataSection;
import net.minecraft.client.resources.data.IMetadataSerializer;
import net.minecraft.util.ResourceLocation;

public class C05067_cW
implements IResourcePack {
    @Override
    public InputStream getInputStreamIfExists(ResourceLocation resourceLocation) {
        if (!this.resourceExists(resourceLocation)) {
            return null;
        }
        return C05067_cW.class.getResourceAsStream("/assets/minecraft/blc/sounds/sounds.json");
    }

    @Override
    public ModelBlockDefinition getBlockDefinitionIfExists(ResourceLocation resourceLocation) {
        return null;
    }

    @Override
    public ModelBlock getModelBlockIfExists(ResourceLocation resourceLocation) {
        return null;
    }

    @Override
    public C06934_aT getImageDataIfExists(ResourceLocation resourceLocation) {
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
        return resourceLocation.getResourceDomain().equals("minecraft") && resourceLocation.getResourcePath().equals("sounds.json");
    }

    @Override
    public Set<String> getResourceDomains() {
        return ImmutableSet.of((Object)"minecraft");
    }

    @Override
    public <T extends IMetadataSection> T getPackMetadata(IMetadataSerializer iMetadataSerializer, String string) {
        return null;
    }

    @Override
    public BufferedImage getPackImage() {
        return null;
    }

    @Override
    public String getPackName() {
        return "Badlion SoundPack";
    }
}

