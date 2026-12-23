/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.util;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketAddress;
import net.badlion.a.C02533_XQ;

public class C06977_bJ {
    private SocketAddress cIx;

    C06977_bJ(String string) {
        C02533_XQ.N03412_b n03412_b = C02533_XQ.eP(string);
        this.cIx = new InetSocketAddress(n03412_b.getIP(), n03412_b.getPort());
    }

    public SocketAddress bCH() {
        return this.cIx;
    }

    public Long bCI() {
        Socket socket = new Socket();
        try {
            long l = System.currentTimeMillis();
            socket.connect(this.cIx, 1000);
            socket.close();
            return System.currentTimeMillis() - l;
        }
        catch (Exception exception) {
            if (!socket.isClosed()) {
                try {
                    socket.close();
                }
                catch (IOException iOException) {
                    // empty catch block
                }
            }
            return -1L;
        }
    }
}

