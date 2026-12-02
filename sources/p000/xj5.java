package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xj5 extends nd8 {

    /* JADX INFO: renamed from: e */
    public final y73 f40403e;

    /* JADX INFO: renamed from: f */
    public final nd8 f40404f;

    public xj5(long j, rd8 rd8Var, y73 y73Var, nd8 nd8Var) {
        super(j, rd8Var);
        this.f40403e = y73Var;
        this.f40404f = nd8Var;
        nd8Var.mo1708k();
    }

    @Override // p000.nd8
    /* JADX INFO: renamed from: c */
    public final void mo1704c() {
        nd8 nd8Var = this.f40404f;
        if (this.f23699c) {
            return;
        }
        if (this.f23698b != nd8Var.mo2857g()) {
            m7468a();
        }
        nd8Var.mo1709l();
        this.f23699c = true;
        synchronized (sd8.f32154c) {
            m7470o();
        }
    }

    @Override // p000.nd8
    /* JADX INFO: renamed from: e */
    public final y73 mo1705e() {
        return this.f40403e;
    }

    @Override // p000.nd8
    /* JADX INFO: renamed from: f */
    public final boolean mo2856f() {
        return true;
    }

    @Override // p000.nd8
    /* JADX INFO: renamed from: u */
    public final nd8 mo1714u(y73 y73Var) {
        return new xj5(this.f23698b, this.f23697a, sd8.m9762i(y73Var, this.f40403e, true), this.f40404f);
    }
}
