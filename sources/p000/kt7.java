package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class kt7 {

    /* JADX INFO: renamed from: a */
    public final long f18577a;

    /* JADX INFO: renamed from: b */
    public final long f18578b;

    /* JADX INFO: renamed from: c */
    public final long f18579c;

    /* JADX INFO: renamed from: d */
    public final long f18580d;

    /* JADX INFO: renamed from: e */
    public final long f18581e;

    /* JADX INFO: renamed from: f */
    public final float f18582f;

    /* JADX INFO: renamed from: g */
    public final float f18583g;

    /* JADX INFO: renamed from: h */
    public long f18584h;

    public kt7(long j, long j2, long j3, mo1 mo1Var) {
        this.f18577a = j;
        this.f18578b = j2;
        this.f18579c = j3;
        long jM12288w = xo4.m12288w(j, j2);
        long jM12288w2 = xo4.m12288w(j3, j2);
        float fM12277l = xo4.m12277l(jM12288w);
        float fM12277l2 = xo4.m12277l(jM12288w2);
        if (fM12277l <= 0.0f || fM12277l2 <= 0.0f) {
            this.f18580d = xw2.m12326a(0.0f, 0.0f);
            this.f18581e = xw2.m12326a(0.0f, 0.0f);
            this.f18582f = 0.0f;
            this.f18583g = 0.0f;
        } else {
            long jM12273h = xo4.m12273h(fM12277l, jM12288w);
            this.f18580d = jM12273h;
            long jM12273h2 = xo4.m12273h(fM12277l2, jM12288w2);
            this.f18581e = jM12273h2;
            float f = mo1Var.f22542a;
            this.f18582f = f;
            float fM12274i = xo4.m12274i(jM12273h, jM12273h2);
            float f2 = hh9.f12826b;
            float fSqrt = (float) Math.sqrt(1.0f - (fM12274i * fM12274i));
            this.f18583g = ((double) fSqrt) > 0.001d ? ((fM12274i + 1.0f) * f) / fSqrt : 0.0f;
        }
        this.f18584h = xw2.m12326a(0.0f, 0.0f);
    }

    /* JADX INFO: renamed from: b */
    public static nt1 m6388b(float f, float f2, long j, long j2, long j3, long j4, long j5, float f3) {
        long jM12288w = xo4.m12288w(j2, j);
        float fM12277l = xo4.m12277l(jM12288w);
        xw2 xw2Var = null;
        if (fM12277l <= 0.0f) {
            fr2.m3618q("Can't get the direction of a 0-length vector");
            return null;
        }
        long jM12273h = xo4.m12273h(fM12277l, jM12288w);
        long jM12291z = xo4.m12291z(j, xo4.m12264D(1.0f + f2, xo4.m12264D(f, jM12273h)));
        long jM12273h2 = xo4.m12273h(2.0f, xo4.m12291z(j3, j4));
        long jM12326a = xw2.m12326a(hh9.m4537b(xo4.m12284s(j3), xo4.m12284s(jM12273h2), f2), hh9.m4537b(xo4.m12285t(j3), xo4.m12285t(jM12273h2), f2));
        long jM12291z2 = xo4.m12291z(j5, xo4.m12264D(f3, hh9.m4536a(xo4.m12284s(jM12326a) - xo4.m12284s(j5), xo4.m12285t(jM12326a) - xo4.m12285t(j5))));
        long jM12288w2 = xo4.m12288w(jM12291z2, j5);
        long jM12326a2 = xw2.m12326a(-xo4.m12285t(jM12288w2), xo4.m12284s(jM12288w2));
        long jM12326a3 = xw2.m12326a(-xo4.m12285t(jM12326a2), xo4.m12284s(jM12326a2));
        float fM12274i = xo4.m12274i(jM12273h, jM12326a3);
        if (Math.abs(fM12274i) >= 1.0E-4f) {
            float fM12274i2 = xo4.m12274i(xo4.m12288w(jM12291z2, j2), jM12326a3);
            if (Math.abs(fM12274i) >= Math.abs(fM12274i2) * 1.0E-4f) {
                xw2Var = new xw2(xo4.m12291z(j2, xo4.m12264D(fM12274i2 / fM12274i, jM12273h)));
            }
        }
        long j6 = xw2Var != null ? xw2Var.f40981a : j3;
        long jM12273h3 = xo4.m12273h(3.0f, xo4.m12291z(jM12291z, xo4.m12264D(2.0f, j6)));
        return new nt1(new float[]{xo4.m12284s(jM12291z), xo4.m12285t(jM12291z), xo4.m12284s(jM12273h3), xo4.m12285t(jM12273h3), xo4.m12284s(j6), xo4.m12285t(j6), xo4.m12284s(jM12291z2), xo4.m12285t(jM12291z2)});
    }

    /* JADX INFO: renamed from: a */
    public final float m6389a(float f) {
        if (f > m6390c()) {
            return 0.0f;
        }
        float f2 = this.f18583g;
        if (f > f2) {
            return ((f - f2) * 0.0f) / (m6390c() - f2);
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: c */
    public final float m6390c() {
        return 1.0f * this.f18583g;
    }
}
