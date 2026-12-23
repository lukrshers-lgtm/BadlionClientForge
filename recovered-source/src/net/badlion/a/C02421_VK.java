/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02555_Xm;

public interface C02421_VK {
    public void ec(String var1);

    public void ed(String var1);

    public void ee(String var1);

    public void i(C02555_Xm var1);

    public void setVersion(int var1);

    public void ef(String var1);

    public void i(BufferedImage var1);

    public void eg(String var1);

    public void eh(String var1);

    public void dH(boolean var1);

    public void o(long var1);

    public void dI(boolean var1);

    public void cW(int var1);

    public void dJ(boolean var1);

    public String getServerName();

    public String Vz();

    public String add();

    public C02555_Xm ade();

    public int getVersion();

    public String adf();

    public BufferedImage adg();

    public String adh();

    public String adi();

    public boolean adj();

    public long adk();

    public boolean adl();

    public int adm();

    public boolean adn();

    public N03291_a ado();

    public N03292_b adp();

    public void connect();

    public boolean adq();

    public static enum N03292_b {
        ENABLED(C01883_LC.cW("Enabled")),
        DISABLED(C01883_LC.cW("Disabled")),
        PROMPT(C01883_LC.cW("Prompt"));

        private final String message;

        private N03292_b(String string2) {
            this.message = string2;
        }

        public String getMessage() {
            return C01883_LC.translate(this.message, new Object[0]);
        }
    }

    public static enum N03291_a {
        NORMAL,
        LAN_DETECTED,
        LAN_SCANNING;

    }
}

