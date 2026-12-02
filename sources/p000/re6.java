package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class re6 {

    /* JADX INFO: renamed from: a */
    public final qe6 f30371a;

    /* JADX INFO: renamed from: b */
    public final short f30372b;

    /* JADX INFO: renamed from: c */
    public final long f30373c;

    /* JADX INFO: renamed from: d */
    public final double f30374d;

    /* JADX INFO: renamed from: e */
    public final long f30375e;

    /* JADX INFO: renamed from: f */
    public final long f30376f;

    /* JADX INFO: renamed from: g */
    public final float f30377g;

    /* JADX WARN: Type inference failed for: r2v0, types: [int, short] */
    public re6(qe6 qe6Var) {
        qe6Var.getClass();
        this.f30371a = qe6Var;
        long j = qe6Var.f28692a == 0 ? 0L : 500L;
        this.f30372b = (int) j;
        long j2 = (qe6Var.f28694c - qe6Var.f28693b) - j;
        long j3 = j2 - 1000;
        this.f30373c = j3;
        long j4 = j3 / 4000;
        this.f30374d = j3 / (j4 < 1 ? 1L : j4);
        long jM5436D = j15.m5436D((j2 - 250) / 3.0d);
        this.f30375e = jM5436D;
        long j5 = j3 - (jM5436D << 1);
        this.f30376f = j5;
        this.f30377g = te6.m10266d(j5, jM5436D);
    }
}
