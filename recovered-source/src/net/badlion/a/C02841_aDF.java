/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.joml.Vector2f
 *  org.joml.Vector3f
 */
package net.badlion.a;

import java.io.BufferedReader;
import java.util.ArrayList;
import net.badlion.a.C02473_WJ;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02891_aEC;
import net.badlion.a.C02893_aEE;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector2f;
import org.joml.Vector3f;

public class C02841_aDF {
    private static final Logger LOGGER = LogManager.getLogger(C02841_aDF.class);

    private C02841_aDF() {
    }

    private static Vector2f r(String string, boolean bl) {
        String[] stringArray = string.split(" ");
        float f2 = Float.parseFloat(stringArray[1]);
        float f3 = Float.parseFloat(stringArray[2]);
        return new Vector2f(f2, bl ? 1.0f - f3 : f3);
    }

    private static Vector3f lC(String string) {
        String[] stringArray = string.split(" ");
        float f2 = Float.parseFloat(stringArray[1]);
        float f3 = Float.parseFloat(stringArray[2]);
        float f4 = Float.parseFloat(stringArray[3]);
        return new Vector3f(f2, f3, f4);
    }

    private static Vector3f lD(String string) {
        String[] stringArray = string.split(" ");
        float f2 = Float.parseFloat(stringArray[1]);
        float f3 = Float.parseFloat(stringArray[2]);
        float f4 = Float.parseFloat(stringArray[3]);
        return new Vector3f(f2, f3, f4);
    }

    private static C02891_aEC a(boolean bl, boolean bl2, String string) {
        String[] stringArray = string.split(" ");
        int[] nArray = new int[]{Integer.parseInt(stringArray[1].split("/")[0]), Integer.parseInt(stringArray[2].split("/")[0]), Integer.parseInt(stringArray[3].split("/")[0])};
        if (bl2) {
            int[] nArray2 = new int[4];
            nArray2[0] = Integer.parseInt(stringArray[1].split("/")[1]);
            nArray2[1] = Integer.parseInt(stringArray[2].split("/")[1]);
            nArray2[2] = Integer.parseInt(stringArray[3].split("/")[1]);
            int[] nArray3 = new int[4];
            nArray3[0] = Integer.parseInt(stringArray[1].split("/")[2]);
            nArray3[1] = Integer.parseInt(stringArray[2].split("/")[2]);
            nArray3[2] = Integer.parseInt(stringArray[3].split("/")[2]);
            return new C02891_aEC(nArray, nArray3, nArray2, null);
        }
        if (bl) {
            int[] nArray4 = new int[4];
            nArray4[0] = Integer.parseInt(stringArray[1].split("/")[2]);
            nArray4[1] = Integer.parseInt(stringArray[2].split("/")[2]);
            nArray4[2] = Integer.parseInt(stringArray[3].split("/")[2]);
            return new C02891_aEC(nArray, nArray4);
        }
        return new C02891_aEC(nArray);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static C02893_aEE e(C02474_WK c02474_WK, boolean bl) {
        C02473_WJ c02473_WJ = C05125_db.minecraft.UO().o(c02474_WK);
        if (c02473_WJ == null) {
            LOGGER.error("Unable to load model: {}", (Object)c02474_WK.ait());
            return null;
        }
        try (BufferedReader bufferedReader = C07072_x.j(c02473_WJ.getInputStream());){
            String[] stringArray;
            String string;
            ArrayList<Vector3f> arrayList = new ArrayList<Vector3f>();
            ArrayList<Vector2f> arrayList2 = new ArrayList<Vector2f>();
            ArrayList<Vector3f> arrayList3 = new ArrayList<Vector3f>();
            ArrayList<C02891_aEC> arrayList4 = new ArrayList<C02891_aEC>();
            while ((string = bufferedReader.readLine()) != null) {
                String string2;
                if (string.isEmpty() || string.charAt(0) == '#') continue;
                stringArray = string.split(" ");
                switch (string2 = stringArray[0]) {
                    case "v": {
                        arrayList.add(C02841_aDF.lC(string));
                        break;
                    }
                    case "vn": {
                        arrayList3.add(C02841_aDF.lD(string));
                        break;
                    }
                    case "f": {
                        arrayList4.add(C02841_aDF.a(!arrayList3.isEmpty(), !arrayList2.isEmpty(), string));
                        break;
                    }
                    case "vt": {
                        arrayList2.add(C02841_aDF.r(string, bl));
                        break;
                    }
                }
            }
            stringArray = new C02893_aEE(arrayList, arrayList2, arrayList3, arrayList4);
            return stringArray;
        }
        catch (Exception exception) {
            LOGGER.catching((Throwable)exception);
            return null;
        }
    }
}

