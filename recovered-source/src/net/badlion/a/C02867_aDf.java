/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.Reader;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import net.badlion.a.C02874_aDm;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C03445_aOa;
import net.badlion.a.C03450_aOf;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C02867_aDf {
    private static final Logger LOGGER = LogManager.getLogger(C02867_aDf.class);
    private Map<C03374_aNI, Map<String, C03445_aOa>> modelData;
    private final Map<C03374_aNI, Map<String, C02874_aDm>> cuz = new EnumMap<C03374_aNI, Map<String, C02874_aDm>>(C03374_aNI.class);

    public C02867_aDf() {
        this.modelData = new EnumMap<C03374_aNI, Map<String, C03445_aOa>>(C03374_aNI.class);
    }

    public void btR() {
        InputStream inputStream = C07072_x.getResourceAsStream("blc/cosmetics/models.json");
        if (inputStream == null) {
            LOGGER.info("ERROR: Unable to load cosmetic models json file! File is null");
            return;
        }
        try (BufferedReader bufferedReader = C07072_x.j(inputStream);){
            C03450_aOf c03450_aOf = (C03450_aOf)C05125_db.iR.fromJson((Reader)bufferedReader, C03450_aOf.class);
            this.modelData = c03450_aOf.bIH();
            this.btS();
            LOGGER.info("Loaded Models JSON!");
        }
        catch (FileNotFoundException fileNotFoundException) {
            LOGGER.info("ERROR: Unable to load cosmetic models json file! {}", (Object)fileNotFoundException.getMessage());
        }
        catch (Exception exception) {
            LOGGER.info("ERROR: Unable to load cosmetic models json file! {}", (Object)exception.getMessage());
            LOGGER.catching((Throwable)exception);
        }
    }

    private void btS() {
        for (Map.Entry<C03374_aNI, Map<String, C03445_aOa>> entry : this.modelData.entrySet()) {
            C03374_aNI c03374_aNI2 = entry.getKey();
            if (c03374_aNI2 == null) {
                LOGGER.info("ERROR: Null cosmetic type for model, verify models json file. Model data dump: {}", entry);
                continue;
            }
            for (Map.Entry<String, C03445_aOa> entry2 : entry.getValue().entrySet()) {
                C03445_aOa c03445_aOa = entry2.getValue();
                C02874_aDm c02874_aDm = new C02874_aDm(c03445_aOa);
                Map map = this.cuz.computeIfAbsent(c03374_aNI2, c03374_aNI -> new HashMap());
                map.put(entry2.getKey(), c02874_aDm);
                c02874_aDm.e(c03374_aNI2);
            }
        }
    }

    public C03445_aOa a(C03374_aNI c03374_aNI, String string) {
        Map<String, C03445_aOa> map = this.modelData.get((Object)c03374_aNI);
        if (map != null) {
            return map.get(string);
        }
        return null;
    }

    public Map<C03374_aNI, Map<String, C03445_aOa>> btT() {
        return this.modelData;
    }

    public Map<C03374_aNI, Map<String, C02874_aDm>> btU() {
        return this.cuz;
    }
}

