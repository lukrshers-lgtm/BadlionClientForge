/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.File;
import java.io.InputStream;
import java.util.Objects;
import net.badlion.a.C02108_PP;
import net.badlion.a.C02404_Uu;
import net.badlion.a.C02405_Uv;
import net.badlion.a.C02411_VA;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02456_Vt;
import net.badlion.a.C02462_Vz;
import net.badlion.a.C02474_WK;
import net.badlion.a.C02475_WL;
import net.badlion.a.C02491_Wb;
import net.badlion.a.C02492_Wc;
import net.badlion.a.C02508_Ws;
import net.badlion.a.C02512_Ww;
import net.badlion.a.C02515_Wz;
import net.badlion.a.C02517_XA;
import net.badlion.a.C02550_Xh;
import net.badlion.a.C02554_Xl;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02564_Xv;
import net.badlion.a.C02568_Xz;
import net.badlion.a.C03460_aOp;
import net.badlion.a.C03477_aPF;
import net.badlion.a.C03479_aPH;
import net.badlion.a.C03494_aPW;
import net.badlion.a.C03497_aPZ;
import net.badlion.a.C03502_aPe;
import net.badlion.a.C03504_aPg;
import net.badlion.a.C03522_aPy;
import net.badlion.a.C03526_aQB;
import net.badlion.a.C03563_aQm;
import net.badlion.a.C03564_aQn;
import net.badlion.a.C03571_aQu;
import net.badlion.a.C03572_aQv;
import net.badlion.a.C03575_aQy;
import net.badlion.a.C04726_av;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.C06943_ac;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelPlayer;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.resources.ResourcePackRepository;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.PotionEffect;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentScore;
import net.minecraft.util.ChatComponentSelector;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.ChatStyle;
import net.minecraft.util.IChatComponent;

public class C03441_aOW
implements C02456_Vt {
    private final C02411_VA cUH = new C03504_aPg();
    private final C02512_Ww cUI = new C03494_aPW();

    @Override
    public C02568_Xz K(int n, int n2, int n3) {
        return new C03526_aQB(new PotionEffect(n, n2, n3));
    }

    @Override
    public C02555_Xm dU(String string) {
        return new C03572_aQv(new ChatComponentText(string));
    }

    @Override
    public C02555_Xm e(String string, Object ... objectArray) {
        return new C03572_aQv(new ChatComponentTranslation(string, objectArray));
    }

    @Override
    public C02555_Xm dV(String string) {
        return this.dU(string);
    }

    @Override
    public C02555_Xm m(String string, String string2) {
        return new C03572_aQv(new ChatComponentScore(string, string2));
    }

    @Override
    public C02555_Xm b(String string, C02555_Xm c02555_Xm) {
        return new C03572_aQv(new ChatComponentSelector(string));
    }

    @Override
    public C02555_Xm w(Object object) {
        if (object instanceof C02555_Xm) {
            return (C02555_Xm)object;
        }
        if (object instanceof IChatComponent) {
            return new C03572_aQv((IChatComponent)object);
        }
        return C06942_ab.mp(Objects.toString(object));
    }

    @Override
    public C02555_Xm dW(String string) {
        return new C03572_aQv(IChatComponent.Serializer.jsonToComponent(string));
    }

    @Override
    public C02564_Xv abO() {
        return new C03575_aQy(new ChatStyle());
    }

    @Override
    public C02425_VO dX(String string) {
        try {
            return new C03522_aPy(JsonToNBT.getTagFromJson(string));
        }
        catch (Exception exception) {
            return null;
        }
    }

    @Override
    public C02425_VO abP() {
        return new C03522_aPy(new NBTTagCompound());
    }

    @Override
    public C02411_VA abQ() {
        return this.cUH;
    }

    @Override
    public C02474_WK dY(String string) {
        return new C03563_aQm(string);
    }

    @Override
    public C02474_WK n(String string, String string2) {
        return new C03563_aQm(string, string2);
    }

    @Override
    public C02491_Wb cg(float f2) {
        return new C03477_aPF(new ModelBiped(f2));
    }

    @Override
    public C02491_Wb g(float f2, boolean bl) {
        return new C03477_aPF(new ModelPlayer(f2, bl));
    }

    @Override
    public C02492_Wc a(C02491_Wb c02491_Wb, int n, int n2) {
        ModelRenderer modelRenderer = new ModelRenderer(((C03477_aPF)c02491_Wb).bJt(), n, n2);
        ((C03477_aPF)c02491_Wb).bJt().boxList.remove(modelRenderer);
        return new C03479_aPH(modelRenderer);
    }

    @Override
    public C02492_Wc a(C02491_Wb c02491_Wb, String string) {
        ModelRenderer modelRenderer = new ModelRenderer(((C03477_aPF)c02491_Wb).bJt(), string);
        ((C03477_aPF)c02491_Wb).bJt().boxList.remove(modelRenderer);
        return new C03479_aPH(modelRenderer);
    }

    @Override
    public C02404_Uu e(InputStream inputStream) {
        return null;
    }

    @Override
    public C02475_WL a(C02462_Vz c02462_Vz, File file) {
        ResourcePackRepository resourcePackRepository = ((C03502_aPe)c02462_Vz).bJm();
        resourcePackRepository.getClass();
        return new C03564_aQn(resourcePackRepository.new ResourcePackRepository.Entry(file));
    }

    @Override
    public C02554_Xl n(long l) {
        return new C03571_aQu(BlockPos.fromLong(l));
    }

    @Override
    public C02405_Uv a(int n, C02555_Xm c02555_Xm) {
        return new C03460_aOp(n, c02555_Xm);
    }

    @Override
    public C02515_Wz abR() {
        return new C03497_aPZ(new Scoreboard());
    }

    @Override
    public <T> C02550_Xh<T> a(C02550_Xh<T> c02550_Xh) {
        return c02550_Xh;
    }

    @Override
    public C02512_Ww abS() {
        return this.cUI;
    }

    @Override
    public C02108_PP abT() {
        return new C02108_PP(new C04726_av());
    }

    @Override
    public C02508_Ws a(C06943_ac<Boolean> c06943_ac, String string, String string2) {
        return null;
    }

    @Override
    public C02517_XA abU() {
        return null;
    }
}

