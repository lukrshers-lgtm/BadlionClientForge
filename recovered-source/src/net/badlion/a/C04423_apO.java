/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 */
package net.badlion.a;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import net.badlion.a.C02744_aBO;

@C02744_aBO
public class C04423_apO {
    @SerializedName(value="product_id")
    public String productId;
    @SerializedName(value="sell_summary")
    public List<N05618_b> sellSummary;
    @SerializedName(value="buy_summary")
    public List<N05618_b> buySummary;
    @SerializedName(value="quick_status")
    public N05617_a quickStatus;

    @C02744_aBO
    public static class N05617_a {
        public double sellMovingWeek;
        public double buyMovingWeek;
        public double sellPrice;
        public double buyPrice;
    }

    @C02744_aBO
    public static class N05618_b {
        public double amount;
        public double pricePerUnit;
        public double orders;
    }
}

