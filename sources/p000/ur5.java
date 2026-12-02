package p000;

import android.window.OnBackInvokedDispatcher;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ur5 {

    /* JADX INFO: renamed from: a */
    public final Runnable f36051a;

    /* JADX INFO: renamed from: b */
    public final rp8 f36052b = new rp8(new zj5(this, 6));

    public ur5(Runnable runnable) {
        this.f36051a = runnable;
    }

    /* JADX INFO: renamed from: a */
    public final void m10790a(wh0 wh0Var, mn4 mn4Var) {
        wh0Var.getClass();
        final qn4 qn4VarMo1185g = mn4Var.mo1185g();
        if (qn4VarMo1185g.f29073h == en4.f8023i) {
            return;
        }
        pr5 pr5Var = new pr5(wh0Var, new qr5(wh0Var, mn4Var));
        wh0Var.f38722a.add(pr5Var);
        pr5Var.m8483g(false);
        s58.m9592i(m10791b().f32766c, pr5Var);
        final g12 g12Var = new g12(pr5Var, this, qn4VarMo1185g);
        qn4VarMo1185g.m8800a(g12Var);
        wh0Var.f38724c.add(new AutoCloseable() { // from class: rr5
            @Override // java.lang.AutoCloseable
            public final void close() {
                qn4VarMo1185g.m8805f(g12Var);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public final sr5 m10791b() {
        return (sr5) this.f36052b.getValue();
    }

    /* JADX INFO: renamed from: c */
    public final void m10792c(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        m10791b().f32766c.m9622l(new nr5(onBackInvokedDispatcher, 0), 1);
        m10791b().f32766c.m9622l(new nr5(onBackInvokedDispatcher, 1000000), 0);
    }
}
