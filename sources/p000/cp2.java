package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cp2 {

    /* JADX INFO: renamed from: a */
    public static final oa1 f4899a;

    /* JADX INFO: renamed from: b */
    public static final oa1 f4900b;

    static {
        double d;
        double[] dArr = new double[2049];
        double[] dArr2 = new double[2049];
        double[] dArr3 = new double[2049];
        for (int i = 1; i < 2049; i++) {
            int i2 = i - 1;
            double d2 = ((double) i2) * 4.8828125E-4d;
            double d3 = dArr[i2];
            double d4 = dArr2[i2];
            double dM2796u = e65.m2796u(d2, d3, d4);
            double d5 = ((dM2796u * 4.8828125E-4d) / 2.0d) + d4;
            double d6 = d2 + 2.44140625E-4d;
            double dM2796u2 = e65.m2796u(d6, ((d4 * 4.8828125E-4d) / 2.0d) + d3, d5);
            double d7 = ((dM2796u2 * 4.8828125E-4d) / 2.0d) + d4;
            double dM2796u3 = e65.m2796u(d6, ((d5 * 4.8828125E-4d) / 2.0d) + d3, d7);
            double d8 = (dM2796u3 * 4.8828125E-4d) + d4;
            double d9 = d2 + 4.8828125E-4d;
            double dM2796u4 = e65.m2796u(d9, (d7 * 4.8828125E-4d) + d3, d8);
            dArr[i] = (((((d7 * 2.0d) + ((d5 * 2.0d) + d4)) + d8) * 4.8828125E-4d) / 6.0d) + d3;
            double d10 = (((((2.0d * dM2796u3) + ((dM2796u2 * 2.0d) + dM2796u)) + dM2796u4) * 4.8828125E-4d) / 6.0d) + d4;
            dArr2[i] = d10;
            dArr3[i] = e65.m2796u(d9, dArr[i], d10);
        }
        e65.m2778K(dArr, dArr2, dArr3, 1597, 2048, 1.0d, true);
        f4899a = new oa1(dArr, dArr2, dArr3, (byte) 2);
        double[] dArr4 = new double[2049];
        double[] dArr5 = new double[2049];
        double[] dArr6 = new double[2049];
        int i3 = 0;
        for (int i4 = 2049; i3 < i4; i4 = 2049) {
            double d11 = ((double) i3) / 2048.0d;
            int i5 = 0;
            double dM7750i = d11;
            while (true) {
                d = 1.0d - dM7750i;
                if (i5 < 14) {
                    double d12 = 3.0d * d;
                    double d13 = d12 * d;
                    double d14 = (((dM7750i * dM7750i) * dM7750i) + ((((d12 * dM7750i) * dM7750i) * 0.21d) + ((d13 * dM7750i) * 0.18d))) - d11;
                    dM7750i = nv4.m7750i(dM7750i - (d14 / ((((3.0d * dM7750i) * dM7750i) * 0.79d) + ((((d * 6.0d) * dM7750i) * 0.03d) + (d13 * 0.18d)))), 0.0d, 1.0d);
                    i5++;
                }
            }
            double d15 = 6.0d * d;
            double d16 = 3.0d * dM7750i * dM7750i;
            double d17 = (0.79d * d16) + (d15 * dM7750i * 0.03d) + (3.0d * d * d * 0.18d);
            double d18 = 6.0d * dM7750i;
            double d19 = (0.76d * d18) + ((-0.15d) * d15);
            double d20 = d18 * d;
            dArr4[i3] = d16 - (((2.0d * dM7750i) * dM7750i) * dM7750i);
            dArr5[i3] = d20 / d17;
            dArr6[i3] = (((6.0d - (12.0d * dM7750i)) * d17) - (d20 * d19)) / ((d17 * d17) * d17);
            i3++;
        }
        e65.m2778K(dArr4, dArr5, dArr6, 0, 92, 0.0d, false);
        e65.m2778K(dArr4, dArr5, dArr6, 1843, 2048, 1.0d, true);
        f4900b = new oa1(dArr4, dArr5, dArr6, (byte) 2);
    }

    /* JADX INFO: renamed from: a */
    public static float m1992a(float f, float f2, float f3) {
        double dM7750i = nv4.m7750i((((double) f) - ((double) f2)) / ((double) (f3 - f2)), 0.0d, 1.0d);
        return (float) (((((6.0d * dM7750i) - 15.0d) * dM7750i) + 10.0d) * dM7750i * dM7750i * dM7750i);
    }

    /* JADX INFO: renamed from: b */
    public static float m1993b(int i, float f) {
        float f2;
        if (i == 0) {
            f2 = 0.0f;
        } else if (i != 1) {
            f2 = i != 2 ? 640.0f : 270.0f;
        } else {
            f2 = 90.0f;
        }
        float f3 = f2 + 28100.0f;
        return f4900b.m7913i(f, f3, 580.0f + f3);
    }
}
