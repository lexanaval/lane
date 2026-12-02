package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class tz8 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final boolean f34908i;

    /* JADX INFO: renamed from: j */
    public final ee5 f34909j;

    /* JADX INFO: renamed from: k */
    public final g37 f34910k;

    /* JADX INFO: renamed from: l */
    public final boolean f34911l;

    /* JADX INFO: renamed from: m */
    public final boolean f34912m;

    /* JADX INFO: renamed from: n */
    public final tr7 f34913n;

    /* JADX INFO: renamed from: o */
    public final y73 f34914o;

    public tz8(boolean z, ee5 ee5Var, g37 g37Var, boolean z2, boolean z3, tr7 tr7Var, y73 y73Var) {
        this.f34908i = z;
        this.f34909j = ee5Var;
        this.f34910k = g37Var;
        this.f34911l = z2;
        this.f34912m = z3;
        this.f34913n = tr7Var;
        this.f34914o = y73Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        return new uz8(this.f34908i, this.f34909j, this.f34910k, this.f34911l, this.f34912m, this.f34913n, this.f34914o);
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        uz8 uz8Var = (uz8) nb5Var;
        boolean z = uz8Var.f36327U;
        boolean z2 = this.f34908i;
        if (z != z2) {
            uz8Var.f36327U = z2;
            tt4.m10367B(uz8Var);
        }
        uz8Var.f36328V = this.f34914o;
        uz8Var.m11220D1(this.f34909j, this.f34910k, this.f34911l, this.f34912m, null, this.f34913n, uz8Var.f36329W);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || tz8.class != obj.getClass()) {
            return false;
        }
        tz8 tz8Var = (tz8) obj;
        return this.f34908i == tz8Var.f34908i && z14.m12812k(this.f34909j, tz8Var.f34909j) && z14.m12812k(this.f34910k, tz8Var.f34910k) && this.f34911l == tz8Var.f34911l && this.f34912m == tz8Var.f34912m && this.f34913n.equals(tz8Var.f34913n) && this.f34914o == tz8Var.f34914o;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f34908i) * 31;
        ee5 ee5Var = this.f34909j;
        int iHashCode2 = (iHashCode + (ee5Var != null ? ee5Var.hashCode() : 0)) * 31;
        g37 g37Var = this.f34910k;
        return this.f34914o.hashCode() + tc5.m10160c(this.f34913n.f34579a, wv8.m11683b(wv8.m11683b((iHashCode2 + (g37Var != null ? Float.hashCode(g37Var.f10450a) : 0)) * 31, 31, this.f34911l), 31, this.f34912m), 31);
    }
}
