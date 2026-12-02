package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class dq9 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final b92 f6537i;

    /* JADX INFO: renamed from: j */
    public final boolean f6538j;

    /* JADX INFO: renamed from: k */
    public final m83 f6539k;

    /* JADX INFO: renamed from: l */
    public final Object f6540l;

    public dq9(b92 b92Var, boolean z, m83 m83Var, Object obj) {
        this.f6537i = b92Var;
        this.f6538j = z;
        this.f6539k = m83Var;
        this.f6540l = obj;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        eq9 eq9Var = new eq9();
        eq9Var.f8213w = this.f6537i;
        eq9Var.f8214x = this.f6538j;
        eq9Var.f8215y = this.f6539k;
        return eq9Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        eq9 eq9Var = (eq9) nb5Var;
        eq9Var.f8213w = this.f6537i;
        eq9Var.f8214x = this.f6538j;
        eq9Var.f8215y = this.f6539k;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || dq9.class != obj.getClass()) {
            return false;
        }
        dq9 dq9Var = (dq9) obj;
        return this.f6537i == dq9Var.f6537i && this.f6538j == dq9Var.f6538j && this.f6540l.equals(dq9Var.f6540l);
    }

    public final int hashCode() {
        return this.f6540l.hashCode() + wv8.m11683b(this.f6537i.hashCode() * 31, 31, this.f6538j);
    }
}
