/*
 * Decompiled with CFR 0.152.
 */
package net.badlion.a;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Scanner;
import net.badlion.a.C03925_afu;
import net.badlion.clientcommon.util.C07072_x;

class C03928_afx
implements Runnable {
    final /* synthetic */ C03925_afu bbE;

    C03928_afx(C03925_afu c03925_afu) {
        this.bbE = c03925_afu;
    }

    @Override
    public void run() {
        try (InputStream inputStream = C07072_x.getResourceAsStream("blc/nickhider/words.txt");){
            if (inputStream == null) {
                throw new Exception("File not found.");
            }
            try (Scanner scanner = new Scanner(inputStream);){
                ArrayList<String> arrayList = new ArrayList<String>(58079);
                while (scanner.hasNextLine()) {
                    arrayList.add(scanner.nextLine());
                }
                C03925_afu.a(this.bbE).set(arrayList);
                C03925_afu.eR().info("Loaded " + arrayList.size() + " NickHider words");
            }
        }
        catch (Exception exception) {
            C03925_afu.eR().error("Couldn't load NickHider word list: " + exception.getMessage());
        }
    }
}

