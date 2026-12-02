package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class cs5 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final y73 f5039i;

    public cs5(y73 y73Var) {
        this.f5039i = y73Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        ds5 ds5Var = new ds5();
        ds5Var.f6618w = this.f5039i;
        return ds5Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        ((ds5) nb5Var).f6618w = this.f5039i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof cs5) {
            return this.f5039i == ((cs5) obj).f5039i;
        }
        return false;
    }

    public final int hashCode() {
        return this.f5039i.hashCode();
    }
}
