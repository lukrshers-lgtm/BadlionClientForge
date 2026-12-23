/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Locale;
import java.util.Optional;
import java.util.stream.Stream;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02380_UW;
import net.badlion.a.C02381_UX;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04124_ajh;
import net.badlion.a.C04205_alI;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06942_ab;

public class C04141_ajy
implements C04124_ajh {
    @Override
    public void k(String[] stringArray) {
        C04083_ait c04083_ait = C05125_db.getInstance().getActiveModProfile().getSkyblockAddons();
        Optional<C04205_alI> optional = C04083_ait.bir.aMG();
        if (!optional.isPresent() || !optional.get().aLT()) {
            C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to run command: Current room id is unknown", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED}));
            C05125_db.minecraft.UQ().f(c02555_Xm);
            return;
        }
        if (stringArray.length == 1) {
            stringArray = new String[]{"whitelist", "list"};
        }
        String string = optional.get().aLN();
        if (stringArray.length >= 3) {
            string = stringArray[2];
        }
        switch (stringArray[1].toLowerCase(Locale.ROOT)) {
            case "list": {
                string = optional.get().aLN();
                C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2714 Room whitelist: ", new Object[]{C02489_WZ.AQUA, C02489_WZ.GREEN}));
                if (!c04083_ait.dungeonRoutesRoomWhitelist.contains(string)) {
                    c02555_Xm.s(C06942_ab.a("[ADD THIS ROOM]", C02489_WZ.YELLOW).b(C02381_UX.N03248_a.SHOW_TEXT, C06942_ab.mr(C01883_LC.b("Click to add", new Object[0]))).b(C02380_UW.N03246_a.RUN_COMMAND, "/route whitelist add"));
                } else {
                    c02555_Xm.s(C06942_ab.a("[REMOVE THIS ROOM]", C02489_WZ.YELLOW).b(C02381_UX.N03248_a.SHOW_TEXT, C06942_ab.mr(C01883_LC.b("Click to add", new Object[0]))).b(C02380_UW.N03246_a.RUN_COMMAND, "/route whitelist remove"));
                }
                for (String string2 : c04083_ait.dungeonRoutesRoomWhitelist) {
                    c02555_Xm.s(C06942_ab.mr("\n" + (Object)((Object)C02489_WZ.GRAY) + " - "));
                    c02555_Xm.s(C06942_ab.a("[X]", C02489_WZ.RED).b(C02381_UX.N03248_a.SHOW_TEXT, C06942_ab.mr(C01883_LC.b("Click to remove", new Object[0]))).b(C02380_UW.N03246_a.RUN_COMMAND, "/route whitelist remove " + string2));
                    c02555_Xm.s(C06942_ab.mr(" " + string2));
                }
                C05125_db.minecraft.UQ().f(c02555_Xm);
                return;
            }
            case "add": {
                if (c04083_ait.dungeonRoutesRoomWhitelist.add(string)) {
                    C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2714 Successfully added {2} to the route room whitelist!", new Object[]{C02489_WZ.AQUA, C02489_WZ.GREEN, string}));
                    C05125_db.minecraft.UQ().f(c02555_Xm);
                } else {
                    C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to add room to whitelist: Room is already whitelisted!", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED}));
                    C05125_db.minecraft.UQ().f(c02555_Xm);
                }
                return;
            }
            case "remove": {
                if (c04083_ait.dungeonRoutesRoomWhitelist.remove(string)) {
                    C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2714 Successfully removed {2} from the route room whitelist!", new Object[]{C02489_WZ.AQUA, C02489_WZ.GREEN, string}));
                    C05125_db.minecraft.UQ().f(c02555_Xm);
                } else {
                    C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to remove room from whitelist: Room is not currently whitelisted!", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED}));
                    C05125_db.minecraft.UQ().f(c02555_Xm);
                }
                return;
            }
            case "clear": {
                if (!c04083_ait.dungeonRoutesRoomWhitelist.isEmpty()) {
                    c04083_ait.dungeonRoutesRoomWhitelist.clear();
                    C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2714 Successfully cleared the route room whitelist!", new Object[]{C02489_WZ.AQUA, C02489_WZ.GREEN}));
                    C05125_db.minecraft.UQ().f(c02555_Xm);
                } else {
                    C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to clear the route room whitelist: Whitelist is already empty!", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED}));
                    C05125_db.minecraft.UQ().f(c02555_Xm);
                }
                return;
            }
        }
        C02555_Xm c02555_Xm = C06942_ab.mr(C01883_LC.b("{0}[BLC] {1}\u2715 Failed to run command: Unknown argument value: {2}{3}", new Object[]{C02489_WZ.AQUA, C02489_WZ.RED, C02489_WZ.YELLOW, stringArray[1]}));
        C05125_db.minecraft.UQ().f(c02555_Xm);
    }

    @Override
    public Stream<String> p(String[] stringArray) {
        if (stringArray.length == 2) {
            return Stream.of("list", "add", "remove", "clear");
        }
        return Stream.empty();
    }
}

