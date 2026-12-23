/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.awt.image.BufferedImage;
import net.badlion.a.C02421_VK;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C03492_aPU;
import net.badlion.a.C05743_pJ;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.GuiConnecting;
import net.minecraft.client.multiplayer.ServerData;

public class C03516_aPs
implements C02421_VK {
    private String serverName;
    private String serverIp;
    private String cVk;
    private int version;
    private String cVl;
    private BufferedImage cVm;
    private String cVn;
    private String playerList;
    private boolean cVo;
    private long ahL;
    private boolean cVp;
    private int bacCount;
    private boolean cVq;
    private C02421_VK.N03291_a cVr;
    private C02421_VK.N03292_b Kg;
    private boolean cVs = false;

    public C03516_aPs(String string, String string2, String string3, int n, String string4, BufferedImage bufferedImage, String string5, String string6, boolean bl, long l, boolean bl2, int n2, boolean bl3, C02421_VK.N03291_a n03291_a, C02421_VK.N03292_b n03292_b) {
        this.serverName = string;
        this.serverIp = string2;
        this.cVk = string3;
        this.version = n;
        this.cVl = string4;
        this.cVm = bufferedImage;
        this.cVn = string5;
        this.playerList = string6;
        this.cVo = bl;
        this.ahL = l;
        this.cVp = bl2;
        this.bacCount = n2;
        this.cVq = bl3;
        this.cVr = n03291_a;
        this.Kg = n03292_b;
    }

    @Override
    public void ec(String string) {
        this.serverName = string;
    }

    @Override
    public void ed(String string) {
        this.serverIp = string;
    }

    @Override
    public void ee(String string) {
        this.cVk = string;
    }

    @Override
    public void i(C02555_Xm c02555_Xm) {
    }

    @Override
    public void setVersion(int n) {
        this.version = n;
    }

    @Override
    public void ef(String string) {
        this.cVl = string;
    }

    @Override
    public void i(BufferedImage bufferedImage) {
        this.cVm = bufferedImage;
    }

    @Override
    public void eg(String string) {
        this.cVn = string;
    }

    @Override
    public void eh(String string) {
        this.playerList = string;
    }

    @Override
    public void dH(boolean bl) {
        this.cVo = bl;
    }

    @Override
    public void o(long l) {
        this.ahL = l;
    }

    @Override
    public void dI(boolean bl) {
        this.cVp = bl;
    }

    @Override
    public void cW(int n) {
        this.bacCount = n;
    }

    @Override
    public void dJ(boolean bl) {
        this.cVs = bl;
    }

    @Override
    public String getServerName() {
        return this.serverName;
    }

    @Override
    public String Vz() {
        return this.serverIp;
    }

    @Override
    public String add() {
        return this.cVk;
    }

    @Override
    public C02555_Xm ade() {
        return null;
    }

    @Override
    public int getVersion() {
        return this.version;
    }

    @Override
    public String adf() {
        return this.cVl;
    }

    @Override
    public BufferedImage adg() {
        return this.cVm;
    }

    @Override
    public String adh() {
        return this.cVn;
    }

    @Override
    public String adi() {
        return this.playerList;
    }

    @Override
    public boolean adj() {
        return this.cVo;
    }

    @Override
    public long adk() {
        return this.ahL;
    }

    @Override
    public boolean adl() {
        return this.cVp;
    }

    @Override
    public int adm() {
        return this.bacCount;
    }

    @Override
    public boolean adn() {
        return this.cVq;
    }

    @Override
    public C02421_VK.N03291_a ado() {
        return this.cVr;
    }

    @Override
    public C02421_VK.N03292_b adp() {
        return this.Kg;
    }

    @Override
    public void connect() {
        Minecraft minecraft = Minecraft.getMinecraft();
        ServerData serverData = new ServerData(this.serverName, this.serverIp, this.cVq);
        minecraft.displayGuiScreen(new GuiConnecting(new C03492_aPU(C05743_pJ.class), minecraft, serverData));
    }

    @Override
    public boolean adq() {
        return this.cVs;
    }
}

