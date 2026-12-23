/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package net.badlion.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02380_UW;
import net.badlion.a.C02381_UX;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02564_Xv;
import net.badlion.a.C03349_aMk;
import net.badlion.a.C04848_axP;
import net.badlion.clientcommon.util.C06942_ab;
import net.badlion.clientcommon.util.Pair;
import org.jetbrains.annotations.Nullable;

public class C04847_axO {
    public static final C04847_axO cmZ = new C04847_axO();
    private static final Pattern cna = Pattern.compile("[xyzXYZ][=: ]+[+-]?\\d+\\.?\\d+");
    private static final String cnb = "[=:, ]+";
    private static final Pattern cnc = Pattern.compile("(?<=[^\\w\u00a7,.\\p{Sc}]|^)(?<x>[+-]?\\d+(?:\\.\\d+)?)(?<seperator>[, ]+)(?<y>[+-]?\\d+(?:\\.\\d+)?)\\k<seperator>(?<z>[+-]?\\d+(?:\\.\\d+)?)(?=[^\\w,.]|$)(?! [Cc]oins)");
    private static final Pattern cnd = Pattern.compile("(?<=[^\\w\u00a7,.\\p{Sc}]|^)(?<x>[+-]?\\d+(?:\\.\\d+)?)[, ]+(?<z>[+-]?\\d+(?:\\.\\d+)?)(?=[^\\w,.]|$)(?! [Cc]oins)");

    private C04847_axO() {
    }

    @Nullable
    public C02555_Xm b(C02555_Xm c02555_Xm, boolean bl) {
        try {
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            C02555_Xm c02555_Xm2 = c02555_Xm.ajv().b(n03441_a -> {
                List<C04848_axP> list = this.lb(n03441_a.text);
                if (list.isEmpty()) {
                    return Collections.singletonList(n03441_a);
                }
                ArrayList<C02555_Xm.N03441_a> arrayList = new ArrayList<C02555_Xm.N03441_a>();
                for (int i = 0; i < list.size(); ++i) {
                    C04848_axP c04848_axP = i == 0 ? null : list.get(i - 1);
                    C04848_axP c04848_axP2 = list.get(i);
                    C04848_axP c04848_axP3 = i == list.size() - 1 ? null : list.get(i + 1);
                    String string = n03441_a.text.substring(c04848_axP != null ? c04848_axP.blY() : 0, c04848_axP2.blX());
                    String string2 = n03441_a.text.substring(c04848_axP2.blX(), c04848_axP2.blY());
                    String string3 = c04848_axP3 == null ? n03441_a.text.substring(c04848_axP2.blY()) : null;
                    arrayList.add(new C02555_Xm.N03441_a(string, n03441_a.aNZ.ajL()));
                    C02564_Xv c02564_Xv = n03441_a.aNZ.ajL().c(C02381_UX.N03248_a.SHOW_TEXT, C06942_ab.mp(C01883_LC.b("Click to create a Waypoint @ {0}", c04848_axP2.toString()))).c(C02380_UW.N03246_a.RUN_COMMAND, "/blcparsedwp " + c04848_axP2.getX() + " " + c04848_axP2.getY() + " " + c04848_axP2.lg());
                    if (bl) {
                        c02564_Xv.eu(true);
                    }
                    arrayList.add(new C02555_Xm.N03441_a(string2, c02564_Xv));
                    if (string3 == null) continue;
                    arrayList.add(new C02555_Xm.N03441_a(string3, n03441_a.aNZ.ajL()));
                }
                atomicBoolean.set(true);
                return arrayList;
            });
            if (atomicBoolean.get()) {
                return c02555_Xm2;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return null;
    }

    private List<C04848_axP> lb(String string) {
        String string2;
        String string3;
        int n;
        ArrayList<C04848_axP> arrayList = new ArrayList<C04848_axP>();
        Matcher matcher = cna.matcher(string);
        C04848_axP c04848_axP = null;
        while (matcher.find()) {
            String[] stringArray;
            int n2 = matcher.start();
            n = matcher.end();
            if (c04848_axP == null) {
                c04848_axP = new C04848_axP(n2);
            }
            if (!c04848_axP.aa(string3 = (stringArray = string.substring(n2, n).replaceAll(cnb, " ").trim().split(" "))[0], string2 = stringArray[1])) {
                if (c04848_axP.validate()) {
                    arrayList.add(c04848_axP);
                }
                c04848_axP = new C04848_axP(n2);
                c04848_axP.aa(string3, string2);
            }
            c04848_axP.hu(n);
            if (!c04848_axP.isComplete()) continue;
            if (c04848_axP.validate()) {
                arrayList.add(c04848_axP);
            }
            c04848_axP = null;
        }
        if (c04848_axP != null && c04848_axP.validate()) {
            arrayList.add(c04848_axP);
        }
        matcher = cnc.matcher(string);
        C03349_aMk c03349_aMk = new C03349_aMk();
        while (matcher.find()) {
            n = matcher.start();
            int n3 = matcher.end();
            c03349_aMk.ranges.add(Pair.of(n, n3));
            string3 = matcher.group("x");
            string2 = matcher.group("y");
            String string4 = matcher.group("z");
            c04848_axP = new C04848_axP(n, n3);
            c04848_axP.aa("x", string3);
            c04848_axP.aa("y", string2);
            c04848_axP.aa("z", string4);
            if (!c04848_axP.validate()) continue;
            arrayList.add(c04848_axP);
        }
        matcher = cnd.matcher(string);
        while (matcher.find()) {
            int n4;
            n = matcher.start();
            if (c03349_aMk.ch(n, n4 = matcher.end())) continue;
            string3 = matcher.group("x");
            string2 = matcher.group("z");
            c04848_axP = new C04848_axP(n, n4);
            c04848_axP.aa("x", string3);
            c04848_axP.aa("z", string2);
            if (!c04848_axP.validate()) continue;
            arrayList.add(c04848_axP);
        }
        arrayList.sort(Comparator.comparingInt(C04848_axP::blX));
        return arrayList;
    }
}

