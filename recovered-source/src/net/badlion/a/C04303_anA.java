/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import net.badlion.a.C04045_aiH;
import net.badlion.a.C04054_aiQ;
import net.badlion.a.C04306_anD;
import net.badlion.a.C04307_anE;
import net.badlion.a.C04310_anH;
import net.badlion.a.C05223_fT;
import net.badlion.a.C05227_fX;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C04303_anA
extends C04054_aiQ {
    private static final Logger LOGGER = LogManager.getLogger(C04303_anA.class);
    private transient C04307_anE bBs = new C04307_anE();

    public C04307_anE aPX() {
        return this.bBs;
    }

    public void aPY() {
        this.bBs = new C04307_anE();
    }

    @C04045_aiH
    private void a(C05227_fX c05227_fX) {
        this.aPY();
    }

    @C04045_aiH
    private void j(C05223_fT c05223_fT) {
    }

    private static /* synthetic */ void a(C04310_anH c04310_anH, int n, int n2, int n3, C04306_anD c04306_anD, C04306_anD c04306_anD2) {
        if (c04310_anH.a(n, n2, n3, c04306_anD2.getX(), c04306_anD2.getY(), c04306_anD2.getZ(), 15.0).isSuccess()) {
            c04306_anD.a(c04306_anD2);
            c04306_anD2.a(c04306_anD);
        }
    }
}

