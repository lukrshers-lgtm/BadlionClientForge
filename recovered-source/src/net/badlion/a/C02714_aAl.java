/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.imageio.ImageIO;
import net.badlion.a.C02713_aAk;
import net.badlion.a.C02715_aAm;
import net.badlion.a.C05125_db;

class C02714_aAl
implements Runnable {
    final /* synthetic */ C02713_aAk cqf;

    C02714_aAl(C02713_aAk c02713_aAk) {
        this.cqf = c02713_aAk;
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
            C02713_aAk.N03619_a n03619_a;
            try {
                n03619_a = (C02713_aAk.N03619_a)C02713_aAk.a(this.cqf).take();
            }
            catch (InterruptedException interruptedException) {
                return;
            }
            HttpURLConnection httpURLConnection = null;
            try {
                BufferedImage bufferedImage;
                httpURLConnection = (HttpURLConnection)new URL(n03619_a.getUrl()).openConnection();
                Object object = httpURLConnection.getInputStream();
                Object object2 = null;
                try {
                    bufferedImage = this.cqf.l(ImageIO.read((InputStream)object));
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
                object = n03619_a;
                object2 = bufferedImage;
                C05125_db.minecraft.q(new C02715_aAm(this, (C02713_aAk.N03619_a)object, (BufferedImage)object2));
                continue;
            }
            catch (Throwable throwable) {
                C02713_aAk.vV().error("Failed to download HD skin! ( " + n03619_a.getUrl() + " )  : " + throwable.getMessage(), throwable);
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

