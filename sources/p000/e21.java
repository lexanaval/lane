package p000;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e21 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f7046a = 0;

    static {
        synchronized (hf3.f12671B) {
            String property = System.getProperty("androidx.sqlite.driver.bundled.path");
            String property2 = System.getProperty("androidx.sqlite.driver.bundled.name");
            if (property == null || property2 == null) {
                System.loadLibrary("sqliteJni");
            } else {
                File file = new File(property, property2);
                if (!file.exists()) {
                    throw new IllegalStateException(("Cannot find a suitable SQLite binary at the configured path(androidx.sqlite.driver.bundled.path = " + property + "). File " + file + " does not exist.").toString());
                }
                System.load(file.getAbsolutePath());
            }
        }
    }
}
