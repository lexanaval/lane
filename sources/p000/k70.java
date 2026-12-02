package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k70 {

    /* JADX INFO: renamed from: a */
    public static final b70 f17379a;

    static {
        float[] fArr = new float[24];
        for (int i = 0; i < 24; i++) {
            int i2 = i % 4;
            fArr[i] = i2 != 0 ? i2 != 3 ? 0.0f : 0.16666667f : ((i / 4) * 0.01f) + 0.17f;
        }
        float[] fArr2 = new float[24];
        for (int i3 = 0; i3 < 24; i3++) {
            int i4 = i3 % 4;
            float f = 0.5f;
            if (i4 != 0) {
                f = i4 != 1 ? 0.35f : ((i3 / 4) + 0.5f) / 6.0f;
            }
            fArr2[i3] = f;
        }
        f17379a = new b70(fArr, fArr2, new float[]{0.12f, 0.0f, 0.0f, 0.18f}, wn2.f38991i, 1.0d, 0.18d, new double[0]);
    }

    /* JADX INFO: renamed from: a */
    public static final double m6026a(double[] dArr, double[] dArr2, double[] dArr3, int i, double[] dArr4) {
        int i2 = i * 3;
        double d = dArr[i2] - dArr4[0];
        double d2 = dArr[i2 + 1] - dArr4[1];
        double d3 = dArr[i2 + 2] - dArr4[2];
        double d4 = dArr2[i] - dArr4[3];
        double d5 = dArr3[i] - dArr4[4];
        return (((d5 * d5) + (d4 * d4)) * 0.035d) + (2.0d * d3 * d3) + (d2 * 2.0d * d2) + (d * d);
    }

    /* JADX INFO: renamed from: b */
    public static final void m6027b(double[][] dArr, double[] dArr2, int i, int i2) {
        for (int i3 = 0; i3 < 3; i3++) {
            dArr[i][i3] = dArr2[(i2 * 3) + i3];
        }
        double[] dArr3 = dArr[i];
        dArr3[3] = (((double) (i2 % 64)) + 0.5d) / 64.0d;
        dArr3[4] = (((double) (i2 / 64)) + 0.5d) / 64.0d;
    }
}
