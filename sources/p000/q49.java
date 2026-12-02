package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class q49 {

    /* JADX INFO: renamed from: a */
    public final String f28344a;

    /* JADX INFO: renamed from: b */
    public final String f28345b;

    /* JADX INFO: renamed from: c */
    public final String f28346c;

    /* JADX INFO: renamed from: d */
    public final String f28347d;

    public q49(String str, String str2, String str3, String str4) {
        tc5.m10180w(str, str2, str3);
        this.f28344a = str;
        this.f28345b = str2;
        this.f28346c = str3;
        this.f28347d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q49)) {
            return false;
        }
        q49 q49Var = (q49) obj;
        return z14.m12812k(this.f28344a, q49Var.f28344a) && z14.m12812k(this.f28345b, q49Var.f28345b) && z14.m12812k(this.f28346c, q49Var.f28346c) && this.f28347d.equals(q49Var.f28347d);
    }

    public final int hashCode() {
        return this.f28347d.hashCode() + wv8.m11684c(wv8.m11684c(this.f28344a.hashCode() * 31, this.f28345b, 31), this.f28346c, 31);
    }

    public final String toString() {
        return ml1.m7225m(ml1.m7228p("TrackMetadataEntity(userId=", this.f28344a, ", platform=", this.f28345b, ", songId="), this.f28346c, ", payload=", this.f28347d, ")");
    }
}
