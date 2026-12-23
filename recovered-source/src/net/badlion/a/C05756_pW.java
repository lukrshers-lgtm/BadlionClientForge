/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  org.apache.commons.lang3.mutable.MutableBoolean
 */
package net.badlion.a;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import net.badlion.a.C01312_AO;
import net.badlion.a.C01325_Ab;
import net.badlion.a.C01331_Ah;
import net.badlion.a.C01340_Aq;
import net.badlion.a.C01341_Ar;
import net.badlion.a.C01344_Au;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02027_No;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C05125_db;
import net.badlion.a.C05757_pX;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06286_zW;
import net.badlion.a.C06309_zt;
import net.badlion.a.C06310_zu;
import net.badlion.clientcommon.manager.survey.C06419_a;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C05756_pW
extends C06223_yM {
    private static final C02797_aCO KR = new C02797_aCO(-65536);
    private static final C02797_aCO KS = new C02797_aCO(-16725194);
    private static final C02797_aCO DEFAULT_COLOR = new C02797_aCO(-2130706433);
    private final int selectionCount;
    private final C06419_a.N07846_a selectionType;
    private final Map<String, MutableBoolean> KT;
    private final C01331_Ah<?> CG;
    private final C06286_zW KU;

    public C05756_pW(C06419_a c06419_a) {
        this.selectionCount = c06419_a.selectionCount;
        this.selectionType = c06419_a.selectionType;
        this.KT = c06419_a.selectionOptions.stream().collect(Collectors.toMap(string -> string, string -> new MutableBoolean(false)));
        this.CG = new C01331_Ah(this.vE());
        C06310_zu[] c06310_zuArray = new C06310_zu[6];
        c06310_zuArray[0] = new C01331_Ah(C01883_LC.translate(c06419_a.title, new Object[0])).bT("poll-title");
        this.KU = (C06286_zW)((C06286_zW)((C06286_zW)new C06286_zW(5).nX()).K(1.0f)).N(30.0f);
        c06310_zuArray[1] = this.KU;
        c06310_zuArray[2] = new C01331_Ah(C01883_LC.translate(c06419_a.description, new Object[0])).bT("poll-description");
        c06310_zuArray[3] = this.CG.e(() -> {
            long l = this.getCount();
            if ((long)c06419_a.selectionCount == l) {
                return KS;
            }
            if (l > (long)c06419_a.selectionCount) {
                return KR;
            }
            return DEFAULT_COLOR;
        }).bT("poll-selection-text");
        c06310_zuArray[4] = ((C06309_zt)((C06309_zt)((C06309_zt)new C06309_zt().bT("poll-options-container")).K(1.0f)).N(120.0f)).l(this.k(c06419_a.selectionOptions));
        c06310_zuArray[5] = ((C06309_zt)new C06309_zt().bT("poll-confirm-button")).d(new C06310_zu[]{((C01312_AO)((C01312_AO)new C01312_AO(C01883_LC.b("Close", new Object[0])).p(100.0f, 30.0f)).od()).f(this::close), ((C01312_AO)((C01312_AO)((C01312_AO)new C01312_AO(C01883_LC.b("Confirm", new Object[0])).bT("popup-confirm")).p(100.0f, 30.0f)).od()).f(() -> {
            long l = this.getCount();
            if ((long)c06419_a.selectionCount != l || this.KU.BT() < 1) {
                C05125_db.getInstance().fJ().a(new C03057_aHJ().lM(C01883_LC.b("Feedback", new Object[0])).lN(C01883_LC.b("Please make sure to select the required amount and give a star rating", new Object[0])).a(C03056_aHI.N04018_a.INFO).byT());
                return;
            }
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("poll_id", c06419_a.id);
            jsonObject.addProperty("poll_rating", (Number)this.KU.BT());
            jsonObject.add("poll_selection", (JsonElement)C05125_db.iR.toJsonTree(this.KT.values().stream().filter(MutableBoolean::isTrue).collect(Collectors.toList())).getAsJsonArray());
            C05125_db.getInstance().fn().a(C02027_No.CLIENT_POLL, jsonObject);
            this.close();
            C05125_db.getInstance().fI().f(new C05757_pX(C01883_LC.b("Thank you for giving feedback!", new Object[0])));
        })});
        C01325_Ab c01325_Ab = (C01325_Ab)((C01325_Ab)new C01325_Ab().bT("poll-menu-container")).d(c06310_zuArray);
        this.p(c01325_Ab);
        this.init();
        this.I(C05125_db.minecraft.UI(), C05125_db.minecraft.UJ());
    }

    private List<C06309_zt> k(List<String> list) {
        ArrayList<C06309_zt> arrayList = new ArrayList<C06309_zt>();
        for (String string : list) {
            arrayList.add((C06309_zt)((C06309_zt)new C06309_zt().bT("feedback-options")).d(new C06310_zu[]{(C06310_zu)((C01340_Aq)((C01340_Aq)(this.selectionType == C06419_a.N07846_a.RADIO ? (C01340_Aq)new C01344_Au(this.KT.get(string), mutableBoolean -> this.CG.ca(this.vE())).bT("poll-toggle") : new C01341_Ar(this.KT.get(string)).e(bl -> this.CG.ca(this.vE()))).oc()).R(16.0f)).p(18.0f, 18.0f), new C01331_Ah(C01883_LC.translate(string, new Object[0])).bT("feedback-option-text")}));
        }
        return arrayList;
    }

    private String vE() {
        return C01883_LC.b("{0}/{1} Selected", this.getCount(), this.selectionCount);
    }

    private long getCount() {
        return this.KT.values().stream().filter(MutableBoolean::booleanValue).count();
    }
}

