/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import net.minecraft.network.INetHandler;
import net.minecraft.network.Packet;

public class C05080_cj<H extends INetHandler>
implements Runnable {
    private final Packet<H> fd;
    private final H gW;

    public C05080_cj(Packet<H> packet, H h2) {
        this.fd = packet;
        this.gW = h2;
    }

    @Override
    public void run() {
        this.fd.processPacket(this.gW);
    }
}

