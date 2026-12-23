/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.util.Deque;
import java.util.concurrent.ConcurrentLinkedDeque;
import net.badlion.a.C02421_VK;
import net.badlion.a.C02749_aBT;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06977_bJ;

public class C06976_bI
implements Runnable {
    private C06977_bJ cIv;
    private String currentConnection;
    private Deque<Integer> ces = new ConcurrentLinkedDeque<Integer>();
    private volatile boolean cIw;

    public C06976_bI(boolean bl) {
        this.cIw = C05125_db.getInstance().fr() == C02749_aBT.v1_7 ? false : bl;
    }

    public int bgp() {
        if (this.cIv == null) {
            this.ces.addLast(0);
        }
        return this.ces.getLast();
    }

    @Override
    public void run() {
        try {
            if (!this.cIw && this.currentConnection != null) {
                this.cIv = new C06977_bJ(this.currentConnection);
                this.currentConnection = null;
            }
            while (this.ces.size() >= 24) {
                this.ces.removeLast();
            }
            C02421_VK c02421_VK = C05125_db.getInstance().getWrapper().getActiveModProfile().getShowPing().bgo();
            boolean bl = C05125_db.minecraft.Vz().equals("Not Connected");
            if (this.cIw && c02421_VK != null && !bl) {
                c02421_VK.dJ(true);
                C05125_db.jf.c(c02421_VK);
                c02421_VK.dJ(false);
            } else if (this.cIv != null) {
                this.ces.addFirst(Integer.parseInt(String.valueOf(this.cIv.bCI())));
            }
            if (bl && c02421_VK != null) {
                C05125_db.getInstance().getWrapper().getActiveModProfile().getShowPing().d(null);
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void reset() {
        this.ces.clear();
    }

    public void a(C06977_bJ c06977_bJ) {
        this.cIv = c06977_bJ;
    }

    public C06977_bJ bCF() {
        return this.cIv;
    }

    public void hC(boolean bl) {
        this.cIw = C05125_db.getInstance().fr() == C02749_aBT.v1_7 ? false : bl;
    }

    public void setCurrentConnection(String string) {
        this.currentConnection = string;
    }

    public String getCurrentConnection() {
        return this.currentConnection;
    }

    public Deque<Integer> bCG() {
        return this.ces;
    }
}

