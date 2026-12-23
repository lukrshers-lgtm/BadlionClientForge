/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.List;
import net.badlion.a.C02426_VP;
import net.badlion.a.C02437_Va;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02448_Vl;
import net.badlion.a.C02501_Wl;
import net.badlion.a.C02507_Wr;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C04499_aql;

public interface C02508_Ws {
    public int getWidth();

    public int getHeight();

    public C02501_Wl afK();

    public boolean isButtonOccludedByOtherGui(int var1, int var2);

    public boolean afL();

    public C02426_VP afM();

    public int afN();

    public boolean afO();

    public boolean afP();

    public C02437_Va afQ();

    public C02507_Wr afR();

    public boolean afS();

    public void dp(int var1);

    public void L(int var1, int var2, int var3);

    public C02444_Vh bb(int var1, int var2);

    public C02448_Vl afT();

    public void a(int var1, int var2, List<String> var3);

    @C02746_aBQ
    public int getGuiLeft();

    public int afU();

    public boolean afV();

    public void afW();

    public void handleKeyPressOnState(C04499_aql var1, char var2, int var3);

    public void handleMousePressOnState(C04499_aql var1, int var2, int var3, int var4);

    public void setHoveredSlot(int var1);

    public boolean afX();

    public String afY();

    public Object afZ();

    public int dq(int var1);
}

