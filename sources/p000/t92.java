package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class t92 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final gh4 f33572i;

    public t92(gh4 gh4Var) {
        this.f33572i = gh4Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        u92 u92Var = new u92();
        u92Var.f35302w = this.f33572i;
        return u92Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        u92 u92Var = (u92) nb5Var;
        gh4 gh4Var = u92Var.f35302w;
        gh4 gh4Var2 = this.f33572i;
        if (z14.m12812k(gh4Var, gh4Var2) || !u92Var.f23501i.f23514v) {
            return;
        }
        gh4 gh4Var3 = u92Var.f35302w;
        gh4Var3.m4096e();
        gh4Var3.f11106b = null;
        gh4Var3.f11107c = -1;
        gh4Var2.f11114j = u92Var;
        u92Var.f35302w = gh4Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t92) && z14.m12812k(this.f33572i, ((t92) obj).f33572i);
    }

    public final int hashCode() {
        return this.f33572i.hashCode();
    }

    public final String toString() {
        return "DisplayingDisappearingItemsElement(animator=" + this.f33572i + ")";
    }
}
