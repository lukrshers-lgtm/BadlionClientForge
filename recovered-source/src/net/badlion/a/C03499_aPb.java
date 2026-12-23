/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02459_Vw;
import net.badlion.a.C03434_aOP;
import net.badlion.a.C03838_aeM;
import net.badlion.a.C03840_aeO;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.CraftingManager;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.item.crafting.ShapedRecipes;
import net.minecraft.item.crafting.ShapelessRecipes;

public class C03499_aPb
implements C02459_Vw {
    @Override
    public List<C03840_aeO> acs() {
        ArrayList<C03840_aeO> arrayList = new ArrayList<C03840_aeO>();
        for (IRecipe iRecipe : CraftingManager.getInstance().getRecipeList()) {
            if (!(iRecipe instanceof ShapedRecipes) && !(iRecipe instanceof ShapelessRecipes)) continue;
            ItemStack itemStack = iRecipe.getRecipeOutput();
            C03434_aOP c03434_aOP = new C03434_aOP(itemStack);
            if (itemStack == null || c03434_aOP.isEmpty()) continue;
            C03840_aeO c03840_aeO = null;
            for (C03840_aeO c03840_aeO2 : arrayList) {
                if (!c03840_aeO2.BB().l(c03434_aOP)) continue;
                c03840_aeO = c03840_aeO2;
                break;
            }
            ItemStack[] itemStackArray = new ItemStack[]{};
            if (iRecipe instanceof ShapedRecipes) {
                itemStackArray = ((ShapedRecipes)iRecipe).recipeItems;
            } else if (iRecipe instanceof ShapelessRecipes) {
                List<ItemStack> list = ((ShapelessRecipes)iRecipe).recipeItems;
                itemStackArray = list.toArray(new ItemStack[9]);
            }
            C02444_Vh[] object2 = new C02444_Vh[iRecipe.getRecipeSize()];
            int n = iRecipe instanceof ShapedRecipes ? ((ShapedRecipes)iRecipe).recipeWidth : 3;
            for (ItemStack itemStack2 : itemStackArray) {
                if (itemStack2 == null || itemStack2.getItem() == null) continue;
                int n2 = Arrays.asList(itemStackArray).indexOf(itemStack2);
                C03434_aOP c03434_aOP2 = new C03434_aOP(itemStack2);
                if (itemStack2.getItem() instanceof ItemBlock) {
                    ItemStack itemStack3 = new ItemStack(((ItemBlock)itemStack2.getItem()).getBlock(), itemStack2.stackSize, itemStack2.getItemDamage() < 30 ? itemStack2.getItemDamage() : 0);
                    c03434_aOP2 = new C03434_aOP(itemStack3);
                }
                object2[n2] = c03434_aOP2;
            }
            C03838_aeM c03838_aeM = new C03838_aeM(object2, n);
            C03840_aeO c03840_aeO3 = new C03840_aeO(c03434_aOP, c03838_aeM);
            if (c03840_aeO != null) {
                List<C03840_aeO> list = c03840_aeO.awa();
                if (list == null) {
                    list = new ArrayList<C03840_aeO>();
                }
                list.add(c03840_aeO3);
                c03840_aeO.L(list);
                continue;
            }
            arrayList.add(c03840_aeO3);
        }
        Collections.sort(arrayList);
        return arrayList;
    }
}

