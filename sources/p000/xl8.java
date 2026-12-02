package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xl8 {

    /* JADX INFO: renamed from: a */
    public final double f40568a;

    /* JADX INFO: renamed from: b */
    public final double f40569b;

    /* JADX INFO: renamed from: c */
    public final double f40570c;

    /* JADX INFO: renamed from: d */
    public final double f40571d;

    /* JADX INFO: renamed from: e */
    public final double f40572e;

    /* JADX INFO: renamed from: f */
    public final double f40573f;

    /* JADX INFO: renamed from: g */
    public final double f40574g;

    /* JADX INFO: renamed from: h */
    public final double f40575h;

    /* JADX INFO: renamed from: i */
    public final double f40576i;

    /* JADX INFO: renamed from: j */
    public final double f40577j;

    /* JADX INFO: renamed from: k */
    public final double f40578k;

    /* JADX INFO: renamed from: l */
    public final double f40579l;

    /* JADX INFO: renamed from: m */
    public final double f40580m;

    public xl8(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8) {
        this.f40568a = d4;
        this.f40569b = d5;
        this.f40570c = d6;
        this.f40571d = d7;
        this.f40572e = d8;
        double dSqrt = Math.sqrt((d3 * d3) + (d2 * d2) + (d * d));
        double d9 = d / dSqrt;
        this.f40573f = d9;
        double d10 = d2 / dSqrt;
        this.f40574g = d10;
        double d11 = d3 / dSqrt;
        this.f40575h = d11;
        double dSqrt2 = Math.sqrt((d11 * d11) + (d9 * d9));
        this.f40576i = d11 / dSqrt2;
        this.f40577j = (-d9) / dSqrt2;
        double d12 = -d10;
        this.f40578k = (d9 * d12) / dSqrt2;
        this.f40579l = dSqrt2;
        this.f40580m = (d12 * d11) / dSqrt2;
    }
}
