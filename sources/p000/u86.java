package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class u86 {

    /* JADX INFO: renamed from: a */
    public final Long f35279a;

    /* JADX INFO: renamed from: b */
    public final long f35280b;

    /* JADX INFO: renamed from: c */
    public final long f35281c;

    public /* synthetic */ u86(Long l, long j, int i) {
        this((i & 1) != 0 ? null : l, (i & 2) != 0 ? 0L : j, 0L);
    }

    /* JADX INFO: renamed from: a */
    public static u86 m10659a(u86 u86Var, long j) {
        Long l = u86Var.f35279a;
        long j2 = u86Var.f35280b;
        u86Var.getClass();
        return new u86(l, j2, j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u86)) {
            return false;
        }
        u86 u86Var = (u86) obj;
        return z14.m12812k(this.f35279a, u86Var.f35279a) && this.f35280b == u86Var.f35280b && this.f35281c == u86Var.f35281c;
    }

    public final int hashCode() {
        Long l = this.f35279a;
        return Long.hashCode(this.f35281c) + tc5.m10161d((l == null ? 0 : l.hashCode()) * 31, 31, this.f35280b);
    }

    public final String toString() {
        return "PlaybackExcerpt(startMs=" + this.f35279a + ", requiredPlaybackMs=" + this.f35280b + ", elapsedMs=" + this.f35281c + ")";
    }

    public u86(Long l, long j, long j2) {
        this.f35279a = l;
        this.f35280b = j;
        this.f35281c = j2;
    }
}
