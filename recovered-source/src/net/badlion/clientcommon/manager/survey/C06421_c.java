/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.clientcommon.manager.survey;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import net.badlion.a.C01883_LC;
import net.badlion.a.C01940_MG;
import net.badlion.a.C02095_PC;
import net.badlion.a.C02096_PD;
import net.badlion.a.C03181_aJb;
import net.badlion.a.C03182_aJc;
import net.badlion.a.C03184_aJe;
import net.badlion.a.C05125_db;
import net.badlion.a.C05756_pW;
import net.badlion.a.C05823_qk;
import net.badlion.a.C06223_yM;
import net.badlion.a.C06227_yQ;
import net.badlion.clientcommon.manager.survey.C06419_a;
import net.badlion.clientcommon.manager.survey.C06420_b;
import net.badlion.clientcommon.manager.survey.Tutorial;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C06421_c {
    private static final Logger LOGGER = LogManager.getLogger(C06421_c.class);
    private final List<C06420_b> surveys = new ArrayList<C06420_b>();
    private final List<C06419_a> polls = new ArrayList<C06419_a>();
    private final List<Tutorial> tutorials = new ArrayList<Tutorial>();

    public C06421_c() {
        C01940_MG.b("survey", this::SP);
    }

    public void SL() {
        C02095_PC c02095_PC = new C02095_PC();
        JsonObject jsonObject = C05125_db.iR.toJsonTree((Object)c02095_PC).getAsJsonObject();
        C03184_aJe c03184_aJe = new C03184_aJe("SURVEY_REQUEST", jsonObject);
        JsonObject jsonObject2 = C05125_db.iR.toJsonTree((Object)c03184_aJe).getAsJsonObject();
        C03182_aJc c03182_aJc = new C03182_aJc(C05125_db.minecraft.lT().getPlayerUUID(), "survey-service", jsonObject2);
        String string = C05125_db.iR.toJson((Object)c03182_aJc);
        C05125_db.getInstance().getWrapper().sendStreamsMessage(string);
        LOGGER.info("Sending survey message: {}", (Object)string);
    }

    public void a(C03181_aJb c03181_aJb) {
        Object object;
        C03184_aJe c03184_aJe = (C03184_aJe)C05125_db.iR.fromJson((JsonElement)c03181_aJb.bqJ(), C03184_aJe.class);
        if (c03184_aJe.getType().equals("SURVEY_MESSAGE")) {
            object = (C02096_PD)C05125_db.iR.fromJson((JsonElement)c03184_aJe.bqJ(), C02096_PD.class);
            ((C02096_PD)object).surveys.forEach(this::a);
            this.polls.addAll(((C02096_PD)object).polls);
            List<Tutorial> list = ((C02096_PD)object).tutorials;
            list.forEach(tutorial -> tutorial.steps.forEach(step -> {
                step.resource_type = step.resourceType.ordinal();
            }));
        }
        this.SP();
        object = C05125_db.iR.toJson((JsonElement)c03184_aJe.bqJ());
        LOGGER.info("Receiving survey message: {}", object);
    }

    public void a(C06420_b c06420_b) {
        this.surveys.add(c06420_b);
    }

    public List<C06420_b> SM() {
        return this.surveys.stream().filter(c06420_b -> c06420_b.featureFlag == null || C01940_MG.dh(c06420_b.featureFlag)).collect(Collectors.toList());
    }

    public List<C06419_a> SN() {
        return this.polls.stream().filter(c06419_a -> c06419_a.featureFlagId == null || C01940_MG.dh(c06419_a.featureFlagId)).collect(Collectors.toList());
    }

    public List<Tutorial> SO() {
        return this.tutorials.stream().filter(tutorial -> tutorial.featureFlagId == null || C01940_MG.dh(tutorial.featureFlagId)).collect(Collectors.toList());
    }

    public void SP() {
        C05125_db.minecraft.q(this::SQ);
    }

    private void SQ() {
        C06227_yQ c06227_yQ = C05125_db.getInstance().fI();
        if (!c06227_yQ.p(C06227_yQ.Aj())) {
            return;
        }
        C06421_c c06421_c = C05125_db.getInstance().fm();
        List<C06420_b> list = c06421_c.SM();
        Set<String> set = C05125_db.getInstance().fu().ip();
        list.stream().filter(c06420_b -> set.add(c06420_b.id)).map(c06421_c::b).forEach(c06223_yM -> c06227_yQ.a((C06223_yM)c06223_yM, true));
        LOGGER.info("Tried to open surveys: {}", list);
        Set<String> set2 = C05125_db.getInstance().fu().iq();
        List<C06419_a> list2 = this.SN();
        list2.stream().filter(c06419_a -> set2.add(c06419_a.id)).map(C05756_pW::new).forEach(c05756_pW -> c06227_yQ.a((C06223_yM)c05756_pW, true));
    }

    private C06223_yM b(C06420_b c06420_b) {
        return new C05823_qk(C01883_LC.b(c06420_b.title, new Object[0]), C01883_LC.b(c06420_b.description, new Object[0]), C01883_LC.b("Enter", new Object[0]), C01883_LC.b("No Thanks", new Object[0]), bl -> {
            if (bl.booleanValue()) {
                C05125_db.minecraft.dI(c06420_b.link);
            }
        }).ar(false);
    }
}

