package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class u40 {

    /* JADX INFO: renamed from: a */
    public final fb4 f35070a;

    /* JADX INFO: renamed from: b */
    public final String f35071b;

    /* JADX INFO: renamed from: c */
    public final long f35072c;

    public u40(fb4 fb4Var, String str, long j) {
        fb4Var.getClass();
        this.f35070a = fb4Var;
        this.f35071b = str;
        this.f35072c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u40)) {
            return false;
        }
        u40 u40Var = (u40) obj;
        return z14.m12812k(this.f35070a, u40Var.f35070a) && z14.m12812k(this.f35071b, u40Var.f35071b) && this.f35072c == u40Var.f35072c;
    }

    public final int hashCode() {
        int iHashCode = this.f35070a.hashCode() * 31;
        String str = this.f35071b;
        return Long.hashCode(this.f35072c) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CacheEntry(artist=");
        sb.append(this.f35070a);
        sb.append(", etag=");
        sb.append(this.f35071b);
        sb.append(", fetchedAtSeconds=");
        return ml1.m7223k(this.f35072c, ")", sb);
    }
}
