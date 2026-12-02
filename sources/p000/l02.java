package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l02 {

    /* JADX INFO: renamed from: a */
    public static final h32 f18883a;

    static {
        String property;
        h32 h32Var;
        int i = yp8.f42209a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null ? Boolean.parseBoolean(property) : false) {
            f22 f22Var = p92.f26968a;
            ge3 ge3Var = sv4.f32931a;
            ge3 ge3Var2 = ge3Var.f10964n;
            h32Var = ge3Var;
            if (ge3Var == null) {
                h32Var = k02.f17098s;
            }
        } else {
            h32Var = k02.f17098s;
        }
        f18883a = h32Var;
    }
}
