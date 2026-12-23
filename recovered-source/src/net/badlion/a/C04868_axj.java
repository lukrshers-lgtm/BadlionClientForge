/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02457_Vu;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02659_Zk;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C04238_alp;
import net.badlion.a.C04864_axf;
import net.badlion.a.C04867_axi;
import net.badlion.a.C05125_db;
import net.badlion.a.C05521_l;
import net.badlion.clientcommon.util.C06885_A;
import net.badlion.clientcommon.util.C06988_bU;

public class C04868_axj
extends C04867_axi {
    @C02746_aBQ
    private final C02797_aCO category = new C02797_aCO(-1);
    @C02746_aBQ
    private final C02797_aCO gameVersion = new C02797_aCO(-1);
    @C02746_aBQ
    private final C02797_aCO dimension = new C02797_aCO(-1);
    @C02746_aBQ
    private final C02797_aCO biome = new C02797_aCO(-1);
    private final transient C06988_bU clF = new C06988_bU(4);

    public C04868_axj() {
        super("Info", C05521_l.TOP_LEFT, 10, 10, 200, 80);
    }

    @Override
    protected void a(C04238_alp<?> c04238_alp) {
        c04238_alp.b(new C02659_Zk(C01883_LC.b("Speedrun Category", new Object[0]), this.category).eA(true), new C02659_Zk(C01883_LC.b("Game Version", new Object[0]), this.gameVersion).eA(true), new C02659_Zk(C01883_LC.b("Dimension", new Object[0]), this.dimension).eA(true), new C02659_Zk(C01883_LC.b("Biome", new Object[0]), this.biome).eA(true));
    }

    @Override
    protected void eF(boolean bl) {
        String string;
        boolean bl2;
        int n = 0;
        int n2 = 2;
        int n3 = 0;
        C02457_Vu c02457_Vu = C05125_db.minecraft.UP();
        boolean bl3 = bl2 = this.blg().bld() != -1L;
        if (!this.blg().isRunning()) {
            string = bl2 ? (Object)((Object)C02489_WZ.GREEN) + "Speedrun Completed!" : (Object)((Object)C02489_WZ.RED) + "Speedrun Inactive";
            this.b(this.clF.iC(n3++), 2.0f, n2, string, C02797_aCO.afV);
            n = Math.max(n, c02457_Vu.cq(string));
            n2 += 20;
        }
        if ((this.blg().isRunning() || bl2) && (this.category.isEnabled() || bl2)) {
            C04864_axf c04864_axf = this.blg().bkZ();
            boolean bl4 = this.blg().blb().isTrue();
            string = c04864_axf.toString();
            if (c04864_axf == C04864_axf.ANY && bl4) {
                string = string + " Glitchless";
            }
            this.b(this.clF.iC(n3++), 2.0f, n2, string, this.category);
            n = Math.max(n, c02457_Vu.cq(string));
            string = c04864_axf != C04864_axf.ANY ? this.blg().bla().getShortName() + (bl4 ? "G" : "") : this.blg().bla().getName();
            this.b(this.clF.iC(n3++), 2.0f, n2 += 20, string, this.category);
            n = Math.max(n, c02457_Vu.cq(string));
            n2 += 20;
        }
        if (this.gameVersion.isEnabled()) {
            string = C05125_db.getInstance().fr().toFormattedString();
            this.b(this.clF.iC(n3++), 2.0f, n2, string, this.gameVersion);
            n = Math.max(n, c02457_Vu.cq(string));
            n2 += 20;
        }
        if (!bl2) {
            if (this.dimension.isEnabled()) {
                string = this.blh();
                this.b(this.clF.iC(n3++), 2.0f, n2, string, this.dimension);
                n = Math.max(n, c02457_Vu.cq(string));
                n2 += 20;
            }
            if (this.biome.isEnabled()) {
                string = this.bli();
                this.b(this.clF.iC(n3++), 2.0f, n2, string, this.biome);
                n = Math.max(n, c02457_Vu.cq(string));
                n2 += 20;
            }
        }
        this.clD = n * 2 + 5;
        this.clE = n2;
    }

    private String blh() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        switch (c02374_UQ.kA().anj()) {
            case UNKNOWN: {
                return "Dimension: " + (Object)((Object)C02489_WZ.GRAY) + "Unknown??";
            }
            case NETHER: {
                return "Dimension: " + (Object)((Object)C02489_WZ.RED) + "Nether";
            }
            case END: {
                return "Dimension: " + (Object)((Object)C02489_WZ.DARK_PURPLE) + "End";
            }
        }
        return "Dimension: " + (Object)((Object)C02489_WZ.GREEN) + "Overworld";
    }

    private String bli() {
        C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
        int n = (int)c02374_UQ.lO();
        int n2 = (int)c02374_UQ.lP();
        int n3 = (int)c02374_UQ.lQ();
        String string = c02374_UQ.kA().R(n, n2, n3);
        String string2 = c02374_UQ.kA().S(n, n2, n3);
        C02489_WZ c02489_WZ = C06885_A.mm(string2);
        if (c02489_WZ == null) {
            c02489_WZ = C02489_WZ.GRAY;
        }
        return "Biome: " + (Object)((Object)c02489_WZ) + string;
    }

    @Override
    public void reset() {
        super.reset();
        this.category.setColor(-1);
        this.category.setEnabled(true);
        this.gameVersion.setColor(-1);
        this.gameVersion.setEnabled(true);
        this.dimension.setColor(-1);
        this.dimension.setEnabled(true);
        this.biome.setColor(-1);
        this.biome.setEnabled(true);
    }
}

