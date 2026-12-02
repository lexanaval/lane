package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class yt4 implements cu4 {

    /* JADX INFO: renamed from: a */
    public final String f42330a;

    /* JADX INFO: renamed from: b */
    public final String f42331b;

    /* JADX INFO: renamed from: c */
    public final String f42332c;

    /* JADX INFO: renamed from: d */
    public final String f42333d;

    public yt4(String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.f42330a = str;
        this.f42331b = str2;
        this.f42332c = str3;
        this.f42333d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yt4)) {
            return false;
        }
        yt4 yt4Var = (yt4) obj;
        return z14.m12812k(this.f42330a, yt4Var.f42330a) && z14.m12812k(this.f42331b, yt4Var.f42331b) && z14.m12812k(this.f42332c, yt4Var.f42332c) && z14.m12812k(this.f42333d, yt4Var.f42333d);
    }

    public final int hashCode() {
        return this.f42333d.hashCode() + wv8.m11684c(wv8.m11684c(this.f42330a.hashCode() * 31, this.f42331b, 31), this.f42332c, 31);
    }

    public final String toString() {
        return ml1.m7225m(ml1.m7228p("GoToOnboarding(token=", this.f42330a, ", name=", this.f42331b, ", username="), this.f42332c, ", avatarUrl=", this.f42333d, ")");
    }
}
