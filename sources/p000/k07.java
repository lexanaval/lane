package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class k07 {

    /* JADX INFO: renamed from: a */
    public final xp2 f17114a;

    /* JADX INFO: renamed from: b */
    public final C0785v4 f17115b;

    /* JADX INFO: renamed from: c */
    public final long f17116c;

    static {
        wp2 wp2Var = xp2.Companion;
    }

    public k07(xp2 xp2Var, C0785v4 c0785v4, long j) {
        this.f17114a = xp2Var;
        this.f17115b = c0785v4;
        this.f17116c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k07)) {
            return false;
        }
        k07 k07Var = (k07) obj;
        return this.f17114a.equals(k07Var.f17114a) && this.f17115b.equals(k07Var.f17115b) && this.f17116c == k07Var.f17116c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f17116c) + ((this.f17115b.hashCode() + (this.f17114a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PreparedHistoryOpen(event=");
        sb.append(this.f17114a);
        sb.append(", identity=");
        sb.append(this.f17115b);
        sb.append(", sessionRevision=");
        return ml1.m7223k(this.f17116c, ")", sb);
    }
}
