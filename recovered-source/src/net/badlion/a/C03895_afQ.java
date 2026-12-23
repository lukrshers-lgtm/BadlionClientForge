/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C02454_Vr;
import net.badlion.a.C03887_afI;
import net.badlion.a.C05125_db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class C03895_afQ
implements C02454_Vr.N03326_a {
    private static final Logger LOGGER = LogManager.getLogger(C03895_afQ.class);
    private final String bcc;
    private final String bcd;

    public C03895_afQ(String string) {
        this(string, "leave");
    }

    public C03895_afQ(String string, String string2) {
        this.bcc = string;
        this.bcd = string2;
    }

    @Override
    public String getCommandName() {
        return this.bcc;
    }

    @Override
    public int abL() {
        return 0;
    }

    @Override
    public String abM() {
        return "/" + this.bcc;
    }

    @Override
    public List<String> abN() {
        return new ArrayList<String>();
    }

    @Override
    public void i(String[] stringArray) {
        C03887_afI c03887_afI = C05125_db.getInstance().getWrapper().getActiveModProfile().getQuickPlay();
        if (stringArray.length == 0) {
            C05125_db.minecraft.UQ().dP("/" + this.bcd);
        } else if (stringArray.length == 1) {
            try {
                int n = Integer.parseInt(stringArray[0]);
                C05125_db.minecraft.UQ().dP("/swaplobby " + n);
            }
            catch (Exception exception) {
                C05125_db.minecraft.UQ().dP("/" + this.bcd + " " + stringArray[0]);
            }
        } else {
            try {
                int n = Integer.parseInt(stringArray[1]);
                C05125_db.minecraft.UQ().dP("/" + this.bcd + " " + stringArray[0]);
                c03887_afI.fW("/swaplobby " + n);
            }
            catch (NumberFormatException numberFormatException) {
                LOGGER.error(numberFormatException.getMessage());
            }
        }
    }

    @Override
    @NotNull
    public List<String> j(String[] stringArray) {
        return new ArrayList<String>();
    }

    @Override
    public boolean isEnabled() {
        C03887_afI c03887_afI = C05125_db.getInstance().getWrapper().getActiveModProfile().getQuickPlay();
        boolean bl = c03887_afI.axO();
        c03887_afI.eQ(false);
        return c03887_afI.isEnabled() && (c03887_afI.axV().isTrue() || bl) && C05125_db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().atB();
    }
}

