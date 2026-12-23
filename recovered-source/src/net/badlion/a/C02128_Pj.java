/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Properties;
import java.util.Set;
import javax.imageio.ImageIO;
import net.badlion.a.C02127_Pi;
import net.badlion.a.C02475_WL;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C02128_Pj {
    private static final Logger LOGGER = LogManager.getLogger(C02128_Pj.class);
    private final int dimension;
    private final Set<Integer> aFy = new HashSet<Integer>();
    private final List<C02127_Pi> aFz = new ArrayList<C02127_Pi>();

    public C02128_Pj(int n) {
        this.dimension = n;
    }

    public void c(C02475_WL c02475_WL) {
        String[] stringArray;
        block0: for (String string : stringArray = new String[]{"optifine/sky/world", "mcpatcher/sky/world"}) {
            int n = -1;
            while (true) {
                if (!this.aFy.contains(n)) {
                    String string2 = string + this.dimension;
                    String string3 = "sky" + (n < 0 ? "" : Integer.valueOf(n));
                    Properties properties = this.a(c02475_WL, string2 + "/" + string3 + ".properties");
                    if (properties != null) {
                        this.a(c02475_WL, string2, string3, properties);
                        this.aFy.add(n);
                    } else if (n > 0) continue block0;
                }
                ++n;
            }
        }
    }

    private void a(C02475_WL c02475_WL, String string, String string2, Properties properties) {
        try {
            C02127_Pi c02127_Pi = new C02127_Pi(string, string2, properties);
            try (InputStream inputStream = c02475_WL.s(C05125_db.jd.dY(c02127_Pi.getSource()));){
                c02127_Pi.h(ImageIO.read(inputStream));
            }
            catch (FileNotFoundException fileNotFoundException) {
                LOGGER.error("Could not find sky texture: " + c02127_Pi.getSource());
            }
            catch (Exception exception) {
                LOGGER.error("Could not load sky texture!", (Throwable)exception);
            }
            this.aFz.add(c02127_Pi);
        }
        catch (Exception exception) {
            LOGGER.error("Could not load in custom sky map!", (Throwable)exception);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private Properties a(C02475_WL c02475_WL, String string) {
        Properties properties2 = new Properties();
        try (InputStream inputStream = c02475_WL.s(C05125_db.jd.dY(string));){
            if (inputStream == null) return null;
            properties2.load(inputStream);
            Properties properties = properties2;
            return properties;
        }
        catch (FileNotFoundException fileNotFoundException) {
            return null;
        }
        catch (Exception exception) {
            LOGGER.error("Could not load sky properties file!", (Throwable)exception);
        }
        return null;
    }

    public List<C02127_Pi> SH() {
        return this.aFz;
    }

    public int getDimension() {
        return this.dimension;
    }
}

