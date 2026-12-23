/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.io.IOUtils
 */
package net.badlion.a;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.Formatter;
import java.util.List;
import net.badlion.a.C01343_At;
import net.badlion.a.C04795_awP;
import net.badlion.a.C05125_db;
import net.badlion.a.C06076_vY;
import org.apache.commons.io.IOUtils;

class C06134_wd
implements C01343_At.N02094_a {
    final /* synthetic */ C06076_vY QJ;

    C06134_wd(C06076_vY c06076_vY) {
        this.QJ = c06076_vY;
    }

    @Override
    public void onClick() {
        List list = C06076_vY.b(this.QJ);
        if (!list.isEmpty()) {
            Object object2;
            int n = 0;
            int n2 = 0;
            for (Object object2 : list) {
                n = Math.max(n, ((C04795_awP)object2).bkP().length());
                n2 = Math.max(n, ((C04795_awP)object2).total);
            }
            int n3 = String.valueOf(n2).length();
            object2 = "%-" + n + "s";
            String string = "%" + n3 + "d";
            StringBuilder stringBuilder = new StringBuilder((n + 1 + n3) * list.size());
            Formatter formatter = new Formatter(stringBuilder);
            for (Object object3 : list) {
                formatter.format((String)object2, ((C04795_awP)object3).bkP());
                stringBuilder.append(" ");
                formatter.format(string, ((C04795_awP)object3).total);
                stringBuilder.append(System.lineSeparator());
            }
            File file = new File(C05125_db.minecraft.UF(), "dumps");
            if (!file.exists() && !file.mkdirs()) {
                C06076_vY.vV().error("Could not create directory [{}]!", (Object)file.getAbsolutePath());
            }
            try {
                Object object3;
                object3 = new FileOutputStream(new File(file, C06076_vY.a(this.QJ) + ".txt"));
                Throwable throwable = null;
                try {
                    IOUtils.write((String)stringBuilder.toString(), (OutputStream)object3);
                }
                catch (Throwable throwable2) {
                    throwable = throwable2;
                    throw throwable2;
                }
                finally {
                    if (object3 != null) {
                        if (throwable != null) {
                            try {
                                ((FileOutputStream)object3).close();
                            }
                            catch (Throwable throwable3) {
                                throwable.addSuppressed(throwable3);
                            }
                        } else {
                            ((FileOutputStream)object3).close();
                        }
                    }
                }
            }
            catch (Exception exception) {
                C06076_vY.vV().error("Could not dump the material list!", (Throwable)exception);
            }
        }
    }
}

