/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Base64;
import java.util.List;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C04278_amc;
import net.badlion.a.C04283_amh;
import net.badlion.a.C04292_amq;
import net.badlion.a.C04293_amr;

@C02744_aBO
public class C04290_amo {
    private final int dataVersion;
    private final C04283_amh requirements;
    private final String rawData;
    private final C04292_amq meta;
    private final List<C04293_amr> sectionMetas;

    public C04290_amo(C04278_amc c04278_amc) {
        this.dataVersion = 2;
        this.requirements = c04278_amc.aMm();
        this.meta = c04278_amc.aMp();
        this.sectionMetas = c04278_amc.aMq();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        c04278_amc.a(dataOutputStream);
        this.rawData = Base64.getEncoder().encodeToString(byteArrayOutputStream.toByteArray());
    }

    public C04278_amc hM(String string) {
        if (this.dataVersion != 1 && this.dataVersion != 2) {
            throw new IOException("Unknown route data version!");
        }
        byte[] byArray = Base64.getDecoder().decode(this.rawData);
        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
        C04278_amc c04278_amc = C04278_amc.e(dataInputStream);
        c04278_amc.b(this.requirements);
        c04278_amc.setName(string);
        c04278_amc.a(this.meta);
        c04278_amc.ag(this.sectionMetas);
        return c04278_amc;
    }
}

