/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.InputStream;
import net.badlion.a.C02473_WJ;
import net.minecraft.client.resources.IResource;

public class C03562_aQl
implements C02473_WJ {
    private final IResource cXb;

    public C03562_aQl(IResource iResource) {
        this.cXb = iResource;
    }

    @Override
    public InputStream getInputStream() {
        return this.cXb.getInputStream();
    }

    @Override
    public boolean air() {
        return this.cXb.hasMetadata();
    }

    @Override
    public String ais() {
        return this.cXb.getResourcePackName();
    }
}

