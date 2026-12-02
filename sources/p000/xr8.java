package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
final class xr8 extends tb5 {

    /* JADX INFO: renamed from: i */
    public final m83 f40808i;

    public xr8(m83 m83Var) {
        this.f40808i = m83Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        return new zr8(this.f40808i);
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        ((zr8) nb5Var).f43832y = this.f40808i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof xr8) {
            return this.f40808i == ((xr8) obj).f40808i;
        }
        return false;
    }

    public final int hashCode() {
        m83 m83Var = this.f40808i;
        if (m83Var != null) {
            return m83Var.hashCode();
        }
        return 0;
    }
}
