package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ra8 extends nb5 implements kd2, ip5 {

    /* JADX INFO: renamed from: w */
    public mt7 f30229w;

    /* JADX INFO: renamed from: x */
    public f78 f30230x;

    /* JADX INFO: renamed from: y */
    public me2 f30231y;

    @Override // p000.ip5
    /* JADX INFO: renamed from: B0 */
    public final void mo3222B0() {
        this.f30231y = null;
        x11.m11768C(this);
    }

    @Override // p000.kd2
    /* JADX INFO: renamed from: E0 */
    public final void mo591E0(ve4 ve4Var) {
        me2 me2Var;
        me2 me2Var2 = this.f30231y;
        if (me2Var2 == null) {
            oa1 oa1VarMo243b = C0823w5.m11353P(this).mo243b();
            mt7 mt7Var = this.f30229w;
            f78 f78Var = this.f30230x;
            oa1VarMo243b.getClass();
            me2 me2Var3 = new me2(mt7Var, f78Var, oa1VarMo243b);
            this.f30231y = me2Var3;
            me2Var = me2Var3;
        } else {
            me2Var = me2Var2;
        }
        lx5.m7000h(me2Var, ve4Var, ve4Var.f36969i.mo7155h(), null, 6);
        ve4Var.m11009a();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ra8)) {
            return false;
        }
        ra8 ra8Var = (ra8) obj;
        return z14.m12812k(this.f30229w, ra8Var.f30229w) && z14.m12812k(this.f30230x, ra8Var.f30230x);
    }

    public final int hashCode() {
        return this.f30230x.hashCode() + (this.f30229w.hashCode() * 31);
    }
}
