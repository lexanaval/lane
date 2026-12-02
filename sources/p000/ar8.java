package p000;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ar8 {

    /* JADX INFO: renamed from: a */
    public static final String f1571a;

    /* JADX INFO: renamed from: b */
    public static final long f1572b;

    /* JADX INFO: renamed from: c */
    public static final int f1573c;

    /* JADX INFO: renamed from: d */
    public static final int f1574d;

    /* JADX INFO: renamed from: e */
    public static final long f1575e;

    /* JADX INFO: renamed from: f */
    public static final fv7 f1576f;

    static {
        String property;
        int i = yp8.f42209a;
        try {
            property = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            property = "DefaultDispatcher";
        }
        f1571a = property;
        f1572b = lq4.m6962w("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 1L, Long.MAX_VALUE);
        int i2 = yp8.f42209a;
        if (i2 < 2) {
            i2 = 2;
        }
        f1573c = lq4.m6963x(i2, "kotlinx.coroutines.scheduler.core.pool.size", 8);
        f1574d = lq4.m6963x(2097150, "kotlinx.coroutines.scheduler.max.pool.size", 4);
        f1575e = TimeUnit.SECONDS.toNanos(lq4.m6962w("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f1576f = fv7.f10089T;
    }
}
