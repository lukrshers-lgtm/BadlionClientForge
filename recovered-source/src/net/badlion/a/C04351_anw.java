/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C02746_aBQ;
import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04056_aiS;
import net.badlion.a.C04303_anA;
import net.badlion.a.C04352_anx;
import net.badlion.a.C05223_fT;

public class C04351_anw
extends C04054_aiQ {
    @C04056_aiS
    @C02746_aBQ
    private final C04303_anA pathfindingPointGenerator = new C04303_anA();
    @C04056_aiS
    @C02746_aBQ
    private final C04352_anx pathfindingPointRenderer = new C04352_anx();

    @C04045_aiH
    private void e(C05223_fT c05223_fT) {
        this.pathfindingPointRenderer.a(this.pathfindingPointGenerator.aPX());
    }
}

