package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vu8 implements rs8 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ yu8 f37597a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f37598b;

    public vu8(yu8 yu8Var, boolean z) {
        this.f37597a = yu8Var;
        this.f37598b = z;
    }

    @Override // p000.rs8
    /* JADX INFO: renamed from: b */
    public final void mo4307b() {
        yu8 yu8Var = this.f37597a;
        yu8Var.m12737q(null);
        yu8Var.m12736p(null);
        yu8Var.m12741u(true);
    }

    @Override // p000.rs8
    /* JADX INFO: renamed from: c */
    public final void mo4308c() {
        yu8 yu8Var = this.f37597a;
        yu8Var.m12737q(null);
        yu8Var.m12736p(null);
        yu8Var.m12741u(true);
    }

    @Override // p000.rs8
    /* JADX INFO: renamed from: d */
    public final void mo4309d() {
        tw8 tw8VarM9871d;
        boolean z = this.f37598b;
        ce3 ce3Var = z ? ce3.f4127j : ce3.f4128k;
        yu8 yu8Var = this.f37597a;
        yu8Var.m12737q(ce3Var);
        long jM11316a = w28.m11316a(yu8Var.m12730j(z));
        sj4 sj4Var = yu8Var.f42384d;
        if (sj4Var == null || (tw8VarM9871d = sj4Var.m9871d()) == null) {
            return;
        }
        long jM10427e = tw8VarM9871d.m10427e(jM11316a);
        yu8Var.f42394n = jM10427e;
        yu8Var.m12736p(new nq5(jM10427e));
        yu8Var.f42396p = 0L;
        yu8Var.f42399s = -1;
        sj4 sj4Var2 = yu8Var.f42384d;
        if (sj4Var2 != null) {
            sj4Var2.f32463q.setValue(Boolean.TRUE);
        }
        yu8Var.m12741u(false);
    }

    @Override // p000.rs8
    /* JADX INFO: renamed from: e */
    public final void mo4310e(long j) {
        yu8 yu8Var = this.f37597a;
        long jM7695g = nq5.m7695g(yu8Var.f42396p, j);
        yu8Var.f42396p = jM7695g;
        yu8Var.m12736p(new nq5(nq5.m7695g(yu8Var.f42394n, jM7695g)));
        bw8 bw8VarM12732l = yu8Var.m12732l();
        nq5 nq5VarM12727g = yu8Var.m12727g();
        nq5VarM12727g.getClass();
        yu8Var.m12742v(bw8VarM12732l, nq5VarM12727g.f24231a, false, this.f37598b, fv7.f10098c0, true, new ne3(9));
        yu8Var.m12741u(false);
    }

    @Override // p000.rs8
    public final void onCancel() {
    }

    @Override // p000.rs8
    /* JADX INFO: renamed from: a */
    public final void mo4306a(long j, px7 px7Var) {
    }
}
