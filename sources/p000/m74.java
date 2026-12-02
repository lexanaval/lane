package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class m74 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final y73 f20963i;

    /* JADX INFO: renamed from: j */
    public final y73 f20964j;

    public m74(y73 y73Var, y73 y73Var2) {
        this.f20963i = y73Var;
        this.f20964j = y73Var2;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        o74 o74Var = new o74();
        o74Var.f24915w = this.f20963i;
        o74Var.f24916x = this.f20964j;
        return o74Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        o74 o74Var = (o74) nb5Var;
        o74Var.f24915w = this.f20963i;
        o74Var.f24916x = this.f20964j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m74)) {
            return false;
        }
        m74 m74Var = (m74) obj;
        return this.f20963i == m74Var.f20963i && this.f20964j == m74Var.f20964j;
    }

    public final int hashCode() {
        y73 y73Var = this.f20963i;
        int iHashCode = (y73Var != null ? y73Var.hashCode() : 0) * 31;
        y73 y73Var2 = this.f20964j;
        return iHashCode + (y73Var2 != null ? y73Var2.hashCode() : 0);
    }
}
