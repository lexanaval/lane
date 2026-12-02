package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class cj0 {
    public static final bj0 Companion = new bj0();

    /* JADX INFO: renamed from: a */
    public final String f4378a;

    /* JADX INFO: renamed from: b */
    public final String f4379b;

    /* JADX INFO: renamed from: c */
    public final long f4380c;

    /* JADX INFO: renamed from: d */
    public final String f4381d;

    /* JADX INFO: renamed from: e */
    public final String f4382e;

    /* JADX INFO: renamed from: f */
    public final Integer f4383f;

    /* JADX INFO: renamed from: g */
    public final Integer f4384g;

    public /* synthetic */ cj0(int i, String str, String str2, long j, String str3, String str4, Integer num, Integer num2) {
        if (31 != (i & 31)) {
            s85.m9651F(i, 31, aj0.f877a.mo24e());
            throw null;
        }
        this.f4378a = str;
        this.f4379b = str2;
        this.f4380c = j;
        this.f4381d = str3;
        this.f4382e = str4;
        if ((i & 32) == 0) {
            this.f4383f = null;
        } else {
            this.f4383f = num;
        }
        if ((i & 64) == 0) {
            this.f4384g = null;
        } else {
            this.f4384g = num2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cj0)) {
            return false;
        }
        cj0 cj0Var = (cj0) obj;
        return z14.m12812k(this.f4378a, cj0Var.f4378a) && z14.m12812k(this.f4379b, cj0Var.f4379b) && this.f4380c == cj0Var.f4380c && z14.m12812k(this.f4381d, cj0Var.f4381d) && z14.m12812k(this.f4382e, cj0Var.f4382e) && z14.m12812k(this.f4383f, cj0Var.f4383f) && z14.m12812k(this.f4384g, cj0Var.f4384g);
    }

    public final int hashCode() {
        int iM11684c = wv8.m11684c(wv8.m11684c(tc5.m10161d(wv8.m11684c(this.f4378a.hashCode() * 31, this.f4379b, 31), 31, this.f4380c), this.f4381d, 31), this.f4382e, 31);
        Integer num = this.f4383f;
        int iHashCode = (iM11684c + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f4384g;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM7228p = ml1.m7228p("BadgeAssetFile(format=", this.f4378a, ", mimeType=", this.f4379b, ", bytes=");
        tc5.m10181x(sbM7228p, this.f4380c, ", sha256=", this.f4381d);
        sbM7228p.append(", url=");
        sbM7228p.append(this.f4382e);
        sbM7228p.append(", width=");
        sbM7228p.append(this.f4383f);
        sbM7228p.append(", height=");
        sbM7228p.append(this.f4384g);
        sbM7228p.append(")");
        return sbM7228p.toString();
    }
}
