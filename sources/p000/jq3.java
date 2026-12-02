package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jq3 {

    /* JADX INFO: renamed from: a */
    public final long f16680a;

    /* JADX INFO: renamed from: b */
    public final long f16681b;

    /* JADX INFO: renamed from: c */
    public final long f16682c;

    /* JADX INFO: renamed from: d */
    public final long f16683d;

    public jq3(long j, long j2, long j3, long j4) {
        this.f16680a = j;
        this.f16681b = j2;
        this.f16682c = j3;
        this.f16683d = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof jq3)) {
            return false;
        }
        jq3 jq3Var = (jq3) obj;
        long j = jq3Var.f16680a;
        int i = bc1.f2456j;
        return ua9.m10669a(this.f16680a, j) && ua9.m10669a(this.f16681b, jq3Var.f16681b) && ua9.m10669a(this.f16682c, jq3Var.f16682c) && ua9.m10669a(this.f16683d, jq3Var.f16683d);
    }

    public final int hashCode() {
        int i = bc1.f2456j;
        return Long.hashCode(this.f16683d) + tc5.m10161d(tc5.m10161d(Long.hashCode(this.f16680a) * 31, 31, this.f16681b), 31, this.f16682c);
    }
}
