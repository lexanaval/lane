package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class za6 {

    /* JADX INFO: renamed from: a */
    public final n56 f43090a;

    /* JADX INFO: renamed from: b */
    public final long f43091b;

    /* JADX INFO: renamed from: c */
    public final long f43092c;

    public za6(n56 n56Var, long j, long j2) {
        this.f43090a = n56Var;
        this.f43091b = j;
        if (!n56Var.f23294l && j2 > 3600) {
            j2 = 3600;
        }
        this.f43092c = j2;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m12908a(long j) {
        long j2 = this.f43091b;
        return j >= j2 && (j - j2) / 1000 < this.f43092c - 30;
    }
}
