/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.clientcommon.type.chat.message.attachments;

import net.badlion.a.C02746_aBQ;
import net.badlion.clientcommon.type.chat.message.attachments.C06847_b;
import net.badlion.clientcommon.type.chat.message.attachments.C06848_c;

public interface MessageAttachment {
    public void setData(String var1);

    public void bqq();

    public String toJson();

    public Types bqp();

    @C02746_aBQ
    public static abstract class Types
    extends Enum<Types> {
        public static final /* enum */ Types MOD_PROFILE = new C06848_c("Profile");
        private final String displayName;
        private static final /* synthetic */ Types[] $VALUES;

        public static Types[] values() {
            return (Types[])$VALUES.clone();
        }

        public static Types valueOf(String string) {
            return Enum.valueOf(Types.class, string);
        }

        private Types(String string2) {
            this.displayName = string2;
        }

        public String getDisplayName() {
            return this.displayName;
        }

        public abstract MessageAttachment createMessageAttachment();

        /* synthetic */ Types(String string, int n, String string2, C06847_b c06847_b) {
            this(string2);
        }

        static {
            $VALUES = new Types[]{MOD_PROFILE};
        }
    }
}

