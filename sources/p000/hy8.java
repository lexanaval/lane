package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hy8 {

    /* JADX INFO: renamed from: a */
    public final ce5 f13499a;

    /* JADX INFO: renamed from: b */
    public gy8 f13500b;

    /* JADX INFO: renamed from: c */
    public long f13501c;

    /* JADX INFO: renamed from: d */
    public long f13502d;

    /* JADX INFO: renamed from: e */
    public long f13503e;

    /* JADX INFO: renamed from: f */
    public long f13504f;

    /* JADX INFO: renamed from: g */
    public float[] f13505g;

    public hy8() {
        ce5 ce5Var = o04.f24623a;
        this.f13499a = new ce5();
        this.f13501c = -1L;
        this.f13502d = 0L;
        this.f13503e = 0L;
    }

    /* JADX INFO: renamed from: a */
    public final void m4729a(gy8 gy8Var, long j, long j2, float[] fArr, long j3) {
        long j4 = gy8Var.f11951g;
        if (j3 - j4 > 0 || j4 == Long.MIN_VALUE) {
            gy8Var.f11951g = j3;
            gy8Var.m4330a(gy8Var.f11949e, gy8Var.f11950f, j, j2, fArr);
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m4730b(long j, long j2, float[] fArr, int i, int i2) {
        boolean z;
        if (p04.m8246b(j2, this.f13502d)) {
            z = false;
        } else {
            this.f13502d = j2;
            z = true;
        }
        if (!p04.m8246b(j, this.f13503e)) {
            this.f13503e = j;
            z = true;
        }
        if (fArr != null) {
            this.f13505g = fArr;
            z = true;
        }
        long j3 = (((long) i) << 32) | (((long) i2) & 4294967295L);
        if (j3 == this.f13504f) {
            return z;
        }
        this.f13504f = j3;
        return true;
    }
}
