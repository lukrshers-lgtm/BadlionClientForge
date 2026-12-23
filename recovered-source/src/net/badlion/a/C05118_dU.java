/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.badlion.a;

import com.google.common.base.Function;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import net.badlion.a.C01883_LC;
import net.badlion.a.C02374_UQ;
import net.badlion.a.C02599_Yd;
import net.badlion.a.C02614_Ys;
import net.badlion.a.C02744_aBO;
import net.badlion.a.C02806_aCX;
import net.badlion.a.C03374_aNI;
import net.badlion.a.C03379_aNN;
import net.badlion.a.C03385_aNT;
import net.badlion.a.C05117_dT;
import net.badlion.a.C05125_db;
import net.badlion.a.C05295_gm;
import net.badlion.a.C05296_gn;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@C02744_aBO
public class C05118_dU {
    private static final Logger LOGGER = LogManager.getLogger(C05118_dU.class);
    private final Map<C05117_dT, C05295_gm> petEmoteToKeybind = new HashMap<C05117_dT, C05295_gm>();

    public void registerKeybinds(C02614_Ys c02614_Ys) {
        for (Map.Entry<C02806_aCX, C03379_aNN> entry2 : C05125_db.getInstance().eY().bsE().entrySet()) {
            List<C03385_aNT> list;
            C02806_aCX c02806_aCX = entry2.getKey();
            C03379_aNN c03379_aNN = entry2.getValue();
            if (c02806_aCX.brw() != C03374_aNI.PET || (list = c03379_aNN.bHC().bIe()) == null || list.isEmpty()) continue;
            for (C03385_aNT c03385_aNT : list) {
                this.petEmoteToKeybind.computeIfAbsent(new C05117_dT(c02806_aCX.brv(), c03385_aNT.getDisplayName()), c05117_dT -> new C05295_gm());
            }
        }
        LOGGER.info("Pet Emote Settings registered {} keybinds", (Object)this.petEmoteToKeybind.size());
        c02614_Ys.f(this.petEmoteToKeybind.entrySet().stream().map(entry -> new C05296_gn(C01883_LC.b("Pet Emote", new Object[0]), ((C05117_dT)entry.getKey()).jx(), (C05295_gm)entry.getValue(), (Function<Boolean, Boolean>)((Function)bl -> {
            C02374_UQ c02374_UQ = C05125_db.minecraft.UQ();
            C02599_Yd c02599_Yd = C05125_db.minecraft.kA();
            if (bl.booleanValue() && c02374_UQ != null && c02599_Yd != null) {
                c02374_UQ.WB().lx(((C05117_dT)entry.getKey()).jx());
            }
            return false;
        }))).collect(Collectors.toList()));
    }

    public Map<C05117_dT, C05295_gm> jy() {
        return this.petEmoteToKeybind;
    }
}

