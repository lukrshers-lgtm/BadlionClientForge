/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import net.badlion.a.C02417_VG;
import net.badlion.a.C02418_VH;
import net.badlion.a.C02419_VI;
import net.badlion.a.C03513_aPp;
import net.badlion.a.C03514_aPq;
import net.minecraft.client.gui.GuiPlayerTabOverlay;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.network.NetworkPlayerInfo;

public class C03512_aPo
implements C02417_VG {
    private C03513_aPp cVf;
    private final NetHandlerPlayClient cVg;

    public C03512_aPo(NetHandlerPlayClient netHandlerPlayClient) {
        this.cVg = netHandlerPlayClient;
    }

    public NetHandlerPlayClient bJo() {
        return this.cVg;
    }

    @Override
    public C02418_VH lz() {
        if (this.cVg.getNetworkManager() == null) {
            return null;
        }
        if (this.cVf == null) {
            this.cVf = new C03513_aPp(this.cVg.getNetworkManager());
        }
        return this.cVf;
    }

    @Override
    public C02419_VI o(UUID uUID) {
        NetworkPlayerInfo networkPlayerInfo = this.cVg.getPlayerInfo(uUID);
        if (networkPlayerInfo == null) {
            return null;
        }
        return new C03514_aPq(networkPlayerInfo);
    }

    @Override
    public C02419_VI eb(String string) {
        NetworkPlayerInfo networkPlayerInfo = this.cVg.getPlayerInfo(string);
        if (networkPlayerInfo == null) {
            return null;
        }
        return new C03514_aPq(networkPlayerInfo);
    }

    @Override
    public List<C02419_VI> acU() {
        Collection<NetworkPlayerInfo> collection = this.cVg.getPlayerInfoMap();
        ArrayList<C02419_VI> arrayList = new ArrayList<C02419_VI>(collection.size());
        for (NetworkPlayerInfo networkPlayerInfo : collection) {
            arrayList.add(new C03514_aPq(networkPlayerInfo));
        }
        return arrayList;
    }

    @Override
    public List<C02419_VI> acV() {
        List list = GuiPlayerTabOverlay.field_175252_a.sortedCopy(this.cVg.getPlayerInfoMap());
        ArrayList<C02419_VI> arrayList = new ArrayList<C02419_VI>(list.size());
        for (NetworkPlayerInfo networkPlayerInfo : list) {
            arrayList.add(new C03514_aPq(networkPlayerInfo));
        }
        return arrayList;
    }
}

