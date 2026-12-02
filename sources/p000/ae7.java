package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ae7 {

    /* JADX INFO: renamed from: a */
    public final long f647a;

    /* JADX INFO: renamed from: b */
    public final long f648b;

    /* JADX INFO: renamed from: c */
    public final long f649c;

    /* JADX INFO: renamed from: d */
    public final long f650d;

    public ae7(long j, long j2, long j3, long j4) {
        this.f647a = j;
        this.f648b = j2;
        this.f649c = j3;
        this.f650d = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ae7)) {
            return false;
        }
        ae7 ae7Var = (ae7) obj;
        long j = ae7Var.f647a;
        int i = bc1.f2456j;
        return ua9.m10669a(this.f647a, j) && ua9.m10669a(this.f648b, ae7Var.f648b) && ua9.m10669a(this.f649c, ae7Var.f649c) && ua9.m10669a(this.f650d, ae7Var.f650d);
    }

    public final int hashCode() {
        int i = bc1.f2456j;
        return Long.hashCode(this.f650d) + tc5.m10161d(tc5.m10161d(Long.hashCode(this.f647a) * 31, 31, this.f648b), 31, this.f649c);
    }
}
