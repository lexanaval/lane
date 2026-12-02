package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class v91 extends tb5 implements d38 {

    /* JADX INFO: renamed from: i */
    public final y73 f36784i;

    public v91(y73 y73Var) {
        this.f36784i = y73Var;
    }

    @Override // p000.d38
    /* JADX INFO: renamed from: V0 */
    public final c38 mo2213V0() {
        c38 c38Var = new c38();
        c38Var.f3629k = false;
        c38Var.f3630l = true;
        this.f36784i.mo37c(c38Var);
        return c38Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        return new vn1(false, true, this.f36784i);
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        ((vn1) nb5Var).f37326y = this.f36784i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof v91) {
            return this.f36784i == ((v91) obj).f36784i;
        }
        return false;
    }

    public final int hashCode() {
        return this.f36784i.hashCode();
    }
}
