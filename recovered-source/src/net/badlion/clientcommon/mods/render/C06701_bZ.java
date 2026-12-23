/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.mods.render;

import java.awt.image.BufferedImage;
import java.io.IOException;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.hooks.C06407_o;
import net.badlion.clientcommon.mods.render.C06700_bY;
import net.badlion.clientcommon.util.C06939_aY;
import net.badlion.clientcommon.util.C07072_x;

class C06701_bZ
extends C06939_aY<String> {
    final /* synthetic */ C06700_bY cdw;

    C06701_bZ(C06700_bY c06700_bY) {
        this.cdw = c06700_bY;
    }

    @Override
    protected String run() {
        try {
            BufferedImage bufferedImage = C06407_o.readBufferedImage(C07072_x.getResourceAsStream("/" + C06700_bY.a(this.cdw).ait()));
            String string = "defaultpack";
            C05125_db.jl.e(string, bufferedImage);
            return string;
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return null;
        }
    }
}

