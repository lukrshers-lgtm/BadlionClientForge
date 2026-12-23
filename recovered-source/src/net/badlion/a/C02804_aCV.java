/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonPrimitive
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02555_Xm;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02795_aCM;
import net.badlion.a.C02797_aCO;
import net.badlion.a.C02806_aCX;
import net.badlion.a.C02807_aCY;
import net.badlion.a.C02863_aDb;
import net.badlion.a.C02870_aDi;
import net.badlion.a.C02871_aDj;
import net.badlion.a.C02873_aDl;
import net.badlion.a.C02875_aDn;
import net.badlion.a.C02881_aDt;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C03378_aNM;
import net.badlion.a.C03379_aNN;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.util.C06910_W;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@C02744_aBO
public class C02804_aCV {
    private static final Logger LOGGER = LogManager.getLogger(C02804_aCV.class);
    private int cosmeticId;
    private List<Integer> cosmeticIds;
    private C03374_aNI cosmeticType;
    private JsonObject cosmeticData;
    private JsonObject globalData;
    private JsonObject sourceData;
    private boolean active;
    private int product_id;
    private String name;
    private int price;
    private int discount_price;
    private String category;
    private C02797_aCO modColor;
    private C02873_aDl glintData;
    private C02795_aCM borderStyle;
    private C02875_aDn petData;
    private C02870_aDi armBandData;
    private transient boolean fetchedMetadata = false;
    private transient boolean disabled = false;
    private transient C02871_aDj cloakGlobalData;
    private transient C02881_aDt supporterPassInfo;
    private transient C02806_aCX key;
    private transient C02555_Xm messageComponent;

    public C02804_aCV(C02806_aCX c02806_aCX) {
        this(c02806_aCX.brv(), c02806_aCX.brw(), new JsonObject());
    }

    public C02804_aCV(int n, C03374_aNI c03374_aNI, JsonObject jsonObject) {
        this(n, c03374_aNI, jsonObject, null);
    }

    public C02804_aCV(int n, C03374_aNI c03374_aNI, JsonObject jsonObject, JsonObject jsonObject2) {
        this.cosmeticId = n;
        this.cosmeticType = c03374_aNI;
        this.cosmeticData = jsonObject;
        this.globalData = jsonObject2;
        C02804_aCV.a(new C02797_aCO(), this.cosmeticType, this.cosmeticId, this.cosmeticData);
    }

    public C02804_aCV(int n, C03374_aNI c03374_aNI, int n2, String string, int n3, int n4, String string2) {
        this.cosmeticId = n;
        this.cosmeticType = c03374_aNI;
        this.product_id = n2;
        this.name = string;
        this.price = n3;
        this.discount_price = n4;
        this.category = string2;
        C02804_aCV.a(new C02797_aCO(), this.cosmeticType, this.cosmeticId, this.cosmeticData);
    }

    private void brn() {
        if (this.cosmeticData != null && this.cosmeticData.has("borderStyle")) {
            try {
                this.borderStyle = (C02795_aCM)C05125_db.iR.fromJson(this.cosmeticData.get("borderStyle").getAsString(), C02795_aCM.class);
            }
            catch (Exception exception) {
                LOGGER.info("Error reading cosmetic border data. " + exception.getMessage());
                LOGGER.catching((Throwable)exception);
            }
        }
        if (this.borderStyle == null) {
            this.borderStyle = new C02795_aCM();
        }
    }

    private void bro() {
        if (this.cosmeticData != null && this.cosmeticData.has("petData")) {
            try {
                this.petData = (C02875_aDn)C05125_db.iR.fromJson(this.cosmeticData.get("petData").getAsString(), C02875_aDn.class);
            }
            catch (Exception exception) {
                LOGGER.info("Error reading cosmetic pet data. " + exception.getMessage());
                LOGGER.catching((Throwable)exception);
            }
        }
        if (this.petData == null) {
            C02875_aDn c02875_aDn = new C02875_aDn();
            C03379_aNN c03379_aNN = C05125_db.getInstance().eY().a(this.cosmeticId, this.cosmeticType);
            if (c03379_aNN != null && c03379_aNN.bHC() != null && c03379_aNN.bHC().bIf()) {
                c02875_aDn.a(C02875_aDn.N03814_a.HEAD);
            }
            this.a(c02875_aDn);
        }
    }

    private void brp() {
        if (this.cosmeticData != null && this.cosmeticData.has("glintData")) {
            try {
                this.glintData = (C02873_aDl)C05125_db.iR.fromJson(this.cosmeticData.get("glintData").getAsString(), C02873_aDl.class);
                if (!C05125_db.getInstance().getWrapper().getPermissions().contains("premiumplus")) {
                    this.glintData.hd(false);
                }
            }
            catch (Exception exception) {
                LOGGER.error("Error reading cosmetic glint data. ", (Throwable)exception);
            }
        }
        if (this.glintData == null) {
            C02873_aDl c02873_aDl = new C02873_aDl();
            c02873_aDl.hd(false);
            this.b(c02873_aDl);
        }
    }

    private void brq() {
        if (this.cosmeticData != null && this.cosmeticData.has("armBandData")) {
            try {
                this.armBandData = (C02870_aDi)C05125_db.iR.fromJson(this.cosmeticData.get("armBandData").getAsString(), C02870_aDi.class);
            }
            catch (Exception exception) {
                LOGGER.info("Error reading cosmetic arm band data. " + exception.getMessage());
                LOGGER.catching((Throwable)exception);
            }
        }
        if (this.armBandData == null) {
            C02870_aDi c02870_aDi = new C02870_aDi();
            this.a(c02870_aDi);
        }
    }

    public void awr() {
        if (this.modColor == null) {
            this.modColor = C02804_aCV.a(new C02797_aCO(), this.cosmeticType, this.cosmeticId, this.cosmeticData);
        }
        this.modColor.awr();
        if (this.glintData != null) {
            this.glintData.getGlintColor().awr();
        }
        int n = this.modColor.Ay().getAlpha() << 24 & 0xFF000000;
        int n2 = this.modColor.Ay().getRed() << 16 & 0xFF0000;
        int n3 = this.modColor.Ay().getGreen() << 8 & 0xFF00;
        int n4 = this.modColor.Ay().getBlue() & 0xFF;
        if (this.brx() == null) {
            this.p(new JsonObject());
        }
        switch (this.modColor.bqV()) {
            case STATIC: {
                int n5;
                int n6;
                JsonPrimitive jsonPrimitive;
                if (this.brx().has("color") && (jsonPrimitive = this.brx().get("color").getAsJsonPrimitive()).isNumber() && (n6 = this.brx().get("color").getAsInt()) == (n5 = n | n2 | n3 | n4)) break;
                this.brx().addProperty("color", (Number)(n | n2 | n3 | n4));
                LOGGER.debug("SET COLOR: " + (n | n2 | n3 | n4));
                break;
            }
            case CHROMA: 
            case RAINBOW: 
            case BREATHING: {
                if (this.brx().has("color") && this.brx().get("color").getAsString().equals(this.modColor.bqV().name())) break;
                this.brx().addProperty("color", this.modColor.bqV().name());
                LOGGER.debug("SET COLOR MODE: " + (Object)((Object)this.modColor.bqV()));
            }
        }
    }

    public boolean brr() {
        C03379_aNN c03379_aNN = C05125_db.getInstance().eY().a(this.cosmeticId, this.cosmeticType);
        if (c03379_aNN == null) {
            return false;
        }
        return c03379_aNN.bHN();
    }

    public boolean brs() {
        C03379_aNN c03379_aNN = C05125_db.getInstance().eY().a(this.cosmeticId, this.cosmeticType);
        if (c03379_aNN == null) {
            return false;
        }
        return c03379_aNN.bHO();
    }

    public boolean brt() {
        return this.brw() == C03374_aNI.CAPE && this.brv() == 159 || this.brw() == C03374_aNI.CAPE && this.brv() == 483 || this.brw() == C03374_aNI.CAPE && this.brv() == 842;
    }

    public List<Integer> bru() {
        return this.cosmeticIds;
    }

    public boolean isActive() {
        return this.active;
    }

    public int brv() {
        if (this.cosmeticIds != null && !this.cosmeticIds.isEmpty()) {
            return this.cosmeticIds.get(0);
        }
        return this.cosmeticId;
    }

    public void setActive(boolean bl) {
        this.active = bl;
    }

    public C03374_aNI brw() {
        return this.cosmeticType;
    }

    public String getName() {
        this.brE();
        return this.name;
    }

    public JsonObject brx() {
        return this.cosmeticData;
    }

    public void p(JsonObject jsonObject) {
        this.cosmeticData = jsonObject;
        this.messageComponent = null;
    }

    public void setMessage(String string) {
        this.cosmeticData.addProperty("message", string);
        this.messageComponent = null;
    }

    public void bry() {
        this.messageComponent = null;
    }

    public JsonObject brz() {
        return this.globalData;
    }

    public void q(JsonObject jsonObject) {
        this.globalData = jsonObject;
    }

    public C02797_aCO getModColor() {
        if (this.modColor == null) {
            this.modColor = C02804_aCV.a(new C02797_aCO(), this.cosmeticType, this.cosmeticId, this.cosmeticData);
        }
        return this.modColor;
    }

    public C02795_aCM brA() {
        if (this.borderStyle == null) {
            this.brn();
        }
        return this.borderStyle;
    }

    public boolean a(C02795_aCM c02795_aCM) {
        this.borderStyle = c02795_aCM;
        try {
            if (this.cosmeticData == null) {
                this.cosmeticData = new JsonObject();
            }
            this.cosmeticData.addProperty("borderStyle", C05125_db.iR.toJson((Object)this.borderStyle));
        }
        catch (Exception exception) {
            LOGGER.error("Something went wrong trying to parse the border style");
            LOGGER.catching((Throwable)exception);
            return false;
        }
        return true;
    }

    public int brB() {
        return this.product_id;
    }

    public int brC() {
        return this.price;
    }

    public void hO(int n) {
        this.discount_price = n;
    }

    public int brD() {
        return this.discount_price;
    }

    public String mq() {
        return this.category;
    }

    private void brE() {
        if (!this.fetchedMetadata) {
            this.fetchedMetadata = true;
            C03379_aNN c03379_aNN = C05125_db.getInstance().eY().a(this.cosmeticId, this.cosmeticType);
            if (c03379_aNN != null && this.name == null) {
                this.name = c03379_aNN.getName();
            }
        }
    }

    public C02871_aDj brF() {
        return this.cloakGlobalData;
    }

    public void a(C02871_aDj c02871_aDj) {
        this.cloakGlobalData = c02871_aDj;
    }

    public C02881_aDt brG() {
        return this.supporterPassInfo;
    }

    public void a(C02881_aDt c02881_aDt) {
        this.supporterPassInfo = c02881_aDt;
    }

    public C02875_aDn brH() {
        if (this.petData == null) {
            this.bro();
        }
        return this.petData;
    }

    public boolean a(C02875_aDn c02875_aDn) {
        this.petData = c02875_aDn;
        try {
            if (this.cosmeticData == null) {
                this.cosmeticData = new JsonObject();
            }
            this.cosmeticData.addProperty("petData", C05125_db.iR.toJson((Object)this.petData));
        }
        catch (Exception exception) {
            LOGGER.error("Something went wrong trying to parse the pet data");
            LOGGER.catching((Throwable)exception);
            return false;
        }
        return true;
    }

    public void b(C02873_aDl c02873_aDl) {
        this.glintData = c02873_aDl;
        try {
            if (this.cosmeticData == null) {
                this.cosmeticData = new JsonObject();
            }
            this.cosmeticData.addProperty("glintData", C05125_db.iR.toJson((Object)this.glintData));
        }
        catch (Exception exception) {
            LOGGER.error("Something went wrong trying to parse the glint data", (Throwable)exception);
        }
    }

    public C02870_aDi brI() {
        if (this.armBandData == null) {
            this.brq();
        }
        return this.armBandData;
    }

    public void a(C02870_aDi c02870_aDi) {
        this.armBandData = c02870_aDi;
        try {
            if (this.cosmeticData == null) {
                this.cosmeticData = new JsonObject();
            }
            this.cosmeticData.addProperty("armBandData", C05125_db.iR.toJson((Object)this.armBandData));
        }
        catch (Exception exception) {
            LOGGER.error("Something went wrong trying to parse the arm band data", (Throwable)exception);
        }
    }

    public float Cv() {
        if (this.cosmeticData != null && this.cosmeticData.has("saturation")) {
            return this.cosmeticData.get("saturation").getAsFloat();
        }
        return 1.0f;
    }

    public void av(float f2) {
        if (this.cosmeticData == null) {
            this.cosmeticData = new JsonObject();
        }
        this.cosmeticData.addProperty("saturation", (Number)Float.valueOf(f2));
    }

    public boolean brJ() {
        return this.cosmeticData == null || !this.cosmeticData.has("show_cloak_particles") || this.cosmeticData.get("show_cloak_particles").getAsBoolean();
    }

    public void hc(boolean bl) {
        if (this.cosmeticData == null) {
            this.cosmeticData = new JsonObject();
        }
        this.cosmeticData.addProperty("show_cloak_particles", Boolean.valueOf(bl));
    }

    public String brK() {
        return this.cosmeticType.name() + "#" + this.cosmeticId;
    }

    public boolean Tx() {
        return this.disabled;
    }

    public void setDisabled(boolean bl) {
        this.disabled = bl;
    }

    public C02806_aCX brL() {
        C02806_aCX c02806_aCX = this.key;
        if (c02806_aCX == null) {
            this.key = new C02806_aCX(this.brv(), this.cosmeticType);
            return this.key;
        }
        return c02806_aCX;
    }

    public C02555_Xm brM() {
        C02555_Xm c02555_Xm = this.messageComponent;
        if (c02555_Xm != null) {
            return c02555_Xm;
        }
        JsonObject jsonObject = this.cosmeticData;
        if (jsonObject == null) {
            return null;
        }
        JsonElement jsonElement = jsonObject.get("message");
        if (jsonElement == null || !jsonElement.isJsonPrimitive()) {
            return null;
        }
        this.messageComponent = C02489_WZ.getComponentWithFormattingCodesFromAmpersand(jsonElement.getAsString());
        return this.messageComponent;
    }

    public static C02797_aCO a(C02797_aCO c02797_aCO, C03374_aNI c03374_aNI, int n, JsonObject jsonObject) {
        block9: {
            int n2;
            C03378_aNM c03378_aNM;
            C02807_aCY c02807_aCY = C05125_db.getInstance().eY();
            C03379_aNN c03379_aNN = c02807_aCY.a(new C02806_aCX(n, c03374_aNI));
            if (c03379_aNN != null && c03379_aNN.bHE()) {
                c03378_aNM = c03379_aNN.bHM();
                n2 = C06910_W.E(c03378_aNM.getAlpha(), c03378_aNM.bra(), c03378_aNM.brb(), c03378_aNM.brc());
            } else {
                n2 = c03374_aNI == C03374_aNI.INSIDER_NAMETAG_ICON && n == 1 ? -80570 : -1;
            }
            c02797_aCO.setColor(n2);
            if (jsonObject != null) {
                if (jsonObject.has("color")) {
                    try {
                        c03378_aNM = jsonObject.get("color").getAsJsonPrimitive();
                        if (c03378_aNM.isNumber()) {
                            c02797_aCO.setColor(c03378_aNM.getAsInt());
                            if (c02797_aCO.Ay().getAlpha() == 0) {
                                c02797_aCO.Ay().setAlpha(255);
                            }
                            break block9;
                        }
                        c02797_aCO.d(C02797_aCO.N03726_a.valueOf(c03378_aNM.getAsString()));
                    }
                    catch (Exception exception) {
                        LOGGER.info("Error reading cosmetic extra data. " + exception.getMessage());
                        LOGGER.catching((Throwable)exception);
                    }
                } else {
                    jsonObject.addProperty("color", (Number)n2);
                }
            }
        }
        return c02797_aCO;
    }

    public boolean brN() {
        if (this.cosmeticData == null) {
            return false;
        }
        JsonElement jsonElement = this.brx().get("rotation_cosmetic");
        if (jsonElement != null && jsonElement.isJsonPrimitive()) {
            return jsonElement.getAsBoolean();
        }
        return false;
    }

    public boolean isLocked() {
        if (this.cosmeticData == null) {
            return false;
        }
        JsonElement jsonElement = this.brx().get("locked");
        if (jsonElement != null && jsonElement.isJsonPrimitive()) {
            return jsonElement.getAsBoolean();
        }
        return false;
    }

    public boolean brO() {
        if (this.cosmeticData == null) {
            return false;
        }
        JsonElement jsonElement = this.brx().get("rotation_time");
        if (jsonElement != null && jsonElement.isJsonPrimitive()) {
            ZoneId zoneId = ZoneId.of("UTC");
            LocalDateTime localDateTime = LocalDateTime.ofInstant(Instant.ofEpochMilli(jsonElement.getAsLong()), zoneId);
            return localDateTime.getMonth().equals(LocalDateTime.now(zoneId).getMonth());
        }
        return false;
    }

    public boolean brP() {
        if (this.cosmeticData == null) {
            return false;
        }
        JsonElement jsonElement = this.brx().get("rotation_selectable");
        if (jsonElement != null && jsonElement.isJsonPrimitive()) {
            return jsonElement.getAsBoolean();
        }
        return false;
    }

    public boolean brQ() {
        if (this.cosmeticData == null) {
            return false;
        }
        JsonElement jsonElement = this.brx().get("rotation_selected");
        if (jsonElement != null && jsonElement.isJsonPrimitive()) {
            return jsonElement.getAsBoolean();
        }
        return false;
    }

    public String toString() {
        return "CosmeticInfo{cosmeticId=" + this.cosmeticId + ", cosmeticType=" + (Object)((Object)this.cosmeticType) + ", cosmeticData=" + C05125_db.iQ.toJson((JsonElement)this.cosmeticData) + '}';
    }

    public boolean brR() {
        if (this.cosmeticData == null) {
            return false;
        }
        JsonElement jsonElement = this.brx().get("rotation_selectable");
        return jsonElement != null && jsonElement.isJsonPrimitive();
    }

    public C02863_aDb brS() {
        if (this.sourceData == null) {
            return C02863_aDb.UNRECOGNIZED;
        }
        if (!this.sourceData.has("source")) {
            return C02863_aDb.UNRECOGNIZED;
        }
        String string = this.sourceData.get("source").getAsString();
        if (string != null) {
            try {
                return C02863_aDb.valueOf(string);
            }
            catch (Exception exception) {
                return C02863_aDb.UNRECOGNIZED;
            }
        }
        return C02863_aDb.UNRECOGNIZED;
    }

    public boolean brT() {
        C02873_aDl c02873_aDl = this.brU();
        if (c02873_aDl == null) {
            return false;
        }
        return c02873_aDl.brT();
    }

    public void hd(boolean bl) {
        this.brU().hd(bl);
    }

    public C02797_aCO getGlintColor() {
        C02873_aDl c02873_aDl = this.brU();
        if (c02873_aDl == null) {
            return null;
        }
        return c02873_aDl.getGlintColor();
    }

    public C02873_aDl brU() {
        if (this.brw() != C03374_aNI.CAPE) {
            return null;
        }
        if (this.glintData == null) {
            this.brp();
        }
        return this.glintData;
    }
}

