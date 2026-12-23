/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.resources;

import java.io.InputStream;
import net.badlion.a.C02746_aBQ;
import net.badlion.clientcommon.util.C06934_aT;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.resources.data.IMetadataSection;
import net.minecraft.util.ResourceLocation;

public interface IResource {
    public ResourceLocation getResourceLocation();

    public InputStream getInputStream();

    public boolean hasMetadata();

    public <T extends IMetadataSection> T getMetadata(String var1);

    public String getResourcePackName();

    @C02746_aBQ
    public int getResourcePackPosition();

    public IResourcePack getResourcePack();

    public C06934_aT readImageData();
}

