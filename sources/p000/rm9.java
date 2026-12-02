package p000;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class rm9 extends xm9 {

    /* JADX INFO: renamed from: e */
    public final WindowInsets.Builder f30769e;

    public rm9(jn9 jn9Var) {
        super(jn9Var);
        WindowInsets windowInsetsM5774b = jn9Var.m5774b();
        this.f30769e = windowInsetsM5774b != null ? ib7.m4933g(windowInsetsM5774b) : ib7.m4932f();
    }

    @Override // p000.xm9
    /* JADX INFO: renamed from: b */
    public jn9 mo8781b() {
        m12243a();
        jn9 jn9VarM5773c = jn9.m5773c(null, this.f30769e.build());
        nz3[] nz3VarArr = this.f40626b;
        gn9 gn9Var = jn9VarM5773c.f16496a;
        gn9Var.mo4209w(nz3VarArr);
        gn9Var.mo4208v(null);
        gn9Var.mo4199B(this.f40627c);
        gn9Var.mo4200C(this.f40628d);
        return jn9VarM5773c;
    }

    @Override // p000.xm9
    /* JADX INFO: renamed from: e */
    public void mo9329e(nz3 nz3Var) {
        this.f30769e.setMandatorySystemGestureInsets(nz3Var.m7783d());
    }

    @Override // p000.xm9
    /* JADX INFO: renamed from: f */
    public void mo8782f(nz3 nz3Var) {
        this.f30769e.setStableInsets(nz3Var.m7783d());
    }

    @Override // p000.xm9
    /* JADX INFO: renamed from: g */
    public void mo9330g(nz3 nz3Var) {
        this.f30769e.setSystemGestureInsets(nz3Var.m7783d());
    }

    @Override // p000.xm9
    /* JADX INFO: renamed from: h */
    public void mo8783h(nz3 nz3Var) {
        this.f30769e.setSystemWindowInsets(nz3Var.m7783d());
    }

    @Override // p000.xm9
    /* JADX INFO: renamed from: i */
    public void mo9331i(nz3 nz3Var) {
        this.f30769e.setTappableElementInsets(nz3Var.m7783d());
    }

    public rm9() {
        this.f30769e = ib7.m4932f();
    }
}
