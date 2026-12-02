package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class uu8 implements rs8 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ yu8 f36152a;

    public uu8(yu8 yu8Var) {
        this.f36152a = yu8Var;
    }

    @Override // p000.rs8
    /* JADX INFO: renamed from: a */
    public final void mo4306a(long j, px7 px7Var) {
        tw8 tw8VarM9871d;
        yu8 yu8Var = this.f36152a;
        long jM11316a = w28.m11316a(yu8Var.m12730j(true));
        sj4 sj4Var = yu8Var.f42384d;
        if (sj4Var == null || (tw8VarM9871d = sj4Var.m9871d()) == null) {
            return;
        }
        long jM10427e = tw8VarM9871d.m10427e(jM11316a);
        yu8Var.f42394n = jM10427e;
        yu8Var.m12736p(new nq5(jM10427e));
        yu8Var.f42396p = 0L;
        yu8Var.m12737q(ce3.f4126i);
        yu8Var.m12741u(false);
    }

    @Override // p000.rs8
    /* JADX INFO: renamed from: b */
    public final void mo4307b() {
        yu8 yu8Var = this.f36152a;
        yu8Var.m12737q(null);
        yu8Var.m12736p(null);
    }

    @Override // p000.rs8
    /* JADX INFO: renamed from: c */
    public final void mo4308c() {
        yu8 yu8Var = this.f36152a;
        yu8Var.m12737q(null);
        yu8Var.m12736p(null);
    }

    @Override // p000.rs8
    /* JADX INFO: renamed from: e */
    public final void mo4310e(long j) {
        tw8 tw8VarM9871d;
        me3 me3Var;
        yu8 yu8Var = this.f36152a;
        yu8Var.f42396p = nq5.m7695g(yu8Var.f42396p, j);
        sj4 sj4Var = yu8Var.f42384d;
        if (sj4Var == null || (tw8VarM9871d = sj4Var.m9871d()) == null) {
            return;
        }
        yu8Var.m12736p(new nq5(nq5.m7695g(yu8Var.f42394n, yu8Var.f42396p)));
        wq5 wq5Var = yu8Var.f42382b;
        nq5 nq5VarM12727g = yu8Var.m12727g();
        nq5VarM12727g.getClass();
        int iMo10782c = wq5Var.mo10782c(tw8VarM9871d.m10424b(nq5VarM12727g.f24231a, true));
        long jM8900c = qr4.m8900c(iMo10782c, iMo10782c);
        if (dx8.m2610c(jM8900c, yu8Var.m12732l().f3362b)) {
            return;
        }
        sj4 sj4Var2 = yu8Var.f42384d;
        if ((sj4Var2 == null || ((Boolean) sj4Var2.f32463q.getValue()).booleanValue()) && (me3Var = yu8Var.f42390j) != null) {
            ((t36) me3Var).m10055a(9);
        }
        yu8Var.f42383c.mo37c(yu8.m12721b(yu8Var.m12732l().f3361a, jM8900c));
        yu8Var.f42402v = new dx8(jM8900c);
    }

    @Override // p000.rs8
    /* JADX INFO: renamed from: d */
    public final void mo4309d() {
    }

    @Override // p000.rs8
    public final void onCancel() {
    }
}
