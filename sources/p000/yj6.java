package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yj6 implements ak6 {

    /* JADX INFO: renamed from: a */
    public final String f41969a;

    /* JADX INFO: renamed from: b */
    public final String f41970b;

    /* JADX INFO: renamed from: c */
    public final long f41971c;

    public yj6(long j, String str, String str2) {
        str.getClass();
        this.f41969a = str;
        this.f41970b = str2;
        this.f41971c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yj6)) {
            return false;
        }
        yj6 yj6Var = (yj6) obj;
        return z14.m12812k(this.f41969a, yj6Var.f41969a) && this.f41970b.equals(yj6Var.f41970b) && this.f41971c == yj6Var.f41971c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f41971c) + wv8.m11684c(this.f41969a.hashCode() * 31, this.f41970b, 31);
    }

    public final String toString() {
        return ml1.m7223k(this.f41971c, ")", ml1.m7228p("Deleted(playlistId=", this.f41969a, ", ownerKey=", this.f41970b, ", ownerRevision="));
    }
}
