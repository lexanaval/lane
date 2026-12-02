package p000;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ei1 extends AbstractC0375k2 {

    /* JADX INFO: renamed from: l */
    public final zo1 f7726l;

    /* JADX INFO: renamed from: m */
    public m83 f7727m;

    /* JADX INFO: renamed from: n */
    public f11 f7728n;

    /* JADX INFO: renamed from: o */
    public xf8 f7729o;

    /* JADX INFO: renamed from: p */
    public boolean f7730p;

    public ei1(zo1 zo1Var, cv6 cv6Var) {
        super(cv6Var);
        this.f7726l = zo1Var;
        this.f7727m = new C0006a5(2, null, (byte) 14);
    }

    @Override // p000.AbstractC0375k2
    /* JADX INFO: renamed from: U0 */
    public final void mo2914U0() {
        f11 f11Var = this.f7728n;
        if (f11Var != null) {
            f11Var.m3254e(new CancellationException("onBack cancelled"), true);
        }
        xf8 xf8Var = this.f7729o;
        if (xf8Var != null) {
            xf8Var.mo895i(null);
        }
        this.f7728n = null;
        this.f7729o = null;
        this.f7730p = false;
    }

    @Override // p000.AbstractC0375k2
    /* JADX INFO: renamed from: V0 */
    public final void mo2915V0() {
        if (this.f7728n != null && !this.f7730p) {
            mo2914U0();
        }
        nn1 nn1Var = null;
        if (this.f7728n == null) {
            this.f7730p = false;
            this.f7728n = fy5.m3814c(-2, 4, v01.f36342i);
            this.f7729o = e65.m2776G(this.f7726l, null, null, new C0520o(this, nn1Var, (byte) 26), 3);
        }
        f11 f11Var = this.f7728n;
        if (f11Var != null) {
            f11Var.mo3252c(null);
        }
        this.f7730p = false;
    }

    @Override // p000.AbstractC0375k2
    /* JADX INFO: renamed from: W0 */
    public final void mo2916W0(uh0 uh0Var) {
        f11 f11Var = this.f7728n;
        if (f11Var != null) {
            f11Var.mo3253d(uh0Var);
        }
    }

    @Override // p000.AbstractC0375k2
    /* JADX INFO: renamed from: X0 */
    public final void mo2917X0() {
        mo2914U0();
        if (super.m5970T0()) {
            this.f7730p = true;
            this.f7728n = fy5.m3814c(-2, 4, v01.f36342i);
            this.f7729o = e65.m2776G(this.f7726l, null, null, new C0520o(this, null, (byte) 26), 3);
        }
    }

    /* JADX INFO: renamed from: a1 */
    public final void m2918a1(boolean z) {
        xf8 xf8Var;
        if (!z && super.m5970T0() && (xf8Var = this.f7729o) != null && !xf8Var.mo892g()) {
            mo2914U0();
        }
        ((wh0) this.f17149j).m11515e(z);
        ((vh0) this.f17150k).m7209f(z);
    }
}
