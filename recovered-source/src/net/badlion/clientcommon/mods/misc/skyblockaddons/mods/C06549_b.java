/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  org.apache.http.Header
 *  org.apache.http.HttpEntity
 *  org.apache.http.client.methods.CloseableHttpResponse
 *  org.apache.http.client.methods.HttpGet
 *  org.apache.http.client.methods.HttpUriRequest
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.badlion.a.C02615_Yt;
import net.badlion.a.C02618_Yw;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04617_asx;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.C06550_c;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C06549_b
extends C02615_Yt {
    private static final Logger LOGGER = LogManager.getLogger(C06549_b.class);
    private static final String bFT = "blc/skyblock/skyblockadblock.json";
    private transient List<String[]> bFU = Collections.emptyList();

    public C06549_b() {
        super("Ad Blocker", "", false, new C02618_Yw[0]);
        this.setShowInModslist(false);
    }

    @Override
    public void init() {
        super.init();
        C05125_db.jp.l(new C06550_c(this));
    }

    public boolean iI(String string) {
        if (!this.isEnabled()) {
            return false;
        }
        String[] stringArray = string.split(" ");
        block0: for (String[] stringArray2 : this.bFU) {
            int n = 0;
            for (String string2 : stringArray) {
                int n2 = n + 1;
                if (n2 > stringArray.length - 1) continue block0;
                if (string2.equalsIgnoreCase(stringArray2[0]) || string2.equalsIgnoreCase(stringArray2[0] + ".")) {
                    if (stringArray[n2].equalsIgnoreCase(stringArray2[1])) {
                        return true;
                    }
                    if (stringArray[n2].equalsIgnoreCase("." + stringArray2[1])) {
                        return true;
                    }
                }
                ++n;
            }
        }
        return false;
    }

    @Override
    public boolean isEnabled() {
        C04083_ait c04083_ait = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
        return c04083_ait.isEnabled() && c04083_ait.enableAdBlock.isTrue() && C04617_asx.isOnSkyblock();
    }

    private void aSZ() {
        Object object;
        InputStream inputStream;
        JsonObject jsonObject = this.axU();
        if (jsonObject == null) {
            inputStream = C07072_x.getResourceAsStream(bFT);
            if (inputStream != null) {
                try {
                    object = C07072_x.j(inputStream);
                    Throwable throwable = null;
                    try {
                        jsonObject = new JsonParser().parse((Reader)object).getAsJsonObject();
                    }
                    catch (Throwable throwable2) {
                        throwable = throwable2;
                        throw throwable2;
                    }
                    finally {
                        if (object != null) {
                            if (throwable != null) {
                                try {
                                    ((BufferedReader)object).close();
                                }
                                catch (Throwable throwable3) {
                                    throwable.addSuppressed(throwable3);
                                }
                            } else {
                                ((BufferedReader)object).close();
                            }
                        }
                    }
                }
                catch (Exception exception) {
                    LOGGER.error("An error occured while trying to load the banned skyblock websites! " + exception.getMessage(), (Throwable)exception);
                }
            } else {
                LOGGER.error("Unable to load load the banned skyblock websites file!");
            }
        }
        if (jsonObject == null) {
            return;
        }
        inputStream = jsonObject.get("bannedWebsites").getAsJsonArray();
        object = new ArrayList(inputStream.size());
        for (int i = 0; i < inputStream.size(); ++i) {
            String string = inputStream.get(i).getAsString();
            object.add(string.split("\\."));
        }
        this.bFU = object;
    }

    /*
     * Loose catch block
     * Enabled aggressive exception aggregation
     */
    private JsonObject axU() {
        block30: {
            HttpGet httpGet = new HttpGet("https://assets.badlion.net/mods/skyblockadblock.json");
            try {
                Throwable throwable = null;
                try (CloseableHttpResponse closeableHttpResponse = C07072_x.bAt().execute((HttpUriRequest)httpGet);){
                    HttpEntity httpEntity = closeableHttpResponse.getEntity();
                    Header header = httpEntity.getContentType();
                    if (header != null) {
                        try (BufferedReader bufferedReader = C07072_x.j(httpEntity.getContent());){
                            JsonObject jsonObject = new JsonParser().parse((Reader)bufferedReader).getAsJsonObject();
                            return jsonObject;
                        }
                    }
                    break block30;
                    {
                        catch (Throwable throwable2) {
                            throwable = throwable2;
                            throw throwable2;
                        }
                        catch (Throwable throwable3) {
                            throw throwable3;
                        }
                    }
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        return null;
    }

    static /* synthetic */ void a(C06549_b c06549_b) {
        c06549_b.aSZ();
    }
}

