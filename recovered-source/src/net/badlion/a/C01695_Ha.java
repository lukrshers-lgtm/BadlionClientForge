/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.concurrent.Callable;
import net.badlion.a.C01636_GU;
import net.badlion.a.C01641_GZ;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07058_j;

class C01695_Ha
implements Callable<BufferedImage> {
    final /* synthetic */ C01641_GZ aiL;

    C01695_Ha(C01641_GZ c01641_GZ) {
        this.aiL = c01641_GZ;
    }

    public BufferedImage Fr() {
        try {
            if (C01636_GU.g(this.aiL.aiJ)) {
                return null;
            }
            C01636_GU.a(this.aiL.aiJ, true);
            BufferedImage bufferedImage = C07058_j.kK(this.aiL.aiK);
            if (bufferedImage == null) {
                throw new IOException("ImageIO#read() returned null");
            }
            if (bufferedImage.getWidth() > 80 || bufferedImage.getHeight() > 70) {
                BufferedImage bufferedImage2 = new BufferedImage(80, 70, 2);
                bufferedImage2.createGraphics().drawImage(bufferedImage, 0, 0, 80, 70, 0, 0, bufferedImage.getWidth(), bufferedImage.getHeight(), null, null);
                bufferedImage = bufferedImage2;
            }
            C05125_db.jl.e(C01636_GU.d(this.aiL.aiJ), bufferedImage);
            return bufferedImage;
        }
        catch (Exception exception) {
            C01636_GU.Fp().warn("Failed to load mod profile icon for '" + C01636_GU.e(this.aiL.aiJ).getName() + "' (" + C01636_GU.e(this.aiL.aiJ).randomUUID() + "): " + exception.getMessage(), (Throwable)exception);
            return null;
        }
    }

    @Override
    public /* synthetic */ Object call() {
        return this.Fr();
    }
}

