/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.HashMap;
import net.badlion.a.C05019_bb;
import net.badlion.a.C05020_bc;
import net.badlion.a.C05021_bd;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;

public class C05022_be {
    public static final C05022_be fw = new C05022_be();
    private HashMap<Block, C05019_bb> fx = new HashMap();

    public void a(Block block, C05019_bb c05019_bb) {
        if (block == null || c05019_bb == null) {
            return;
        }
        this.fx.put(block, c05019_bb);
    }

    public C05019_bb e(Block block) {
        return this.fx.get(block);
    }

    static {
        fw.a(Blocks.command_block, new C05020_bc());
        fw.a(Blocks.standing_sign, new C05021_bd());
        fw.a(Blocks.wall_sign, new C05021_bd());
    }
}

