package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class zc2<T> extends tb5 {

    /* JADX INFO: renamed from: i */
    public final C0723tg f43143i;

    /* JADX INFO: renamed from: j */
    public final m83 f43144j;

    public zc2(C0723tg c0723tg, m83 m83Var) {
        this.f43143i = c0723tg;
        this.f43144j = m83Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        ad2 ad2Var = new ad2();
        ad2Var.f560w = this.f43143i;
        ad2Var.f561x = this.f43144j;
        ad2Var.f562y = bv5.f3294i;
        return ad2Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        ad2 ad2Var = (ad2) nb5Var;
        C0723tg c0723tg = ad2Var.f560w;
        C0723tg c0723tg2 = this.f43143i;
        boolean zM12812k = z14.m12812k(c0723tg, c0723tg2);
        ad2Var.f560w = c0723tg2;
        ad2Var.f561x = this.f43144j;
        ad2Var.f562y = bv5.f3294i;
        if (zM12812k) {
            return;
        }
        ad2Var.f563z = false;
        yb4.m12594x(ad2Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zc2)) {
            return false;
        }
        zc2 zc2Var = (zc2) obj;
        return z14.m12812k(this.f43143i, zc2Var.f43143i) && this.f43144j == zc2Var.f43144j;
    }

    public final int hashCode() {
        return bv5.f3294i.hashCode() + ((this.f43144j.hashCode() + (this.f43143i.hashCode() * 31)) * 31);
    }
}
