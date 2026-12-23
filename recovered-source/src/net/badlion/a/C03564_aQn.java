/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.File;
import java.io.InputStream;
import java.util.Objects;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02475_WL;
import net.badlion.a.C03563_aQm;
import net.badlion.clientcommon.util.C07072_x;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.ResourcePackRepository;
import net.minecraft.util.ResourceLocation;

public class C03564_aQn
implements C02475_WL {
    private final ResourcePackRepository.Entry cXd;

    public C03564_aQn(ResourcePackRepository.Entry entry) {
        this.cXd = entry;
    }

    public ResourcePackRepository.Entry bJE() {
        return this.cXd;
    }

    @Override
    public Object aiv() {
        return this.cXd;
    }

    @Override
    public File getResourcePackFile() {
        return this.cXd.getResourcePackFile();
    }

    @Override
    public void aiw() {
        this.cXd.bindTexturePackIcon(Minecraft.getMinecraft().getTextureManager());
    }

    @Override
    public void aix() {
        this.cXd.unbindTexturePackIcon(Minecraft.getMinecraft().getTextureManager());
    }

    @Override
    public String aiy() {
        return this.cXd.getResourcePackName();
    }

    @Override
    public int aiz() {
        int n = this.cXd.func_183027_f();
        if (n < 1) {
            return 0;
        }
        if (n > 1) {
            return 2;
        }
        return 1;
    }

    @Override
    public String aiA() {
        return this.cXd.getTexturePackDescription();
    }

    @Override
    public String getId() {
        return this.aiy();
    }

    @Override
    public C02474_WK getResourceLocation() {
        return this.cXd.locationTexturePackIcon == null ? null : new C03563_aQm(this.cXd.locationTexturePackIcon);
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        C03564_aQn c03564_aQn = (C03564_aQn)object;
        return this.getResourcePackFile() != null ? this.getResourcePackFile().equals(c03564_aQn.getResourcePackFile()) : this.cXd.equals(c03564_aQn.cXd);
    }

    public int hashCode() {
        return this.getResourcePackFile() != null ? this.getResourcePackFile().hashCode() : Objects.hashCode(this.cXd);
    }

    @Override
    public boolean aiB() {
        return false;
    }

    @Override
    public void aiC() {
        this.cXd.updateResourcePack();
    }

    @Override
    public InputStream s(C02474_WK c02474_WK) {
        ResourceLocation resourceLocation = ((C03563_aQm)c02474_WK).getResourceLocation();
        return this.cXd.getResourcePack().getInputStream(resourceLocation);
    }

    @Override
    public boolean t(C02474_WK c02474_WK) {
        return this.cXd.getResourcePack().resourceExists(((C03563_aQm)c02474_WK).getResourceLocation());
    }

    @Override
    public void close() {
        C07072_x.M(this.cXd.getResourcePack());
    }
}

