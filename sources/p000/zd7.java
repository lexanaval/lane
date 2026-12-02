package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zd7 implements qu6 {

    /* JADX INFO: renamed from: i */
    public final int f43201i;

    public zd7(int i) {
        this.f43201i = i;
    }

    @Override // p000.qu6
    /* JADX INFO: renamed from: k */
    public final long mo2344k(t04 t04Var, long j, ce4 ce4Var, long j2) {
        t04Var.getClass();
        ce4Var.getClass();
        return (((long) ((((int) (j >> 32)) - ((int) (j2 >> 32))) / 2)) << 32) | (((long) this.f43201i) & 4294967295L);
    }
}
