/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import net.badlion.a.C03104_aID;
import net.badlion.a.C03105_aIE;
import net.badlion.a.C03108_aIH;
import net.badlion.a.C03114_aIN;
import net.badlion.a.C03149_aIw;
import net.badlion.a.C05125_db;

class C03103_aIC
implements Runnable {
    final /* synthetic */ C03149_aIw cBC;

    C03103_aIC(C03149_aIw c03149_aIw) {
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
                c03114_aIN = this.cBC.cBB.take();
            }
            catch (InterruptedException interruptedException) {
                return;
            }
            if (c03114_aIN.downloading) continue;
            c03114_aIN.downloading = true;
            C03105_aIE c03105_aIE = new C03105_aIE();
            c03105_aIE.requestType = C03104_aID.GET_RESOURCE_PACK_DOWNLOAD_URL;
            c03105_aIE.packId = c03114_aIN.rp_id;
            String string = C05125_db.getInstance().getWrapper().contactOnlineResourcePacks(C05125_db.iR.toJson((Object)c03105_aIE));
            C03108_aIH c03108_aIH = (C03108_aIH)C05125_db.iR.fromJson(string, C03108_aIH.class);
            if (!c03108_aIH.success) {
                C03149_aIw.eR().error("Failed to get download url for pack " + c03114_aIN.rp_id + " : " + (Object)((Object)c03108_aIH.reason));
                c03114_aIN.downloaded = false;
                continue;
            }
            String string2 = c03108_aIH.downloadUrl;
            HttpURLConnection httpURLConnection = null;
            try {
                httpURLConnection = (HttpURLConnection)new URL(string2).openConnection();
                httpURLConnection.addRequestProperty("User-Agent", "Badlion Client");
                File file = new File(C05125_db.minecraft.Va().acG(), c03114_aIN.ingame_name + ".tmp");
                try (FileOutputStream fileOutputStream = new FileOutputStream(file);
                     InputStream inputStream = httpURLConnection.getInputStream();){
                    int n;
                    byte[] byArray = new byte[1024];
                    int n2 = 0;
                    while ((n = inputStream.read(byArray)) > 0) {
                        fileOutputStream.write(byArray, 0, n);
                        c03114_aIN.downloadProgress = (int)((long)(n2 += n) * 100L / (long)c03114_aIN.size);
                    }
                }
                if (!file.renameTo(new File(C05125_db.minecraft.Va().acG(), c03114_aIN.ingame_name + ".zip"))) {
                    C03149_aIw.eR().warn("Failed to rename tmp file for pack : " + c03114_aIN.rp_id);
                }
                c03114_aIN.downloaded = true;
                continue;
            }
            catch (Exception exception) {
                C03149_aIw.eR().error("Failed to download resource pack ( " + string2 + " ) " + c03114_aIN.rp_id + " : " + exception.getMessage(), (Throwable)exception);
                c03114_aIN.downloaded = false;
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

