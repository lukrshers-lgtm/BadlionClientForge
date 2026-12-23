/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import net.badlion.a.C03326_aMN;
import net.badlion.a.C03331_aMS;
import net.badlion.a.C03332_aMT;
import net.badlion.a.C03335_aMW;
import net.badlion.a.C03392_aNa;
import net.badlion.a.C04963_azY;
import org.jetbrains.annotations.Nullable;

public class C03336_aMX {
    public C03392_aNa cRP;
    public final File cRQ;
    public final C03326_aMN cRD;
    @Nullable
    public final C04963_azY cRR;
    private final C03332_aMT cRS = new C03332_aMT();
    public boolean cRT = true;
    public boolean cRU = false;
    public String cQe;
    public C03335_aMW cRV;
    public String cRW;
    public String[] cRX;
    public boolean cRY = false;
    public int cRZ = 0;
    public final Map<String, String> cSa = new HashMap<String, String>();

    public C03336_aMX(File file, C03326_aMN c03326_aMN, String string, C03335_aMW c03335_aMW, @Nullable C04963_azY c04963_azY) {
        this.cRQ = file;
        this.cRD = c03326_aMN;
        this.cQe = string;
        this.cRV = c03335_aMW;
        this.cRR = c04963_azY;
    }

    public void a(C03331_aMS c03331_aMS) {
        this.cRS.a(c03331_aMS);
    }

    public Set<C03331_aMS> bGU() {
        return this.cRS.getOptions();
    }
}

