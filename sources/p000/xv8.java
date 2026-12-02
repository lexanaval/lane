package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xv8 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final uw8 f40963i;

    /* JADX INFO: renamed from: j */
    public final p79 f40964j;

    /* JADX INFO: renamed from: k */
    public final lx8 f40965k;

    /* JADX INFO: renamed from: l */
    public final boolean f40966l;

    /* JADX INFO: renamed from: m */
    public final u74 f40967m;

    public xv8(uw8 uw8Var, p79 p79Var, lx8 lx8Var, boolean z, u74 u74Var) {
        this.f40963i = uw8Var;
        this.f40964j = p79Var;
        this.f40965k = lx8Var;
        this.f40966l = z;
        this.f40967m = u74Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        return new yv8(this.f40963i, this.f40964j, this.f40965k, this.f40966l, this.f40967m);
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        yv8 yv8Var = (yv8) nb5Var;
        uw8 uw8Var = yv8Var.f42439y;
        uw8 uw8Var2 = this.f40963i;
        yv8Var.f42439y = uw8Var2;
        uw8Var2.getClass();
        boolean z = this.f40966l;
        yv8Var.f42440z = z;
        uw8Var2.f36229a.f11834i.setValue(new fu8(this.f40964j, this.f40965k, z, !z, this.f40967m.f35244c == 4));
        if (z14.m12812k(uw8Var, uw8Var2)) {
            return;
        }
        e01 e01Var = yv8Var.f42437A;
        d01 d01Var = uw8Var2.f36235g;
        d01 d01Var2 = e01Var.f6966w;
        if (d01Var2 != null) {
            d01Var2.f5317a.m6256j(e01Var);
        }
        d01Var.f5317a.m6248b(e01Var);
        e01Var.f6966w = d01Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xv8)) {
            return false;
        }
        xv8 xv8Var = (xv8) obj;
        return this.f40966l == xv8Var.f40966l && z14.m12812k(this.f40963i, xv8Var.f40963i) && z14.m12812k(this.f40964j, xv8Var.f40964j) && z14.m12812k(this.f40965k, xv8Var.f40965k) && this.f40967m.equals(xv8Var.f40967m);
    }

    public final int hashCode() {
        return this.f40967m.hashCode() + wv8.m11685d(this.f40965k, (this.f40964j.hashCode() + ((this.f40963i.hashCode() + (Boolean.hashCode(this.f40966l) * 31)) * 31)) * 31, 961);
    }
}
