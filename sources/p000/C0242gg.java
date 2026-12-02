package p000;

/* JADX INFO: renamed from: gg */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class C0242gg<T> extends tb5 {

    /* JADX INFO: renamed from: i */
    public final C0723tg f11035i;

    /* JADX INFO: renamed from: j */
    public final boolean f11036j;

    /* JADX INFO: renamed from: k */
    public final qw2 f11037k;

    public C0242gg(C0723tg c0723tg, boolean z, qw2 qw2Var) {
        this.f11035i = c0723tg;
        this.f11036j = z;
        this.f11037k = qw2Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        C0537og c0537og = new C0537og(hz0.f13516i, this.f11036j, null, bv5.f3294i);
        c0537og.f25329R = this.f11035i;
        c0537og.f25330S = this.f11037k;
        return c0537og;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        boolean z;
        boolean z2;
        C0537og c0537og = (C0537og) nb5Var;
        qw2 qw2Var = this.f11037k;
        c0537og.f25330S = qw2Var;
        C0723tg c0723tg = c0537og.f25329R;
        C0723tg c0723tg2 = this.f11035i;
        if (z14.m12812k(c0723tg, c0723tg2)) {
            z = false;
        } else {
            c0537og.f25329R = c0723tg2;
            c0537og.m8004K1(qw2Var);
            z = true;
        }
        bv5 bv5Var = c0537og.f33696y;
        bv5 bv5Var2 = bv5.f3294i;
        if (bv5Var != bv5Var2) {
            c0537og.f33696y = bv5Var2;
            z2 = true;
        } else {
            z2 = z;
        }
        c0537og.m10148H1(c0537og.f33697z, this.f11036j, null, bv5Var2, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0242gg)) {
            return false;
        }
        C0242gg c0242gg = (C0242gg) obj;
        return z14.m12812k(this.f11035i, c0242gg.f11035i) && this.f11036j == c0242gg.f11036j && z14.m12812k(this.f11037k, c0242gg.f11037k);
    }

    public final int hashCode() {
        int iM11683b = wv8.m11683b((bv5.f3294i.hashCode() + (this.f11035i.hashCode() * 31)) * 31, 28629151, this.f11036j);
        qw2 qw2Var = this.f11037k;
        return iM11683b + (qw2Var != null ? qw2Var.hashCode() : 0);
    }
}
