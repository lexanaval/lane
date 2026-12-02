package p000;

/* JADX INFO: renamed from: su */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0700su {

    /* JADX INFO: renamed from: a */
    public final long f32867a;

    /* JADX INFO: renamed from: b */
    public final C0663ru f32868b;

    /* JADX INFO: renamed from: c */
    public final C0811vu f32869c;

    /* JADX INFO: renamed from: d */
    public final boolean f32870d;

    /* JADX INFO: renamed from: e */
    public final Long f32871e;

    /* JADX INFO: renamed from: f */
    public final Long f32872f;

    public C0700su(long j, C0663ru c0663ru, C0811vu c0811vu, Long l, Long l2, int i) {
        c0663ru = (i & 2) != 0 ? null : c0663ru;
        c0811vu = (i & 4) != 0 ? null : c0811vu;
        boolean z = (i & 8) == 0;
        l = (i & 16) != 0 ? null : l;
        l2 = (i & 32) != 0 ? null : l2;
        this.f32867a = j;
        this.f32868b = c0663ru;
        this.f32869c = c0811vu;
        this.f32870d = z;
        this.f32871e = l;
        this.f32872f = l2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0700su)) {
            return false;
        }
        C0700su c0700su = (C0700su) obj;
        return this.f32867a == c0700su.f32867a && z14.m12812k(this.f32868b, c0700su.f32868b) && z14.m12812k(this.f32869c, c0700su.f32869c) && this.f32870d == c0700su.f32870d && z14.m12812k(this.f32871e, c0700su.f32871e) && z14.m12812k(this.f32872f, c0700su.f32872f);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.f32867a) * 31;
        C0663ru c0663ru = this.f32868b;
        int iHashCode2 = (iHashCode + (c0663ru == null ? 0 : c0663ru.hashCode())) * 31;
        C0811vu c0811vu = this.f32869c;
        int iM11683b = wv8.m11683b((iHashCode2 + (c0811vu == null ? 0 : c0811vu.hashCode())) * 31, 31, this.f32870d);
        Long l = this.f32871e;
        int iHashCode3 = (iM11683b + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.f32872f;
        return iHashCode3 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        return "Decision(generation=" + this.f32867a + ", endpoint=" + this.f32868b + ", pending=" + this.f32869c + ", wait=" + this.f32870d + ", retryAt=" + this.f32871e + ", revision=" + this.f32872f + ")";
    }
}
