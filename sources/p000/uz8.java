package p000;

import android.view.autofill.AutofillValue;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class uz8 extends ga1 {

    /* JADX INFO: renamed from: U */
    public boolean f36327U;

    /* JADX INFO: renamed from: V */
    public y73 f36328V;

    /* JADX INFO: renamed from: W */
    public final mw7 f36329W;

    public uz8(boolean z, ee5 ee5Var, g37 g37Var, boolean z2, boolean z3, tr7 tr7Var, y73 y73Var) {
        super(ee5Var, g37Var, z2, z3, null, tr7Var, new pu0(y73Var, z, (byte) 2));
        this.f36327U = z;
        this.f36328V = y73Var;
        this.f36329W = new mw7(this, (byte) 19);
    }

    @Override // p000.AbstractC0817w
    /* JADX INFO: renamed from: q1 */
    public final void mo4028q1(o38 o38Var) {
        m38.m7101s(o38Var, this.f36327U ? vz8.f37858i : vz8.f37859j);
        m38.m7088f(o38Var, ko3.f18359o);
        m38.m7092j(o38Var, new C0210fl(AutofillValue.forToggle(this.f36327U)));
        m38.m7085c(o38Var, new j91(o38Var, (byte) 1));
    }
}
