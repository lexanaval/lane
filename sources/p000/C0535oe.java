package p000;

/* JADX INFO: renamed from: oe */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0535oe {

    /* JADX INFO: renamed from: a */
    public final double[] f25245a = new double[6];

    /* JADX INFO: renamed from: b */
    public double f25246b = 1.0d;

    /* JADX INFO: renamed from: a */
    public final void m7990a(double d, double d2, double d3, double d4, double d5, double d6, double d7) {
        this.f25246b = d7;
        double[] dArr = this.f25245a;
        dArr[0] = d;
        double d8 = d2 * d7;
        dArr[1] = d8;
        double d9 = d3 * d7 * d7 * 0.5d;
        dArr[2] = d9;
        double d10 = ((d4 - d) - d8) - d9;
        double d11 = (d5 * d7) - d8;
        double d12 = 2.0d * d9;
        double d13 = d11 - d12;
        double d14 = ((d6 * d7) * d7) - d12;
        double d15 = 0.5d * d14;
        dArr[3] = ((10.0d * d10) - (4.0d * d13)) + d15;
        dArr[4] = ((7.0d * d13) + ((-15.0d) * d10)) - d14;
        dArr[5] = ((6.0d * d10) - (3.0d * d13)) + d15;
    }
}
