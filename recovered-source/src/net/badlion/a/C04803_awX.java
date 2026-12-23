/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C04786_awG;
import net.badlion.a.C04802_awW;
import net.badlion.a.C04804_awY;
import net.badlion.a.C04805_awZ;
import net.badlion.a.C04859_axa;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06942_ab;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class C04803_awX {
    private static final Logger LOGGER = LogManager.getLogger(C04803_awX.class);
    public static final Map<String, C04803_awX> clr = new LinkedHashMap<String, C04803_awX>();
    public static String cls;

    public abstract C04786_awG v(C02425_VO var1);

    public abstract boolean a(C02425_VO var1, C04786_awG var2);

    public abstract String getName();

    public abstract String getExtension();

    public static C04786_awG s(File file) {
        try {
            C04803_awX c04803_awX;
            C02425_VO c02425_VO = C04805_awZ.t(file);
            if (c02425_VO.ej("Materials")) {
                String string = c02425_VO.getString("Materials");
                c04803_awX = clr.get(string);
                if (c04803_awX == null) {
                    throw new C04859_axa(string);
                }
            } else {
                c04803_awX = clr.get("Structure");
            }
            return c04803_awX.v(c02425_VO);
        }
        catch (Exception exception) {
            LOGGER.error("Failed to read schematic!", (Throwable)exception);
            return null;
        }
    }

    public static C04786_awG c(File file, String string) {
        return C04803_awX.s(new File(file, string));
    }

    public static boolean a(File file, String string, C04786_awG c04786_awG) {
        try {
            if (string == null) {
                string = cls;
            }
            if (!clr.containsKey(string)) {
                throw new C04859_axa(string);
            }
            C02425_VO c02425_VO = C05125_db.minecraft.Vq().adx();
            clr.get(string).a(c02425_VO, c04786_awG);
            File file2 = file.getParentFile();
            if (file2 != null) {
                file2.mkdirs();
            }
            try (DataOutputStream dataOutputStream = new DataOutputStream(new GZIPOutputStream(new FileOutputStream(file)));){
                c02425_VO.a("Schematic", dataOutputStream);
            }
            return true;
        }
        catch (Exception exception) {
            LOGGER.error("Failed to write schematic!", (Throwable)exception);
            return false;
        }
    }

    public static boolean a(File file, String string, String string2, C04786_awG c04786_awG) {
        return C04803_awX.a(new File(file, string), string2, c04786_awG);
    }

    public static void a(File file, String string, C04786_awG c04786_awG, C02374_UQ c02374_UQ) {
        boolean bl = C04803_awX.a(file, string, c04786_awG);
        String string2 = (bl ? C01883_LC.b("Successfully saved", new Object[0]) + " " : C01883_LC.b("There was a problem saving the schematic", new Object[0]) + " ") + file.getName() + ".";
        c02374_UQ.f(C06942_ab.mp(string2));
    }

    public static String kU(String string) {
        if (!clr.containsKey(string)) {
            LOGGER.warn("No format with id {}; returning invalid for name", (Object)string, (Object)new C04859_axa(string).fillInStackTrace());
            return "Invalid";
        }
        return clr.get(string).getName();
    }

    public static String getExtension(String string) {
        if (string == null) {
            string = cls;
        }
        if (!clr.containsKey(string)) {
            LOGGER.warn("No format with id {}; returning default extension", (Object)string, (Object)new C04859_axa(string).fillInStackTrace());
            string = cls;
        }
        return clr.get(string).getExtension();
    }

    static {
        clr.put("Alpha", new C04802_awW());
        if (C05125_db.getInstance().fr().ordinal() >= C02749_aBT.v1_12.ordinal()) {
            clr.put("Structure", new C04804_awY());
        }
        cls = "Alpha";
    }
}

