/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import java.io.File;
import java.util.List;
import net.badlion.a.C02361_UD;
import net.badlion.a.C02362_UE;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class C02360_UC {
    protected static final Logger LOGGER = LogManager.getLogger(C02360_UC.class);

    protected void a(List<C02361_UD> list, File file, String string) {
        File[] fileArray;
        String string2 = string == null ? file.getName() : string + "/" + file.getName();
        boolean bl = file.isDirectory();
        this.a(list, string2, bl);
        if (bl && (fileArray = file.listFiles()) != null) {
            for (File file2 : fileArray) {
                this.a(list, file2, string2);
            }
        }
    }

    protected void a(List<C02361_UD> list, String string, boolean bl) {
        C02361_UD.N03224_a n03224_a = this.a(bl, string);
        String[] stringArray = string.split("/");
        List<C02361_UD> list2 = list;
        int n = 0;
        for (String string2 : stringArray) {
            boolean bl2 = false;
            for (C02361_UD c02361_UD : list2) {
                if (c02361_UD.Wq() != C02361_UD.N03224_a.DIRECTORY || !c02361_UD.getName().equals(string2)) continue;
                list2 = c02361_UD.getChildren();
                bl2 = true;
                break;
            }
            if (!bl2) {
                Object object;
                if (n != stringArray.length - 1) {
                    object = new C02361_UD(string2, C02361_UD.N03224_a.DIRECTORY);
                    list2.add((C02361_UD)object);
                    list2 = ((C02361_UD)object).getChildren();
                } else {
                    object = new C02361_UD(string2, n03224_a);
                    list2.add((C02361_UD)object);
                }
            }
            ++n;
        }
    }

    public C02361_UD.N03224_a a(boolean bl, String string) {
        if (bl) {
            return C02361_UD.N03224_a.DIRECTORY;
        }
        if (string.endsWith(".mcfunction")) {
            return C02361_UD.N03224_a.MC_FUNCTION;
        }
        if (string.endsWith(".json")) {
            return C02361_UD.N03224_a.JSON;
        }
        if (string.endsWith(".png")) {
            return C02361_UD.N03224_a.PNG;
        }
        if (string.endsWith(".mcmeta")) {
            return C02361_UD.N03224_a.MCMETA;
        }
        return C02361_UD.N03224_a.UNKNOWN;
    }

    public abstract List<C02362_UE> Wo();

    public abstract List<C02361_UD> d(C02362_UE var1);

    public abstract String a(C02362_UE var1, String var2);

    public abstract boolean a(C02362_UE var1, String var2, String var3);

    public abstract boolean a(C02362_UE var1, C02361_UD var2, String var3);

    public abstract boolean b(C02362_UE var1, C02361_UD var2);

    public abstract void reload();
}

