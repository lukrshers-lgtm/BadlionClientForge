/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C02520_XD;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C05185_ei {
    private static final Logger LOGGER = LogManager.getLogger(C05185_ei.class);
    private File file;
    private Map<String, String> values = new HashMap<String, String>();

    public void e(File file) {
        this.file = file;
        this.values = this.jT();
        LOGGER.info("Vanilla configuration was loaded!");
        if (this.values != null && !C05125_db.getInstance().fr().is1_14AndUp()) {
            this.jS();
            LOGGER.info("Key codes from LWJGL3 were fixed!");
        }
    }

    private void jS() {
        boolean bl = false;
        for (Map.Entry<String, String> entry : this.values.entrySet()) {
            if (entry.getKey().startsWith("key")) {
                int n = C02520_XD.eI(entry.getValue());
                if (n == -1) continue;
                entry.setValue(String.valueOf(n));
                bl = true;
                continue;
            }
            if (!entry.getKey().equals("version") || C05125_db.getInstance().fr().compareTo(C02749_aBT.v1_12) >= 0) continue;
            entry.setValue("0");
        }
        if (bl) {
            this.d(this.values);
        }
    }

    public Map<String, String> jT() {
        if (!this.file.exists()) {
            return null;
        }
        HashMap<String, String> hashMap = new HashMap<String, String>();
        try (BufferedReader bufferedReader = C07072_x.a(this.file, 0x100000L);){
            String string;
            while ((string = bufferedReader.readLine()) != null) {
                String[] stringArray = string.split(":", 2);
                if (stringArray.length != 2) continue;
                hashMap.put(stringArray[0], stringArray[1]);
            }
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return null;
        }
        return hashMap;
    }

    @C02746_aBQ
    public void save() {
        if (this.values == null) {
            return;
        }
        HashMap<String, String> hashMap = new HashMap<String, String>(this.values);
        Map<String, String> map = this.jT();
        if (map == null) {
            return;
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if (C05125_db.getInstance().fr().is1_14AndUp() && "fullscreenResolution".equals(entry.getKey()) || map.containsKey(entry.getKey())) continue;
            map.put((String)entry.getKey(), (String)entry.getValue());
        }
        this.d(map);
        LOGGER.info("Vanilla configuration was normalized!");
    }

    public void d(Map<String, String> map) {
        try {
            ArrayList<String> arrayList = new ArrayList<String>();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                arrayList.add(entry.getKey() + ":" + entry.getValue());
            }
            Collections.sort(arrayList);
            Files.write(this.file.toPath(), arrayList, StandardCharsets.UTF_8, new OpenOption[0]);
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }
}

