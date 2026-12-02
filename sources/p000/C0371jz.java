package p000;

/* JADX INFO: renamed from: jz */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0371jz extends tb5 implements d38 {

    /* JADX INFO: renamed from: i */
    public final boolean f17027i;

    /* JADX INFO: renamed from: j */
    public final y73 f17028j;

    public C0371jz(y73 y73Var, boolean z) {
        this.f17027i = z;
        this.f17028j = y73Var;
    }

    @Override // p000.d38
    /* JADX INFO: renamed from: V0 */
    public final c38 mo2213V0() {
        c38 c38Var = new c38();
        c38Var.f3629k = this.f17027i;
        this.f17028j.mo37c(c38Var);
        return c38Var;
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: a */
    public final nb5 mo8a() {
        return new vn1(this.f17027i, false, this.f17028j);
    }

    @Override // p000.tb5
    /* JADX INFO: renamed from: b */
    public final void mo9b(nb5 nb5Var) {
        vn1 vn1Var = (vn1) nb5Var;
        vn1Var.f37324w = this.f17027i;
        vn1Var.f37326y = this.f17028j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0371jz)) {
            return false;
        }
        C0371jz c0371jz = (C0371jz) obj;
        return this.f17027i == c0371jz.f17027i && this.f17028j == c0371jz.f17028j;
    }

    public final int hashCode() {
        return this.f17028j.hashCode() + (Boolean.hashCode(this.f17027i) * 31);
    }
}
