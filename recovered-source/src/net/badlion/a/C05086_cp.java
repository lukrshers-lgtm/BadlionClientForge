/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.TypeAdapter
 *  com.google.gson.stream.JsonReader
 *  com.google.gson.stream.JsonToken
 *  com.google.gson.stream.JsonWriter
 *  org.apache.commons.lang3.Validate
 */
package net.badlion.a;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.util.List;
import net.minecraft.client.audio.SoundCategory;
import net.minecraft.client.audio.SoundList;
import org.apache.commons.lang3.Validate;

public class C05086_cp
extends TypeAdapter<SoundList> {
    public void a(JsonWriter jsonWriter, SoundList soundList) {
        throw new UnsupportedOperationException("Not implemented");
    }

    public SoundList s(JsonReader jsonReader) {
        SoundList soundList = new SoundList();
        List<SoundList.SoundEntry> list = soundList.getSoundList();
        soundList.setSoundCategory(SoundCategory.MASTER);
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            Object object;
            String string = jsonReader.nextName();
            if ("replace".equals(string)) {
                soundList.setReplaceExisting(jsonReader.nextBoolean());
                continue;
            }
            if ("category".equals(string)) {
                object = SoundCategory.getCategory(jsonReader.nextString());
                Validate.notNull((Object)object, (String)"Invalid category", (Object[])new Object[0]);
                soundList.setSoundCategory((SoundCategory)((Object)object));
                continue;
            }
            if ("sounds".equals(string)) {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    object = new SoundList.SoundEntry();
                    if (jsonReader.peek() == JsonToken.STRING) {
                        ((SoundList.SoundEntry)object).setSoundEntryName(jsonReader.nextString());
                    } else {
                        jsonReader.beginObject();
                        block18: while (jsonReader.hasNext()) {
                            switch (jsonReader.nextName()) {
                                case "name": {
                                    ((SoundList.SoundEntry)object).setSoundEntryName(jsonReader.nextString());
                                    continue block18;
                                }
                                case "type": {
                                    SoundList.SoundEntry.Type type = SoundList.SoundEntry.Type.getType(jsonReader.nextString());
                                    Validate.notNull((Object)((Object)type), (String)"Invalid type", (Object[])new Object[0]);
                                    ((SoundList.SoundEntry)object).setSoundEntryType(type);
                                    continue block18;
                                }
                                case "volume": {
                                    float f2 = (float)jsonReader.nextDouble();
                                    Validate.isTrue((f2 > 0.0f ? 1 : 0) != 0, (String)"Invalid volume", (Object[])new Object[0]);
                                    ((SoundList.SoundEntry)object).setSoundEntryVolume(f2);
                                    continue block18;
                                }
                                case "pitch": {
                                    float f3 = (float)jsonReader.nextDouble();
                                    Validate.isTrue((f3 > 0.0f ? 1 : 0) != 0, (String)"Invalid pitch", (Object[])new Object[0]);
                                    ((SoundList.SoundEntry)object).setSoundEntryPitch(f3);
                                    continue block18;
                                }
                                case "weight": {
                                    int n = jsonReader.nextInt();
                                    Validate.isTrue((n > 0 ? 1 : 0) != 0, (String)"Invalid weight", (Object[])new Object[0]);
                                    ((SoundList.SoundEntry)object).setSoundEntryWeight(n);
                                    continue block18;
                                }
                                case "stream": {
                                    ((SoundList.SoundEntry)object).setStreaming(jsonReader.nextBoolean());
                                    continue block18;
                                }
                            }
                            jsonReader.skipValue();
                        }
                        jsonReader.endObject();
                    }
                    list.add((SoundList.SoundEntry)object);
                }
                jsonReader.endArray();
                continue;
            }
            jsonReader.skipValue();
        }
        jsonReader.endObject();
        return soundList;
    }

    public /* synthetic */ Object read(JsonReader jsonReader) {
        return this.s(jsonReader);
    }

    public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
        this.a(jsonWriter, (SoundList)object);
    }
}

