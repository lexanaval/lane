package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class id1 implements ob5 {

    /* JADX INFO: renamed from: i */
    public final ob5 f14333i;

    /* JADX INFO: renamed from: j */
    public final ob5 f14334j;

    public id1(ob5 ob5Var, ob5 ob5Var2) {
        this.f14333i = ob5Var;
        this.f14334j = ob5Var2;
    }

    @Override // p000.ob5
    /* JADX INFO: renamed from: d */
    public final boolean mo5016d(y73 y73Var) {
        return this.f14333i.mo5016d(y73Var) && this.f14334j.mo5016d(y73Var);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof id1)) {
            return false;
        }
        id1 id1Var = (id1) obj;
        return this.f14333i.equals(id1Var.f14333i) && z14.m12812k(this.f14334j, id1Var.f14334j);
    }

    @Override // p000.ob5
    /* JADX INFO: renamed from: g */
    public final Object mo5017g(m83 m83Var, Object obj) {
        return this.f14334j.mo5017g(m83Var, this.f14333i.mo5017g(m83Var, obj));
    }

    public final int hashCode() {
        return (this.f14334j.hashCode() * 31) + this.f14333i.hashCode();
    }

    public final String toString() {
        StringBuilder sb = (StringBuilder) mo5017g(new hm0((byte) 7), new StringBuilder("["));
        sb.append("]");
        return sb.toString();
    }
}
