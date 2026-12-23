/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.cef;

import java.util.HashMap;
import java.util.Map;

public enum C06347_l {
    HTML("html", "text/html"),
    PNG("png", "image/png"),
    WEBM("webm", "video/webm"),
    SVG("svg", "image/svg+xml"),
    JS("js", "text/javascript"),
    ICO("ico", "image/vnd.microsoft.icon"),
    TTF("ttf", "font/ttf"),
    CSS("css", "text/css"),
    MP4("mp4", "video/mp4"),
    GIF("gif", "image/gif");

    private final String fileEnding;
    private final String mimeType;
    private static final Map<String, C06347_l> mimeNameToType;

    private C06347_l(String string2, String string3) {
        this.fileEnding = string2;
        this.mimeType = string3;
    }

    public String getMimeType() {
        return this.mimeType;
    }

    public static C06347_l getMimeType(String string) {
        int n = string.lastIndexOf(".");
        if (n == -1) {
            return null;
        }
        if (n + 1 >= string.length()) {
            return null;
        }
        String string2 = string.substring(n + 1);
        return mimeNameToType.get(string2);
    }

    static {
        mimeNameToType = new HashMap<String, C06347_l>();
        for (C06347_l c06347_l : C06347_l.values()) {
            mimeNameToType.put(c06347_l.fileEnding, c06347_l);
        }
    }
}

