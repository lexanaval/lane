package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rs0 {

    /* JADX INFO: renamed from: a */
    public final fj0 f31067a;

    /* JADX INFO: renamed from: b */
    public final String f31068b;

    /* JADX INFO: renamed from: c */
    public final long f31069c;

    public rs0(fj0 fj0Var, String str, long j) {
        fj0Var.getClass();
        this.f31067a = fj0Var;
        this.f31068b = str;
        this.f31069c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rs0)) {
            return false;
        }
        rs0 rs0Var = (rs0) obj;
        return z14.m12812k(this.f31067a, rs0Var.f31067a) && z14.m12812k(this.f31068b, rs0Var.f31068b) && this.f31069c == rs0Var.f31069c;
    }

    public final int hashCode() {
        int iHashCode = this.f31067a.hashCode() * 31;
        String str = this.f31068b;
        return Long.hashCode(this.f31069c) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ManifestEntry(manifest=");
        sb.append(this.f31067a);
        sb.append(", etag=");
        sb.append(this.f31068b);
        sb.append(", receivedAtMs=");
        return ml1.m7223k(this.f31069c, ")", sb);
    }
}
