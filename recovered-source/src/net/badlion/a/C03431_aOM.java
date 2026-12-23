/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import java.util.Locale;
import java.util.Map;
import net.badlion.a.C02382_UY;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02442_Vf;
import net.badlion.a.C02443_Vg;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02540_XX;
import net.badlion.a.C02541_XY;
import net.badlion.a.C03424_aOF;
import net.badlion.a.C03428_aOJ;
import net.badlion.a.C03432_aON;
import net.badlion.a.C03522_aPy;
import net.badlion.a.C03529_aQE;
import net.badlion.a.C03530_aQF;
import net.badlion.a.C03563_aQm;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.util.ResourceLocation;
import org.jetbrains.annotations.NotNull;

public class C03431_aOM
implements C02443_Vg {
    private final Minecraft minecraft;

    public C03431_aOM(Minecraft minecraft) {
        this.minecraft = minecraft;
    }

    @Override
    @NotNull
    public C02444_Vh aaE() {
        return C03424_aOF.cUq;
    }

    @Override
    @NotNull
    public C02444_Vh b(C02382_UY c02382_UY) {
        return this.a(c02382_UY, 1);
    }

    @Override
    @NotNull
    public C02444_Vh a(C02382_UY c02382_UY, int n) {
        return this.a(c02382_UY, n, 0);
    }

    @Override
    @NotNull
    public C02444_Vh a(C02382_UY c02382_UY, int n, int n2) {
        return new ItemStack(c02382_UY == null ? null : Block.getBlockFromName(c02382_UY.name().toLowerCase(Locale.ROOT)), n, n2).getBadlionItemStack();
    }

    @Override
    @NotNull
    public C02444_Vh b(C02449_Vm c02449_Vm) {
        return this.a(c02449_Vm, 1);
    }

    @Override
    @NotNull
    public C02444_Vh a(C02449_Vm c02449_Vm, int n) {
        return this.a(c02449_Vm, n, 0);
    }

    @Override
    @NotNull
    public C02444_Vh a(C02449_Vm c02449_Vm, int n, int n2) {
        return new ItemStack(c02449_Vm == null ? null : Item.getByNameOrId(c02449_Vm.name().toLowerCase(Locale.ROOT)), n, n2).getBadlionItemStack();
    }

    @Override
    @NotNull
    public C02444_Vh a(C02442_Vf c02442_Vf, int n, int n2) {
        return new ItemStack(c02442_Vf == null ? null : Item.getByNameOrId(((C02449_Vm)((Object)c02442_Vf.getItem())).name().toLowerCase(Locale.ROOT)), n, n2).getBadlionItemStack();
    }

    @Override
    @NotNull
    public C02444_Vh b(C02442_Vf c02442_Vf) {
        return new ItemStack(((C03428_aOJ)c02442_Vf).bJi()).getBadlionItemStack();
    }

    @Override
    @NotNull
    public C02444_Vh j(String string, boolean bl) {
        if (bl) {
            Block block = Block.blockRegistry.getObject(new ResourceLocation(string));
            if (block != null && block != Blocks.air) {
                return new ItemStack(block).getBadlionItemStack();
            }
        } else {
            Item item = Item.itemRegistry.getObject(new ResourceLocation(string));
            if (item != null) {
                return new ItemStack(item).getBadlionItemStack();
            }
        }
        return C03424_aOF.cUq;
    }

    @Override
    @NotNull
    public C02444_Vh c(String string, int n, int n2) {
        Item item = Item.getByNameOrId(string);
        if (item == null) {
            return C03424_aOF.cUq;
        }
        return new ItemStack(item, n, n2).getBadlionItemStack();
    }

    @Override
    @NotNull
    public C02444_Vh cM(int n) {
        EntityPlayerSP entityPlayerSP = this.minecraft.thePlayer;
        if (entityPlayerSP == null) {
            return C03424_aOF.cUq;
        }
        if (n == 0) {
            ItemStack itemStack = entityPlayerSP.getHeldItem();
            if (itemStack == null) {
                return C03424_aOF.cUq;
            }
            return itemStack.getBadlionItemStack();
        }
        ItemStack itemStack = entityPlayerSP.getCurrentArmor(n - 1);
        if (itemStack == null) {
            return C03424_aOF.cUq;
        }
        return itemStack.getBadlionItemStack();
    }

    @Override
    @NotNull
    public C02444_Vh dQ(String string) {
        try {
            return ItemStack.loadItemStackFromNBT(JsonToNBT.getTagFromJson(string)).getBadlionItemStack();
        }
        catch (Exception exception) {
            return C03424_aOF.cUq;
        }
    }

    @Override
    @NotNull
    public C02444_Vh a(C02425_VO c02425_VO) {
        ItemStack itemStack = ItemStack.loadItemStackFromNBT(((C03522_aPy)c02425_VO).bJq());
        return itemStack == null ? C03424_aOF.cUq : itemStack.getBadlionItemStack();
    }

    @Override
    public C02444_Vh h(Map<String, Object> map) {
        Object object;
        String string;
        Item item;
        Object object2;
        short s = 0;
        int n = 1;
        Object object3 = map.get("damage");
        if (object3 != null) {
            s = ((Number)object3).shortValue();
        }
        if ((object2 = map.get("damage")) != null) {
            n = ((Number)object2).intValue();
        }
        ItemStack itemStack = (item = Item.getByNameOrId(string = ((String)map.get("type")).toLowerCase(Locale.ROOT))) == null ? ((object = Block.getBlockFromName(string)) == null ? new ItemStack(Blocks.stone, n, (int)s) : new ItemStack((Block)object, n, (int)s)) : new ItemStack(item, n, (int)s);
        object = map.get("enchantments");
        if (object != null && object instanceof Map) {
            for (Map.Entry entry : ((Map)object).entrySet()) {
                Enchantment enchantment = Enchantment.getEnchantmentByLocation(entry.getKey().toString().toLowerCase(Locale.ROOT));
                if (enchantment == null || !(entry.getValue() instanceof Integer)) continue;
                itemStack.addEnchantment(enchantment, (Integer)entry.getValue());
            }
        }
        return itemStack.getBadlionItemStack();
    }

    @Override
    public C02540_XX l(C02474_WK c02474_WK) {
        return new C03529_aQE(Block.blockRegistry.getObject(((C03563_aQm)c02474_WK).getResourceLocation()));
    }

    @Override
    public C02382_UY m(C02474_WK c02474_WK) {
        try {
            return C02382_UY.valueOf(c02474_WK.ait().toUpperCase(Locale.ROOT));
        }
        catch (IllegalArgumentException illegalArgumentException) {
            return null;
        }
    }

    @Override
    public int a(C02540_XX c02540_XX) {
        return Block.blockRegistry.getIDForObject(((C03529_aQE)c02540_XX).bJL());
    }

    @Override
    public int c(C02382_UY c02382_UY) {
        return Block.blockRegistry.getIDForObject(Block.getBlockFromName(c02382_UY.name().toLowerCase(Locale.ROOT)));
    }

    @Override
    public String b(C02540_XX c02540_XX) {
        return ((ResourceLocation)Block.blockRegistry.getNameForObject(((C03529_aQE)c02540_XX).bJL())).toString();
    }

    @Override
    public C02541_XY aR(int n, int n2) {
        return new C03530_aQF(Block.blockRegistry.getObjectById(n).getStateFromMeta(n2));
    }

    @Override
    public int a(C02540_XX c02540_XX, C02541_XY c02541_XY) {
        return ((C03529_aQE)c02540_XX).bJL().getMetaFromState(((C03530_aQF)c02541_XY).bJM());
    }

    @Override
    public C02449_Vm n(C02474_WK c02474_WK) {
        try {
            return C02449_Vm.valueOf(c02474_WK.ait().toUpperCase(Locale.ROOT));
        }
        catch (IllegalArgumentException illegalArgumentException) {
            return null;
        }
    }

    @Override
    public C02541_XY c(C02540_XX c02540_XX) {
        return new C03530_aQF(((C03529_aQE)c02540_XX).bJL().getDefaultState());
    }

    @Override
    public C02541_XY d(C02382_UY c02382_UY) {
        return new C03530_aQF(Block.getBlockFromName(c02382_UY.name().toLowerCase(Locale.ROOT)).getDefaultState());
    }

    @Override
    public String cN(int n) {
        Item item = Item.getItemById(n);
        return item == null ? null : Item.itemRegistry.getNameForObject(item).toString();
    }

    @Override
    public C02442_Vf cO(int n) {
        Item item = Item.getItemById(n);
        return item == null ? null : new C03428_aOJ(item);
    }

    @Override
    public Iterable<C02442_Vf> aaF() {
        return new C03432_aON(this);
    }
}

