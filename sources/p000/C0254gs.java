package p000;

/* JADX INFO: renamed from: gs */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class C0254gs<S> extends tb5 {

    /* JADX INFO: renamed from: i */
    public final u79 f11697i;

    /* JADX INFO: renamed from: j */
    public final ef5 f11698j;

    /* JADX INFO: renamed from: k */
    public final C0401ks f11699k;

    public C0254gs(u79 u79Var, ef5 ef5Var, C0401ks c0401ks) {
        this.f11697i = u79Var;
        this.f11698j = ef5Var;
        this.f11699k = c0401ks;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        return new C0364js(this.f11697i, this.f11698j, this.f11699k);
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        C0364js c0364js = (C0364js) nb5Var;
        c0364js.f16724w = this.f11697i;
        c0364js.f16725x = this.f11698j;
        c0364js.f16726y = this.f11699k;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0254gs)) {
            return false;
        }
        C0254gs c0254gs = (C0254gs) obj;
        return z14.m12812k(c0254gs.f11697i, this.f11697i) && c0254gs.f11698j.equals(this.f11698j);
    }

    public final int hashCode() {
        int iHashCode = this.f11699k.hashCode() * 31;
        u79 u79Var = this.f11697i;
        return this.f11698j.hashCode() + ((iHashCode + (u79Var != null ? u79Var.hashCode() : 0)) * 31);
    }
}
