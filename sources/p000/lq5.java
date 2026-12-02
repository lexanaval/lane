package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class lq5 {

    /* JADX INFO: renamed from: a */
    public final String f20236a;

    /* JADX INFO: renamed from: b */
    public final String f20237b;

    /* JADX INFO: renamed from: c */
    public final String f20238c;

    /* JADX INFO: renamed from: d */
    public final String f20239d;

    public lq5(String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.f20236a = str;
        this.f20237b = str2;
        this.f20238c = str3;
        this.f20239d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lq5)) {
            return false;
        }
        lq5 lq5Var = (lq5) obj;
        return z14.m12812k(this.f20236a, lq5Var.f20236a) && z14.m12812k(this.f20237b, lq5Var.f20237b) && z14.m12812k(this.f20238c, lq5Var.f20238c) && z14.m12812k(this.f20239d, lq5Var.f20239d);
    }

    public final int hashCode() {
        return this.f20239d.hashCode() + wv8.m11684c(wv8.m11684c(this.f20236a.hashCode() * 31, this.f20237b, 31), this.f20238c, 31);
    }

    public final String toString() {
        return ml1.m7225m(ml1.m7228p("OfflineTrackMetadataEntity(owner=", this.f20236a, ", platform=", this.f20237b, ", songId="), this.f20238c, ", payload=", this.f20239d, ")");
    }
}
