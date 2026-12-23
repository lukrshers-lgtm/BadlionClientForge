/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package net.badlion.a;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Locale;
import net.badlion.a.C01883_LC;
import net.badlion.a.C03055_aHH;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C03063_aHP;
import net.badlion.a.C03064_aHQ;
import net.badlion.a.C03065_aHR;
import net.badlion.a.C03066_aHS;
import net.badlion.a.C05125_db;

public class C01993_NG {
    public void a(C03056_aHI c03056_aHI) {
        C05125_db.minecraft.q(() -> C05125_db.getInstance().fI().An().a(c03056_aHI));
    }

    public void a(C03057_aHJ c03057_aHJ) {
        this.a(c03057_aHJ.byT());
    }

    public void a(C03056_aHI.N04018_a n04018_a, String string, String string2) {
        this.a(C03057_aHJ.b(n04018_a, string, string2));
    }

    public void g(JsonObject jsonObject) {
        C03063_aHP c03063_aHP = (C03063_aHP)C05125_db.iR.fromJson((JsonElement)jsonObject, C03063_aHP.class);
        if (c03063_aHP == null) {
            return;
        }
        switch (c03063_aHP.getType().toLowerCase(Locale.ROOT)) {
            case "gamification-crate-received": {
                String string;
                C03066_aHS c03066_aHS = (C03066_aHS)C05125_db.iR.fromJson((JsonElement)c03063_aHP.bqJ(), C03066_aHS.class);
                if (c03066_aHS.aOz() == 1) {
                    block13 : switch (c03066_aHS.getSource()) {
                        case "hourly": {
                            switch (c03066_aHS.byX()) {
                                case "common": {
                                    string = C01883_LC.b("You have received a common crate for playing on BLC", new Object[0]);
                                    break block13;
                                }
                                case "rare": {
                                    string = C01883_LC.b("You have received a rare crate for playing on BLC", new Object[0]);
                                    break block13;
                                }
                                case "epic": {
                                    string = C01883_LC.b("You have received a epic crate for playing on BLC", new Object[0]);
                                    break block13;
                                }
                                case "legendary": {
                                    string = C01883_LC.b("You have received a legendary crate for playing on BLC", new Object[0]);
                                    break block13;
                                }
                                case "liondary": {
                                    string = C01883_LC.b("You have received a liondary crate for playing on BLC", new Object[0]);
                                    break block13;
                                }
                            }
                            string = C01883_LC.b("You have received a crate for playing on BLC", new Object[0]);
                            break;
                        }
                        default: {
                            switch (c03066_aHS.byX()) {
                                case "common": {
                                    string = C01883_LC.b("You have received a common crate", new Object[0]);
                                    break block13;
                                }
                                case "rare": {
                                    string = C01883_LC.b("You have received a rare crate", new Object[0]);
                                    break block13;
                                }
                                case "epic": {
                                    string = C01883_LC.b("You have received a epic crate", new Object[0]);
                                    break block13;
                                }
                                case "legendary": {
                                    string = C01883_LC.b("You have received a legendary crate", new Object[0]);
                                    break block13;
                                }
                                case "liondary": {
                                    string = C01883_LC.b("You have received a liondary crate", new Object[0]);
                                    break block13;
                                }
                            }
                            string = C01883_LC.b("You have received a crate", new Object[0]);
                        }
                    }
                } else {
                    block47 : switch (c03066_aHS.getSource()) {
                        case "hourly": {
                            switch (c03066_aHS.byX()) {
                                case "common": {
                                    string = C01883_LC.b("You have received {0} common crates for playing on BLC", c03066_aHS.aOz());
                                    break block47;
                                }
                                case "rare": {
                                    string = C01883_LC.b("You have received {0} rare crates for playing on BLC", c03066_aHS.aOz());
                                    break block47;
                                }
                                case "epic": {
                                    string = C01883_LC.b("You have received {0} epic crates for playing on BLC", c03066_aHS.aOz());
                                    break block47;
                                }
                                case "legendary": {
                                    string = C01883_LC.b("You have received {0} legendary crates for playing on BLC", c03066_aHS.aOz());
                                    break block47;
                                }
                                case "liondary": {
                                    string = C01883_LC.b("You have received {0} liondary crates for playing on BLC", c03066_aHS.aOz());
                                    break block47;
                                }
                            }
                            string = C01883_LC.b("You have received {0} crates for playing on BLC", c03066_aHS.aOz());
                            break;
                        }
                        default: {
                            switch (c03066_aHS.byX()) {
                                case "common": {
                                    string = C01883_LC.b("You have received {0} common crates", c03066_aHS.aOz());
                                    break block47;
                                }
                                case "rare": {
                                    string = C01883_LC.b("You have received {0} rare crates", c03066_aHS.aOz());
                                    break block47;
                                }
                                case "epic": {
                                    string = C01883_LC.b("You have received {0} epic crates", c03066_aHS.aOz());
                                    break block47;
                                }
                                case "legendary": {
                                    string = C01883_LC.b("You have received {0} legendary crates", c03066_aHS.aOz());
                                    break block47;
                                }
                                case "liondary": {
                                    string = C01883_LC.b("You have received {0} liondary crates", c03066_aHS.aOz());
                                    break block47;
                                }
                            }
                            string = C01883_LC.b("You have received {0} crates", c03066_aHS.aOz());
                        }
                    }
                }
                this.a(new C03057_aHJ().lM(C01883_LC.b("New crate received!", new Object[0])).lN(string).a(C03056_aHI.N04018_a.INFO).aC(5000L).hw(true).a(C01883_LC.b("Open Website", new Object[0]), C03055_aHH.OPEN_URL, "https://client.badlion.net/crates").byT());
                break;
            }
            case "modapi": {
                if (C05125_db.getInstance().fu().hJ().isFalse()) {
                    return;
                }
                C03065_aHR c03065_aHR = (C03065_aHR)C05125_db.iR.fromJson((JsonElement)c03063_aHP.bqJ(), C03065_aHR.class);
                if (c03065_aHR == null) {
                    return;
                }
                C03057_aHJ c03057_aHJ = new C03057_aHJ().lM(c03065_aHR.getTitle()).lN(c03065_aHR.getDescription()).a(c03065_aHR.byW() == null ? C03056_aHI.N04018_a.INFO : c03065_aHR.byW()).aC(c03065_aHR.getDuration()).hw(c03065_aHR.byS());
                if (c03063_aHP.byQ().size() > 0) {
                    int n = 0;
                    for (C03064_aHQ c03064_aHQ : c03063_aHP.byQ()) {
                        if (n >= 2) break;
                        c03057_aHJ.a(c03064_aHQ.getText(), c03064_aHQ.byU(), c03064_aHQ.byV());
                        ++n;
                    }
                }
                this.a(c03057_aHJ.byT());
                break;
            }
            case "litewave": {
                if (!C05125_db.eX()) {
                    return;
                }
                this.a(new C03057_aHJ().lM(C01883_LC.b("BLC Lite Access Codes", new Object[0])).lN(C01883_LC.b("You have received a new BLC Lite Access Code!\n Click to open your code page!", new Object[0])).a(C03056_aHI.N04018_a.INFO).aC(5000L).hw(true).a(C01883_LC.b("Open Website", new Object[0]), C03055_aHH.OPEN_URL, "https://www.badlion.net/account/codes").byT());
            }
        }
    }
}

