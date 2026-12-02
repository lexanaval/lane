package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class s97 implements w97 {

    /* JADX INFO: renamed from: a */
    public final String f31817a;

    /* JADX INFO: renamed from: b */
    public final String f31818b;

    /* JADX INFO: renamed from: c */
    public final String f31819c;

    /* JADX INFO: renamed from: d */
    public final String f31820d;

    /* JADX INFO: renamed from: e */
    public final long f31821e;

    public s97(long j, String str, String str2, String str3, String str4) {
        str2.getClass();
        str3.getClass();
        this.f31817a = str;
        this.f31818b = str2;
        this.f31819c = str3;
        this.f31820d = str4;
        this.f31821e = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s97)) {
            return false;
        }
        s97 s97Var = (s97) obj;
        return z14.m12812k(this.f31817a, s97Var.f31817a) && z14.m12812k(this.f31818b, s97Var.f31818b) && z14.m12812k(this.f31819c, s97Var.f31819c) && z14.m12812k(this.f31820d, s97Var.f31820d) && this.f31821e == s97Var.f31821e;
    }

    public final int hashCode() {
        String str = this.f31817a;
        int iM11684c = wv8.m11684c(wv8.m11684c((str == null ? 0 : str.hashCode()) * 31, this.f31818b, 31), this.f31819c, 31);
        String str2 = this.f31820d;
        return Long.hashCode(this.f31821e) + ((iM11684c + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("Ready(avatarUrl=", this.f31817a, ", displayedName=", this.f31818b, ", userName=");
        ml1.m7235w(sbM7228p, this.f31819c, ", headerUrl=", this.f31820d, ", premiumExpiresIn=");
        return ml1.m7223k(this.f31821e, ")", sbM7228p);
    }
}
