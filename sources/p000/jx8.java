package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jx8 {

    /* JADX INFO: renamed from: a */
    public final String f16988a;

    /* JADX INFO: renamed from: b */
    public String f16989b;

    /* JADX INFO: renamed from: c */
    public boolean f16990c = false;

    /* JADX INFO: renamed from: d */
    public wx5 f16991d = null;

    public jx8(String str, String str2) {
        this.f16988a = str;
        this.f16989b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jx8)) {
            return false;
        }
        jx8 jx8Var = (jx8) obj;
        return z14.m12812k(this.f16988a, jx8Var.f16988a) && z14.m12812k(this.f16989b, jx8Var.f16989b) && this.f16990c == jx8Var.f16990c && z14.m12812k(this.f16991d, jx8Var.f16991d);
    }

    public final int hashCode() {
        int iM11683b = wv8.m11683b(wv8.m11684c(this.f16988a.hashCode() * 31, this.f16989b, 31), 31, this.f16990c);
        wx5 wx5Var = this.f16991d;
        return iM11683b + (wx5Var == null ? 0 : wx5Var.hashCode());
    }

    public final String toString() {
        return "TextSubstitution(layoutCache=" + this.f16991d + ", isShowingSubstitution=" + this.f16990c + ")";
    }
}
