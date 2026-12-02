package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class zr5 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final y73 f43812i;

    public zr5(y73 y73Var) {
        this.f43812i = y73Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        as5 as5Var = new as5();
        as5Var.f1593w = this.f43812i;
        return as5Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        ((as5) nb5Var).f1593w = this.f43812i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zr5) {
            return this.f43812i == ((zr5) obj).f43812i;
        }
        return false;
    }

    public final int hashCode() {
        return this.f43812i.hashCode();
    }
}
