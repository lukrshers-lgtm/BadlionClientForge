/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  io.netty.buffer.ByteBuf
 *  io.netty.buffer.Unpooled
 */
package net.badlion.a;

import com.mojang.authlib.GameProfile;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.badlion.a.C03365_aN;
import net.badlion.a.C03418_aO;
import net.badlion.a.C03492_aPU;
import net.badlion.a.C03577_aR;
import net.badlion.a.C03897_afS;
import net.badlion.a.C03902_afX;
import net.badlion.a.C03958_aga;
import net.badlion.a.C04072_aii;
import net.badlion.a.C04078_aio;
import net.badlion.a.C05090_ct;
import net.badlion.a.C06227_yQ;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.EnumConnectionState;
import net.minecraft.network.EnumPacketDirection;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.login.server.S02PacketLoginSuccess;
import net.minecraft.network.play.client.C03PacketPlayer;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.network.play.server.S07PacketRespawn;
import net.minecraft.network.play.server.S0BPacketAnimation;
import net.minecraft.network.play.server.S18PacketEntityTeleport;
import net.minecraft.network.play.server.S19PacketEntityHeadLook;
import net.minecraft.util.MathHelper;

public class C03471_aP
extends C03897_afS {
    public C03471_aP() {
        this.bct = new C03418_aO(this);
        this.Nh = new C03577_aR(this);
    }

    @Override
    public boolean dH() {
        return Minecraft.getMinecraft().thePlayer != null;
    }

    @Override
    public void dI() {
        Minecraft.getMinecraft().displayGuiScreen(new C05090_ct());
    }

    @Override
    public void dJ() {
        if (Minecraft.getMinecraft().currentScreen instanceof C05090_ct) {
            Minecraft.getMinecraft().displayGuiScreen(new C03492_aPU(C06227_yQ.Aj()));
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public C03958_aga a(C04078_aio c04078_aio, C03902_afX c03902_afX) {
        ByteBuf byteBuf = null;
        try {
            byteBuf = Unpooled.wrappedBuffer((byte[])c04078_aio.getPacketData());
            PacketBuffer packetBuffer = new PacketBuffer(byteBuf);
            int n = packetBuffer.readVarIntFromBuffer();
            Packet packet = c03902_afX == C03902_afX.LOGIN ? EnumConnectionState.LOGIN.getPacket(EnumPacketDirection.CLIENTBOUND, n) : EnumConnectionState.PLAY.getPacket(EnumPacketDirection.CLIENTBOUND, n);
            packet.readPacketData(packetBuffer);
            C03365_aN c03365_aN = new C03365_aN(packet);
            return c03365_aN;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            if (byteBuf != null) {
                byteBuf.release();
            }
        }
        return null;
    }

    @Override
    public void a(C03958_aga c03958_aga, byte[] byArray) {
        C03365_aN c03365_aN = (C03365_aN)c03958_aga;
        super.a(c03958_aga, byArray);
        if (this.isRecording() && c03365_aN.dD() instanceof S07PacketRespawn) {
            Packet packet = ((C03418_aO)this.bct).y(Minecraft.getMinecraft().thePlayer);
            this.d(new C03365_aN(packet));
        }
    }

    @Override
    protected void a(ConcurrentLinkedQueue<C04072_aii> concurrentLinkedQueue) {
        concurrentLinkedQueue.add(new C04072_aii(0L, new C03365_aN(new S02PacketLoginSuccess(new GameProfile(UUID.nameUUIDFromBytes(new byte[16]), "Player")))));
    }

    @Override
    public void a(C03958_aga c03958_aga) {
        EntityPlayerSP entityPlayerSP;
        C03365_aN c03365_aN = (C03365_aN)c03958_aga;
        if (c03365_aN.dD() instanceof C03PacketPlayer) {
            entityPlayerSP = Minecraft.getMinecraft().thePlayer;
            int n = MathHelper.floor_double(entityPlayerSP.posX * 32.0);
            int n2 = MathHelper.floor_double(entityPlayerSP.posY * 32.0);
            int n3 = MathHelper.floor_double(entityPlayerSP.posZ * 32.0);
            int n4 = MathHelper.floor_float(entityPlayerSP.rotationYaw * 256.0f / 360.0f);
            int n5 = MathHelper.floor_float(entityPlayerSP.rotationPitch * 256.0f / 360.0f);
            S18PacketEntityTeleport s18PacketEntityTeleport = new S18PacketEntityTeleport(entityPlayerSP.getEntityId(), n, n2, n3, (byte)n4, (byte)n5, entityPlayerSP.onGround);
            S19PacketEntityHeadLook s19PacketEntityHeadLook = new S19PacketEntityHeadLook(entityPlayerSP, (byte)n4);
            this.a((C03958_aga)new C03365_aN(s18PacketEntityTeleport), new C03365_aN(s19PacketEntityHeadLook));
        }
        if (c03365_aN.dD() instanceof C0APacketAnimation) {
            entityPlayerSP = Minecraft.getMinecraft().thePlayer;
            S0BPacketAnimation s0BPacketAnimation = new S0BPacketAnimation(entityPlayerSP, 0);
            this.e(new C03365_aN(s0BPacketAnimation));
        }
        super.a(c03958_aga);
    }
}

