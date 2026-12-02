package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class mi0 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final long f22256i;

    /* JADX INFO: renamed from: j */
    public final o01 f22257j;

    /* JADX INFO: renamed from: k */
    public final k78 f22258k;

    public mi0(long j, o01 o01Var, k78 k78Var, int i) {
        j = (i & 1) != 0 ? bc1.f2455i : j;
        o01Var = (i & 2) != 0 ? null : o01Var;
        this.f22256i = j;
        this.f22257j = o01Var;
        this.f22258k = k78Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        oi0 oi0Var = new oi0();
        oi0Var.f25444w = this.f22256i;
        oi0Var.f25445x = this.f22257j;
        oi0Var.f25446y = 1.0f;
        oi0Var.f25447z = this.f22258k;
        oi0Var.f25439A = 9205357640488583168L;
        return oi0Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        oi0 oi0Var = (oi0) nb5Var;
        oi0Var.f25444w = this.f22256i;
        oi0Var.f25445x = this.f22257j;
        oi0Var.f25446y = 1.0f;
        k78 k78Var = oi0Var.f25447z;
        k78 k78Var2 = this.f22258k;
        if (!z14.m12812k(k78Var, k78Var2)) {
            oi0Var.f25447z = k78Var2;
            tt4.m10367B(oi0Var);
        }
        x11.m11768C(oi0Var);
    }

    public final boolean equals(Object obj) {
        mi0 mi0Var = obj instanceof mi0 ? (mi0) obj : null;
        if (mi0Var == null) {
            return false;
        }
        long j = mi0Var.f22256i;
        int i = bc1.f2456j;
        return ua9.m10669a(this.f22256i, j) && z14.m12812k(this.f22257j, mi0Var.f22257j) && z14.m12812k(this.f22258k, mi0Var.f22258k);
    }

    public final int hashCode() {
        int i = bc1.f2456j;
        int iHashCode = Long.hashCode(this.f22256i) * 31;
        o01 o01Var = this.f22257j;
        return this.f22258k.hashCode() + ((((iHashCode + (o01Var != null ? o01Var.hashCode() : 0)) * 31) + 1065353216) * 31);
    }
}
