package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ar3 {

    /* JADX INFO: renamed from: a */
    public final qo1 f1523a;

    /* JADX INFO: renamed from: b */
    public final qo1 f1524b;

    /* JADX INFO: renamed from: c */
    public final qo1 f1525c;

    /* JADX INFO: renamed from: d */
    public final w41 f1526d;

    /* JADX INFO: renamed from: e */
    public final w41 f1527e;

    /* JADX INFO: renamed from: f */
    public final w41 f1528f;

    /* JADX INFO: renamed from: g */
    public final qb8 f1529g;

    /* JADX INFO: renamed from: h */
    public final dx7 f1530h;

    /* JADX INFO: renamed from: i */
    public final tu6 f1531i;

    public ar3(qo1 qo1Var, qo1 qo1Var2, qo1 qo1Var3, w41 w41Var, w41 w41Var2, w41 w41Var3, qb8 qb8Var, dx7 dx7Var, tu6 tu6Var) {
        this.f1523a = qo1Var;
        this.f1524b = qo1Var2;
        this.f1525c = qo1Var3;
        this.f1526d = w41Var;
        this.f1527e = w41Var2;
        this.f1528f = w41Var3;
        this.f1529g = qb8Var;
        this.f1530h = dx7Var;
        this.f1531i = tu6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ar3)) {
            return false;
        }
        ar3 ar3Var = (ar3) obj;
        return z14.m12812k(this.f1523a, ar3Var.f1523a) && z14.m12812k(this.f1524b, ar3Var.f1524b) && z14.m12812k(this.f1525c, ar3Var.f1525c) && this.f1526d == ar3Var.f1526d && this.f1527e == ar3Var.f1527e && this.f1528f == ar3Var.f1528f && z14.m12812k(this.f1529g, ar3Var.f1529g) && this.f1530h == ar3Var.f1530h && this.f1531i == ar3Var.f1531i;
    }

    public final int hashCode() {
        qo1 qo1Var = this.f1523a;
        int iHashCode = (qo1Var == null ? 0 : qo1Var.hashCode()) * 31;
        qo1 qo1Var2 = this.f1524b;
        int iHashCode2 = (iHashCode + (qo1Var2 == null ? 0 : qo1Var2.hashCode())) * 31;
        qo1 qo1Var3 = this.f1525c;
        int iHashCode3 = (iHashCode2 + (qo1Var3 == null ? 0 : qo1Var3.hashCode())) * 31;
        w41 w41Var = this.f1526d;
        int iHashCode4 = (iHashCode3 + (w41Var == null ? 0 : w41Var.hashCode())) * 31;
        w41 w41Var2 = this.f1527e;
        int iHashCode5 = (iHashCode4 + (w41Var2 == null ? 0 : w41Var2.hashCode())) * 31;
        w41 w41Var3 = this.f1528f;
        int iHashCode6 = (iHashCode5 + (w41Var3 == null ? 0 : w41Var3.hashCode())) * 31;
        C0767un c0767un = C0767un.f35905t;
        int iHashCode7 = (c0767un.hashCode() + ((c0767un.hashCode() + ((c0767un.hashCode() + iHashCode6) * 31)) * 31)) * 31;
        qb8 qb8Var = this.f1529g;
        int iHashCode8 = (iHashCode7 + (qb8Var == null ? 0 : qb8Var.hashCode())) * 31;
        dx7 dx7Var = this.f1530h;
        int iHashCode9 = (iHashCode8 + (dx7Var == null ? 0 : dx7Var.hashCode())) * 31;
        tu6 tu6Var = this.f1531i;
        return iHashCode9 + (tu6Var != null ? tu6Var.hashCode() : 0);
    }

    public final String toString() {
        C0767un c0767un = C0767un.f35905t;
        return "Defined(fileSystem=null, interceptorCoroutineContext=" + this.f1523a + ", fetcherCoroutineContext=" + this.f1524b + ", decoderCoroutineContext=" + this.f1525c + ", memoryCachePolicy=" + this.f1526d + ", diskCachePolicy=" + this.f1527e + ", networkCachePolicy=" + this.f1528f + ", placeholderFactory=" + c0767un + ", errorFactory=" + c0767un + ", fallbackFactory=" + c0767un + ", sizeResolver=" + this.f1529g + ", scale=" + this.f1530h + ", precision=" + this.f1531i + ")";
    }
}
