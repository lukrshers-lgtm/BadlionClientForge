/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.util.Date;
import java.util.List;
import java.util.UUID;
import net.badlion.a.C02744_aBO;

@C02744_aBO
public class C03114_aIN {
    public long rp_id;
    public String website_name;
    public String ingame_name;
    public int size;
    public String thumbnail;
    public List<N04090_a> screenshots;
    public long download;
    public String description;
    public String category;
    public Integer rating;
    public String tags;
    public UUID creator;
    public String creator_name;
    public Date created_at;
    public Date updated_at;
    public transient String thumbnailKey;
    public transient boolean thumbnailLoaded = false;
    public transient boolean downloadingThumbnail;
    public transient boolean downloading;
    public transient Boolean downloaded;
    public volatile transient int downloadProgress;

    @C02744_aBO
    public static class N04090_a {
        public Date created_at;
        public String image_url;
        public transient boolean loaded = false;
        public transient String screenshotKey;
        public transient int width;
        public transient int height;
    }
}

