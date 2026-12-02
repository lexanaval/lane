package p000;

import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t45 {

    /* JADX INFO: renamed from: a */
    public static final HashSet f33348a = new HashSet();

    /* JADX INFO: renamed from: b */
    public static String f33349b = "media3.common";

    /* JADX INFO: renamed from: a */
    public static synchronized void m10069a(String str) {
        if (f33348a.add(str)) {
            f33349b += ", " + str;
        }
    }
}
