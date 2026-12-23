/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02770_aBo;
import net.badlion.a.C02771_aBp;
import net.badlion.a.C02772_aBq;
import net.badlion.a.C02773_aBr;
import net.badlion.a.C05125_db;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ThreadDownloadImageData;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.resources.IResource;
import net.minecraft.util.ResourceLocation;

public class C03560_aQj
implements C02773_aBr {
    @Override
    public C02771_aBp x(C02474_WK c02474_WK) {
        Object object;
        if (c02474_WK.equals(C05125_db.getInstance().fb().blw())) {
            return new C02770_aBo(C05125_db.getInstance().fb().getImage());
        }
        ResourceLocation resourceLocation = (ResourceLocation)c02474_WK.getResourceLocation();
        IResource iResource = Minecraft.getMinecraft().getResourceManager().getResourceIfExists(resourceLocation);
        if (iResource != null) {
            return new C02770_aBo(ImageIO.read(iResource.getInputStream()));
        }
        ITextureObject iTextureObject = Minecraft.getMinecraft().getTextureManager().getTexture(resourceLocation);
        if (iTextureObject instanceof ThreadDownloadImageData && (object = ((ThreadDownloadImageData)iTextureObject).bufferedImage) != null) {
            return new C02770_aBo((BufferedImage)object);
        }
        if (iTextureObject instanceof DynamicTexture) {
            object = (DynamicTexture)iTextureObject;
            BufferedImage bufferedImage = new BufferedImage(((DynamicTexture)object).width, ((DynamicTexture)object).height, 2);
            bufferedImage.setRGB(0, 0, ((DynamicTexture)object).width, ((DynamicTexture)object).height, ((DynamicTexture)object).getTextureData(), 0, ((DynamicTexture)object).width);
            return new C02770_aBo(bufferedImage);
        }
        throw new C02772_aBq("Resource not loaded yet");
    }
}

