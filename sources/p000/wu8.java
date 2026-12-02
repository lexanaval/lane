package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wu8 implements rs8 {

    /* JADX INFO: renamed from: b */
    public dx8 f39322b;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ yu8 f39324d;

    /* JADX INFO: renamed from: a */
    public boolean f39321a = true;

    /* JADX INFO: renamed from: c */
    public px7 f39323c = fv7.f10094Y;

    public wu8(yu8 yu8Var) {
        this.f39324d = yu8Var;
    }

    @Override // p000.rs8
    /* JADX INFO: renamed from: a */
    public final void mo4306a(long j, px7 px7Var) {
        long j2;
        tw8 tw8VarM9871d;
        tw8 tw8VarM9871d2;
        yu8 yu8Var = this.f39324d;
        if (yu8Var.m12729i() && ((ce3) yu8Var.f42397q.getValue()) == null) {
            yu8Var.m12737q(ce3.f4128k);
            yu8Var.f42399s = -1;
            this.f39321a = true;
            this.f39323c = px7Var;
            yu8Var.m12733m();
            sj4 sj4Var = yu8Var.f42384d;
            if (sj4Var == null || (tw8VarM9871d2 = sj4Var.m9871d()) == null || !tw8VarM9871d2.m10425c(j)) {
                j2 = j;
                sj4 sj4Var2 = yu8Var.f42384d;
                if (sj4Var2 != null && (tw8VarM9871d = sj4Var2.m9871d()) != null) {
                    int iMo10782c = yu8Var.f42382b.mo10782c(tw8VarM9871d.m10424b(j2, true));
                    bw8 bw8VarM12721b = yu8.m12721b(yu8Var.m12732l().f3361a, qr4.m8900c(iMo10782c, iMo10782c));
                    yu8Var.m12725e(false);
                    me3 me3Var = yu8Var.f42390j;
                    if (me3Var != null) {
                        ((t36) me3Var).m10055a(0);
                    }
                    yu8Var.f42383c.mo37c(bw8VarM12721b);
                    yu8Var.f42402v = new dx8(bw8VarM12721b.f3362b);
                }
                this.f39321a = false;
            } else {
                if (yu8Var.m12732l().f3361a.f32825j.length() == 0) {
                    return;
                }
                yu8Var.m12725e(false);
                long jM12742v = yu8Var.m12742v(bw8.m1360a(yu8Var.m12732l(), null, dx8.f6868b, 5), j, true, false, this.f39323c, true, new ne3(0));
                j2 = j;
                yu8Var.f42395o = new dx8(jM12742v);
                this.f39322b = new dx8(jM12742v);
            }
            yu8Var.m12738r(ee3.f7584i);
            yu8Var.f42394n = j2;
            yu8Var.m12736p(new nq5(j2));
            yu8Var.f42396p = 0L;
        }
    }

    @Override // p000.rs8
    /* JADX INFO: renamed from: b */
    public final void mo4307b() {
        m11678f();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0092  */
    /* JADX WARN: Code duplicated, block: B:22:0x0096  */
    /* JADX WARN: Code duplicated, block: B:23:0x009d  */
    @Override // p000.rs8
    /* JADX INFO: renamed from: e */
    public final void mo4310e(long j) {
        tw8 tw8VarM9871d;
        dx8 dx8Var;
        int iM10424b;
        long jM12742v;
        yu8 yu8Var = this.f39324d;
        if (!yu8Var.m12729i() || yu8Var.m12732l().f3361a.f32825j.length() == 0) {
            return;
        }
        yu8Var.f42396p = nq5.m7695g(yu8Var.f42396p, j);
        sj4 sj4Var = yu8Var.f42384d;
        if (sj4Var != null && (tw8VarM9871d = sj4Var.m9871d()) != null) {
            yu8Var.m12736p(new nq5(nq5.m7695g(yu8Var.f42394n, yu8Var.f42396p)));
            if (yu8Var.f42395o == null) {
                nq5 nq5VarM12727g = yu8Var.m12727g();
                nq5VarM12727g.getClass();
                if (tw8VarM9871d.m10425c(nq5VarM12727g.f24231a)) {
                    dx8Var = yu8Var.f42395o;
                    if (dx8Var != null) {
                        iM10424b = (int) (dx8Var.f6870a >> 32);
                    } else {
                        iM10424b = tw8VarM9871d.m10424b(yu8Var.f42394n, false);
                    }
                    nq5 nq5VarM12727g2 = yu8Var.m12727g();
                    nq5VarM12727g2.getClass();
                    int iM10424b2 = tw8VarM9871d.m10424b(nq5VarM12727g2.f24231a, false);
                    if (yu8Var.f42395o != null && iM10424b == iM10424b2) {
                        return;
                    }
                    bw8 bw8VarM12732l = yu8Var.m12732l();
                    nq5 nq5VarM12727g3 = yu8Var.m12727g();
                    nq5VarM12727g3.getClass();
                    jM12742v = yu8Var.m12742v(bw8VarM12732l, nq5VarM12727g3.f24231a, false, false, this.f39323c, true, new ne3(9));
                } else {
                    int iMo10782c = yu8Var.f42382b.mo10782c(tw8VarM9871d.m10424b(yu8Var.f42394n, true));
                    wq5 wq5Var = yu8Var.f42382b;
                    nq5 nq5VarM12727g4 = yu8Var.m12727g();
                    nq5VarM12727g4.getClass();
                    px7 px7Var = iMo10782c == wq5Var.mo10782c(tw8VarM9871d.m10424b(nq5VarM12727g4.f24231a, true)) ? fv7.f10094Y : fv7.f10096a0;
                    bw8 bw8VarM12732l2 = yu8Var.m12732l();
                    nq5 nq5VarM12727g5 = yu8Var.m12727g();
                    nq5VarM12727g5.getClass();
                    jM12742v = yu8Var.m12742v(bw8VarM12732l2, nq5VarM12727g5.f24231a, false, false, px7Var, true, new ne3(9));
                }
            } else {
                dx8Var = yu8Var.f42395o;
                if (dx8Var != null) {
                    iM10424b = (int) (dx8Var.f6870a >> 32);
                } else {
                    iM10424b = tw8VarM9871d.m10424b(yu8Var.f42394n, false);
                }
                nq5 nq5VarM12727g6 = yu8Var.m12727g();
                nq5VarM12727g6.getClass();
                int iM10424b3 = tw8VarM9871d.m10424b(nq5VarM12727g6.f24231a, false);
                if (yu8Var.f42395o != null) {
                }
                bw8 bw8VarM12732l3 = yu8Var.m12732l();
                nq5 nq5VarM12727g7 = yu8Var.m12727g();
                nq5VarM12727g7.getClass();
                jM12742v = yu8Var.m12742v(bw8VarM12732l3, nq5VarM12727g7.f24231a, false, false, this.f39323c, true, new ne3(9));
            }
            this.f39322b = new dx8(jM12742v);
            if (!dx8.m2609b(jM12742v, yu8Var.f42395o)) {
                this.f39321a = false;
            }
        }
        yu8Var.m12741u(false);
    }

    /* JADX INFO: renamed from: f */
    public final void m11678f() {
        yu8 yu8Var = this.f39324d;
        yu8Var.m12737q(null);
        yu8Var.m12736p(null);
        this.f39323c = fv7.f10094Y;
        yu8Var.m12741u(true);
        dx8 dx8Var = this.f39322b;
        boolean zM2611d = dx8.m2611d(dx8Var != null ? dx8Var.f6870a : yu8Var.m12732l().f3362b);
        yu8Var.m12738r(zM2611d ? ee3.f7586k : ee3.f7585j);
        sj4 sj4Var = yu8Var.f42384d;
        if (sj4Var != null) {
            sj4Var.f32459m.setValue(Boolean.valueOf(!zM2611d && v15.m10912w(yu8Var, true)));
        }
        sj4 sj4Var2 = yu8Var.f42384d;
        if (sj4Var2 != null) {
            sj4Var2.f32460n.setValue(Boolean.valueOf(!zM2611d && v15.m10912w(yu8Var, false)));
        }
        sj4 sj4Var3 = yu8Var.f42384d;
        if (sj4Var3 != null) {
            sj4Var3.f32461o.setValue(Boolean.valueOf(zM2611d && v15.m10912w(yu8Var, true)));
        }
        if (this.f39321a) {
            yu8Var.m12734n(yu8Var.f42395o);
        }
        yu8Var.f42395o = null;
    }

    @Override // p000.rs8
    public final void onCancel() {
        m11678f();
    }

    @Override // p000.rs8
    /* JADX INFO: renamed from: c */
    public final void mo4308c() {
    }

    @Override // p000.rs8
    /* JADX INFO: renamed from: d */
    public final void mo4309d() {
    }
}
