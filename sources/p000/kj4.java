package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class kj4 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final C0174em f17990i;

    /* JADX INFO: renamed from: j */
    public final sj4 f17991j;

    /* JADX INFO: renamed from: k */
    public final yu8 f17992k;

    public kj4(C0174em c0174em, sj4 sj4Var, yu8 yu8Var) {
        this.f17990i = c0174em;
        this.f17991j = sj4Var;
        this.f17992k = yu8Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        return new lj4(this.f17990i, this.f17991j, this.f17992k);
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) throws Throwable {
        lj4 lj4Var = (lj4) nb5Var;
        if (lj4Var.f23514v) {
            lj4Var.f19937w.mo3006d();
            lj4Var.f19937w.m3013k(lj4Var);
        }
        C0174em c0174em = this.f17990i;
        lj4Var.f19937w = c0174em;
        if (lj4Var.f23514v) {
            if (c0174em.f7966a != null) {
                vy3.m11159c("Expected textInputModifierNode to be null");
            }
            c0174em.f7966a = lj4Var;
        }
        lj4Var.f19938x = this.f17991j;
        lj4Var.f19939y = this.f17992k;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof kj4) {
            kj4 kj4Var = (kj4) obj;
            return z14.m12812k(this.f17990i, kj4Var.f17990i) && this.f17991j == kj4Var.f17991j && this.f17992k == kj4Var.f17992k;
        }
        return false;
    }

    public final int hashCode() {
        return this.f17992k.hashCode() + ((this.f17991j.hashCode() + (this.f17990i.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "LegacyAdaptingPlatformTextInputModifier(serviceAdapter=" + this.f17990i + ", legacyTextFieldState=" + this.f17991j + ", textFieldSelectionManager=" + this.f17992k + ")";
    }
}
