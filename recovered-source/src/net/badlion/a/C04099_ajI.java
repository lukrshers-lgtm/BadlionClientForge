/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  org.apache.commons.codec.binary.Base64
 *  org.jetbrains.annotations.NotNull
 */
package net.badlion.a;

import com.google.gson.JsonObject;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import net.badlion.a.C02425_VO;
import net.badlion.a.C02444_Vh;
import net.badlion.a.C02450_Vn;
import net.badlion.a.C02489_WZ;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C04083_ait;
import net.badlion.a.C04108_ajR;
import net.badlion.a.C04364_aoI;
import net.badlion.a.C04375_aoT;
import net.badlion.a.C04568_asA;
import net.badlion.a.C05125_db;
import net.badlion.a.C05687_oG;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C06431_C;
import org.apache.commons.codec.binary.Base64;
import org.jetbrains.annotations.NotNull;

@C02744_aBO
public class C04099_ajI {
    public final String auctioneerUuid;
    public long end;
    public final double starting_bid;
    public double highest_bid_amount;
    public int bid_count;
    public final boolean bin;
    public final String category;
    public final String rarity;
    public int dungeonTier;
    public final String item_tag_str;
    public int totalEnchants = 0;
    private final List<C04108_ajR> bidList;
    private String internalName;
    private String sellerName;
    private String bidderName;
    public int enchLevel = 0;
    private transient C02444_Vh stack;
    public transient C02425_VO item_tag = null;

    public C04099_ajI(String string, long l, double d2, double d3, int n, boolean bl, String string2, String string3, int n2, String string4, List<C04108_ajR> list) {
        this.auctioneerUuid = string;
        this.end = l;
        this.starting_bid = d2;
        this.highest_bid_amount = d3;
        this.bid_count = n;
        this.bin = bl;
        this.category = string2;
        this.dungeonTier = n2;
        this.rarity = string3;
        this.item_tag_str = string4;
        this.bidList = list;
    }

    public void hg(String string) {
        this.bidderName = string;
    }

    public String aHi() {
        return this.bidderName;
    }

    public void hh(String string) {
        this.sellerName = string;
    }

    public String aHj() {
        return this.sellerName;
    }

    public List<C04108_ajR> aHk() {
        return this.bidList;
    }

    public void a(C04108_ajR c04108_ajR) {
        this.bidList.add(c04108_ajR);
    }

    public void L(C02444_Vh c02444_Vh) {
        this.stack = c02444_Vh;
    }

    public String getInternalName() {
        return this.internalName;
    }

    private void aHl() {
        Object object;
        Object object2;
        Object object3;
        Object object4;
        Object object5;
        if (C04083_ait.bhy.aGl() != null) {
            object5 = this.internalName;
            if (this.dungeonTier > 0) {
                object5 = (String)object5 + ":" + this.dungeonTier;
            }
            if ((object4 = C04083_ait.bhy.aGl().get(object5)) != null && this.stack.aaN() && this.stack.aaO().ej("display")) {
                object3 = object5;
                if (((String)object3).contains(":")) {
                    object3 = ((String)object3).split(":")[0];
                }
                if (C04568_asA.isReforged((String)object3)) {
                    if (((String)object3).contains(" ")) {
                        object3 = ((String)object3).substring(((String)object3).indexOf(" ") + 1);
                    } else if (((String)object5).contains("_")) {
                        object3 = ((String)object3).substring(((String)object3).indexOf("_") + 1);
                    }
                }
                if ((object2 = C04083_ait.bhy.aGl().get(object3)) == null) {
                    object2 = object4;
                }
                if (((C06431_C.N07862_a)object4).lowestBin > 0.0) {
                    object = C05125_db.minecraft.Vq().adx();
                    object.setString("Price", (Object)((Object)C02489_WZ.BOLD) + "" + (Object)((Object)C02489_WZ.YELLOW) + "Lowest BIN: " + (Object)((Object)C02489_WZ.GOLD) + C06431_C.format(((C06431_C.N07862_a)object4).lowestBin));
                    this.stack.aaO().en("display").n("Lore", 10).g((C02425_VO)object);
                }
                if (((C06431_C.N07862_a)object4).average > 0.0) {
                    object = C05125_db.minecraft.Vq().adx();
                    object.setString("Price", (Object)((Object)C02489_WZ.BOLD) + "" + (Object)((Object)C02489_WZ.YELLOW) + "AVG Lowest BIN: " + (Object)((Object)C02489_WZ.GOLD) + C06431_C.format(((C06431_C.N07862_a)object4).average));
                    this.stack.aaO().en("display").n("Lore", 10).g((C02425_VO)object);
                }
                if (((C06431_C.N07862_a)object2).cleanLowestBin > 0.0) {
                    object = C05125_db.minecraft.Vq().adx();
                    object.setString("Price", (Object)((Object)C02489_WZ.BOLD) + "" + (Object)((Object)C02489_WZ.YELLOW) + "Clean Lowest BIN: " + (Object)((Object)C02489_WZ.GOLD) + C06431_C.format(((C06431_C.N07862_a)object2).cleanLowestBin));
                    this.stack.aaO().en("display").n("Lore", 10).g((C02425_VO)object);
                }
                if (((C06431_C.N07862_a)object2).cleanAverage > 0.0) {
                    object = C05125_db.minecraft.Vq().adx();
                    object.setString("Price", (Object)((Object)C02489_WZ.BOLD) + "" + (Object)((Object)C02489_WZ.YELLOW) + "Clean Average BIN: " + (Object)((Object)C02489_WZ.GOLD) + C06431_C.format(((C06431_C.N07862_a)object2).cleanAverage));
                    this.stack.aaO().en("display").n("Lore", 10).g((C02425_VO)object);
                }
                if (((C06431_C.N07862_a)object4).salesPerDay > 0) {
                    object = C05125_db.minecraft.Vq().adx();
                    object.setString("Price", (Object)((Object)C02489_WZ.BOLD) + "" + (Object)((Object)C02489_WZ.YELLOW) + "AH Sales: " + (Object)((Object)C02489_WZ.GOLD) + C06431_C.format(((C06431_C.N07862_a)object4).salesPerDay));
                    this.stack.aaO().en("display").n("Lore", 10).g((C02425_VO)object);
                }
                if (((C06431_C.N07862_a)object2).cleanSalesPerDay > 0) {
                    object = C05125_db.minecraft.Vq().adx();
                    object.setString("Price", (Object)((Object)C02489_WZ.BOLD) + "" + (Object)((Object)C02489_WZ.YELLOW) + "AH Clean Sales: " + (Object)((Object)C02489_WZ.GOLD) + C06431_C.format(((C06431_C.N07862_a)object2).cleanSalesPerDay));
                    this.stack.aaO().en("display").n("Lore", 10).g((C02425_VO)object);
                }
            }
        }
        if (!C04083_ait.bhy.aGk().isEmpty()) {
            object5 = C04083_ait.bhy.aGk().get(this.internalName);
            if (object5 == null) {
                return;
            }
            if (this.stack.aaN() && this.stack.aaO().ej("display")) {
                if (((C04375_aoT)object5).aSj() != null && this.dungeonTier < 5) {
                    object4 = "Dungenization Price:";
                    object2 = ((C04375_aoT)object5).aSj().aSp();
                    object3 = new StringBuilder();
                    for (Map.Entry entry : object2.entrySet()) {
                        ((StringBuilder)object3).append((Object)C02489_WZ.GOLD).append((Object)C02489_WZ.BOLD).append(" ");
                        if (this.dungeonTier == 0 && ((List)entry.getValue()).size() == 5) {
                            ((StringBuilder)object3).append("0");
                        } else if (((List)entry.getValue()).size() == 5) {
                            ((StringBuilder)object3).append(((List)entry.getValue()).get(this.dungeonTier));
                        } else if (this.dungeonTier == 0) {
                            ((StringBuilder)object3).append(((List)entry.getValue()).get(this.dungeonTier));
                        } else {
                            ((StringBuilder)object3).append(((List)entry.getValue()).get(this.dungeonTier + 1));
                        }
                        ((StringBuilder)object3).append((Object)C02489_WZ.LIGHT_PURPLE).append((Object)C02489_WZ.BOLD).append(" ").append(((String)entry.getKey()).replace("_", " "));
                    }
                    if (this.dungeonTier > 0) {
                        object4 = "Star Price: ";
                    }
                    object = C05125_db.minecraft.Vq().adx();
                    object.setString("Price", (Object)((Object)C02489_WZ.BOLD) + "" + (Object)((Object)C02489_WZ.YELLOW) + (String)object4 + object3);
                    this.stack.aaO().en("display").n("Lore", 10).g((C02425_VO)object);
                }
                if (((C04375_aoT)object5).aSk() > 0.0f) {
                    object4 = C05125_db.minecraft.Vq().adx();
                    object4.setString("Price", (Object)((Object)C02489_WZ.BOLD) + "" + (Object)((Object)C02489_WZ.YELLOW) + "NPC Sell Price: " + (Object)((Object)C02489_WZ.GOLD) + (Object)((Object)C02489_WZ.BOLD) + C06431_C.format(((C04375_aoT)object5).aSk()));
                    this.stack.aaO().en("display").n("Lore", 10).g((C02425_VO)object4);
                }
            }
        }
    }

    @NotNull
    public C02444_Vh la() {
        if (this.item_tag == null && this.item_tag_str != null) {
            try {
                this.item_tag = C05125_db.minecraft.Vq().f(new ByteArrayInputStream(Base64.decodeBase64((String)this.item_tag_str)));
            }
            catch (IOException iOException) {
                return C02450_Vn.aLm;
            }
        }
        if (this.stack != null && !this.stack.isEmpty()) {
            return this.stack;
        }
        JsonObject jsonObject = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().bgW.l(this.item_tag);
        if (jsonObject == null) {
            return C02450_Vn.aLm;
        }
        C02444_Vh c02444_Vh = C05687_oG.a(this.item_tag.em("i").cY(0));
        this.internalName = jsonObject.get("internalname").getAsString();
        C04364_aoI c04364_aoI = C04083_ait.bhy.aFL().get(this.internalName);
        if (!c02444_Vh.isEmpty()) {
            C02444_Vh c02444_Vh2;
            Optional<C02425_VO> optional = c02444_Vh.aaP();
            optional.ifPresent(c02425_VO -> {
                this.dungeonTier = c02425_VO.ek("dungeon_item_level");
            });
            JsonObject jsonObject2 = jsonObject.getAsJsonObject("enchantments");
            if (jsonObject2 != null) {
                this.totalEnchants = jsonObject.getAsJsonObject("enchantments").entrySet().size();
            }
            if (c04364_aoI != null && c02444_Vh.aaN() && (c02444_Vh2 = c04364_aoI.BB()).aaN() && c02444_Vh.l(c02444_Vh2)) {
                boolean bl;
                String[] stringArray = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().bgW.n(c02444_Vh.aaO());
                String[] stringArray2 = C05125_db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().bgW.n(c02444_Vh2.aaO());
                boolean bl2 = bl = stringArray != null && stringArray2 != null && stringArray.length == stringArray2.length;
                if (bl) {
                    for (int i = 0; i < stringArray.length; ++i) {
                        if (stringArray[i].equals(stringArray2[i])) continue;
                        bl = false;
                        break;
                    }
                }
                if (bl) {
                    c02444_Vh = c02444_Vh2;
                }
            }
        }
        this.stack = c02444_Vh;
        this.aHl();
        return c02444_Vh;
    }
}

