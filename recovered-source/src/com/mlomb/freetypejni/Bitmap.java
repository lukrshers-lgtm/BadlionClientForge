/*
 * Decompiled with CFR 0.152.
 */
package com.mlomb.freetypejni;

import com.mlomb.freetypejni.FreeType;
import com.mlomb.freetypejni.Utils;
import java.nio.ByteBuffer;

public class Bitmap
extends Utils.Pointer {
    public Bitmap(long l) {
        super(l);
    }

    public int getWidth() {
        return FreeType.FT_Bitmap_Get_width(this.pointer);
    }

    public int getRows() {
        return FreeType.FT_Bitmap_Get_rows(this.pointer);
    }

    public int getPitch() {
        return FreeType.FT_Bitmap_Get_pitch(this.pointer);
    }

    public short getNumGrays() {
        return FreeType.FT_Bitmap_Get_num_grays(this.pointer);
    }

    public char getPaletteMode() {
        return FreeType.FT_Bitmap_Get_palette_mode(this.pointer);
    }

    public char getPixelMode() {
        return FreeType.FT_Bitmap_Get_pixel_mode(this.pointer);
    }

    public ByteBuffer getBuffer() {
        return FreeType.FT_Bitmap_Get_buffer(this.pointer);
    }
}

