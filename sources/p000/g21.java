package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class g21 {

    /* JADX INFO: renamed from: a */
    public final long f10371a;

    /* JADX INFO: renamed from: b */
    public final long f10372b;

    /* JADX INFO: renamed from: c */
    public final long f10373c;

    /* JADX INFO: renamed from: d */
    public final long f10374d;

    public g21(long j, long j2, long j3, long j4) {
        this.f10371a = j;
        this.f10372b = j2;
        this.f10373c = j3;
        this.f10374d = j4;
    }

    /* JADX INFO: renamed from: a */
    public final g21 m3911a(long j, long j2, long j3, long j4) {
        return new g21(j != 16 ? j : this.f10371a, j2 != 16 ? j2 : this.f10372b, j3 != 16 ? j3 : this.f10373c, j4 != 16 ? j4 : this.f10374d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof g21)) {
            return false;
        }
        g21 g21Var = (g21) obj;
        long j = g21Var.f10371a;
        int i = bc1.f2456j;
        return ua9.m10669a(this.f10371a, j) && ua9.m10669a(this.f10372b, g21Var.f10372b) && ua9.m10669a(this.f10373c, g21Var.f10373c) && ua9.m10669a(this.f10374d, g21Var.f10374d);
    }

    public final int hashCode() {
        int i = bc1.f2456j;
        return Long.hashCode(this.f10374d) + tc5.m10161d(tc5.m10161d(Long.hashCode(this.f10371a) * 31, 31, this.f10372b), 31, this.f10373c);
    }
}
