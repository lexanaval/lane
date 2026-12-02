package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cb3 {

    /* JADX INFO: renamed from: a */
    public long f4028a;

    /* JADX INFO: renamed from: a */
    public final void m1657a(long j) {
        if (j > 0) {
            long j2 = this.f4028a;
            if (j2 == 2500000000L) {
                return;
            }
            long j3 = 2500000000L - j2;
            if (j > j3) {
                j = j3;
            }
            this.f4028a = j2 + j;
        }
    }
}
