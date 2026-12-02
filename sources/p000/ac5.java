package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ac5 {

    /* JADX INFO: renamed from: a */
    public final int f505a;

    /* JADX INFO: renamed from: b */
    public final float f506b;

    /* JADX INFO: renamed from: c */
    public final float f507c;

    /* JADX INFO: renamed from: d */
    public final float f508d;

    /* JADX INFO: renamed from: e */
    public final float f509e;

    /* JADX INFO: renamed from: f */
    public final float f510f;

    public ac5(int i) {
        int i2 = i - 1;
        i2 = i2 < 0 ? 0 : i2;
        this.f505a = i2;
        float f = (11 - i2) * 1150.0f;
        this.f506b = f;
        float f2 = 20000.0f - f;
        this.f507c = f2;
        this.f508d = 17700.0f - f;
        this.f509e = 16600.0f - f;
        float f3 = (f2 * 0.001f) - 6.0f;
        this.f510f = f3 < 3.0f ? 3.0f : f3;
    }

    /* JADX INFO: renamed from: a */
    public final bc5 m225a(float f, float f2, int i, boolean z) {
        float f3;
        float f4;
        float f5;
        float f6;
        float f7 = f2 - i;
        if (z) {
            f3 = -0.58f;
            f4 = -0.22f;
        } else {
            f3 = -0.63f;
            f4 = -0.27f;
        }
        oa1 oa1Var = cp2.f4899a;
        float fM1992a = cp2.m1992a(f7, f3, f4);
        if (z) {
            f5 = 0.22f;
            f6 = 0.58f;
        } else {
            f5 = 0.27f;
            f6 = 0.63f;
        }
        float fM1992a2 = cp2.m1992a(f7, f5, f6);
        float fM1992a3 = cp2.m1992a(f, 1150.0f, 1550.0f);
        float f8 = this.f506b;
        float fM1992a4 = (1.0f - cp2.m1992a(f, 15050.0f - f8, 15400.0f - f8)) * fM1992a3;
        float f9 = (1.0f - fM1992a) - fM1992a2;
        return new bc5(nv4.m7751j((1.0f - fM1992a2) * fM1992a * fM1992a4, 0.0f, 1.0f), 22.0f * f9, f9);
    }

    /* JADX INFO: renamed from: b */
    public final float m226b(int i, float f) {
        int i2 = this.f505a;
        if (i == 1) {
            double d = i2;
            double dM7750i = nv4.m7750i((((double) f) - 1400.0d) / 1150.0d, 0.0d, d);
            if (dM7750i <= 0.0d) {
                return 0.0f;
            }
            if (dM7750i < d) {
                int iFloor = (int) Math.floor(dM7750i);
                double d2 = iFloor;
                double d3 = dM7750i - d2;
                double dSin = d3 - ((Math.sin(d3 * 6.283185307179586d) * 0.8200000000000001d) / 6.283185307179586d);
                if (iFloor == 0) {
                    dSin -= cr4.m2076l(d3) * 0.18d;
                }
                if (iFloor == i2 - 1) {
                    dSin += cr4.m2076l(1.0d - d3) * 0.18d;
                }
                return (float) (d2 + dSin);
            }
        } else {
            int iM227c = m227c(f);
            if (iM227c != i2) {
                float f2 = iM227c;
                oa1 oa1Var = cp2.f4899a;
                return cp2.m1992a(f, (f2 * 1150.0f) + 1400.0f + 800.0f, ((iM227c + 1) * 1150.0f) + 1400.0f) + f2;
            }
        }
        return i2;
    }

    /* JADX INFO: renamed from: c */
    public final int m227c(float f) {
        float f2 = (f - 1400.0f) / 1150.0f;
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        return nv4.m7752k((int) Math.floor(f2), 0, this.f505a);
    }
}
