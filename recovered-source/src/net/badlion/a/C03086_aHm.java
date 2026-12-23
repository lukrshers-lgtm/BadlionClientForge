/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.io.IOUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.io.BufferedReader;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.badlion.a.C03092_aHs;
import net.badlion.clientcommon.util.C07072_x;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C03086_aHm {
    private static final Logger LOGGER = LogManager.getLogger(C03086_aHm.class);

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public C03092_aHs lK(String string) {
        InputStream inputStream = C07072_x.getResourceAsStream(string);
        try {
            BufferedReader bufferedReader = C07072_x.j(inputStream);
            int n = 0;
            int n2 = 0;
            String string2 = "";
            ArrayList<C03092_aHs.N04060_b> arrayList = new ArrayList<C03092_aHs.N04060_b>();
            ArrayList<C03092_aHs.N04059_a> arrayList2 = new ArrayList<C03092_aHs.N04059_a>();
            block7: while (true) {
                Object object;
                try {
                    String string3;
                    while ((string3 = bufferedReader.readLine()) != null) {
                        if (string3.isEmpty() || string3.startsWith("commandline") || string3.startsWith("}")) continue;
                        if (string3.startsWith("MD5Version")) {
                            if (Integer.parseInt(string3.split("\\s+")[1]) != 10) {
                                System.out.println("Incorrect MD5Version used");
                            }
                            continue block7;
                        }
                        if (string3.startsWith("numJoints")) {
                            n = Integer.parseInt(string3.split("\\s+")[1]);
                            continue block7;
                        }
                        if (string3.startsWith("numMeshes")) {
                            n2 = Integer.parseInt(string3.split("\\s+")[1]);
                            continue block7;
                        }
                        if (string3.startsWith("joints {")) {
                            for (int i = 0; i < n; ++i) {
                                object = bufferedReader.readLine();
                                arrayList2.add(new C03092_aHs.N04059_a((String)object));
                            }
                            continue block7;
                        }
                        if (!string3.startsWith("mesh {")) continue block7;
                        ArrayList<C03092_aHs.N04062_d> arrayList3 = new ArrayList<C03092_aHs.N04062_d>();
                        object = new ArrayList();
                        ArrayList<C03092_aHs.N04063_e> arrayList4 = new ArrayList<C03092_aHs.N04063_e>();
                        String string4 = bufferedReader.readLine();
                        while (!string4.startsWith("}")) {
                            int n3;
                            String[] stringArray = string4.split("\\s+");
                            if (string4.isEmpty()) {
                                string4 = bufferedReader.readLine();
                                continue;
                            }
                            if (stringArray[1].equals("shader")) {
                                string2 = stringArray[2].replace("\"", "").toLowerCase(Locale.ROOT);
                            } else if (stringArray[1].equals("numverts")) {
                                int n4 = Integer.parseInt(stringArray[2]);
                                for (n3 = 0; n3 < n4; ++n3) {
                                    string4 = bufferedReader.readLine();
                                    arrayList3.add(new C03092_aHs.N04062_d(string4));
                                }
                            } else if (stringArray[1].equals("numtris")) {
                                int n5 = Integer.parseInt(stringArray[2]);
                                for (n3 = 0; n3 < n5; ++n3) {
                                    string4 = bufferedReader.readLine();
                                    object.add(new C03092_aHs.N04061_c(string4));
                                }
                            } else if (stringArray[1].equals("numweights")) {
                                int n6 = Integer.parseInt(stringArray[2]);
                                for (n3 = 0; n3 < n6; ++n3) {
                                    string4 = bufferedReader.readLine();
                                    arrayList4.add(new C03092_aHs.N04063_e(string4));
                                }
                            }
                            string4 = bufferedReader.readLine();
                        }
                        arrayList.add(new C03092_aHs.N04060_b(string2, arrayList3, (List<C03092_aHs.N04061_c>)object, arrayList4));
                        if (arrayList.size() == n2) {
                            C03092_aHs c03092_aHs = new C03092_aHs(n, n2, arrayList2, arrayList);
                            return c03092_aHs;
                        }
                        continue block7;
                    }
                    break;
                }
                catch (Exception exception) {
                    LOGGER.error("Unable to parse MD5 mesh model from file " + string);
                    exception.printStackTrace();
                    object = null;
                    return object;
                }
            }
            LOGGER.error("Unable to parse MD5 mesh model from file " + string);
            C03092_aHs c03092_aHs = null;
            return c03092_aHs;
        }
        finally {
            IOUtils.closeQuietly((InputStream)inputStream);
        }
    }
}

