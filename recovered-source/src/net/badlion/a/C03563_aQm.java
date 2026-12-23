/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02474_WK;
import net.badlion.a.C02746_aBQ;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.util.ResourceLocation;

public class C03563_aQm
implements C02474_WK {
    private final ResourceLocation cXc;

    public C03563_aQm(ResourceLocation resourceLocation) {
        this.cXc = resourceLocation;
    }

    public C03563_aQm(String string) {
        this.cXc = new ResourceLocation(string);
    }

    public C03563_aQm(String string, String string2) {
        this.cXc = new ResourceLocation(string, string2);
    }

    @Override
    public String ait() {
        return this.cXc.getResourcePath();
    }

    @Override
    public String aiu() {
        return this.cXc.getResourceDomain();
    }

    @Override
    @C02746_aBQ
    public ResourceLocation getResourceLocation() {
        return this.cXc;
    }

    @Override
    public int eE() {
        ITextureObject iTextureObject = Minecraft.getMinecraft().getTextureManager().getTexture(this.cXc);
        return iTextureObject != null ? iTextureObject.getGlTextureId() : -1;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof C03563_aQm)) {
            return false;
        }
        C03563_aQm c03563_aQm = (C03563_aQm)object;
        return this.cXc.equals(c03563_aQm.getResourceLocation());
    }

    public int hashCode() {
        return this.cXc.hashCode();
    }

    public String toString() {
        return this.cXc.toString();
    }
}

