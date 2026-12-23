/*
 * Decompiled with CFR 0.152.
 */
package com.mlomb.freetypejni;

import com.mlomb.freetypejni.FreeTypeConstants;

public class SizeRequest {
    private int type;
    private long width;
    private long height;
    private int horiResolution;
    private int vertResolution;

    public SizeRequest(FreeTypeConstants.FT_Size_Request_Type fT_Size_Request_Type, long l, long l2, int n, int n2) {
        this.type = fT_Size_Request_Type.ordinal();
        this.width = l;
        this.height = l2;
        this.horiResolution = n;
        this.vertResolution = n2;
    }

    public FreeTypeConstants.FT_Size_Request_Type getType() {
        return FreeTypeConstants.FT_Size_Request_Type.values()[this.type];
    }

    public long getWidth() {
        return this.width;
    }

    public long getHeight() {
        return this.height;
    }

    public int getVertResolution() {
        return this.vertResolution;
    }

    public int getHoriResolution() {
        return this.horiResolution;
    }

    public void setType(FreeTypeConstants.FT_Size_Request_Type fT_Size_Request_Type) {
        this.type = fT_Size_Request_Type.ordinal();
    }

    public void setWidth(long l) {
        this.width = l;
    }

    public void setHeight(long l) {
        this.height = l;
    }

    public void setHoriResolution(int n) {
        this.horiResolution = n;
    }

    public void setVertResolution(int n) {
        this.vertResolution = n;
    }
}

