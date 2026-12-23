/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.imageio.ImageIO;
import net.badlion.a.C03114_aIN;
import net.badlion.a.C03149_aIw;
import net.badlion.a.C03152_aIz;
import net.badlion.a.C05125_db;

class C03151_aIy
implements Runnable {
    final /* synthetic */ C03149_aIw cBC;

    C03151_aIy(C03149_aIw c03149_aIw) {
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
            C03114_aIN c03114_aIN;
            try {
                c03114_aIN = this.cBC.cBz.take();
            }
            catch (InterruptedException interruptedException) {
                return;
            }
            if (c03114_aIN.thumbnailLoaded) continue;
            HttpURLConnection httpURLConnection = null;
            try {
                Object object;
                httpURLConnection = (HttpURLConnection)new URL(c03114_aIN.thumbnail).openConnection();
                httpURLConnection.addRequestProperty("User-Agent", "Badlion Client");
                Object object2 = httpURLConnection.getInputStream();
                Object object3 = null;
                try {
                    object = ImageIO.read((InputStream)object2);
                }
                catch (Throwable throwable) {
                    object3 = throwable;
                    throw throwable;
                }
                finally {
                    if (object2 != null) {
                        if (object3 != null) {
                            try {
                                ((InputStream)object2).close();
                            }
                            catch (Throwable throwable) {
                                ((Throwable)object3).addSuppressed(throwable);
                            }
                        } else {
                            ((InputStream)object2).close();
                        }
                    }
                }
                if (object == null) continue;
                if (((BufferedImage)object).getWidth() > 180 || ((BufferedImage)object).getHeight() > 180) {
                    object2 = new BufferedImage(180, 180, 2);
                    ((BufferedImage)object2).createGraphics().drawImage((Image)object, 0, 0, 180, 180, 0, 0, ((BufferedImage)object).getWidth(), ((BufferedImage)object).getHeight(), null, null);
                    object = object2;
                }
                object2 = c03114_aIN;
                object3 = object;
                C05125_db.minecraft.q(new C03152_aIz(this, (C03114_aIN)object2, (BufferedImage)object3));
                continue;
            }
            catch (Exception exception) {
                C03149_aIw.eR().error("Failed to download thumbnail for pack " + c03114_aIN.rp_id + " ( " + c03114_aIN.thumbnail + " )  : " + exception.getMessage(), (Throwable)exception);
                c03114_aIN.thumbnailLoaded = true;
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

