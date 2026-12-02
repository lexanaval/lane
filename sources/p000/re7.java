package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class re7 extends nd8 {

    /* JADX INFO: renamed from: e */
    public final y73 f30378e;

    /* JADX INFO: renamed from: f */
    public int f30379f;

    public re7(long j, rd8 rd8Var, y73 y73Var) {
        super(j, rd8Var);
        this.f30378e = y73Var;
        this.f30379f = 1;
    }

    @Override // p000.nd8
    /* JADX INFO: renamed from: c */
    public final void mo1704c() {
        if (this.f23699c) {
            return;
        }
        mo1709l();
        this.f23699c = true;
        synchronized (sd8.f32154c) {
            m7470o();
        }
    }

    @Override // p000.nd8
    /* JADX INFO: renamed from: e */
    public final y73 mo1705e() {
        return this.f30378e;
    }

    @Override // p000.nd8
    /* JADX INFO: renamed from: f */
    public final boolean mo2856f() {
        return true;
    }

    @Override // p000.nd8
    /* JADX INFO: renamed from: i */
    public final y73 mo1707i() {
        return null;
    }

    @Override // p000.nd8
    /* JADX INFO: renamed from: k */
    public final void mo1708k() {
        this.f30379f++;
    }

    @Override // p000.nd8
    /* JADX INFO: renamed from: l */
    public final void mo1709l() {
        int i = this.f30379f - 1;
        this.f30379f = i;
        if (i == 0) {
            m7468a();
        }
    }

    @Override // p000.nd8
    /* JADX INFO: renamed from: n */
    public final void mo1711n(sg8 sg8Var) {
        a78 a78Var = sd8.f32152a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    @Override // p000.nd8
    /* JADX INFO: renamed from: u */
    public final nd8 mo1714u(y73 y73Var) {
        sd8.m9775v(this);
        return new xj5(this.f23698b, this.f23697a, sd8.m9762i(y73Var, this.f30378e, true), this);
    }

    @Override // p000.nd8
    /* JADX INFO: renamed from: m */
    public final void mo1710m() {
    }
}
