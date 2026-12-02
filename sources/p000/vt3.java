package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vt3 implements wt3 {

    /* JADX INFO: renamed from: a */
    public final t07 f37549a;

    /* JADX INFO: renamed from: b */
    public final String f37550b;

    /* JADX INFO: renamed from: c */
    public final long f37551c;

    public vt3(t07 t07Var, String str, long j) {
        str.getClass();
        this.f37549a = t07Var;
        this.f37550b = str;
        this.f37551c = j;
    }

    @Override // p000.wt3
    /* JADX INFO: renamed from: a */
    public final t07 mo10802a() {
        return this.f37549a;
    }

    @Override // p000.wt3
    /* JADX INFO: renamed from: b */
    public final String mo10803b() {
        return this.f37550b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vt3)) {
            return false;
        }
        vt3 vt3Var = (vt3) obj;
        return this.f37549a.equals(vt3Var.f37549a) && z14.m12812k(this.f37550b, vt3Var.f37550b) && this.f37551c == vt3Var.f37551c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f37551c) + wv8.m11684c(this.f37549a.hashCode() * 31, this.f37550b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OpenPremiumBenefits(owner=");
        sb.append(this.f37549a);
        sb.append(", importId=");
        sb.append(this.f37550b);
        sb.append(", generation=");
        return ml1.m7223k(this.f37551c, ")", sb);
    }
}
