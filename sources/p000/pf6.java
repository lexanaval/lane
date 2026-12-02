package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pf6 {

    /* JADX INFO: renamed from: a */
    public of6 f27231a;

    /* JADX INFO: renamed from: b */
    public Long f27232b;

    /* JADX INFO: renamed from: c */
    public long f27233c;

    /* JADX INFO: renamed from: d */
    public Long f27234d;

    /* JADX INFO: renamed from: e */
    public double f27235e;

    /* JADX INFO: renamed from: f */
    public boolean f27236f;

    /* JADX INFO: renamed from: a */
    public final Long m8418a(long j) {
        Long l = this.f27232b;
        if (l == null) {
            return null;
        }
        long jLongValue = l.longValue();
        if (!this.f27236f) {
            return l;
        }
        long j2 = this.f27233c;
        long j3 = 0;
        if (j > j2) {
            long j4 = j - j2;
            j3 = j4 < 0 ? Long.MAX_VALUE : j4;
        }
        if (j3 > 750000000) {
            j3 = 750000000;
        }
        long jM7754m = jLongValue + nv4.m7754m(j15.m5436D((j3 / 1000000.0d) * this.f27235e), 0L, Long.MAX_VALUE - jLongValue);
        Long l2 = this.f27234d;
        if (l2 != null) {
            long jLongValue2 = l2.longValue();
            if (jM7754m > jLongValue2) {
                jM7754m = jLongValue2;
            }
        }
        return Long.valueOf(jM7754m);
    }
}
