/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  com.google.common.collect.Lists
 */
package net.badlion.a;

import com.google.common.base.Function;
import com.google.common.collect.Lists;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import net.badlion.a.C02442_Vf;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02449_Vm;
import net.badlion.a.C02451_Vo;
import net.badlion.a.C02568_Xz;
import net.badlion.a.C03429_aOK;
import net.badlion.a.C03434_aOP;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemBed;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemFishingRod;
import net.minecraft.item.ItemFlintAndSteel;
import net.minecraft.item.ItemHoe;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemShears;
import net.minecraft.item.ItemSpade;
import net.minecraft.item.ItemSword;
import net.minecraft.item.ItemTool;
import net.minecraft.potion.PotionEffect;

public class C03428_aOJ
implements C02442_Vf {
    private static final Function<PotionEffect, C02568_Xz> cUu = new C03429_aOK();
    private final Item cUv;

    public C03428_aOJ(Item item) {
        this.cUv = item;
    }

    @Override
    public boolean aaa() {
        Item item = this.cUv;
        return item instanceof ItemBlock && ((ItemBlock)item).getBlock() == Blocks.tnt;
    }

    @Override
    public boolean aab() {
        return this.cUv.equals(Items.bow);
    }

    @Override
    public boolean aac() {
        return this.cUv instanceof ItemPotion;
    }

    @Override
    public boolean aad() {
        return this.cUv.equals(Items.fishing_rod);
    }

    @Override
    public boolean aae() {
        return this.cUv == Items.skull;
    }

    @Override
    public boolean aaf() {
        return this.cUv == Items.reeds;
    }

    @Override
    public boolean aag() {
        return this.cUv instanceof ItemHoe;
    }

    @Override
    public boolean aah() {
        return this.cUv == Items.blaze_rod;
    }

    @Override
    public boolean aai() {
        return this.cUv instanceof ItemPickaxe;
    }

    @Override
    public boolean aaj() {
        return this.cUv instanceof ItemAxe;
    }

    @Override
    public boolean aak() {
        return this.cUv instanceof ItemSword;
    }

    @Override
    public boolean aal() {
        return false;
    }

    @Override
    public boolean aam() {
        Item item = this.cUv;
        return item instanceof ItemTool || item instanceof ItemSword || item instanceof ItemBow || item instanceof ItemShears || item instanceof ItemFlintAndSteel || item instanceof ItemFishingRod;
    }

    @Override
    public boolean aan() {
        return this.cUv instanceof ItemSpade;
    }

    @Override
    public List<C02568_Xz> f(C02444_Vh c02444_Vh) {
        if (!this.aac()) {
            return null;
        }
        List<PotionEffect> list = ((ItemPotion)this.cUv).getEffects(((C03434_aOP)c02444_Vh).bJj());
        if (list == null) {
            return Collections.emptyList();
        }
        return Lists.transform(list, cUu);
    }

    @Override
    public int g(C02444_Vh c02444_Vh) {
        return this.cUv.getMaxItemUseDuration(((C03434_aOP)c02444_Vh).bJj());
    }

    @Override
    public String h(C02444_Vh c02444_Vh) {
        return this.cUv.getItemStackDisplayName(((C03434_aOP)c02444_Vh).bJj());
    }

    @Override
    public boolean aao() {
        return this.cUv.isDamageable();
    }

    public Item bJi() {
        return this.cUv;
    }

    @Override
    public boolean a(C02442_Vf c02442_Vf) {
        return c02442_Vf != null && this.cUv == c02442_Vf.getItem();
    }

    @Override
    public boolean aap() {
        return this.cUv == Items.paper;
    }

    @Override
    public boolean isBlock() {
        return this.cUv instanceof ItemBlock;
    }

    @Override
    public String getName() {
        return Item.itemRegistry.getNameForObject(this.cUv).getResourcePath();
    }

    @Override
    public int aaq() {
        return Item.getIdFromItem(this.cUv);
    }

    @Override
    public boolean aar() {
        Item item = this.cUv;
        return item instanceof ItemBlock && ((ItemBlock)item).getBlock() == Blocks.barrier;
    }

    @Override
    public boolean aas() {
        Item item = this.cUv;
        return item instanceof ItemBlock && ((ItemBlock)item).getBlock() == Blocks.hopper;
    }

    @Override
    public boolean aat() {
        Item item = this.cUv;
        return item instanceof ItemBlock && ((ItemBlock)item).getBlock() == Blocks.dropper;
    }

    @Override
    public boolean aau() {
        Item item = this.cUv;
        return item instanceof ItemBlock && ((ItemBlock)item).getBlock() == Blocks.dispenser;
    }

    @Override
    public boolean aav() {
        return this.cUv == Items.filled_map;
    }

    @Override
    public String aaw() {
        if (this.cUv instanceof ItemArmor) {
            return ((ItemArmor)this.cUv).getArmorMaterial().getName();
        }
        return null;
    }

    @Override
    public String aax() {
        if (this.cUv instanceof ItemTool) {
            return ((ItemTool)this.cUv).getToolMaterialName();
        }
        if (this.cUv instanceof ItemSword) {
            return ((ItemSword)this.cUv).getToolMaterialName();
        }
        return null;
    }

    @Override
    public int j(C02444_Vh c02444_Vh) {
        if (this.cUv instanceof ItemArmor) {
            return ((ItemArmor)this.cUv).getColor(((C03434_aOP)c02444_Vh).bJj());
        }
        return 0;
    }

    @Override
    public boolean aay() {
        Item item = this.cUv;
        return item instanceof ItemBlock && ((ItemBlock)item).getBlock() == Blocks.beacon;
    }

    @Override
    public boolean aaz() {
        return this.cUv == Items.enchanted_book;
    }

    @Override
    public boolean a(C02451_Vo c02451_Vo) {
        switch (c02451_Vo) {
            case ENDER_CHEST: {
                Item item = this.cUv;
                return item instanceof ItemBlock && ((ItemBlock)item).getBlock() == Blocks.ender_chest;
            }
            case ARROW: {
                return this.cUv == Items.arrow;
            }
            case SHULKER_BOX: {
                return false;
            }
            case AXE: {
                return this.cUv instanceof ItemAxe;
            }
            case HOE: {
                return this.cUv instanceof ItemHoe;
            }
            case SHEARS: {
                return this.cUv instanceof ItemShears;
            }
            case SHOVEL: {
                return this.cUv instanceof ItemSpade;
            }
            case PICKAXE: {
                return this.cUv instanceof ItemPickaxe;
            }
        }
        return false;
    }

    @Override
    public boolean aaA() {
        return this.cUv instanceof ItemBed;
    }

    @Override
    public int aaB() {
        return this.cUv.getItemStackLimit();
    }

    @Override
    public String XR() {
        return null;
    }

    @Override
    public Optional<C02449_Vm> aaC() {
        String string = Item.itemRegistry.getNameForObject(this.cUv).getResourcePath();
        try {
            return Optional.of(C02449_Vm.valueOf(string.toUpperCase(Locale.ROOT)));
        }
        catch (IllegalArgumentException illegalArgumentException) {
            return Optional.empty();
        }
    }

    @Override
    public int aaD() {
        return this.cUv.getItemEnchantability();
    }

    @Override
    public /* synthetic */ Object getItem() {
        return this.bJi();
    }
}

