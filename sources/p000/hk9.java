package p000;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hk9 {

    /* JADX INFO: renamed from: a */
    public final gm7 f12954a = new gm7((byte) 5);

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f12955b = new LinkedHashMap();

    /* JADX INFO: renamed from: c */
    public final LinkedHashSet f12956c = new LinkedHashSet();

    /* JADX INFO: renamed from: d */
    public volatile boolean f12957d;

    /* JADX INFO: renamed from: a */
    public static void m4591a(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                wv8.m11693l(autoCloseable);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }
}
