package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class xe9 {
    public static final we9 Companion = new we9();

    /* JADX INFO: renamed from: a */
    public final String f40216a;

    /* JADX INFO: renamed from: b */
    public final l37 f40217b;

    /* JADX INFO: renamed from: c */
    public final l37 f40218c;

    /* JADX INFO: renamed from: d */
    public final l37 f40219d;

    public /* synthetic */ xe9(int i, String str, l37 l37Var, l37 l37Var2, l37 l37Var3) {
        if (15 != (i & 15)) {
            s85.m9651F(i, 15, ve9.f36987a.mo24e());
            throw null;
        }
        this.f40216a = str;
        this.f40217b = l37Var;
        this.f40218c = l37Var2;
        this.f40219d = l37Var3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xe9)) {
            return false;
        }
        xe9 xe9Var = (xe9) obj;
        return z14.m12812k(this.f40216a, xe9Var.f40216a) && z14.m12812k(this.f40217b, xe9Var.f40217b) && z14.m12812k(this.f40218c, xe9Var.f40218c) && z14.m12812k(this.f40219d, xe9Var.f40219d);
    }

    public final int hashCode() {
        return this.f40219d.hashCode() + ((this.f40218c.hashCode() + ((this.f40217b.hashCode() + (this.f40216a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "UserPricing(countryCode=" + this.f40216a + ", monthly=" + this.f40217b + ", lifetime=" + this.f40218c + ", yearly=" + this.f40219d + ")";
    }
}
