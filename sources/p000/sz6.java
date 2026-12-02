package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class sz6 {

    /* JADX INFO: renamed from: a */
    public final long f33125a;

    /* JADX INFO: renamed from: b */
    public final t07 f33126b;

    /* JADX INFO: renamed from: c */
    public final long f33127c;

    /* JADX INFO: renamed from: d */
    public final String f33128d;

    /* JADX INFO: renamed from: e */
    public final long f33129e;

    public sz6(long j, t07 t07Var, long j2, String str, long j3) {
        str.getClass();
        this.f33125a = j;
        this.f33126b = t07Var;
        this.f33127c = j2;
        this.f33128d = str;
        this.f33129e = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sz6)) {
            return false;
        }
        sz6 sz6Var = (sz6) obj;
        return this.f33125a == sz6Var.f33125a && this.f33126b.equals(sz6Var.f33126b) && this.f33127c == sz6Var.f33127c && z14.m12812k(this.f33128d, sz6Var.f33128d) && this.f33129e == sz6Var.f33129e;
    }

    public final int hashCode() {
        return Long.hashCode(this.f33129e) + wv8.m11684c(tc5.m10161d((this.f33126b.hashCode() + (Long.hashCode(this.f33125a) * 31)) * 31, 31, this.f33127c), this.f33128d, 31);
    }

    public final String toString() {
        return ml1.m7223k(this.f33127c, ")", tc5.m10176s(this.f33125a, "PremiumPlansBrowserHandoff(id=", ", generation="));
    }
}
