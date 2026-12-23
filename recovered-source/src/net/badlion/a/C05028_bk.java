/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import net.badlion.a.C04992_bA;
import net.badlion.a.C04993_bB;
import net.badlion.a.C04994_bC;
import net.badlion.a.C05027_bj;
import net.badlion.a.C05029_bl;
import net.badlion.a.C05030_bm;
import net.badlion.a.C05031_bn;
import net.badlion.a.C05032_bo;
import net.badlion.a.C05033_bp;
import net.badlion.a.C05034_bq;
import net.badlion.a.C05035_br;
import net.badlion.a.C05036_bs;
import net.badlion.a.C05037_bt;
import net.badlion.a.C05038_bu;
import net.badlion.a.C05039_bv;
import net.badlion.a.C05040_bw;
import net.badlion.a.C05041_bx;
import net.badlion.a.C05042_by;
import net.badlion.a.C05043_bz;
import net.minecraft.block.Block;
import net.minecraft.block.BlockButton;
import net.minecraft.block.BlockChest;
import net.minecraft.block.BlockDispenser;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.BlockEnderChest;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockFurnace;
import net.minecraft.block.BlockHopper;
import net.minecraft.block.BlockLog;
import net.minecraft.block.BlockPistonBase;
import net.minecraft.block.BlockPumpkin;
import net.minecraft.block.BlockRotatedPillar;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.BlockStairs;
import net.minecraft.block.BlockTorch;
import net.minecraft.block.BlockTrapDoor;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class C05028_bk {
    public static final C05028_bk fE = new C05028_bk();
    private final Map<Class<? extends Block>, C05027_bj> fF = new LinkedHashMap<Class<? extends Block>, C05027_bj>();
    private final Map<Block, C05027_bj> fG = new HashMap<Block, C05027_bj>();
    private final Map<Item, C05027_bj> fH = new HashMap<Item, C05027_bj>();

    private void dW() {
        this.fF.clear();
        this.fG.clear();
        this.fH.clear();
        C05029_bl c05029_bl = new C05029_bl(this);
        C05039_bv c05039_bv = new C05039_bv(this);
        C05040_bw c05040_bw = new C05040_bw(this);
        C05041_bx c05041_bx = new C05041_bx(this);
        C05042_by c05042_by = new C05042_by(this);
        C05043_bz c05043_bz = new C05043_bz(this);
        C04992_bA c04992_bA = new C04992_bA(this);
        C04993_bB c04993_bB = new C04993_bB(this);
        C04994_bC c04994_bC = new C04994_bC(this);
        C05030_bm c05030_bm = new C05030_bm(this);
        C05031_bn c05031_bn = new C05031_bn(this);
        C05032_bo c05032_bo = new C05032_bo(this);
        C05033_bp c05033_bp = new C05033_bp(this);
        C05034_bq c05034_bq = new C05034_bq(this);
        C05035_br c05035_br = new C05035_br(this);
        C05036_bs c05036_bs = new C05036_bs(this);
        C05037_bt c05037_bt = new C05037_bt(this);
        C05038_bu c05038_bu = new C05038_bu(this);
        this.a(BlockLog.class, new C05027_bj(c05031_bn));
        this.a(BlockButton.class, new C05027_bj(c05033_bp));
        this.a(BlockChest.class, new C05027_bj(c05039_bv));
        this.a(BlockDispenser.class, new C05027_bj(c05040_bw));
        this.a(BlockDoor.class, new C05027_bj(c05029_bl));
        this.a(BlockEnderChest.class, new C05027_bj(c05039_bv));
        this.a(BlockFenceGate.class, new C05027_bj(c05029_bl));
        this.a(BlockFurnace.class, new C05027_bj(c05039_bv));
        this.a(BlockHopper.class, new C05027_bj(c05035_br));
        this.a(BlockPistonBase.class, new C05027_bj(c05040_bw));
        this.a(BlockPumpkin.class, new C05027_bj(c05039_bv));
        this.a(BlockRotatedPillar.class, new C05027_bj(c05032_bo));
        this.a(BlockSlab.class, new C05027_bj().b(c04993_bB).a(c05038_bu));
        this.a(BlockStairs.class, new C05027_bj(c05029_bl).b(c04994_bC));
        this.a(BlockTorch.class, new C05027_bj(c05033_bp));
        this.a(BlockTrapDoor.class, new C05027_bj(c05033_bp).b(c05030_bm));
        this.a(Blocks.anvil, new C05027_bj(c05041_bx));
        this.a(Blocks.cocoa, new C05027_bj(c05034_bq));
        this.a(Blocks.end_portal_frame, new C05027_bj(c05039_bv));
        this.a(Blocks.ladder, new C05027_bj(c05033_bp));
        this.a(Blocks.lever, new C05027_bj(c05042_by, c05036_bs));
        this.a(Blocks.quartz_block, new C05027_bj(c05037_bt));
        this.a(Blocks.standing_sign, new C05027_bj(c05043_bz));
        this.a(Blocks.tripwire_hook, new C05027_bj(c05033_bp));
        this.a(Blocks.wall_sign, new C05027_bj(c05033_bp));
        this.a(Items.comparator, new C05027_bj(c05039_bv));
        this.a(Items.repeater, new C05027_bj(c05039_bv));
        this.a(Blocks.bed, new C05027_bj(c04992_bA));
        this.a(Blocks.end_portal, new C05027_bj(c04992_bA));
        this.a(Blocks.piston_extension, new C05027_bj(c04992_bA));
        this.a(Blocks.piston_head, new C05027_bj(c04992_bA));
        this.a(Blocks.portal, new C05027_bj(c04992_bA));
        this.a(Blocks.skull, new C05027_bj(c04992_bA));
        this.a(Blocks.standing_banner, new C05027_bj(c04992_bA));
        this.a(Blocks.wall_banner, new C05027_bj(c04992_bA));
    }

    private C05027_bj a(Class<? extends Block> clazz, C05027_bj c05027_bj) {
        if (clazz == null || c05027_bj == null) {
            return null;
        }
        return this.fF.put(clazz, c05027_bj);
    }

    private C05027_bj a(Block block, C05027_bj c05027_bj) {
        if (block == null || c05027_bj == null) {
            return null;
        }
        return this.fG.put(block, c05027_bj);
    }

    private C05027_bj a(Item item, C05027_bj c05027_bj) {
        if (item == null || c05027_bj == null) {
            return null;
        }
        return this.fH.put(item, c05027_bj);
    }

    public C05027_bj a(IBlockState iBlockState, ItemStack itemStack) {
        Item item = itemStack.getItem();
        C05027_bj c05027_bj = this.fH.get(item);
        if (c05027_bj != null) {
            return c05027_bj;
        }
        Block block = iBlockState.getBlock();
        C05027_bj c05027_bj2 = this.fG.get(block);
        if (c05027_bj2 != null) {
            return c05027_bj2;
        }
        for (Class<? extends Block> clazz : this.fF.keySet()) {
            if (!clazz.isInstance(block)) continue;
            return this.fF.get(clazz);
        }
        return null;
    }

    static {
        fE.dW();
    }
}

