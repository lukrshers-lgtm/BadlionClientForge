/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonSyntaxException
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import com.google.gson.JsonElement;
import com.google.gson.JsonSyntaxException;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import java.util.TimeZone;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02804_aCV;
import net.badlion.a.C03056_aHI;
import net.badlion.a.C03057_aHJ;
import net.badlion.a.C03181_aJb;
import net.badlion.a.C03182_aJc;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C05102_dE;
import net.badlion.a.C05125_db;
import net.badlion.a.C05603_mc;
import net.badlion.a.C05604_md;
import net.badlion.a.C06223_yM;
import net.badlion.clientcommon.main.Launch;
import net.badlion.clientcommon.type.cosmetics.request.CosmeticsMessage;
import net.badlion.clientcommon.type.cosmetics.request.SelectCosmeticRequest;
import net.badlion.clientcommon.type.cosmetics.response.SelectCosmeticsResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class C03077_aHd {
    private static final Logger LOGGER = LogManager.getLogger(C03077_aHd.class);
    private final List<String> czR = Arrays.asList(C01883_LC.cW("Elemental Boots"), C01883_LC.cW("AFK Emote"), C01883_LC.cW("Mini Me Companion"), C01883_LC.cW("Monthly Exclusive Cloak"), C01883_LC.cW("Glowing Eyes"));
    private final List<String> czS = Arrays.asList(C01883_LC.cW("Elemental Bandana"), C01883_LC.cW("HD Skins"), C01883_LC.cW("Early Access"), C01883_LC.cW("Monthly Emotes"));
    private String czT;
    private boolean czU;

    public boolean n(C06223_yM c06223_yM) {
        C05125_db c05125_db = C05125_db.getInstance();
        if (c05125_db.fu().il() != null) {
            return false;
        }
        C05102_dE c05102_dE = C05125_db.getInstance().fu();
        if (c05102_dE.gZ() <= 3) {
            return false;
        }
        List<C02804_aCV> list = C05125_db.getInstance().eY().bsd().buL();
        List<Integer> list2 = list.stream().filter(c02804_aCV -> c02804_aCV.brw() == C03374_aNI.EMOTE).filter(C02804_aCV::brN).map(C02804_aCV::brv).collect(Collectors.toList());
        if (list2.isEmpty()) {
            LOGGER.error("Premium Emote Rotation failed to get any emotes");
            return false;
        }
        LOGGER.info("Premium Emote Rotation {}", list2);
        c06223_yM.close();
        c05125_db.fu().ih();
        c05125_db.fI().c(new C05604_md(c06223_yM, list2), true);
        return true;
    }

    public boolean o(C06223_yM c06223_yM) {
        if (this.czU) {
            return false;
        }
        C05125_db c05125_db = C05125_db.getInstance();
        boolean bl = C05125_db.getInstance().getWrapper().getPermissions().contains("premiumplus");
        if (bl && c05125_db.fu().im() != null || !bl && c05125_db.fu().in() != null) {
            return false;
        }
        C05102_dE c05102_dE = C05125_db.getInstance().fu();
        if (c05102_dE.gZ() <= 3) {
            return false;
        }
        List<C02804_aCV> list = C05125_db.getInstance().eY().bsd().buL();
        List<C02804_aCV> list2 = list.stream().filter(c02804_aCV -> c02804_aCV.brw() == C03374_aNI.CAPE).filter(C02804_aCV::brN).filter(C02804_aCV::brO).filter(C02804_aCV::brP).collect(Collectors.toList());
        if (list2.isEmpty()) {
            LOGGER.error("Premium Cloak Rotation failed to get any cloaks");
            return false;
        }
        if (list2.stream().anyMatch(C02804_aCV::brQ)) {
            LOGGER.debug("Premium Cloak Rotation already selected cloak this month");
            return false;
        }
        c06223_yM.close();
        LOGGER.debug("Premium Cloak Rotation got rotation cloaks {}", (Object)Arrays.toString(list2.toArray()));
        this.czU = true;
        c05125_db.fI().c(new C05603_mc(c06223_yM, list2), true);
        if (!bl) {
            C05125_db.getInstance().fu().ij();
        }
        return true;
    }

    public String bxR() {
        ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
        boolean bl = !C05125_db.getInstance().getWrapper().getPermissions().contains("insider");
        String string = bl ? this.czS.get(threadLocalRandom.nextInt(this.czS.size())) : this.czR.get(threadLocalRandom.nextInt(this.czR.size()));
        if (this.czT == null) {
            this.czT = string;
        }
        return this.czT;
    }

    public void bxS() {
        this.czT = null;
    }

    public boolean bxT() {
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        Calendar calendar2 = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        calendar2.set(2023, 4, 9);
        Calendar calendar3 = (Calendar)calendar2.clone();
        calendar3.add(5, 15);
        return calendar.after(calendar2) && calendar.before(calendar3);
    }

    public void aw(@NotNull C02804_aCV c02804_aCV) {
        C05125_db.jp.l(() -> {
            SelectCosmeticRequest selectCosmeticRequest = new SelectCosmeticRequest(c02804_aCV.brw(), c02804_aCV.brv());
            CosmeticsMessage cosmeticsMessage = new CosmeticsMessage("SELECT_MONTHLY_CLOAK", C05125_db.iR.toJsonTree((Object)selectCosmeticRequest).getAsJsonObject());
            C03182_aJc c03182_aJc = new C03182_aJc(Launch.BADLION_UUID, "cosmeticservice", C05125_db.iR.toJsonTree((Object)cosmeticsMessage).getAsJsonObject());
            LOGGER.debug("Sending service request {}", (Object)C05125_db.iR.toJson((Object)c03182_aJc));
            C05125_db.getInstance().fj().a(c03182_aJc);
        });
    }

    public void a(C03181_aJb c03181_aJb) {
        try {
            CosmeticsMessage cosmeticsMessage = (CosmeticsMessage)C05125_db.iR.fromJson((JsonElement)c03181_aJb.bqJ(), CosmeticsMessage.class);
            if ("REFRESH_COSMETICS".equals(cosmeticsMessage.type())) {
                LOGGER.info("Receiving cosmetics refresh message, trying to reload cosmetics...");
                C05125_db.getInstance().eY().brW();
                return;
            }
            if (!"CLOAK_SELECTION_RESPONSE".equals(cosmeticsMessage.type())) {
                return;
            }
            SelectCosmeticsResponse selectCosmeticsResponse = (SelectCosmeticsResponse)C05125_db.iR.fromJson((JsonElement)cosmeticsMessage.data(), SelectCosmeticsResponse.class);
            if (selectCosmeticsResponse.success()) {
                C05125_db.getInstance().eY().brW();
                C05125_db.getInstance().fu().ii();
                C05125_db.getInstance().fJ().a(new C03057_aHJ().a(C03056_aHI.N04018_a.SUCCESS).hw(true).lM(C01883_LC.b("Select Cosmetics Success", new Object[0])).lN(C01883_LC.b("Cosmetic has been added to your account", new Object[0])).byT());
                LOGGER.info("Successfully selected cosmetic {} {}", (Object)selectCosmeticsResponse.cosmeticType(), (Object)selectCosmeticsResponse.cosmeticId());
            } else {
                C05125_db.getInstance().fJ().a(new C03057_aHJ().a(C03056_aHI.N04018_a.ERROR).hw(true).lM(C01883_LC.b("Select Cosmetics Error", new Object[0])).lN(selectCosmeticsResponse.userFacingError()).byT());
                LOGGER.error("Failed to select cosmetic {} {} {}", (Object)selectCosmeticsResponse.cosmeticType(), (Object)selectCosmeticsResponse.cosmeticId(), (Object)selectCosmeticsResponse.errorMessage());
            }
        }
        catch (JsonSyntaxException jsonSyntaxException) {
            LOGGER.error("Failed to parse SelectCosmeticsResponse", (Throwable)jsonSyntaxException);
        }
    }
}

