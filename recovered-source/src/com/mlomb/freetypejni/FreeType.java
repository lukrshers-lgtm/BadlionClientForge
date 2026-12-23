/*
 * Decompiled with CFR 0.152.
 */
package com.mlomb.freetypejni;

import com.mlomb.freetypejni.GlyphSlot;
import com.mlomb.freetypejni.Kerning;
import com.mlomb.freetypejni.Library;
import com.mlomb.freetypejni.LibraryVersion;
import com.mlomb.freetypejni.SizeRequest;
import java.nio.ByteBuffer;

public class FreeType {
    public static native long FT_Init_FreeType();

    public static native boolean FT_Done_FreeType(long var0);

    public static native LibraryVersion FT_Library_Version(long var0);

    public static native long FT_New_Memory_Face(long var0, ByteBuffer var2, int var3, long var4);

    public static native int FT_Face_Get_ascender(long var0);

    public static native int FT_Face_Get_descender(long var0);

    public static native long FT_Face_Get_face_flags(long var0);

    public static native int FT_Face_Get_face_index(long var0);

    public static native String FT_Face_Get_family_name(long var0);

    public static native int FT_Face_Get_heigth(long var0);

    public static native int FT_Face_Get_max_advance_height(long var0);

    public static native int FT_Face_Get_max_advance_width(long var0);

    public static native int FT_Face_Get_num_faces(long var0);

    public static native int FT_Face_Get_num_glyphs(long var0);

    public static native long FT_Face_Get_style_flags(long var0);

    public static native String FT_Face_Get_style_name(long var0);

    public static native int FT_Face_Get_underline_position(long var0);

    public static native int FT_Face_Get_underline_thickness(long var0);

    public static native int FT_Face_Get_units_per_EM(long var0);

    public static native long FT_Face_Get_glyph(long var0);

    public static native long FT_Face_Get_size(long var0);

    public static native long FT_Get_Track_Kerning(long var0, long var2, int var4);

    public static native Kerning FT_Face_Get_Kerning(long var0, char var2, char var3, int var4);

    public static native void FT_Face_Rotate(long var0, double var2);

    public static native boolean FT_Done_Face(long var0);

    public static native boolean FT_Reference_Face(long var0);

    public static native boolean FT_HAS_KERNING(long var0);

    public static native String FT_Get_Postscript_Name(long var0);

    public static native boolean FT_Select_Charmap(long var0, int var2);

    public static native boolean FT_Set_Charmap(long var0, long var2);

    public static native boolean FT_Face_CheckTrueTypePatents(long var0);

    public static native boolean FT_Face_SetUnpatentedHinting(long var0, boolean var2);

    public static native int[] FT_Get_First_Char(long var0);

    public static native int FT_Get_Next_Char(long var0, long var2);

    public static native int FT_Get_Char_Index(long var0, int var2);

    public static native int FT_Get_Name_Index(long var0, String var2);

    public static native String FT_Get_Glyph_Name(long var0, int var2);

    public static native short FT_Get_FSType_Flags(long var0);

    public static native boolean FT_Select_Size(long var0, int var2);

    public static native boolean FT_Load_Char(long var0, char var2, int var3);

    public static native boolean FT_Request_Size(long var0, SizeRequest var2);

    public static native boolean FT_Set_Pixel_Sizes(long var0, float var2, float var3);

    public static native boolean FT_Load_Glyph(long var0, int var2, int var3);

    public static native boolean FT_Set_Char_Size(long var0, int var2, int var3, int var4, int var5);

    public static native long FT_Size_Get_metrics(long var0);

    public static native int FT_Size_Metrics_Get_ascender(long var0);

    public static native int FT_Size_Metrics_Get_descender(long var0);

    public static native int FT_Size_Metrics_Get_height(long var0);

    public static native int FT_Size_Metrics_Get_max_advance(long var0);

    public static native int FT_Size_Metrics_Get_x_ppem(long var0);

    public static native int FT_Size_Metrics_Get_x_scale(long var0);

    public static native int FT_Size_Metrics_Get_y_ppem(long var0);

    public static native int FT_Size_Metrics_Get_y_scale(long var0);

    public static native long FT_GlyphSlot_Get_linearHoriAdvance(long var0);

    public static native long FT_GlyphSlot_Get_linearVertAdvance(long var0);

    public static native GlyphSlot.Advance FT_GlyphSlot_Get_advance(long var0);

    public static native int FT_GlyphSlot_Get_format(long var0);

    public static native int FT_GlyphSlot_Get_bitmap_left(long var0);

    public static native int FT_GlyphSlot_Get_bitmap_top(long var0);

    public static native long FT_GlyphSlot_Get_bitmap(long var0);

    public static native long FT_GlyphSlot_Get_metrics(long var0);

    public static native boolean FT_Render_Glyph(long var0, int var2);

    public static native int FT_Glyph_Metrics_Get_width(long var0);

    public static native int FT_Glyph_Metrics_Get_height(long var0);

    public static native int FT_Glyph_Metrics_Get_horiAdvance(long var0);

    public static native int FT_Glyph_Metrics_Get_vertAdvance(long var0);

    public static native int FT_Glyph_Metrics_Get_horiBearingX(long var0);

    public static native int FT_Glyph_Metrics_Get_horiBearingY(long var0);

    public static native int FT_Glyph_Metrics_Get_vertBearingX(long var0);

    public static native int FT_Glyph_Metrics_Get_vertBearingY(long var0);

    public static native int FT_Bitmap_Get_width(long var0);

    public static native int FT_Bitmap_Get_rows(long var0);

    public static native int FT_Bitmap_Get_pitch(long var0);

    public static native short FT_Bitmap_Get_num_grays(long var0);

    public static native char FT_Bitmap_Get_palette_mode(long var0);

    public static native char FT_Bitmap_Get_pixel_mode(long var0);

    public static native ByteBuffer FT_Bitmap_Get_buffer(long var0);

    public static native int FT_Get_Charmap_Index(long var0);

    public static Library newLibrary() {
        long l = FreeType.FT_Init_FreeType();
        if (l <= 0L) {
            return null;
        }
        return new Library(l);
    }

    static {
        try {
            System.loadLibrary("freetype-jni");
        }
        catch (UnsatisfiedLinkError unsatisfiedLinkError) {
            System.err.println("Can't find the native file for FreeType-jni.");
            throw unsatisfiedLinkError;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }
}

