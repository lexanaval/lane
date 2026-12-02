package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class g17 implements qu6 {

    /* JADX INFO: renamed from: i */
    public final int f10350i;

    /* JADX INFO: renamed from: j */
    public final int f10351j;

    /* JADX INFO: renamed from: k */
    public final int f10352k;

    /* JADX INFO: renamed from: l */
    public final qk4 f10353l;

    public g17(int i, int i2, int i3, qk4 qk4Var) {
        this.f10350i = i;
        this.f10351j = i2;
        this.f10352k = i3;
        this.f10353l = qk4Var;
    }

    @Override // p000.qu6
    /* JADX INFO: renamed from: k */
    public final long mo2344k(t04 t04Var, long j, ce4 ce4Var, long j2) {
        t04Var.getClass();
        ce4Var.getClass();
        int iM9989a = (int) (t04Var.m9989a() >> 32);
        int i = (int) (j2 >> 32);
        int i2 = this.f10350i;
        int i3 = (((int) (j >> 32)) - i) - i2;
        if (i3 < i2) {
            i3 = i2;
        }
        int iM7752k = nv4.m7752k((iM9989a - i) + this.f10352k, i2, i3);
        int i4 = (t04Var.f33181b - ((int) (j2 & 4294967295L))) - this.f10351j;
        if (i4 >= i2) {
            i2 = i4;
        }
        this.f10353l.f28925j.m4728i(iM9989a - iM7752k);
        return (((long) iM7752k) << 32) | (((long) i2) & 4294967295L);
    }
}
