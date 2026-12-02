package p000;

/* JADX INFO: renamed from: yg */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0908yg {

    /* JADX INFO: renamed from: a */
    public static final Class f41826a;

    /* JADX INFO: renamed from: b */
    public static final boolean f41827b;

    static {
        Class<?> cls;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        f41826a = cls;
        try {
            cls2 = Class.forName("org.robolectric.Robolectric");
        } catch (Throwable unused2) {
        }
        f41827b = cls2 != null;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m12635a() {
        return (f41826a == null || f41827b) ? false : true;
    }
}
