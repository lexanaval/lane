package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class f89 extends nd8 {

    /* JADX INFO: renamed from: e */
    public final nd8 f8989e;

    /* JADX INFO: renamed from: f */
    public final boolean f8990f;

    /* JADX INFO: renamed from: g */
    public final boolean f8991g;

    /* JADX INFO: renamed from: h */
    public y73 f8992h;

    /* JADX INFO: renamed from: i */
    public final long f8993i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f89(nd8 nd8Var, y73 y73Var, boolean z, boolean z2) {
        y73 y73VarMo1705e;
        super(0L, rd8.f30331m);
        a78 a78Var = sd8.f32152a;
        this.f8989e = nd8Var;
        this.f8990f = z;
        this.f8991g = z2;
        this.f8992h = sd8.m9762i(y73Var, (nd8Var == null || (y73VarMo1705e = nd8Var.mo1705e()) == null) ? sd8.f32161j.f4174e : y73VarMo1705e, z);
        this.f8993i = fy4.m3732R();
    }

    @Override // p000.nd8
    /* JADX INFO: renamed from: c */
    public final void mo1704c() {
        nd8 nd8Var;
        this.f23699c = true;
        if (!this.f8991g || (nd8Var = this.f8989e) == null) {
            return;
        }
        nd8Var.mo1704c();
    }

    @Override // p000.nd8
    /* JADX INFO: renamed from: d */
    public final rd8 mo2855d() {
        return m3327v().mo2855d();
    }

    @Override // p000.nd8
    /* JADX INFO: renamed from: e */
    public final y73 mo1705e() {
        return this.f8992h;
    }

    @Override // p000.nd8
    /* JADX INFO: renamed from: f */
    public final boolean mo2856f() {
        return m3327v().mo2856f();
    }

    @Override // p000.nd8
    /* JADX INFO: renamed from: g */
    public final long mo2857g() {
        return m3327v().mo2857g();
    }

    @Override // p000.nd8
    /* JADX INFO: renamed from: i */
    public final y73 mo1707i() {
        return null;
    }

    @Override // p000.nd8
    /* JADX INFO: renamed from: k */
    public final void mo1708k() {
        z14.m12802P();
        throw null;
    }

    @Override // p000.nd8
    /* JADX INFO: renamed from: l */
    public final void mo1709l() {
        z14.m12802P();
        throw null;
    }

    @Override // p000.nd8
    /* JADX INFO: renamed from: m */
    public final void mo1710m() {
        m3327v().mo1710m();
    }

    @Override // p000.nd8
    /* JADX INFO: renamed from: n */
    public final void mo1711n(sg8 sg8Var) {
        m3327v().mo1711n(sg8Var);
    }

    @Override // p000.nd8
    /* JADX INFO: renamed from: u */
    public final nd8 mo1714u(y73 y73Var) {
        y73 y73VarM9762i = sd8.m9762i(y73Var, this.f8992h, true);
        return !this.f8990f ? sd8.m9758e(m3327v().mo1714u(null), y73VarM9762i, true) : m3327v().mo1714u(y73VarM9762i);
    }

    /* JADX INFO: renamed from: v */
    public final nd8 m3327v() {
        nd8 nd8Var = this.f8989e;
        return nd8Var == null ? sd8.f32161j : nd8Var;
    }
}
