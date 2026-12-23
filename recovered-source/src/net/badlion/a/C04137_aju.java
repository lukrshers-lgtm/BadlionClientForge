/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 */
package net.badlion.a;

import java.io.IOException;
import java.lang.invoke.LambdaMetafactory;
import java.util.Arrays;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02380_UW;
import net.badlion.a.C02381_UX;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04122_ajf;
import net.badlion.a.C04124_ajh;
import net.badlion.a.C04278_amc;
import net.badlion.a.C04284_ami;
import net.badlion.a.C04293_amr;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06942_ab;
import org.joml.Vector3d;

public class C04137_aju
implements C04124_ajh {
    /*
     * Recovered potentially malformed switches.  Disable with '--allowmalformedswitch false'
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(String[] var1_1) {
        var2_2 = C04083_ait.bir.aMG();
        if (!var2_2.isPresent() || !var2_2.get().aLT()) {
            var3_3 = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to run command: Current room id is unknown", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED}));
            C05125_db.minecraft.UQ().f(var3_3);
            return;
        }
        var3_4 = C04083_ait.bir.aMK();
        if (!var3_4.isPresent()) {
            var4_5 = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to run command: No route currently active", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED, C02489_WZ.YELLOW}));
            C05125_db.minecraft.UQ().f(var4_5);
            return;
        }
        if (var1_1.length >= 2) {
            var4_6 = C04083_ait.bir.aMz().anyMatch((Predicate<C04278_amc>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, a(java.util.Optional net.badlion.a.C04278_amc ), (Lnet/badlion/a/C04278_amc;)Z)(var3_4));
            if (!var4_6) {
                var5_8 = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to run command: Route is default and therefore not modifiable, see {2}/route clone [name]{1} to create a modifiable copy of the route", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED, C02489_WZ.YELLOW}));
                C05125_db.minecraft.UQ().f(var5_8);
                return;
            }
            var5_9 = var1_1[1];
            var6_10 = var5_9;
            var7_11 = -1;
            switch (var6_10.hashCode()) {
                case -1660490692: {
                    if (!var6_10.equals("swaponlocked")) break;
                    var7_11 = 0;
                    break;
                }
                case -505017823: {
                    if (!var6_10.equals("hologram")) break;
                    var7_11 = 1;
                    break;
                }
            }
            block8 : switch (var7_11) {
                case 0: {
                    if (var1_1.length == 2) {
                        var8_12 = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to run command: Usage {2}/route sectionmeta swaponlocked [null|<value>]", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED, C02489_WZ.YELLOW}));
                        C05125_db.minecraft.UQ().f(var8_12);
                        return;
                    }
                    var8_13 = var1_1[2];
                    var8_13 = var8_13.equals("null") != false ? null : C04122_ajf.gw((String)var8_13);
                    try {
                        var3_4.get().aMY().swapOnLocked = var8_13;
                        C04083_ait.bir.a(var2_2.get().aLN(), var3_4.get().aMX());
                        C04083_ait.bir.a(var3_4.get().aMX(), var2_2.get().aLN(), var3_4.get().aMX().aMn());
                        C04083_ait.bir.f(var3_4.get());
                        var9_16 = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2714 Set route sectionmeta SwapOnLocked to: ", new Object[]{C02489_WZ.AQUA, C02489_WZ.GREEN}));
                        var9_16.s(C04122_ajf.a((String)var8_13, var2_2.get()));
                        C05125_db.minecraft.UQ().f((C02555_Xm)var9_16);
                        break;
                    }
                    catch (IOException var9_17) {
                        var10_18 = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to update the route: {2}", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED, var9_17.getMessage()}));
                        C05125_db.minecraft.UQ().f(var10_18);
                        return;
                    }
                }
                case 1: {
                    if (var1_1.length == 2) {
                        var8_14 = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to run command: Usage {2}/route sectionmeta hologram [add|remove]", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED, C02489_WZ.YELLOW}));
                        C05125_db.minecraft.UQ().f(var8_14);
                        return;
                    }
                    var9_16 = var8_13 = var1_1[2];
                    var10_19 = -1;
                    switch (var9_16.hashCode()) {
                        case 96417: {
                            if (!var9_16.equals("add")) break;
                            var10_19 = 0;
                            break;
                        }
                        case -934610812: {
                            if (!var9_16.equals("remove")) break;
                            var10_19 = 1;
                            break;
                        }
                    }
                    switch (var10_19) {
                        case 0: {
                            if (var1_1.length == 3) {
                                var11_20 = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to run command: Usage {2}/route sectionmeta hologram add [text]", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED, C02489_WZ.YELLOW}));
                                C05125_db.minecraft.UQ().f(var11_20);
                                return;
                            }
                            var11_21 = C05125_db.minecraft.UQ();
                            var12_24 = Arrays.stream(var1_1).skip(3L).collect(Collectors.joining(" "));
                            var13_27 = (int)Math.floor(var11_21.lO());
                            var14_30 = (int)Math.floor(var11_21.lP());
                            var15_33 = (int)Math.floor(var11_21.lQ());
                            var16_35 = var3_4.get().aMY().aNe();
                            var17_36 = var2_2.get().ae(var13_27, var14_30, var15_33);
                            var16_35.add(new C04293_amr.N05454_a(C02489_WZ.getTextWithFormattingCodesFromAmpersand(var12_24), new Vector3d((double)var17_36[0], (double)var17_36[1], (double)var17_36[2])));
                            try {
                                C04083_ait.bir.a(var2_2.get().aLN(), var3_4.get().aMX());
                                C04083_ait.bir.a(var3_4.get().aMX(), var2_2.get().aLN(), var3_4.get().aMX().aMn());
                                C04083_ait.bir.f(var3_4.get());
                                var18_37 = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2714 Added new hologram to section meta: ", new Object[]{C02489_WZ.AQUA, C02489_WZ.GREEN}));
                                var18_37.s(C04122_ajf.a(var16_35.get(var16_35.size() - 1)));
                                C05125_db.minecraft.UQ().f(var18_37);
                                break block8;
                            }
                            catch (IOException var18_38) {
                                var19_39 = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to update the route: {2}", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED, var18_38.getMessage()}));
                                C05125_db.minecraft.UQ().f(var19_39);
                                return;
                            }
                        }
                        case 1: {
                            if (var1_1.length == 3) {
                                var11_22 = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to run command: Usage {2}/route sectionmeta hologram remove [id]", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED, C02489_WZ.YELLOW}));
                                C05125_db.minecraft.UQ().f(var11_22);
                                return;
                            }
                            var11_21 = var1_1[3];
                            try {
                                var12_25 = Integer.parseInt((String)var11_21);
                                var13_28 = var3_4.get().aMY().aNe().remove(var12_25);
                                try {
                                    C04083_ait.bir.a(var2_2.get().aLN(), var3_4.get().aMX());
                                    C04083_ait.bir.a(var3_4.get().aMX(), var2_2.get().aLN(), var3_4.get().aMX().aMn());
                                    C04083_ait.bir.f(var3_4.get());
                                    var14_31 = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2714 Removed hologram from section meta: ", new Object[]{C02489_WZ.AQUA, C02489_WZ.GREEN}));
                                    var14_31.s(C04122_ajf.a(var13_28));
                                    C05125_db.minecraft.UQ().f(var14_31);
                                    ** break;
                                }
                                catch (IOException var14_32) {
                                    var15_34 = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to update the route: {2}", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED, var14_32.getMessage()}));
                                    C05125_db.minecraft.UQ().f(var15_34);
                                    return;
lbl120:
                                    // 1 sources

                                    break block8;
                                }
                            }
                            catch (NumberFormatException var12_26) {
                                var13_29 = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to run command: id must be a number", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED}));
                                C05125_db.minecraft.UQ().f(var13_29);
                                return;
                            }
                        }
                    }
                    var11_23 = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to run command: Usage {2}/route sectionmeta hologram [add|remove]", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED, C02489_WZ.YELLOW}));
                    C05125_db.minecraft.UQ().f(var11_23);
                    return;
                }
                default: {
                    var8_15 = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to run command: Unknown meta value: {2}{3}", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED, C02489_WZ.YELLOW, var5_9}));
                    C05125_db.minecraft.UQ().f(var8_15);
                    return;
                }
            }
        }
        var4_7 = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2714 Meta for current section: (", new Object[]{C02489_WZ.AQUA, C02489_WZ.GREEN}));
        var4_7.s(C04122_ajf.a(var3_4.get().aMX(), var2_2.get().aLN(), C02489_WZ.WHITE));
        var4_7.s(C06942_ab.mr((Object)C02489_WZ.GRAY + ":" + (Object)C02489_WZ.WHITE + var3_4.get().getIndex()));
        var4_7.s(C06942_ab.a(")", C02489_WZ.GREEN));
        var5_9 = var3_4.get().aMY().swapOnLocked;
        var4_7.s(C06942_ab.mr(C01883_LC.b("\n{0} - {1}SwapOnLocked{0}: ", new Object[]{C02489_WZ.GRAY, C02489_WZ.YELLOW})));
        var4_7.s(C04122_ajf.a(var5_9, var2_2.get()));
        var4_7.s(C06942_ab.mp(" "));
        var4_7.s(C06942_ab.a("[EDIT]", C02489_WZ.GRAY).b(C02381_UX.N03248_a.SHOW_TEXT, C06942_ab.mr(C01883_LC.b("Click to modify", new Object[0]))).b(C02380_UW.N03246_a.SUGGEST_COMMAND, "/route sectionmeta swaponlocked "));
        if (var5_9 != null) {
            var4_7.s(C06942_ab.mp(" "));
            var4_7.s(C06942_ab.a("[REMOVE]", C02489_WZ.GRAY).b(C02381_UX.N03248_a.SHOW_TEXT, C06942_ab.mr(C01883_LC.b("Click to remove", new Object[0]))).b(C02380_UW.N03246_a.RUN_COMMAND, "/route sectionmeta swaponlocked null"));
        }
        var6_10 = var3_4.get().aMY().aNe();
        var4_7.s(C06942_ab.mr(C01883_LC.b("\n{0} - {1}Holograms{0}: ", new Object[]{C02489_WZ.GRAY, C02489_WZ.YELLOW})));
        var4_7.s(C06942_ab.a("[ADD]", C02489_WZ.GRAY).b(C02381_UX.N03248_a.SHOW_TEXT, C06942_ab.mr(C01883_LC.b("Click to add", new Object[0]))).b(C02380_UW.N03246_a.SUGGEST_COMMAND, "/route sectionmeta hologram add "));
        var7_11 = 0;
        var8_13 = var6_10.iterator();
        while (true) {
            if (!var8_13.hasNext()) {
                C05125_db.minecraft.UQ().f(var4_7);
                return;
            }
            var9_16 = (C04293_amr.N05454_a)var8_13.next();
            var4_7.s(C06942_ab.mr(String.format("\n    %s: ", new Object[]{C02489_WZ.GRAY.toString() + var7_11})));
            var4_7.s(C04122_ajf.a((C04293_amr.N05454_a)var9_16));
            var4_7.s(C06942_ab.mp(" "));
            var4_7.s(C06942_ab.a("[REMOVE]", C02489_WZ.GRAY).b(C02381_UX.N03248_a.SHOW_TEXT, C06942_ab.mr(C01883_LC.b("Click to remove", new Object[0]))).b(C02380_UW.N03246_a.RUN_COMMAND, "/route sectionmeta hologram remove " + var7_11));
            ++var7_11;
        }
    }

    @Override
    public Stream<String> p(String[] stringArray) {
        if (stringArray.length == 2) {
            return Stream.of("swaponlocked", "hologram");
        }
        if (stringArray.length == 3 && stringArray[1].equalsIgnoreCase("swaponlocked")) {
            return Stream.of("null");
        }
        if (stringArray.length == 3 && stringArray[1].equalsIgnoreCase("hologram")) {
            return Stream.of("add", "remove");
        }
        return Stream.empty();
    }

    private static /* synthetic */ boolean a(Optional optional, C04278_amc c04278_amc) {
        return c04278_amc == ((C04284_ami)optional.get()).aMX();
    }
}

