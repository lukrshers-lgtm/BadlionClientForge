/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.badlion.a.C03172_aJS;
import net.badlion.a.C03233_aKa;
import net.badlion.a.C03234_aKb;

public class C03173_aJT
extends C03234_aKb<C03172_aJS> {
    @Override
    protected boolean a(C03233_aKa<C03172_aJS> c03233_aKa) {
        return c03233_aKa.bDK().bDH() == C03172_aJS.N04191_a.OPEN_PARENTHESIS;
    }

    @Override
    protected boolean b(C03233_aKa<C03172_aJS> c03233_aKa) {
        return c03233_aKa.bDK().bDH() == C03172_aJS.N04191_a.CLOSE_PARENTHESIS;
    }

    @Override
    protected boolean c(C03233_aKa<C03172_aJS> c03233_aKa) {
        return c03233_aKa.bDK().bDH() == C03172_aJS.N04191_a.COMMA || c03233_aKa.bDK().bDH() == C03172_aJS.N04191_a.OPERATOR;
    }

    @Override
    protected int d(C03233_aKa<C03172_aJS> c03233_aKa) {
        return c03233_aKa.bDK().bDI();
    }
}

