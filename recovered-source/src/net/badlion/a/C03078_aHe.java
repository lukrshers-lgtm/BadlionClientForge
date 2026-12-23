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
import net.badlion.a.C02804_aCV;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C05125_db;
import net.badlion.clientcommon.type.cosmetics.response.C06869_a;
import net.badlion.clientcommon.type.cosmetics.response.C06874_f;
import net.badlion.clientcommon.util.C06943_ac;
import net.badlion.clientcommon.util.C06966_az;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class C03078_aHe {
    private final C06966_az czV = new C06966_az(false);
    private final MutableBoolean czW = new MutableBoolean(false);
    private C02804_aCV czX;
    private C02804_aCV czY;
    private String czZ;

    public void refresh() {
        JsonElement jsonElement;
        C06869_a c06869_a = C05125_db.getInstance().eY().bsd();
        if (c06869_a != null) {
            c06869_a.i(C03374_aNI.INSIDER_NAMETAG_MESSAGE).stream().findFirst().ifPresent(c02804_aCV -> {
                this.czY = c02804_aCV;
            });
            c06869_a.i(C03374_aNI.INSIDER_NAMETAG_BORDER).stream().findFirst().ifPresent(c02804_aCV -> {
                this.czX = c02804_aCV;
            });
        }
        if (this.czY == null) {
            this.czY = new C02804_aCV(2, C03374_aNI.INSIDER_NAMETAG_MESSAGE, new JsonObject());
        }
        if (this.czX == null) {
            this.czX = new C02804_aCV(1, C03374_aNI.INSIDER_NAMETAG_BORDER, new JsonObject());
        }
        this.czV.setValue(this.czY.isActive());
        this.czW.setValue(this.czX.isActive());
        JsonObject jsonObject = this.czY.brx();
        if (jsonObject != null && (jsonElement = jsonObject.get("message")) != null) {
            this.czZ = jsonElement.getAsString().replace('\u00a7', '&');
        }
    }

    public String bxU() {
        if (this.czZ == null) {
            return "";
        }
        return this.czZ;
    }

    public void a(String string, C06943_ac<C06874_f> c06943_ac) {
        String string2 = this.bxU();
        if (this.czY.brx() == null) {
            this.czY.p(new JsonObject());
        }
        this.czY.setMessage(string);
        C05125_db.getInstance().eY().c(this.czY, c06874_f -> {
            if (!c06874_f.isSuccess()) {
                if (this.czY.brx() == null) {
                    this.czY.p(new JsonObject());
                }
                this.czY.setMessage(string2);
            } else {
                this.czZ = string;
            }
            if (c06943_ac != null) {
                c06943_ac.accept((C06874_f)c06874_f);
            }
        });
    }

    public void bxV() {
        if (this.czV.booleanValue()) {
            C05125_db.getInstance().eY().O(this.czY);
        } else {
            C05125_db.getInstance().eY().N(this.czY);
        }
    }

    public void bxW() {
        if (this.czW.booleanValue()) {
            C05125_db.getInstance().eY().O(this.czX);
        } else {
            C05125_db.getInstance().eY().N(this.czX);
        }
    }

    public MutableBoolean bxX() {
        return this.czW;
    }

    public MutableBoolean bxY() {
        return this.czV;
    }

    public C02804_aCV bxZ() {
        return this.czX;
    }
}

