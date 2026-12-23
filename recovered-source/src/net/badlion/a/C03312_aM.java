/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.channel.ChannelHandlerContext
 *  io.netty.channel.SimpleChannelInboundHandler
 */
package net.badlion.a;

import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import net.badlion.a.C03365_aN;
import net.badlion.a.C03897_afS;
import net.badlion.a.C05125_db;
import net.minecraft.network.Packet;

public class C03312_aM
extends SimpleChannelInboundHandler<Packet> {
    private String fc;

    public C03312_aM(String string) {
        this.fc = string;
    }

    protected void b(ChannelHandlerContext channelHandlerContext, Packet packet) {
        C03897_afS c03897_afS = C05125_db.getInstance().fC();
        if (c03897_afS.isRecording()) {
            if (this.fc.equals("client")) {
                c03897_afS.e(new C03365_aN(packet));
            } else if (this.fc.equals("server")) {
                c03897_afS.a(new C03365_aN(packet));
            }
        }
        channelHandlerContext.fireChannelRead((Object)packet);
    }

    protected /* synthetic */ void channelRead0(ChannelHandlerContext channelHandlerContext, Object object) {
        this.b(channelHandlerContext, (Packet)object);
    }
}

