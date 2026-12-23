/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ObjectArrays
 */
package net.badlion.a;

import com.google.common.collect.ObjectArrays;

public class C04067_aid {
    public final N05198_a bgu;
    public final int width;
    public final int height;
    public final int bdT;
    public final int bgv;
    public final String bgw;
    public final String customCommand;

    public C04067_aid(N05198_a n05198_a, int n, int n2, int n3, int n4, String string, String string2) {
        this.bgu = n05198_a;
        this.width = n;
        this.height = n2;
        this.bdT = n3;
        this.bgv = n4;
        this.bgw = string;
        this.customCommand = string2;
    }

    public String[] getArgs() {
        String[] stringArray = this.bgu.getArgs();
        for (int i = 0; i < stringArray.length; ++i) {
            stringArray[i] = stringArray[i].replace("{width}", String.valueOf(this.width)).replace("{height}", String.valueOf(this.height)).replace("{fps}", String.valueOf(this.bdT)).replace("{bitrate}", String.valueOf(this.bgv)).replace("{movieName}", this.bgw);
        }
        return stringArray;
    }

    public static enum N05198_a {
        MP4_CUSTOM_BITRATE("-c:v libx264 -b:v {bitrate} -pix_fmt yuv420p {movieName}.mp4"),
        MP4_HIGH("-c:v libx264 -preset ultrafast -qp 18 -pix_fmt yuv420p {movieName}.mp4"),
        MP4_MEDIUM("-c:v libx264 -preset ultrafast -qp 20 -pix_fmt yuv420p {movieName}.mp4"),
        MP4_LOW("-c:v libx264 -preset ultrafast -qp 25 -pix_fmt yuv420p {movieName}.mp4"),
        MP4_LOSSLESS("-c:v libx264 -preset ultrafast -crf 0 -pix_fmt yuv420p {movieName}.mp4"),
        MOV_CUSTOM_BITRATE("-c:v libx264 -b:v {bitrate} {movieName}.mov"),
        MOV_LOSSLESS("-c:v libx264 -preset ultrafast -crf 0 {movieName}.mov"),
        MKV_CUSTOM_BITRATE("-c:v libx264 -b:v {bitrate} {movieName}.mkv"),
        MKV_LOSSLESS("-c:v libx264 -preset ultrafast -crf 0 {movieName}.mkv");

        public static final String[] COMMON_ARGS;
        private final String[] args;

        private N05198_a(String string2) {
            this.args = string2.split(" ");
        }

        public String[] getArgs() {
            return (String[])ObjectArrays.concat((Object[])COMMON_ARGS, (Object[])this.args, String.class);
        }

        static {
            COMMON_ARGS = "-f rawvideo -pix_fmt bgr24 -s {width}x{height} -r {fps} -i - -vf vflip".split(" ");
        }
    }
}

