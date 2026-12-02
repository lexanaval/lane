package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hm6 {

    /* JADX INFO: renamed from: a */
    public final j39 f13012a;

    /* JADX INFO: renamed from: b */
    public final String f13013b;

    /* JADX INFO: renamed from: c */
    public final String f13014c;

    /* JADX INFO: renamed from: d */
    public final String f13015d;

    static {
        i39 i39Var = j39.Companion;
    }

    public hm6(j39 j39Var, String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        this.f13012a = j39Var;
        this.f13013b = str;
        this.f13014c = str2;
        this.f13015d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hm6)) {
            return false;
        }
        hm6 hm6Var = (hm6) obj;
        return this.f13012a.equals(hm6Var.f13012a) && z14.m12812k(this.f13013b, hm6Var.f13013b) && z14.m12812k(this.f13014c, hm6Var.f13014c) && z14.m12812k(this.f13015d, hm6Var.f13015d);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(wv8.m11684c(this.f13012a.hashCode() * 31, this.f13013b, 31), this.f13014c, 31);
        String str = this.f13015d;
        return iM11684c + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaylistRecommendationPlayback(track=");
        sb.append(this.f13012a);
        sb.append(", refId=");
        sb.append(this.f13013b);
        sb.append(", waveId=");
        return ml1.m7225m(sb, this.f13014c, ", trackingToken=", this.f13015d, ")");
    }
}
