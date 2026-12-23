/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.client.mods.render.schematica;

import java.util.List;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C03466_aOv;
import net.badlion.a.C03532_aQH;
import net.badlion.a.C03612_aZ;
import net.badlion.a.C04783_awD;
import net.badlion.a.C04784_awE;
import net.badlion.a.C04786_awG;
import net.badlion.a.C04789_awJ;
import net.badlion.a.C04795_awP;
import net.badlion.a.C04796_awQ;
import net.badlion.a.C04997_bF;
import net.badlion.a.C05015_bX;
import net.badlion.a.C05071_ca;
import net.badlion.a.C05073_cc;
import net.badlion.a.C05075_ce;
import net.badlion.a.RenderDirection;
import net.minecraft.util.EnumFacing;

@C02746_aBQ
public class SchematicaImpl
implements C04784_awE {
    private final C05015_bX blockList = new C05015_bX();

    @Override
    public C04796_awQ createWorld(C04786_awG c04786_awG) {
        return new C05075_ce(c04786_awG);
    }

    @Override
    public C04783_awD getRenderSchematic() {
        return C04997_bF.INSTANCE;
    }

    @Override
    public C04789_awJ getPrinter() {
        return C03612_aZ.fq;
    }

    @Override
    public boolean flip(C04796_awQ c04796_awQ, RenderDirection renderDirection, boolean bl) {
        return C05071_ca.gH.a(c04796_awQ, EnumFacing.VALUES[renderDirection.ordinal()], bl);
    }

    @Override
    public boolean rotate(C04796_awQ c04796_awQ, RenderDirection renderDirection, boolean bl) {
        return C05073_cc.gI.b(c04796_awQ, EnumFacing.VALUES[renderDirection.ordinal()], bl);
    }

    @Override
    public List<C04795_awP> getMaterials(C02374_UQ c02374_UQ, C04796_awQ c04796_awQ, C02599_Yd c02599_Yd) {
        return this.blockList.a(((C03466_aOv)c02374_UQ).bJg(), (C05075_ce)c04796_awQ, ((C03532_aQH)c02599_Yd).bJO());
    }
}

