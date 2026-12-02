package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bd2 extends tb5 {

    /* JADX INFO: renamed from: q */
    public static final xp1 f2494q = new xp1((byte) 29);

    /* JADX INFO: renamed from: i */
    public final dc8 f2495i;

    /* JADX INFO: renamed from: j */
    public final bv5 f2496j;

    /* JADX INFO: renamed from: k */
    public final boolean f2497k;

    /* JADX INFO: renamed from: l */
    public final ee5 f2498l;

    /* JADX INFO: renamed from: m */
    public final boolean f2499m;

    /* JADX INFO: renamed from: n */
    public final n83 f2500n;

    /* JADX INFO: renamed from: o */
    public final n83 f2501o;

    /* JADX INFO: renamed from: p */
    public final boolean f2502p;

    public bd2(dc8 dc8Var, bv5 bv5Var, boolean z, ee5 ee5Var, boolean z2, n83 n83Var, n83 n83Var2, boolean z3) {
        this.f2495i = dc8Var;
        this.f2496j = bv5Var;
        this.f2497k = z;
        this.f2498l = ee5Var;
        this.f2499m = z2;
        this.f2500n = n83Var;
        this.f2501o = n83Var2;
        this.f2502p = z3;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        fd2 fd2Var = new fd2(f2494q, this.f2497k, this.f2498l, this.f2496j);
        fd2Var.f9222R = this.f2495i;
        fd2Var.f9223S = this.f2499m;
        fd2Var.f9224T = this.f2500n;
        fd2Var.f9225U = this.f2501o;
        fd2Var.f9226V = this.f2502p;
        return fd2Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        boolean z;
        boolean z2;
        fd2 fd2Var = (fd2) nb5Var;
        dc8 dc8Var = fd2Var.f9222R;
        dc8 dc8Var2 = this.f2495i;
        if (z14.m12812k(dc8Var, dc8Var2)) {
            z = false;
        } else {
            fd2Var.f9222R = dc8Var2;
            z = true;
        }
        boolean z3 = fd2Var.f9226V;
        boolean z4 = this.f2502p;
        if (z3 != z4) {
            fd2Var.f9226V = z4;
            z2 = true;
        } else {
            z2 = z;
        }
        fd2Var.f9224T = this.f2500n;
        fd2Var.f9225U = this.f2501o;
        fd2Var.f9223S = this.f2499m;
        fd2Var.m10148H1(f2494q, this.f2497k, this.f2498l, this.f2496j, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && bd2.class == obj.getClass()) {
            bd2 bd2Var = (bd2) obj;
            if (this.f2495i == bd2Var.f2495i && this.f2496j == bd2Var.f2496j && this.f2497k == bd2Var.f2497k && z14.m12812k(this.f2498l, bd2Var.f2498l) && this.f2499m == bd2Var.f2499m && z14.m12812k(this.f2500n, bd2Var.f2500n) && z14.m12812k(this.f2501o, bd2Var.f2501o) && this.f2502p == bd2Var.f2502p) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iM11683b = wv8.m11683b((this.f2496j.hashCode() + (this.f2495i.hashCode() * 31)) * 31, 31, this.f2497k);
        ee5 ee5Var = this.f2498l;
        return Boolean.hashCode(this.f2502p) + ((this.f2501o.hashCode() + ((this.f2500n.hashCode() + wv8.m11683b((iM11683b + (ee5Var != null ? ee5Var.hashCode() : 0)) * 31, 31, this.f2499m)) * 31)) * 31);
    }
}
