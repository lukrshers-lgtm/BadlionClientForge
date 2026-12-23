/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import net.badlion.a.C03331_aMS;
import net.badlion.a.C04963_azY;
import net.badlion.clientcommon.util.Pair;
import org.jetbrains.annotations.Nullable;

public class C03338_aMZ {
    public static final Set<String> cSb = new HashSet<String>(Arrays.asList("shadowMapResolution", "shadowDistance", "shadowDistanceRenderMul", "shadowIntervalSize", "generateShadowMipmap", "generateShadowColorMipmap", "shadowHardwareFiltering", "shadowHardwareFiltering0", "shadowHardwareFiltering1", "shadowtex0Mipmap", "shadowtexMipmap", "shadowtex1Mipmap", "shadowcolor0Mipmap", "shadowColor0Mipmap", "shadowcolor1Mipmap", "shadowColor1Mipmap", "shadowtex0Nearest", "shadowtexNearest", "shadow0MinMagNearest", "shadowtex1Nearest", "shadow1MinMagNearest", "shadowcolor0Nearest", "shadowColor0Nearest", "shadowColor0MinMagNearest", "shadowcolor1Nearest", "shadowColor1Nearest", "shadowColor1MinMagNearest", "wetnessHalflife", "drynessHalflife", "eyeBrightnessHalflife", "centerDepthHalflife", "sunPathRotation", "ambientOcclusionLevel", "superSamplingLevel", "noiseTextureResolution"));

    public C03331_aMS nj(String string) {
        int n;
        Object object;
        if (!string.contains("#define") && !string.contains("const")) {
            return null;
        }
        String[] stringArray = string.split("//");
        String string2 = null;
        String string3 = null;
        String string4 = null;
        boolean bl = false;
        for (String string5 : stringArray) {
            if ((string5 = string5.replaceAll("\\s+", " ").trim()).isEmpty()) continue;
            if (string2 == null) {
                String[] stringArray2 = string5.split("\\s+");
                object = stringArray2[0];
                if (((String)object).startsWith("#define")) {
                    if (stringArray2.length == 1) {
                        return null;
                    }
                    string2 = stringArray2[1];
                    string2 = string2.replaceAll("\\s+", "");
                    string3 = stringArray2.length == 2 ? (string.startsWith("//") ? "OFF" : "ON") : stringArray2[2];
                    string3 = string3.replaceAll("\\s+", "");
                    bl = stringArray2.length == 2;
                } else if (((String)object).startsWith("const")) {
                    stringArray2 = string5.split("=");
                    if (stringArray2.length == 1) {
                        return null;
                    }
                    String[] stringArray3 = stringArray2[0];
                    String[] stringArray4 = stringArray3.split("\\s+");
                    if (stringArray4.length < 3) {
                        return null;
                    }
                    string2 = stringArray4[2].replaceAll("\\s+", "");
                    String string6 = stringArray2[1];
                    int n2 = string6.indexOf(";");
                    if (n2 == -1) {
                        return null;
                    }
                    string3 = string6.substring(0, n2).replaceAll("\\s+", "");
                }
            }
            string4 = string4 == null ? string5 : string4 + "//" + string5;
        }
        if (string2 == null) {
            return null;
        }
        string4 = string4.replaceAll("\\s+", " ").trim();
        int n3 = n = bl ? -1 : string4.indexOf(string3);
        if (n != -1) {
            string4 = string4.substring(n + string3.length());
        } else {
            n = string4.indexOf(string2);
            if (n != -1) {
                string4 = string4.substring(n + string2.length());
            }
        }
        Object object2 = null;
        if (!bl) {
            if (!string4.contains("[") || !string4.contains("]")) {
                return null;
            }
            String string7 = string4.substring(string4.lastIndexOf("[") + 1);
            int n4 = string7.indexOf("]");
            if (n4 == -1) {
                return null;
            }
            string7 = string7.substring(0, n4);
            string4 = string4.replace(string7, "").replaceAll("\\s+", " ").replace("[]", "");
            string7 = string7.replaceAll("\\s+", " ").trim();
            object2 = string7.split("\\s+");
            boolean bl2 = false;
            for (String string6 : object2) {
                if (!string3.equals(string6)) continue;
                bl2 = true;
                break;
            }
            if (!bl2) {
                object = new String[((String[])object2).length + 1];
                object[0] = string3;
                System.arraycopy(object2, 0, object, 1, ((String[])object2).length);
                object2 = object;
            }
            object = new ArrayList();
            for (String string8 : object2) {
                if (object.contains(string8)) continue;
                object.add(string8);
            }
            object2 = object.toArray(new String[0]);
        }
        string4 = string4.replaceAll("\\s+", " ").trim();
        while (string4.startsWith(";")) {
            string4 = string4.substring(1);
        }
        while (string4.startsWith("//")) {
            string4 = string4.substring(2);
        }
        if (string4.isEmpty()) {
            string4 = null;
        }
        return new C03331_aMS(string2, string3, string4, (String[])object2);
    }

    @Nullable
    public Pair<String, C03331_aMS> a(String string, @Nullable C04963_azY c04963_azY) {
        C03331_aMS c03331_aMS = this.nj(string = string.trim());
        if (c03331_aMS != null) {
            if (c04963_azY != null) {
                String string2 = c04963_azY.ac(c03331_aMS.fieldName, c03331_aMS.defaultValue);
                c03331_aMS.setValue(string2);
                if (!c03331_aMS.defaultValue.equals(string2)) {
                    if (c03331_aMS.cRK == null) {
                        boolean bl = "ON".equals(string2);
                        boolean bl2 = string.startsWith("//");
                        if (bl && bl2) {
                            string = string.substring(2);
                        } else if (!bl && !bl2) {
                            string = "//" + string;
                        }
                    } else {
                        String[] stringArray = string.split("\\s+");
                        int n = 2;
                        if ("const".equals(stringArray[0])) {
                            for (int i = n; i < stringArray.length; ++i) {
                                String string3 = stringArray[i];
                                if ("=".equals(string3)) {
                                    n = i + 1;
                                    break;
                                }
                                if (!"=".startsWith(string3)) continue;
                                n = i;
                                break;
                            }
                        }
                        StringBuilder stringBuilder = new StringBuilder();
                        for (int i = 0; i < stringArray.length; ++i) {
                            String string4 = stringArray[i];
                            if (i == n) {
                                boolean bl = string4.startsWith("=");
                                boolean bl3 = string4.endsWith(";");
                                string4 = string2;
                                if (bl) {
                                    string4 = "=" + string4;
                                }
                                if (bl3) {
                                    string4 = string4 + ";";
                                }
                            }
                            stringBuilder.append(string4).append(" ");
                        }
                        string = stringBuilder.toString();
                    }
                }
            }
            return Pair.of(string, c03331_aMS);
        }
        return null;
    }
}

