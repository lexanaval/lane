package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class b01 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final d01 f1894i;

    public b01(d01 d01Var) {
        this.f1894i = d01Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        return new e01(this.f1894i);
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        e01 e01Var = (e01) nb5Var;
        d01 d01Var = e01Var.f6966w;
        if (d01Var != null) {
            d01Var.f5317a.m6256j(e01Var);
        }
        d01 d01Var2 = this.f1894i;
        if (d01Var2 != null) {
            d01Var2.f5317a.m6248b(e01Var);
        }
        e01Var.f6966w = d01Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b01) {
            return z14.m12812k(this.f1894i, ((b01) obj).f1894i);
        }
        return false;
    }

    public final int hashCode() {
        return this.f1894i.hashCode();
    }
}
