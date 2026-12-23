/*
 * Decompiled with CFR 0.152.
 */
package com.mlomb.freetypejni;

import com.mlomb.freetypejni.Bitmap;
import com.mlomb.freetypejni.FreeType;
import com.mlomb.freetypejni.FreeTypeConstants;
import com.mlomb.freetypejni.GlyphMetrics;
import com.mlomb.freetypejni.Utils;

public class GlyphSlot
extends Utils.Pointer {
    public GlyphSlot(long l) {
        super(l);
    }

    public Bitmap getBitmap() {
        long l = FreeType.FT_GlyphSlot_Get_bitmap(this.pointer);
        if (l <= 0L) {
            return null;
        }
        return new Bitmap(l);
    }

    public long getLinearHoriAdvance() {
        return FreeType.FT_GlyphSlot_Get_linearHoriAdvance(this.pointer);
    }

    public long getLinearVertAdvance() {
        return FreeType.FT_GlyphSlot_Get_linearVertAdvance(this.pointer);
    }

    public Advance getAdvance() {
        return FreeType.FT_GlyphSlot_Get_advance(this.pointer);
    }

    public int getFormat() {
        return FreeType.FT_GlyphSlot_Get_format(this.pointer);
    }

    public int getBitmapLeft() {
        return FreeType.FT_GlyphSlot_Get_bitmap_left(this.pointer);
    }

    public int getBitmapTop() {
        return FreeType.FT_GlyphSlot_Get_bitmap_top(this.pointer);
    }

    public GlyphMetrics getMetrics() {
        long l = FreeType.FT_GlyphSlot_Get_metrics(this.pointer);
        if (l <= 0L) {
            return null;
        }
        return new GlyphMetrics(l);
    }

    public boolean renderGlyph(FreeTypeConstants.FT_Render_Mode fT_Render_Mode) {
        return FreeType.FT_Render_Glyph(this.pointer, fT_Render_Mode.ordinal());
    }

    public static class Advance {
        private final int x;
        private final int y;

        public Advance(int n, int n2) {
            this.x = n;
            this.y = n2;
        }

        public int getX() {
            return this.x;
        }

        public int getY() {
            return this.y;
        }

        public String toString() {
            return "(" + this.x + "," + this.y + ")";
        }
    }
}

