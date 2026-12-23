/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.minecraft.MinecraftProfileTexture
 *  com.mojang.authlib.minecraft.MinecraftProfileTexture$Type
 */
package net.badlion.a;

import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import java.util.Map;
import java.util.Optional;
import net.badlion.a.C02378_UU;
import net.badlion.a.C02525_XI;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C03571_aQu;
import net.minecraft.client.Minecraft;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.tileentity.TileEntitySkull;
import net.minecraft.util.BlockPos;

public class C03470_aOz
implements C02378_UU {
    private final TileEntity cUk;

    public C03470_aOz(TileEntity tileEntity) {
        this.cUk = tileEntity;
    }

    @Override
    public C02554_Xl ZC() {
        return new C03571_aQu(this.cUk.getPos());
    }

    @Override
    public void c(C02554_Xl c02554_Xl) {
        if (c02554_Xl instanceof C03571_aQu) {
            this.cUk.setPos(((C03571_aQu)c02554_Xl).bJH());
        } else if (c02554_Xl instanceof C02525_XI) {
            if (this.cUk.getPos() instanceof BlockPos.MutableBlockPos) {
                ((BlockPos.MutableBlockPos)this.cUk.getPos()).set(c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ());
            } else {
                this.cUk.setPos(new BlockPos.MutableBlockPos(c02554_Xl.getX(), c02554_Xl.getY(), c02554_Xl.getZ()));
            }
        }
    }

    public TileEntity bJh() {
        return this.cUk;
    }

    @Override
    public boolean ZD() {
        if (this.cUk instanceof TileEntityChest) {
            return ((TileEntityChest)this.cUk).numPlayersUsing >= 1;
        }
        return false;
    }

    @Override
    public Integer ZE() {
        if (this.cUk instanceof TileEntitySkull) {
            return ((TileEntitySkull)this.cUk).getSkullRotation();
        }
        return null;
    }

    @Override
    public Optional<String> ZF() {
        Map<MinecraftProfileTexture.Type, MinecraftProfileTexture> map;
        TileEntitySkull tileEntitySkull;
        if (this.cUk instanceof TileEntitySkull && (tileEntitySkull = (TileEntitySkull)this.cUk).getPlayerProfile() != null && (map = Minecraft.getMinecraft().getSkinManager().loadSkinFromCache(tileEntitySkull.getPlayerProfile())).containsKey(MinecraftProfileTexture.Type.SKIN)) {
            return Optional.of(map.get(MinecraftProfileTexture.Type.SKIN).getHash());
        }
        return Optional.empty();
    }
}

