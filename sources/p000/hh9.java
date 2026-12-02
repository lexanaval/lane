package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hh9 {

    /* JADX INFO: renamed from: a */
    public static final long f12825a = xw2.m12326a(0.0f, 0.0f);

    /* JADX INFO: renamed from: b */
    public static final float f12826b = 3.1415927f;

    /* JADX INFO: renamed from: a */
    public static final long m4536a(float f, float f2) {
        float fSqrt = (float) Math.sqrt((f2 * f2) + (f * f));
        if (fSqrt > 0.0f) {
            return xw2.m12326a(f / fSqrt, f2 / fSqrt);
        }
        fr2.m3618q("Required distance greater than zero");
        return 0L;
    }

    /* JADX INFO: renamed from: b */
    public static final float m4537b(float f, float f2, float f3) {
        return (f3 * f2) + ((1.0f - f3) * f);
    }

    /* JADX INFO: renamed from: c */
    public static long m4538c(float f, float f2) {
        double d = f2;
        return xo4.m12291z(xo4.m12264D(f, xw2.m12326a((float) Math.cos(d), (float) Math.sin(d))), f12825a);
    }
}
