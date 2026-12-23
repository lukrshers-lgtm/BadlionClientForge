/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02464_WA;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.clientcommon.util.C06913_Z;
import net.badlion.clientcommon.util.C06942_ab;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Team;

public class C03552_aQb
implements C02464_WA {
    private final Team cWp;

    public C03552_aQb(Team team) {
        this.cWp = team;
    }

    @Override
    public String getName() {
        return this.cWp.getRegisteredName();
    }

    @Override
    public C02464_WA.N03337_a agm() {
        return C02464_WA.N03337_a.values()[this.cWp.getNameTagVisibility().ordinal()];
    }

    @Override
    public boolean a(C02464_WA c02464_WA) {
        return this.cWp.isSameTeam(((C03552_aQb)c02464_WA).cWp);
    }

    @Override
    public String bd(String string) {
        return this.cWp.formatString(string);
    }

    @Override
    public boolean agn() {
        return this.cWp.getSeeFriendlyInvisiblesEnabled();
    }

    @Override
    public C02489_WZ getColor() {
        return C02489_WZ.fromMinecraftEnum(((ScorePlayerTeam)this.cWp).getChatFormat());
    }

    @Override
    public C02555_Xm l(C02555_Xm c02555_Xm) {
        return C06942_ab.mr(this.bd(C06913_Z.F(c02555_Xm)));
    }

    @Override
    public void m(C02555_Xm c02555_Xm) {
        ((ScorePlayerTeam)this.cWp).setNamePrefix(C06913_Z.F(c02555_Xm));
    }

    @Override
    public void n(C02555_Xm c02555_Xm) {
        ((ScorePlayerTeam)this.cWp).setNameSuffix(C06913_Z.F(c02555_Xm));
    }

    public ScorePlayerTeam bJC() {
        return (ScorePlayerTeam)this.cWp;
    }

    @Override
    public /* synthetic */ Object ago() {
        return this.bJC();
    }
}

