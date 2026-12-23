/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.io.BufferedReader;
import java.io.InputStream;
import java.util.ArrayList;
import net.badlion.a.C03088_aHo;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C03085_aHl {
    private static final Logger LOGGER = LogManager.getLogger(C03085_aHl.class);

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public C03088_aHo lJ(String string) {
        InputStream inputStream = C07072_x.getResourceAsStream(string);
        if (inputStream == null) {
            LOGGER.error("Failed loading animation model for the following location: " + string);
            return null;
        }
        BufferedReader bufferedReader = C07072_x.j(inputStream);
        try {
            int n = 0;
            int n2 = 0;
            int n3 = 0;
            int n4 = 0;
            ArrayList<C03088_aHo.N04054_d> arrayList = new ArrayList<C03088_aHo.N04054_d>();
            ArrayList<C03088_aHo.N04052_b> arrayList2 = new ArrayList<C03088_aHo.N04052_b>();
            ArrayList<C03088_aHo.N04051_a> arrayList3 = new ArrayList<C03088_aHo.N04051_a>();
            ArrayList<C03088_aHo.N04053_c> arrayList4 = new ArrayList<C03088_aHo.N04053_c>();
            block9: while (true) {
                try {
                    String string2;
                    while ((string2 = bufferedReader.readLine()) != null) {
                        if (string2.isEmpty() || string2.startsWith("commandline") || string2.startsWith("}")) continue;
                        if (string2.startsWith("MD5Version")) {
                            if (Integer.parseInt(string2.split("\\s+")[1]) != 10) {
                                System.out.println("Incorrect MD5Version used");
                            }
                        } else if (string2.startsWith("numFrames")) {
                            n = Integer.parseInt(string2.split("\\s+")[1]);
                        } else if (string2.startsWith("numJoints")) {
                            n2 = Integer.parseInt(string2.split("\\s+")[1]);
                        } else if (string2.startsWith("frameRate")) {
                            n4 = Integer.parseInt(string2.split("\\s+")[1]);
                        } else if (string2.startsWith("numAnimatedComponents")) {
                            n3 = Integer.parseInt(string2.split("\\s+")[1]);
                        } else if (string2.startsWith("hierarchy {")) {
                            for (int i = 0; i < n2; ++i) {
                                string2 = bufferedReader.readLine();
                                arrayList.add(new C03088_aHo.N04054_d(string2));
                            }
                        } else if (string2.startsWith("bounds {")) {
                            for (int i = 0; i < n; ++i) {
                                string2 = bufferedReader.readLine();
                                arrayList2.add(new C03088_aHo.N04052_b(string2));
                            }
                        } else if (string2.startsWith("baseframe {")) {
                            for (int i = 0; i < n2; ++i) {
                                string2 = bufferedReader.readLine();
                                arrayList3.add(new C03088_aHo.N04051_a(string2));
                            }
                        } else if (string2.startsWith("frame ")) {
                            ArrayList<Float> arrayList5 = new ArrayList<Float>();
                            while (arrayList5.size() != n3) {
                                string2 = bufferedReader.readLine();
                                for (String string3 : string2.split("\\s+")) {
                                    try {
                                        arrayList5.add(Float.valueOf(Float.parseFloat(string3)));
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        // empty catch block
                                    }
                                }
                            }
                            arrayList4.add(new C03088_aHo.N04053_c(arrayList5));
                            if (arrayList4.size() == n) {
                                C03088_aHo c03088_aHo = new C03088_aHo(n, n2, n4, n3, arrayList, arrayList2, arrayList3, arrayList4);
                                return c03088_aHo;
                            }
                        }
                        continue block9;
                    }
                    break;
                }
                catch (Exception exception) {
                    LOGGER.error("Unable to parse MD5 animation model from files " + string);
                    exception.printStackTrace();
                    C03088_aHo c03088_aHo = null;
                    return c03088_aHo;
                }
            }
            LOGGER.error("Unable to parse MD5 animation model from file " + string);
            C03088_aHo c03088_aHo = null;
            return c03088_aHo;
        }
        finally {
            C07072_x.M(inputStream);
        }
    }
}

