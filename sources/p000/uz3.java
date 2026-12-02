package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class uz3 extends pz3 implements ke4 {

    /* JADX INFO: renamed from: y */
    public fm9 f36309y;

    public uz3(fm9 fm9Var) {
        this.f36309y = fm9Var;
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: e */
    public final t15 mo241e(u15 u15Var, o15 o15Var, long j) {
        int iMo239d = this.f28147x.mo239d(u15Var, u15Var.getLayoutDirection()) - this.f28146w.mo239d(u15Var, u15Var.getLayoutDirection());
        int iMo236a = this.f28147x.mo236a(u15Var) - this.f28146w.mo236a(u15Var);
        int iMo237b = (this.f28147x.mo237b(u15Var, u15Var.getLayoutDirection()) - this.f28146w.mo237b(u15Var, u15Var.getLayoutDirection())) + iMo239d;
        int iMo238c = (this.f28147x.mo238c(u15Var) - this.f28146w.mo238c(u15Var)) + iMo236a;
        l36 l36VarMo30s = o15Var.mo30s(ol1.m8079i(-iMo237b, -iMo238c, j));
        return u15Var.mo7507T(ol1.m8077g(l36VarMo30s.f19043i + iMo237b, j), ol1.m8076f(l36VarMo30s.f19044j + iMo238c, j), xn2.f40641i, new tz3(l36VarMo30s, iMo239d, iMo236a, (byte) 0));
    }

    @Override // p000.pz3
    /* JADX INFO: renamed from: n1 */
    public final fm9 mo1668n1(fm9 fm9Var) {
        return new ac9(fm9Var, this.f36309y);
    }

    @Override // p000.pz3
    /* JADX INFO: renamed from: o1 */
    public final void mo8582o1() {
        super.mo8582o1();
        yb4.m12594x(this);
    }
}
