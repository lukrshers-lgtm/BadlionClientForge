/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.File;
import net.badlion.a.C02433_VW;
import net.badlion.a.C02528_XL;
import net.badlion.a.C03473_aPB;
import net.minecraft.util.ScreenShotHelper;

public class C03527_aQC
extends C02528_XL {
    @Override
    public void a(File file, String string, int n, int n2, C02433_VW c02433_VW, boolean bl) {
        ScreenShotHelper.saveScreenshot(file, string, n, n2, ((C03473_aPB)c02433_VW).bJs(), bl);
    }
}

