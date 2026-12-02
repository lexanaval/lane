package p000;

/* JADX INFO: renamed from: v4 */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0785v4 {

    /* JADX INFO: renamed from: a */
    public final String f36515a;

    /* JADX INFO: renamed from: b */
    public final Long f36516b;

    /* JADX INFO: renamed from: c */
    public final long f36517c;

    public C0785v4(String str, Long l, long j) {
        this.f36515a = str;
        this.f36516b = l;
        this.f36517c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0785v4)) {
            return false;
        }
        C0785v4 c0785v4 = (C0785v4) obj;
        return this.f36515a.equals(c0785v4.f36515a) && z14.m12812k(this.f36516b, c0785v4.f36516b) && this.f36517c == c0785v4.f36517c;
    }

    public final int hashCode() {
        int iHashCode = this.f36515a.hashCode() * 31;
        Long l = this.f36516b;
        return Long.hashCode(this.f36517c) + ((iHashCode + (l == null ? 0 : l.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ActivityAdmissionIdentity(ownerKey=");
        sb.append(this.f36515a);
        sb.append(", sessionRevision=");
        sb.append(this.f36516b);
        sb.append(", authorizationRevision=");
        return ml1.m7223k(this.f36517c, ")", sb);
    }
}
