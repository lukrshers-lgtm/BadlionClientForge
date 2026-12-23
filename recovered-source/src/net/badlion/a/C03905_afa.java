/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Cache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  org.apache.http.Header
 *  org.apache.http.HttpEntity
 *  org.apache.http.client.methods.CloseableHttpResponse
 *  org.apache.http.client.methods.HttpGet
 *  org.apache.http.client.methods.HttpUriRequest
 *  org.apache.http.util.EntityUtils
 */
package net.badlion.a;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C03849_aeX;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.util.EntityUtils;

public class C03905_afa {
    private final Cache<String, String> baS = Caffeine.newBuilder().expireAfterAccess(10L, TimeUnit.MINUTES).build();
    private final Cache<String, ArrayList<C03849_aeX>> baT = Caffeine.newBuilder().expireAfterAccess(10L, TimeUnit.MINUTES).build();

    public ArrayList<C03849_aeX> fJ(String string) {
        ArrayList<C03849_aeX> arrayList = new ArrayList<C03849_aeX>();
        String string2 = this.fL(string);
        if (string2 == null || string2.isEmpty()) {
            arrayList.add(new C03849_aeX((Object)((Object)C02489_WZ.RED) + C01883_LC.b("No names found for \"{0}\"", string), -1L));
            return arrayList;
        }
        arrayList = this.fK(string2);
        return arrayList;
    }

    public ArrayList<C03849_aeX> fK(String string) {
        ArrayList<C03849_aeX> arrayList = new ArrayList<C03849_aeX>();
        ArrayList arrayList2 = (ArrayList)this.baT.getIfPresent((Object)string);
        if (arrayList2 != null) {
            return arrayList2;
        }
        String string2 = this.fM("https://api.mojang.com/user/profiles/" + string + "/names");
        JsonArray jsonArray = new JsonParser().parse(string2).getAsJsonArray();
        if (jsonArray.size() == 0) {
            return arrayList;
        }
        for (int i = jsonArray.size() - 1; i >= 0; --i) {
            JsonObject jsonObject = jsonArray.get(i).getAsJsonObject();
            String string3 = jsonObject.get("name").getAsString();
            Long l = -1L;
            if (jsonObject.get("changedToAt") != null) {
                l = jsonObject.get("changedToAt").getAsLong();
            }
            arrayList.add(new C03849_aeX(string3, l));
        }
        this.baT.put((Object)string, arrayList);
        return arrayList;
    }

    private String fL(String string) {
        String string2 = (String)this.baS.getIfPresent((Object)string);
        if (string2 != null) {
            return string2;
        }
        String string3 = this.fM("https://api.mojang.com/users/profiles/minecraft/" + string);
        if (string3.isEmpty()) {
            return null;
        }
        JsonElement jsonElement = new JsonParser().parse(string3);
        String string4 = jsonElement.getAsJsonObject().get("id").getAsString();
        this.baS.put((Object)string, (Object)string4);
        return string4;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private String fM(String string) {
        HttpGet httpGet = new HttpGet(string);
        try (CloseableHttpResponse closeableHttpResponse = C07072_x.bAt().execute((HttpUriRequest)httpGet);){
            String string3;
            HttpEntity httpEntity = closeableHttpResponse.getEntity();
            Header header = httpEntity.getContentType();
            if (header == null) return "";
            String string2 = string3 = EntityUtils.toString((HttpEntity)httpEntity);
            return string2;
        }
        catch (Exception exception) {
            // empty catch block
        }
        return "";
    }
}

