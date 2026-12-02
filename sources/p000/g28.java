package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class g28 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final boolean f10397i;

    /* JADX INFO: renamed from: j */
    public final ee5 f10398j;

    /* JADX INFO: renamed from: k */
    public final sr7 f10399k;

    /* JADX INFO: renamed from: l */
    public final boolean f10400l;

    /* JADX INFO: renamed from: m */
    public final boolean f10401m;

    /* JADX INFO: renamed from: n */
    public final tr7 f10402n;

    /* JADX INFO: renamed from: o */
    public final w73 f10403o;

    public g28(boolean z, ee5 ee5Var, sr7 sr7Var, boolean z2, boolean z3, tr7 tr7Var, w73 w73Var) {
        this.f10397i = z;
        this.f10398j = ee5Var;
        this.f10399k = sr7Var;
        this.f10400l = z2;
        this.f10401m = z3;
        this.f10402n = tr7Var;
        this.f10403o = w73Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        i28 i28Var = new i28(this.f10398j, this.f10399k, this.f10400l, this.f10401m, null, this.f10402n, this.f10403o);
        i28Var.f13663U = this.f10397i;
        return i28Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        i28 i28Var = (i28) nb5Var;
        boolean z = i28Var.f13663U;
        boolean z2 = this.f10397i;
        if (z != z2) {
            i28Var.f13663U = z2;
            tt4.m10367B(i28Var);
        }
        i28Var.m11220D1(this.f10398j, this.f10399k, this.f10400l, this.f10401m, null, this.f10402n, this.f10403o);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g28.class != obj.getClass()) {
            return false;
        }
        g28 g28Var = (g28) obj;
        return this.f10397i == g28Var.f10397i && z14.m12812k(this.f10398j, g28Var.f10398j) && z14.m12812k(this.f10399k, g28Var.f10399k) && this.f10400l == g28Var.f10400l && this.f10401m == g28Var.f10401m && this.f10402n.equals(g28Var.f10402n) && this.f10403o == g28Var.f10403o;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f10397i) * 31;
        ee5 ee5Var = this.f10398j;
        int iHashCode2 = (iHashCode + (ee5Var != null ? ee5Var.hashCode() : 0)) * 31;
        sr7 sr7Var = this.f10399k;
        return this.f10403o.hashCode() + tc5.m10160c(this.f10402n.f34579a, wv8.m11683b(wv8.m11683b((iHashCode2 + (sr7Var != null ? sr7Var.hashCode() : 0)) * 31, 31, this.f10400l), 31, this.f10401m), 31);
    }
}
