/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.imageio.ImageIO;
import net.badlion.a.C03102_aIB;
import net.badlion.a.C03114_aIN;
import net.badlion.a.C03149_aIw;
import net.badlion.a.C05125_db;

class C03101_aIA
implements Runnable {
    final /* synthetic */ C03149_aIw cBC;

    C03101_aIA(C03149_aIw c03149_aIw) {
        this.cBC = c03149_aIw;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void run() {
        while (true) {
            C03114_aIN.N04090_a n04090_a;
            try {
                n04090_a = this.cBC.cBA.take();
            }
            catch (InterruptedException interruptedException) {
                return;
            }
            if (n04090_a.loaded) continue;
            HttpURLConnection httpURLConnection = null;
            try {
                BufferedImage bufferedImage;
                httpURLConnection = (HttpURLConnection)new URL(n04090_a.image_url).openConnection();
                httpURLConnection.addRequestProperty("User-Agent", "Badlion Client");
                Object object = httpURLConnection.getInputStream();
                Object object2 = null;
                try {
                    bufferedImage = ImageIO.read((InputStream)object);
                }
                catch (Throwable throwable) {
                    object2 = throwable;
                    throw throwable;
                }
                finally {
                    if (object != null) {
                        if (object2 != null) {
                            try {
                                ((InputStream)object).close();
                            }
                            catch (Throwable throwable) {
                                ((Throwable)object2).addSuppressed(throwable);
                            }
                        } else {
                            ((InputStream)object).close();
                        }
                    }
                }
                if (bufferedImage == null) continue;
                if (bufferedImage.getWidth() > 4000 || bufferedImage.getHeight() > 4000) {
                    float f = (float)Math.max(bufferedImage.getHeight(), bufferedImage.getWidth()) / 4000.0f;
                    int n = (int)((float)bufferedImage.getWidth() / f);
                    int n2 = (int)((float)bufferedImage.getHeight() / f);
                    BufferedImage bufferedImage2 = new BufferedImage(n, n2, 2);
                    bufferedImage2.createGraphics().drawImage(bufferedImage, 0, 0, n, n2, 0, 0, bufferedImage.getWidth(), bufferedImage.getHeight(), null, null);
                    bufferedImage = bufferedImage2;
                }
                object = n04090_a;
                object2 = bufferedImage;
                C05125_db.minecraft.q(new C03102_aIB(this, (C03114_aIN.N04090_a)object, (BufferedImage)object2));
                continue;
            }
            catch (Exception exception) {
                C03149_aIw.eR().error("Failed to download screenshot ( " + n04090_a.image_url + " )  : " + exception.getMessage(), (Throwable)exception);
                n04090_a.loaded = true;
                continue;
            }
            finally {
                if (httpURLConnection == null) continue;
                httpURLConnection.disconnect();
                continue;
            }
            break;
        }
    }
}

