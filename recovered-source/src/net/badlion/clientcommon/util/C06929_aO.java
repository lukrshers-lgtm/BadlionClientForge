/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.GsonBuilder
 *  com.google.gson.TypeAdapterFactory
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableDouble
 *  org.apache.commons.lang3.mutable.MutableInt
 */
package net.badlion.clientcommon.util;

import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapterFactory;
import net.badlion.a.C02675_a;
import net.badlion.a.C03005_aGK;
import net.badlion.a.C03007_aGM;
import net.badlion.a.C03008_aGN;
import net.badlion.a.C03012_aGR;
import net.badlion.a.C03013_aGS;
import net.badlion.a.C03015_aGU;
import net.badlion.a.C03017_aGW;
import net.badlion.a.C03019_aGY;
import net.badlion.a.C03074_aHa;
import net.badlion.a.C03076_aHc;
import net.badlion.a.C03883_afE;
import net.badlion.a.C05203_f;
import net.badlion.a.C05260_gD;
import net.badlion.clientcommon.emotes.emotes.Emote;
import net.badlion.clientcommon.util.C06958_ar;
import net.badlion.clientcommon.util.C06966_az;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableInt;

public final class C06929_aO {
    private C06929_aO() {
    }

    public static GsonBuilder bBD() {
        return new GsonBuilder().registerTypeAdapterFactory((TypeAdapterFactory)new C06958_ar()).registerTypeAdapter(MutableInt.class, (Object)new C03017_aGW()).registerTypeAdapter(MutableDouble.class, (Object)new C03015_aGU()).registerTypeAdapter(C06966_az.class, (Object)new C03008_aGN()).registerTypeAdapter(MutableBoolean.class, (Object)new C03013_aGS()).registerTypeAdapter(C05260_gD.N06620_a.class, (Object)new C03012_aGR()).registerTypeAdapterFactory((TypeAdapterFactory)new C03074_aHa()).registerTypeAdapterFactory((TypeAdapterFactory)new C03005_aGK()).registerTypeAdapterFactory((TypeAdapterFactory)new C03019_aGY()).registerTypeAdapter(Emote.class, (Object)new C03007_aGM()).registerTypeAdapter(C05203_f.class, C02675_a.cs()).registerTypeAdapter(C03883_afE.class, (Object)new C03076_aHc()).serializeSpecialFloatingPointValues().enableComplexMapKeySerialization();
    }
}

