/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.awt.Color;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import net.badlion.a.C02358_UA;
import net.badlion.a.C02483_WT;
import net.badlion.a.C02538_XV;
import net.badlion.a.C02540_XX;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C03529_aQE;
import net.badlion.a.C03532_aQH;
import net.badlion.a.C03563_aQm;
import net.badlion.a.C03571_aQu;
import net.badlion.a.C04334_anf;
import net.badlion.a.C05016_bY;
import net.badlion.a.C05125_db;
import net.badlion.a.RenderDirection;
import net.badlion.clientcommon.util.C06960_at;
import net.badlion.clientcommon.util.C06961_au;
import net.minecraft.block.Block;
import net.minecraft.block.BlockButton;
import net.minecraft.block.BlockChest;
import net.minecraft.block.BlockColored;
import net.minecraft.block.BlockCrops;
import net.minecraft.block.BlockDirectional;
import net.minecraft.block.BlockDispenser;
import net.minecraft.block.BlockFarmland;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.BlockPrismarine;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.BlockStainedGlass;
import net.minecraft.block.BlockStairs;
import net.minecraft.block.BlockStone;
import net.minecraft.block.BlockStoneBrick;
import net.minecraft.block.BlockTripWire;
import net.minecraft.block.BlockTripWireHook;
import net.minecraft.block.BlockWeb;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class C03530_aQF
implements C02541_XY {
    private static final List<EnumDyeColor> cXu = Arrays.asList(EnumDyeColor.YELLOW, EnumDyeColor.ORANGE, EnumDyeColor.RED, EnumDyeColor.BROWN);
    private static final List<EnumDyeColor> cXv = Arrays.asList(EnumDyeColor.YELLOW, EnumDyeColor.ORANGE, EnumDyeColor.BLACK);
    private final IBlockState cXw;

    public C03530_aQF(IBlockState iBlockState) {
        this.cXw = iBlockState;
    }

    @Override
    public C02540_XX alX() {
        return new C03529_aQE(this.cXw.getBlock());
    }

    public IBlockState bJM() {
        return this.cXw;
    }

    @Override
    public RenderDirection kD() {
        return RenderDirection.values()[this.cXw.getValue(BlockDirectional.FACING).ordinal()];
    }

    @Override
    public C06961_au alY() {
        IProperty iProperty = C05016_bY.a(this.cXw, "half");
        if (iProperty == null) {
            return null;
        }
        try {
            return C06961_au.values()[((BlockSlab.EnumBlockHalf)this.cXw.getValue(iProperty)).ordinal()];
        }
        catch (Exception exception) {
            return null;
        }
    }

    @Override
    public C06961_au alZ() {
        BlockStairs.EnumHalf enumHalf = this.cXw.getValue(BlockStairs.HALF);
        try {
            return C06961_au.values()[enumHalf.ordinal()];
        }
        catch (Exception exception) {
            return null;
        }
    }

    @Override
    public C06960_at ama() {
        EnumFacing enumFacing = this.cXw.getValue(BlockButton.FACING);
        try {
            return C06960_at.values()[enumFacing.ordinal()];
        }
        catch (Exception exception) {
            return null;
        }
    }

    @Override
    public C02541_XY a(C02599_Yd c02599_Yd, C02554_Xl c02554_Xl) {
        return new C03530_aQF(this.cXw.getBlock().getActualState(this.cXw, ((C03532_aQH)c02599_Yd).bJO(), ((C03571_aQu)c02554_Xl).bJH()));
    }

    @Override
    public boolean amb() {
        return this.cXw.getValue(BlockFenceGate.OPEN);
    }

    @Override
    public boolean amc() {
        IProperty iProperty = C05016_bY.a(this.cXw, "powered");
        if (iProperty == null) {
            return false;
        }
        return (Boolean)this.cXw.getValue(iProperty);
    }

    @Override
    public boolean ame() {
        Block block = this.cXw.getBlock();
        if (!(block instanceof BlockStoneBrick)) {
            return false;
        }
        IProperty iProperty = C05016_bY.a(this.cXw, "variant");
        if (iProperty == null) {
            return false;
        }
        return this.cXw.getValue(iProperty) == BlockStoneBrick.EnumType.CRACKED;
    }

    @Override
    public boolean amd() {
        Block block = this.cXw.getBlock();
        if (!(block instanceof BlockStoneBrick)) {
            return false;
        }
        IProperty iProperty = C05016_bY.a(this.cXw, "variant");
        if (iProperty == null) {
            return false;
        }
        return this.cXw.getValue(iProperty) == BlockStoneBrick.EnumType.DEFAULT;
    }

    @Override
    public boolean amf() {
        Block block = this.cXw.getBlock();
        if (!(block instanceof BlockStone)) {
            return false;
        }
        IProperty iProperty = C05016_bY.a(this.cXw, "variant");
        if (iProperty == null) {
            return false;
        }
        return this.cXw.getValue(iProperty) == BlockStone.EnumType.ANDESITE_SMOOTH;
    }

    @Override
    public int amh() {
        EnumDyeColor enumDyeColor;
        if (this.cXw.getBlock() == Blocks.wool && (enumDyeColor = this.cXw.getValue(BlockColored.COLOR)) != null) {
            return enumDyeColor.ordinal();
        }
        return -1;
    }

    @Override
    public RenderDirection g(C02554_Xl c02554_Xl) {
        if (this.cXw.getBlock() instanceof BlockTripWire) {
            RenderDirection[] renderDirectionArray;
            block0: for (RenderDirection renderDirection : renderDirectionArray = new RenderDirection[]{RenderDirection.SOUTH, RenderDirection.WEST}) {
                for (int i = 1; i < 42; ++i) {
                    C02554_Xl c02554_Xl2 = c02554_Xl.a(renderDirection, i);
                    C02541_XY c02541_XY = C05125_db.minecraft.kA().k(c02554_Xl2);
                    if (c02541_XY.alX().alb()) {
                        if (c02541_XY.ami() != renderDirection.getOpposite()) continue block0;
                        return renderDirection;
                    }
                    if (!c02541_XY.alX().ala()) continue block0;
                }
            }
        }
        return null;
    }

    @Override
    public RenderDirection ami() {
        IProperty iProperty;
        if (this.cXw.getBlock() instanceof BlockTripWireHook && (iProperty = C05016_bY.a(this.cXw, "facing")) != null) {
            EnumFacing enumFacing = (EnumFacing)this.cXw.getValue(iProperty);
            return enumFacing == null ? null : RenderDirection.valueOf(enumFacing.name());
        }
        return null;
    }

    @Override
    public boolean amm() {
        Block block = this.cXw.getBlock();
        return block == Blocks.stained_hardened_clay && block instanceof BlockColored && this.cXw.getValue(BlockColored.COLOR) == EnumDyeColor.CYAN || block instanceof BlockPrismarine || block == Blocks.wool && (this.cXw.getValue(BlockColored.COLOR) == EnumDyeColor.LIGHT_BLUE || this.cXw.getValue(BlockColored.COLOR) == EnumDyeColor.GRAY);
    }

    @Override
    public boolean amn() {
        Block block = this.cXw.getBlock();
        return block instanceof BlockStone && this.cXw.getValue(BlockStone.VARIANT) == BlockStone.EnumType.DIORITE_SMOOTH;
    }

    @Override
    public boolean amo() {
        if (this.cXw == null) {
            return false;
        }
        return this.cXw.getBlock().getMaterial().isSolid();
    }

    @Override
    public boolean amt() {
        return false;
    }

    @Override
    public int h(C02554_Xl c02554_Xl) {
        return 0;
    }

    @Override
    public boolean amu() {
        return this.cXw.getBlock() instanceof BlockDispenser;
    }

    @Override
    public boolean amv() {
        return false;
    }

    @Override
    @Nullable
    public C02538_XV amw() {
        return null;
    }

    @Override
    public boolean aat() {
        return this.cXw.getBlock() == Blocks.dropper;
    }

    @Override
    public boolean amx() {
        return this.cXw.getBlock() == Blocks.ender_chest;
    }

    @Override
    public boolean amy() {
        return this.cXw.getBlock() instanceof BlockChest;
    }

    @Override
    public boolean amz() {
        return this.cXw.getBlock() == Blocks.trapped_chest;
    }

    @Override
    public C02483_WT amA() {
        int n = ((BlockChest)this.cXw.getBlock()).chestType;
        return C02483_WT.values()[n];
    }

    @Override
    public boolean amC() {
        return this.cXw.getBlock() instanceof BlockWeb;
    }

    @Override
    public long i(C02554_Xl c02554_Xl) {
        throw new UnsupportedOperationException("Not implemented");
    }

    @Override
    public String amD() {
        throw new UnsupportedOperationException("Not implemented");
    }

    @Override
    public Color a(C02358_UA c02358_UA) {
        return null;
    }

    @Override
    public boolean amF() {
        return this.cXw.getBlock() instanceof BlockLiquid && this.cXw.getBlock().getMaterial() == Material.water;
    }

    @Override
    public boolean amj() {
        return this.cXw.getBlock() == Blocks.stained_hardened_clay && cXu.contains(this.cXw.getValue(BlockColored.COLOR));
    }

    @Override
    public boolean amk() {
        return this.cXw.getBlock() == Blocks.stained_hardened_clay && cXv.contains(this.cXw.getValue(BlockColored.COLOR));
    }

    @Override
    public int amg() {
        IProperty iProperty = C05016_bY.a(this.cXw, "variant");
        if (iProperty != null) {
            Collection collection = iProperty.getAllowedValues();
            int n = 0;
            for (Object t : collection) {
                if (t.equals(this.cXw.getValue(iProperty))) {
                    return n;
                }
                ++n;
            }
        }
        return -1;
    }

    @Override
    public C02538_XV aml() {
        EnumDyeColor enumDyeColor = this.cXw.getValue(BlockStainedGlass.COLOR);
        try {
            return C02538_XV.valueOf(enumDyeColor.name());
        }
        catch (IllegalArgumentException illegalArgumentException) {
            return C02538_XV.WHITE;
        }
    }

    @Override
    public boolean amp() {
        return this.cXw.getBlock() instanceof BlockCrops;
    }

    @Override
    public boolean amq() {
        return this.cXw.getBlock() instanceof BlockFarmland;
    }

    @Override
    public int amr() {
        return 0;
    }

    @Override
    public boolean ams() {
        return false;
    }

    @Override
    public String getPropertyValue(String string) {
        if (string == null) {
            return null;
        }
        for (Map.Entry entry : this.cXw.getProperties().entrySet()) {
            IProperty iProperty = (IProperty)entry.getKey();
            if (iProperty == null || !string.equals(iProperty.getName())) continue;
            Comparable comparable = (Comparable)entry.getValue();
            return comparable == null ? null : comparable.toString();
        }
        return null;
    }

    @Override
    public Integer eS(String string) {
        try {
            return Integer.parseInt(this.getPropertyValue(string));
        }
        catch (Exception exception) {
            return null;
        }
    }

    @Override
    public Object amB() {
        return this.cXw;
    }

    @Override
    public boolean c(C02541_XY c02541_XY) {
        return this.cXw.getBlock().getMaterial() == ((C03530_aQF)c02541_XY).cXw.getBlock().getMaterial();
    }

    @Override
    public boolean akL() {
        return this.cXw == Blocks.air.getDefaultState();
    }

    @Override
    public float b(C02599_Yd c02599_Yd, C02554_Xl c02554_Xl) {
        return this.cXw.getBlock().getBlockHardness((World)c02599_Yd.ani(), (BlockPos)c02554_Xl.ajm());
    }

    @Override
    public C04334_anf amE() {
        return new C04334_anf(new C03563_aQm(new ResourceLocation(this.cXw.getBlock().stepSound.getBreakSound())), this.cXw.getBlock().stepSound.getVolume(), this.cXw.getBlock().stepSound.getFrequency());
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        C03530_aQF c03530_aQF = (C03530_aQF)object;
        return this.cXw.equals(c03530_aQF.cXw);
    }

    public int hashCode() {
        return this.cXw.hashCode();
    }
}

