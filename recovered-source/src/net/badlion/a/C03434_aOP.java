/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import net.badlion.a.C02383_UZ;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02426_VP;
import net.badlion.a.C02442_Vf;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02541_XY;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02607_Yl;
import net.badlion.a.C03428_aOJ;
import net.badlion.a.C03522_aPy;
import net.badlion.a.C03523_aPz;
import net.badlion.a.C03541_aQQ;
import net.badlion.a.C03572_aQv;
import net.badlion.a.C04083_ait;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06942_ab;
import net.minecraft.block.state.BlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemEnchantedBook;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemTool;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.world.storage.MapData;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class C03434_aOP
implements C02444_Vh {
    private static final Logger LOGGER = LogManager.getLogger(C03434_aOP.class);
    private final ItemStack cUz;
    private final C02442_Vf qC;
    private C03522_aPy cUA;

    public C03434_aOP(ItemStack itemStack) {
        this.cUz = itemStack;
        C02442_Vf c02442_Vf = this.qC = this.cUz == null || this.cUz.getItem() == null ? null : new C03428_aOJ(this.cUz.getItem());
        if (this.cUz != null && this.cUz.getItem() == null) {
            LOGGER.debug("ItemStack with null item created!");
        }
    }

    public ItemStack bJj() {
        return this.cUz;
    }

    @Override
    public C02442_Vf kC() {
        return this.qC;
    }

    @Override
    @NotNull
    public String aaG() {
        if (this.qC != null) {
            Item item = (Item)this.qC.getItem();
            return Item.itemRegistry.getNameForObject(item).getResourcePath();
        }
        LOGGER.debug("ItemStack is null");
        return "";
    }

    @Override
    public int aaI() {
        return this.cUz == null ? 0 : this.cUz.getMaxDamage();
    }

    @Override
    public int aaJ() {
        return this.cUz == null ? 0 : this.cUz.getItemDamage();
    }

    @Override
    public void cP(int n) {
        this.cUz.setItemDamage(n);
    }

    @Override
    public int aaK() {
        return this.cUz == null ? 0 : this.cUz.animationsToGo;
    }

    @Override
    public int getStackSize() {
        return this.cUz == null ? 0 : this.cUz.stackSize;
    }

    @Override
    public void cQ(int n) {
        this.cUz.stackSize = n;
    }

    @Override
    public List<String> dB(boolean bl) {
        return this.cUz == null || this.cUz.getItem() == null ? Collections.emptyList() : this.cUz.getTooltip(Minecraft.getMinecraft().thePlayer, bl);
    }

    @Override
    public String aaL() {
        return this.cUz == null ? "" : (Object)((Object)this.cUz.getRarity().rarityColor) + "";
    }

    @Override
    public boolean isEmpty() {
        ItemStack itemStack = this.cUz;
        if (itemStack == null || itemStack.stackSize <= 0) {
            return true;
        }
        Item item = itemStack.getItem();
        if (item == null) {
            return true;
        }
        if (item instanceof ItemBlock && ((ItemBlock)item).getBlock() == Blocks.air) {
            return true;
        }
        int n = itemStack.getItemDamage();
        return n < Short.MIN_VALUE || n > 65535;
    }

    @Override
    public void c(C02425_VO c02425_VO) {
        this.cUz.readFromNBT(((C03522_aPy)c02425_VO).bJq());
    }

    @Override
    public void d(C02425_VO c02425_VO) {
        this.cUz.writeToNBT(((C03522_aPy)c02425_VO).bJq());
    }

    @Override
    @NotNull
    public C02444_Vh aaM() {
        return this.cUz.copy().getBadlionItemStack();
    }

    @Override
    public boolean l(C02444_Vh c02444_Vh) {
        ItemStack itemStack = ((C03434_aOP)c02444_Vh).cUz;
        return this.cUz == null ? itemStack == null : this.cUz.isItemEqual(itemStack);
    }

    @Override
    public boolean m(C02444_Vh c02444_Vh) {
        ItemStack itemStack = ((C03434_aOP)c02444_Vh).cUz;
        return itemStack != null && this.cUz != null && this.cUz.getItem() == itemStack.getItem();
    }

    @Override
    public int getMaxStackSize() {
        return this.cUz == null ? 0 : this.cUz.getMaxStackSize();
    }

    @Override
    public boolean aaN() {
        return this.cUz != null && this.cUz.hasTagCompound();
    }

    @Override
    public C02425_VO aaO() {
        NBTTagCompound nBTTagCompound = this.cUz.getTagCompound();
        if (nBTTagCompound == null) {
            this.cUA = null;
            return null;
        }
        if (this.cUA == null || nBTTagCompound != this.cUA.bJq()) {
            this.cUA = new C03522_aPy(nBTTagCompound);
        }
        return this.cUA;
    }

    @Override
    public Optional<C02425_VO> aaP() {
        C02425_VO c02425_VO = this.aaO();
        if (c02425_VO != null && c02425_VO.ej("ExtraAttributes")) {
            return Optional.ofNullable(c02425_VO.en("ExtraAttributes"));
        }
        return Optional.empty();
    }

    @Override
    public C02425_VO aaQ() {
        return new C03522_aPy(this.cUz.writeToNBT(new NBTTagCompound()));
    }

    @Override
    public String getDisplayName() {
        return this.cUz.getDisplayName();
    }

    @Override
    public C02555_Xm aaR() {
        return new C03572_aQv(this.cUz.getChatComponent());
    }

    @Override
    public boolean aaH() {
        return this.qC != null && this.cUz.getItem() != null && this.cUz.hasDisplayName();
    }

    @Override
    public boolean aaS() {
        return this.cUz.isItemEnchanted();
    }

    @Override
    public boolean aaT() {
        return this.cUz.isItemDamaged();
    }

    @Override
    public boolean aaU() {
        return this.cUz.isItemStackDamageable();
    }

    @Override
    public void dR(String string) {
        this.cUz.setStackDisplayName(string);
    }

    @Override
    public void cR(int n) {
        if (this.cUz.getItem() == Items.leather_boots || this.cUz.getItem() == Items.leather_leggings || this.cUz.getItem() == Items.leather_chestplate || this.cUz.getItem() == Items.leather_helmet) {
            ((ItemArmor)this.cUz.getItem()).setColor(this.cUz, n);
        }
    }

    @Override
    public void l(String string, String string2) {
    }

    @Override
    public void aaV() {
        NBTTagCompound nBTTagCompound = this.cUz.getTagCompound();
        if (nBTTagCompound != null) {
            nBTTagCompound.removeTag("ench");
        }
    }

    @Override
    public int b(C02383_UZ c02383_UZ) {
        if (this.aaS()) {
            int n = C05125_db.minecraft.UY().a(c02383_UZ).ZY();
            NBTTagCompound nBTTagCompound = this.cUz.getTagCompound();
            NBTTagList nBTTagList = nBTTagCompound.getTagList("ench", 10);
            for (int i = 0; i < nBTTagList.tagCount(); ++i) {
                NBTTagCompound nBTTagCompound2 = nBTTagList.getCompoundTagAt(i);
                if (nBTTagCompound2.getShort("id") != n) continue;
                return nBTTagCompound2.getShort("lvl");
            }
        }
        return 0;
    }

    @Override
    public Object aaW() {
        return this.cUz;
    }

    @Override
    public boolean aaX() {
        return this.cUz.getItem() == Items.dye && this.cUz.getItemDamage() == 10;
    }

    @Override
    public boolean aaY() {
        return this.cUz.getItem() == Items.dye && this.cUz.getItemDamage() == 8;
    }

    @Override
    public boolean aaZ() {
        Item item = this.cUz.getItem();
        return item instanceof ItemBlock && ((ItemBlock)item).getBlock() == Blocks.stained_glass && this.cUz.getItemDamage() == 9;
    }

    @Override
    public boolean aba() {
        Item item = this.cUz.getItem();
        return item instanceof ItemBlock && ((ItemBlock)item).getBlock() == Blocks.stained_glass;
    }

    @Override
    public void k(String string, int n) {
        this.cUz.addEnchantment(Enchantment.getEnchantmentByLocation(string), n);
    }

    @Override
    public void e(C02425_VO c02425_VO) {
        this.cUA = (C03522_aPy)c02425_VO;
        this.cUz.setTagCompound(this.cUA.bJq());
    }

    @Override
    public C02607_Yl abb() {
        MapData mapData = Items.filled_map.getMapData(this.cUz, Minecraft.getMinecraft().theWorld);
        if (mapData == null) {
            return null;
        }
        return new C03541_aQQ(mapData);
    }

    @Override
    public List<C02555_Xm> abc() {
        List<String> list = this.cUz.getTooltip(Minecraft.getMinecraft().thePlayer, false);
        for (int i = 0; i < list.size(); ++i) {
            if (i == 0) {
                list.set(i, (Object)((Object)this.cUz.getRarity().rarityColor) + list.get(i));
                continue;
            }
            list.set(i, (Object)((Object)EnumChatFormatting.GRAY) + list.get(i));
        }
        C04083_ait.bhn.a(this, list);
        ArrayList<C02555_Xm> arrayList = new ArrayList<C02555_Xm>();
        for (String string : list) {
            arrayList.add(C06942_ab.mr(string));
        }
        return arrayList;
    }

    @Override
    public C02426_VP abd() {
        if (this.cUz.getItem() == Items.enchanted_book) {
            return new C03523_aPz(((ItemEnchantedBook)this.cUz.getItem()).getEnchantments(this.cUz));
        }
        return new C03523_aPz(this.cUz.getEnchantmentTagList());
    }

    @Override
    @Nullable
    public Map<String, Integer> abe() {
        return null;
    }

    @Override
    public void dC(boolean bl) {
    }

    @Override
    public List<C02444_Vh> abf() {
        throw new UnsupportedOperationException("1.20.6+ method");
    }

    @Override
    public boolean abg() {
        return this.cUz.getItem() instanceof ItemTool;
    }

    @Override
    public int abh() {
        throw new UnsupportedOperationException("1.16+");
    }

    @Override
    public float abi() {
        return 0.0f;
    }

    @Override
    public int abj() {
        return this.cUz.getRepairCost();
    }

    @Override
    public float a(C02541_XY c02541_XY) {
        return this.cUz.getStrVsBlock(((BlockState)((Object)c02541_XY)).getBlock());
    }
}

