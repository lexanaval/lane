package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ua5 {

    /* JADX INFO: renamed from: a */
    public final String f35340a;

    /* JADX INFO: renamed from: b */
    public final String f35341b;

    /* JADX INFO: renamed from: c */
    public final String f35342c;

    /* JADX INFO: renamed from: d */
    public final boolean f35343d;

    /* JADX INFO: renamed from: e */
    public final boolean f35344e;

    /* JADX INFO: renamed from: f */
    public final String f35345f;

    public ua5(String str, String str2, String str3, boolean z, boolean z2, String str4) {
        str.getClass();
        str2.getClass();
        this.f35340a = str;
        this.f35341b = str2;
        this.f35342c = str3;
        this.f35343d = z;
        this.f35344e = z2;
        this.f35345f = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ua5)) {
            return false;
        }
        ua5 ua5Var = (ua5) obj;
        return z14.m12812k(this.f35340a, ua5Var.f35340a) && z14.m12812k(this.f35341b, ua5Var.f35341b) && z14.m12812k(this.f35342c, ua5Var.f35342c) && this.f35343d == ua5Var.f35343d && this.f35344e == ua5Var.f35344e && z14.m12812k(this.f35345f, ua5Var.f35345f);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(this.f35340a.hashCode() * 31, this.f35341b, 31);
        String str = this.f35342c;
        int iM11683b = wv8.m11683b(wv8.m11683b((iM11684c + (str == null ? 0 : str.hashCode())) * 31, 961, this.f35343d), 31, this.f35344e);
        String str2 = this.f35345f;
        return iM11683b + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("MiniPlayerUiState(title=", this.f35340a, ", artist=", this.f35341b, ", artworkUrl=");
        tc5.m10183z(sbM7228p, this.f35342c, ", isPlaying=", this.f35343d, ", progress=0.0, isLoading=");
        sbM7228p.append(this.f35344e);
        sbM7228p.append(", errorMessage=");
        sbM7228p.append(this.f35345f);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
