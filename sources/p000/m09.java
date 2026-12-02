package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class m09 implements qu6 {

    /* JADX INFO: renamed from: i */
    public final int f20650i;

    /* JADX INFO: renamed from: j */
    public final long f20651j;

    public m09(int i, long j) {
        this.f20650i = i;
        this.f20651j = j;
    }

    @Override // p000.qu6
    /* JADX INFO: renamed from: k */
    public final long mo2344k(t04 t04Var, long j, ce4 ce4Var, long j2) {
        int i = (int) (j2 >> 32);
        int iM9992d = ((t04Var.m9992d() - i) / 2) + t04Var.f33180a;
        long j3 = this.f20651j;
        if (iM9992d < 0) {
            int i2 = t04Var.f33180a;
            int i3 = (i + i2) - ((int) (j3 >> 32));
            iM9992d = i2 - (i3 >= 0 ? i3 : 0);
        } else if (iM9992d + i > ((int) (j3 >> 32)) && (iM9992d = t04Var.f33182c - i) < 0) {
            iM9992d = 0;
        }
        int i4 = t04Var.f33181b - ((int) (j2 & 4294967295L));
        int i5 = this.f20650i;
        int i6 = i4 - i5;
        if (i6 < 0) {
            i6 = t04Var.f33183d + i5;
        }
        return (((long) iM9992d) << 32) | (((long) i6) & 4294967295L);
    }
}
