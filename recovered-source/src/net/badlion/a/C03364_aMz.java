/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02425_VO;
import net.badlion.a.C02426_VP;

abstract class C03364_aMz {
    private final String[] cQJ;
    private boolean cQn;

    C03364_aMz(String string) {
        this.cQJ = string.split("\\.");
    }

    void invert() {
        this.cQn ^= true;
    }

    protected abstract boolean a(C02425_VO var1, String var2);

    protected abstract boolean b(C02426_VP var1, int var2);

    boolean y(C02425_VO c02425_VO) {
        Boolean bl;
        block6: {
            Object object = this.Z(c02425_VO);
            String string = this.cQJ[this.cQJ.length - 1];
            bl = null;
            try {
                if (object instanceof C02426_VP) {
                    C02426_VP c02426_VP = (C02426_VP)object;
                    if ("*".equals(string)) {
                        for (int i = 0; i < c02426_VP.adB(); ++i) {
                            if (!this.b(c02426_VP, i)) continue;
                            bl = true;
                            break block6;
                        }
                        break block6;
                    }
                    bl = this.b(c02426_VP, Integer.parseInt(string));
                    break block6;
                }
                bl = this.a((C02425_VO)object, string);
            }
            catch (Exception exception) {
                return false;
            }
        }
        if (bl == null) {
            return false;
        }
        return bl ^ this.cQn;
    }

    private Object Z(Object object) {
        Object object2 = object;
        for (int i = 0; i < this.cQJ.length - 1; ++i) {
            Object object3;
            if (object2 == null) {
                return null;
            }
            String string = this.cQJ[i];
            if (object2 instanceof C02425_VO) {
                object3 = (C02425_VO)object2;
                if (object3.m(string, 10)) {
                    object2 = object3.en(string);
                    continue;
                }
                if (object3.m(string, 9)) {
                    object2 = object3.em(string);
                    continue;
                }
                return null;
            }
            if (object2 instanceof C02426_VP) {
                object3 = (C02426_VP)object2;
                try {
                    object2 = object3.da(Integer.parseInt(string));
                    continue;
                }
                catch (Exception exception) {
                    return null;
                }
            }
            return null;
        }
        return object2;
    }
}

