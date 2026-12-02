package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hf9 {

    /* JADX INFO: renamed from: a */
    public final df9 f12731a;

    /* JADX INFO: renamed from: b */
    public final String f12732b;

    /* JADX INFO: renamed from: c */
    public final long f12733c;

    public hf9(df9 df9Var, String str, long j) {
        df9Var.getClass();
        this.f12731a = df9Var;
        this.f12732b = str;
        this.f12733c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hf9)) {
            return false;
        }
        hf9 hf9Var = (hf9) obj;
        return z14.m12812k(this.f12731a, hf9Var.f12731a) && z14.m12812k(this.f12732b, hf9Var.f12732b) && this.f12733c == hf9Var.f12733c;
    }

    public final int hashCode() {
        int iHashCode = this.f12731a.hashCode() * 31;
        String str = this.f12732b;
        return Long.hashCode(this.f12733c) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProfileCacheEntry(profile=");
        sb.append(this.f12731a);
        sb.append(", etag=");
        sb.append(this.f12732b);
        sb.append(", fetchedAtSeconds=");
        return ml1.m7223k(this.f12733c, ")", sb);
    }
}
