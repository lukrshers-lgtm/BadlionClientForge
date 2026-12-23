/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.type.cosmetics.response;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.C02744_aBO;

@C02744_aBO
public class C06872_d {
    private List<N08432_a> images = new ArrayList<N08432_a>();

    public List<N08432_a> Fe() {
        return this.images;
    }

    @C02744_aBO
    public class N08432_a {
        private String url;
        private long upload_time;
        private String state;
        private String name;
        private int id;

        public String getUrl() {
            return this.url;
        }

        public long bwV() {
            return this.upload_time;
        }

        public String getState() {
            return this.state;
        }

        public String getName() {
            return this.name;
        }

        public int getId() {
            return this.id;
        }
    }
}

