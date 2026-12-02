package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class d04 implements e04 {

    /* JADX INFO: renamed from: i */
    public final int f5320i;

    /* JADX INFO: renamed from: j */
    public final long f5321j;

    public d04(long j, int i) {
        this.f5321j = j;
        this.f5320i = i;
    }

    @Override // p000.e04
    public final a04 toInstant() {
        a04 a04Var = a04.f11k;
        long j = a04.f11k.f13i;
        long j2 = this.f5321j;
        if (j2 >= j && j2 <= a04.f12l.f13i) {
            return C0958zt.m13113s(j2, this.f5320i);
        }
        throw new jy1("The parsed date is outside the range representable by Instant (Unix epoch second " + j2 + ')');
    }

    public d04(int i, long j) {
        this.f5320i = i;
        this.f5321j = j;
    }
}
