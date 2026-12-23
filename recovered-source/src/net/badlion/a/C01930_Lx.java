/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.badlion.a.C02746_aBQ;
import net.badlion.a.C04619_asz;
import net.badlion.clientcommon.type.cosmetics.request.C06865_f;

public class C01930_Lx {
    private boolean arJ = false;
    private Queue<C06865_f.N08423_a> arK = new ConcurrentLinkedQueue<C06865_f.N08423_a>();
    private List<UUID> arL = new ArrayList<UUID>();

    @C02746_aBQ
    public void addPlayer(UUID uUID) {
        if (!this.arL.contains(uUID)) {
            this.arL.add(uUID);
            this.arK.add(new C06865_f.N08423_a(uUID, 1));
        }
    }

    @C02746_aBQ
    public void removePlayer(UUID uUID) {
        if (this.arL.remove(uUID)) {
            this.arK.add(new C06865_f.N08423_a(uUID, 0));
        }
        C04619_asz.baT().remove(uUID);
    }

    public void LW() {
        this.arL.clear();
        this.arK.clear();
        this.arJ = true;
    }

    public void LX() {
        for (UUID uUID : this.arL) {
            this.arK.add(new C06865_f.N08423_a(uUID, 1));
        }
        this.arJ = true;
    }

    public boolean LY() {
        return this.arJ || !this.arK.isEmpty();
    }

    public C06865_f LZ() {
        C06865_f c06865_f = new C06865_f();
        if (this.arJ) {
            c06865_f.Y(true);
            this.arJ = false;
        }
        ArrayList<C06865_f.N08423_a> arrayList = new ArrayList<C06865_f.N08423_a>();
        while (!this.arK.isEmpty()) {
            arrayList.add(this.arK.poll());
        }
        c06865_f.aC(arrayList);
        return c06865_f;
    }
}

