/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02966_aFY;
import net.badlion.clientcommon.util.C07049_cx;

class C02967_aFZ
implements Runnable {
    final /* synthetic */ File czv;
    final /* synthetic */ String Lg;
    final /* synthetic */ C07049_cx czw;
    final /* synthetic */ C07049_cx czx;
    final /* synthetic */ C02966_aFY czy;

    C02967_aFZ(C02966_aFY c02966_aFY, File file, String string, C07049_cx c07049_cx, C07049_cx c07049_cx2) {
        this.czy = c02966_aFY;
        this.czv = file;
        this.Lg = string;
        this.czw = c07049_cx;
        this.czx = c07049_cx2;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void run() {
        String[] stringArray;
        if (!this.czv.exists() && !this.czv.mkdirs()) {
            C02966_aFY.access$000().error("Failed to make datapacks dir!");
        }
        if ((stringArray = this.Lg.split("/")).length == 0) {
            C02966_aFY.access$000().info("File download failed because an invalid url has been provided.");
            this.czw.update(false);
            return;
        }
        String string = stringArray[stringArray.length - 1];
        String string2 = this.czv.getPath() + "/" + string.replace("+", " ");
        File file = new File(string2);
        if (file.exists()) {
            this.czw.update(true);
            return;
        }
        String string3 = this.Lg.replace(string, "");
        try {
            string3 = string3 + URLEncoder.encode(this.Lg.replace(string3, ""), "UTF-8");
        }
        catch (UnsupportedEncodingException unsupportedEncodingException) {
            C02966_aFY.access$000().error("Failed while encoding the url: " + unsupportedEncodingException.getMessage());
            return;
        }
        HttpURLConnection httpURLConnection = null;
        this.czx.update(C01883_LC.b("Downloading...", new Object[0]));
        try {
            httpURLConnection = (HttpURLConnection)new URL(string3).openConnection();
            httpURLConnection.addRequestProperty("User-Agent", "Badlion Client");
            try (FileOutputStream fileOutputStream = new FileOutputStream(string2);
                 InputStream inputStream = httpURLConnection.getInputStream();){
                int n;
                byte[] byArray = new byte[4096];
                while ((n = inputStream.read(byArray)) > 0) {
                    fileOutputStream.write(byArray, 0, n);
                }
            }
            catch (Exception exception) {
                C02966_aFY.access$000().error("Failed while downloading: " + exception.getMessage());
            }
        }
        catch (Exception exception) {
            C02966_aFY.access$000().error("Failed to download file (" + string + ") : " + exception.getMessage(), (Throwable)exception);
        }
        finally {
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
        }
        if (file.exists()) {
            this.czw.update(true);
        } else {
            this.czw.update(false);
        }
    }
}

