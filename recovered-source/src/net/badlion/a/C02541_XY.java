/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.awt.Color;
import java.util.Objects;
import net.badlion.a.C02358_UA;
import net.badlion.a.C02483_WT;
import net.badlion.a.C02538_XV;
import net.badlion.a.C02540_XX;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C04334_anf;
import net.badlion.a.RenderDirection;
import net.badlion.clientcommon.util.C06960_at;
import net.badlion.clientcommon.util.C06961_au;
import org.jetbrains.annotations.Nullable;

public interface C02541_XY {
    public C02540_XX alX();

    public C02541_XY a(C02599_Yd var1, C02554_Xl var2);

    public RenderDirection kD();

    public C06961_au alY();

    public C06961_au alZ();

    public C06960_at ama();

    public boolean amb();

    public boolean amc();

    public boolean amd();

    public boolean ame();

    public boolean amf();

    public int amg();

    public int amh();

    public RenderDirection g(C02554_Xl var1);

    public RenderDirection ami();

    public boolean amj();

    public boolean amk();

    public C02538_XV aml();

    public boolean amm();

    public boolean amn();

    public boolean amo();

    public boolean amp();

    public boolean amq();

    public int amr();

    public boolean ams();

    public boolean amt();

    public int h(C02554_Xl var1);

    public boolean amu();

    public boolean amv();

    @Nullable
    public C02538_XV amw();

    public boolean aat();

    public boolean amx();

    public boolean amy();

    public boolean amz();

    public C02483_WT amA();

    public String getPropertyValue(String var1);

    public Integer eS(String var1);

    public Object amB();

    public boolean c(C02541_XY var1);

    public boolean akL();

    public boolean amC();

    public long i(C02554_Xl var1);

    public String amD();

    public float b(C02599_Yd var1, C02554_Xl var2);

    public C04334_anf amE();

    default public boolean t(String string, String string2) {
        return Objects.equals(this.getPropertyValue(string), string2);
    }

    default public boolean u(String string, int n) {
        return Objects.equals(this.eS(string), n);
    }

    public Color a(C02358_UA var1);

    public boolean amF();
}

