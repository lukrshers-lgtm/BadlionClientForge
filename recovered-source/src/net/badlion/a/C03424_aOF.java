/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import net.badlion.a.C02425_VO;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C03434_aOP;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;

public class C03424_aOF
extends C03434_aOP {
    public static final C02444_Vh cUq = new C03424_aOF();

    private C03424_aOF() {
        super(new ItemStack(Blocks.air, 0));
    }

    @Override
    public boolean isEmpty() {
        return true;
    }

    @Override
    @NotNull
    public C02444_Vh aaM() {
        return this;
    }

    @Override
    public boolean l(C02444_Vh c02444_Vh) {
        return c02444_Vh.isEmpty();
    }

    @Override
    public boolean m(C02444_Vh c02444_Vh) {
        return c02444_Vh.isEmpty();
    }

    @Override
    public void c(C02425_VO c02425_VO) {
        throw new UnsupportedOperationException("Cannot deserialize EmptyItemStack.");
    }

    @Override
    public void d(C02425_VO c02425_VO) {
        throw new UnsupportedOperationException("Cannot serialize EmptyItemStack.");
    }

    @Override
    public void e(C02425_VO c02425_VO) {
        throw new UnsupportedOperationException("Cannot mutate EmptyItemStack.");
    }

    @Override
    public void dR(String string) {
        throw new UnsupportedOperationException("Cannot mutate EmptyItemStack.");
    }

    @Override
    public void cR(int n) {
        throw new UnsupportedOperationException("Cannot mutate EmptyItemStack.");
    }

    @Override
    public void aaV() {
        throw new UnsupportedOperationException("Cannot mutate EmptyItemStack.");
    }

    @Override
    public void k(String string, int n) {
        throw new UnsupportedOperationException("Cannot mutate EmptyItemStack.");
    }
}

