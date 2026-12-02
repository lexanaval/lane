package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rf6 {

    /* JADX INFO: renamed from: a */
    public final rq8 f30409a;

    /* JADX INFO: renamed from: b */
    public final float f30410b;

    /* JADX INFO: renamed from: c */
    public final long[] f30411c;

    /* JADX INFO: renamed from: d */
    public final iy5 f30412d = new iy5(0);

    /* JADX INFO: renamed from: e */
    public float f30413e;

    public rf6(rq8 rq8Var, float f, long[] jArr) {
        this.f30409a = rq8Var;
        this.f30410b = f;
        this.f30411c = jArr;
    }

    /* JADX INFO: renamed from: a */
    public final float m9267a(int i) {
        Long lM9064P = r00.m9064P(this.f30411c, i);
        if (lM9064P == null) {
            return 0.0f;
        }
        long jLongValue = lM9064P.longValue();
        long jM5328h = this.f30412d.m5328h();
        float f = this.f30413e;
        long j = jM5328h - jLongValue;
        if (j < 0) {
            j = 0;
        }
        return f - (((Number) this.f30409a.mo5905f(j)).floatValue() * this.f30410b);
    }
}
